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
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.Background;
import org.rusherhack.client.impl.LogoHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommandUtil2
extends ModuleCommand {
    private static final long longValue = VectorUtil.calcUtil3_2(-7659842234444215600L, -8908441349902185974L, MethodHandles.lookup().lookupClass()).calcLong_10(263684099156732L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public ModuleCommandUtil2(Background background, IModule iFeature) {
        ModuleCommandUtil2 moduleCommandUtil2 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = moduleCommandUtil2;
        super((IModule)iFeature2);
    }

    @Override
    @CommandExecutor(subCommand={"reload"})
    private String getString() {
        long l = longValue ^ 0x5065F2262BFFL;
        LogoHudElement.logoHudElement.doVoid_589();
        return ItemUtils.calcString_105(string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[8];
        listOfString = new String[8];
        ModuleCommandUtil2.doVoid_539();
        long l = longValue ^ 0x8EBC5173501L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("xM\u00e5\u00e2\u00c2k\u00e0\u00bb\u0099BW{\u0004\u0012,@".getBytes("ISO-8859-1"));
                string = ModuleCommandUtil2.calcString_424(byArray3).intern();
                ModuleCommandUtil2.listOfString[3] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_424(byte[] byArray) {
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

    private static int calcInt_628(long l, long l2) {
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
            case 1 -> 15;
            case 2 -> 56;
            case 3 -> 49;
            case 4 -> 27;
            case 5 -> 51;
            case 6 -> 63;
            case 7 -> 2;
            case 8 -> 30;
            case 9 -> 47;
            case 10 -> 23;
            case 11 -> 28;
            case 12 -> 25;
            case 13 -> 6;
            case 14 -> 13;
            case 15 -> 5;
            case 16 -> 16;
            case 17 -> 52;
            case 18 -> 22;
            case 19 -> 48;
            case 20 -> 53;
            case 21 -> 29;
            case 22 -> 60;
            case 23 -> 10;
            case 24 -> 44;
            case 25 -> 12;
            case 26 -> 21;
            case 27 -> 35;
            case 28 -> 3;
            case 29 -> 36;
            case 30 -> 62;
            case 31 -> 4;
            case 32 -> 40;
            case 33 -> 17;
            case 34 -> 54;
            case 35 -> 1;
            case 36 -> 34;
            case 37 -> 43;
            case 38 -> 20;
            case 39 -> 45;
            case 40 -> 18;
            case 41 -> 7;
            case 42 -> 14;
            case 43 -> 55;
            case 44 -> 61;
            case 45 -> 59;
            case 46 -> 41;
            case 47 -> 38;
            case 48 -> 11;
            case 49 -> 32;
            case 50 -> 8;
            case 51 -> 58;
            case 52 -> 26;
            case 53 -> 9;
            case 54 -> 33;
            case 55 -> 19;
            case 56 -> 24;
            case 57 -> 39;
            case 58 -> 0;
            case 59 -> 31;
            case 60 -> 42;
            case 61 -> 57;
            case 62 -> 50;
            default -> 37;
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
        ModuleCommandUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_539() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\b\u0018 %c\u0004\u0014\u0002\"yy\u0010\u0004\u0001ih}\u0018\u0002\u00043%p\u0001\u000eD2\u007fx\u001d\u0014D\u000e\u007ft\u001c2\u001e.gb";
        objectArray[1] = "k}wE=\u000f`rf\n@\u0017suoC";
        objectArray[2] = ">(N\u007fi\b\"2L#s\u001c21\u00072w\u001444]\u007fr\u0010!6\u0007\u01a4";
        objectArray[3] = Void.TYPE;
        ModuleCommandUtil2.listOfString[3] = "java/lang/Void";
        objectArray[4] = "vyK\u001b\f;}vZTm5v}^\u000e";
        objectArray[5] = "OREs\u001b\u0007WQ\u001fKJjU\u001a\u001aw\u0004\u0014IA\u001aK\u001bZ\u0013\u0016C5\u0007\u0001\u0013*";
        objectArray[6] = "`1%$%^;;98E\u049fYd#(%\\+ ?589";
        Object[] objectArray2 = objectArray;
        objectArray[7] = "]6^j|x\u0006<Bv\u001c\u02a4d`Waq\u007f\u0003;]}m";
    }

    private static Class calcClass_474(long l, long l2) {
        Class<?> clazz = null;
        int n = ModuleCommandUtil2.calcInt_628(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ModuleCommandUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1422(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1423(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1424(long l, long l2) {
        int n = ModuleCommandUtil2.calcInt_628(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommandUtil2.calcClass_474(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommandUtil2.calcClass_474(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommandUtil2.calcField_1422(clazz3, string2, clazz2)) != null) {
                    ModuleCommandUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommandUtil2.calcField_1423(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommandUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommandUtil2.calcClass_474(300970823474930L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1422(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1423(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1424(long l, long l2) {
        int n = ModuleCommandUtil2.calcInt_628(l, l2);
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
                clazz3 = ModuleCommandUtil2.calcClass_474(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommandUtil2.calcClass_474(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommandUtil2.calcMethod_1422(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommandUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommandUtil2.calcClass_474(300970823474930L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommandUtil2.calcMethod_1423(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommandUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommandUtil2.calcClass_474(300970823474930L, 0L);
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

    private static MethodHandle calcMethodHandle_474(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'r' || c == '\u00e1' || c == '\u00d0' || c == '\u00a5') {
                field = ModuleCommandUtil2.calcField_1424(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ModuleCommandUtil2.calcMethod_1424(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_623(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommandUtil2.calcMethodHandle_474(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_698(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommandUtil2.class, "calcObject_623", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

