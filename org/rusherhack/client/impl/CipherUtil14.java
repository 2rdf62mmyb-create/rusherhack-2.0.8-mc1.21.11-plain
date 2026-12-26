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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil14
extends SettingUtil {
    public final /* synthetic */ RichPresence richPresence;
    private static final long longValue = VectorUtil.calcUtil3_2(1053839097701782171L, -6060199574580670635L, MethodHandles.lookup().lookupClass()).calcLong_10(264758937085671L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public CipherUtil14(RichPresence richPresence, String object) {
        CipherUtil14 cipherUtil14 = object2;
        Object object2 = object;
        object = cipherUtil14;
        ((CipherUtil14)object).richPresence = richPresence;
        ((SettingUtil)object)((String)object2);
    }

    @Override
    public String getString_6() {
        long l = longValue ^ 0x529343FC6B99L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        int n = this.richPresence.intValue_2;
        if (settingArray != null) {
            if (n == -1) {
                return WindowViewHandlerBase.calcString_92(string);
            }
            n = this.richPresence.intValue_2;
        }
        return String.valueOf(n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[15];
        listOfString = new String[15];
        CipherUtil14.doVoid_549();
        long l = longValue ^ 0x300D852C5FE1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("h\u008c\u007ft\u00ce\u00e7\u00a9\u009a".getBytes("ISO-8859-1"));
                string = CipherUtil14.calcString_436(byArray3).intern();
                CipherUtil14.listOfString[1] = "java/lang/Integer";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_254(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_436(byte[] byArray) {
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

    private static int calcInt_642(long l, long l2) {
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
            case 1 -> 17;
            case 2 -> 45;
            case 3 -> 63;
            case 4 -> 8;
            case 5 -> 51;
            case 6 -> 2;
            case 7 -> 19;
            case 8 -> 54;
            case 9 -> 9;
            case 10 -> 24;
            case 11 -> 36;
            case 12 -> 48;
            case 13 -> 6;
            case 14 -> 44;
            case 15 -> 55;
            case 16 -> 62;
            case 17 -> 18;
            case 18 -> 43;
            case 19 -> 15;
            case 20 -> 46;
            case 21 -> 33;
            case 22 -> 60;
            case 23 -> 50;
            case 24 -> 52;
            case 25 -> 58;
            case 26 -> 39;
            case 27 -> 27;
            case 28 -> 41;
            case 29 -> 34;
            case 30 -> 7;
            case 31 -> 4;
            case 32 -> 32;
            case 33 -> 14;
            case 34 -> 37;
            case 35 -> 28;
            case 36 -> 56;
            case 37 -> 22;
            case 38 -> 25;
            case 39 -> 0;
            case 40 -> 59;
            case 41 -> 21;
            case 42 -> 12;
            case 43 -> 47;
            case 44 -> 10;
            case 45 -> 1;
            case 46 -> 3;
            case 47 -> 38;
            case 48 -> 23;
            case 49 -> 53;
            case 50 -> 20;
            case 51 -> 35;
            case 52 -> 61;
            case 53 -> 29;
            case 54 -> 5;
            case 55 -> 40;
            case 56 -> 30;
            case 57 -> 16;
            case 58 -> 42;
            case 59 -> 49;
            case 60 -> 13;
            case 61 -> 57;
            case 62 -> 31;
            default -> 26;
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
        CipherUtil14.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_549() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "8%uH/f$?w\u00145r4<<\u00051z29fH4~';<\u031b";
        objectArray[1] = Integer.TYPE;
        CipherUtil14.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "\u001e./16[\u0015!>~KC\u0006&77";
        objectArray[3] = "k~QF\u0004\u0004wdS\u001a\u001e\u0010gg\u0018\u000b\u001a\u0018abBF\u0017\u0001m\"C\u0001X\u0006mbR\u0007\u0001_SeX\f\u0019\u0006ReS\u001f>\u0010jhZ\r\u00043e\u007fS";
        objectArray[4] = "Su\u0006&\u0018\rOo\u0004z\u0002\u0019_lOk\u0006\u0011Yi\u0015&\u0003\u0015LkO\u0251";
        objectArray[5] = "j+~q\u000b/C\u0012bk\tsY\u0006rhBb^\u0015t-\u001fdE\u0013xm\u000b/b\u0002ew\u0005oV\\";
        objectArray[6] = ")Gy@(P5]{\u001c2D%^0\r6L#[j@3H6Y0\u01d9";
        objectArray[7] = ">\u001aS>0\u0013>\u001aDb<\u001c$QD|<\t# \u0016%l";
        objectArray[8] = "k=\u0006=;E`2\u0017rZKk9\u0013(";
        objectArray[9] = "MAS4&A]WP\n\u03f8x\u001bY\u0005v}\u0011R@U`";
        objectArray[10] = "Y0]#\u0019P\u0004qS`a\u0011\t*@t&\u0001`wT&\u001d\u000b\t>Mv\u000boY0]#\u0019P\u0004qS`a";
        objectArray[11] = "cUkYH|1\t'\f6\u0248_['U\b1fK1V";
        objectArray[12] = "F\u001a{\u0016j&\u0014F7C\u0014=zFx\u0001y.\u0002\u0018x\u001c.TGE4\u001en,\u0019E)I\u0014";
        objectArray[13] = "rm+]\u000e\u0017$(vJj\u0003HjeFPWw7$H\u0013/q-{\u001c\u0012\u0010,lu_j";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "s,a\t]289z\u0007,\u02d0H|c_^(y;c\u0002\u0013S";
    }

    private static Class calcClass_484(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil14.calcInt_642(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil14.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1452(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1453(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1454(long l, long l2) {
        int n = CipherUtil14.calcInt_642(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil14.calcClass_484(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil14.calcClass_484(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil14.calcField_1452(clazz3, string2, clazz2)) != null) {
                    CipherUtil14.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil14.calcField_1453(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil14.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil14.calcClass_484(612599817313485L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1452(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1453(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1454(long l, long l2) {
        int n = CipherUtil14.calcInt_642(l, l2);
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
                clazz3 = CipherUtil14.calcClass_484(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil14.calcClass_484(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil14.calcMethod_1452(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil14.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil14.calcClass_484(612599817313485L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil14.calcMethod_1453(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil14.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil14.calcClass_484(612599817313485L, 0L);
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

    private static MethodHandle calcMethodHandle_484(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == '\u00a3' || c == '\u00dc' || c == '\u00e7') {
                field = CipherUtil14.calcField_1454(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil14.calcMethod_1454(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_637(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil14.calcMethodHandle_484(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_715(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil14.class, "calcObject_637", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

