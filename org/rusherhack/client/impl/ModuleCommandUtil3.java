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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.NewChunks;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommandUtil3
extends ModuleCommand {
    public final /* synthetic */ NewChunks newChunks;
    private static final long longValue = VectorUtil.calcUtil3_2(710557149197128681L, 3158558869844154509L, MethodHandles.lookup().lookupClass()).calcLong_10(277290183889765L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    @CommandExecutor(subCommand={"clear"})
    private String getString() {
        long l = longValue ^ 0x7C5A2898AB30L;
        ModuleCommandUtil3 moduleCommandUtil3 = this;
        NewChunks newChunks = moduleCommandUtil3.newChunks;
        newChunks.hashMap.clear();
        ModuleCommandUtil3 moduleCommandUtil32 = moduleCommandUtil3;
        NewChunks newChunks2 = moduleCommandUtil32.newChunks;
        newChunks2.hashSet.clear();
        return BlockReference.calcString_20(string);
    }

    public ModuleCommandUtil3(NewChunks newChunks, IModule iFeature) {
        ModuleCommandUtil3 moduleCommandUtil3 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = moduleCommandUtil3;
        ((ModuleCommandUtil3)iFeature).newChunks = newChunks;
        super((IModule)iFeature2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[14];
        listOfString = new String[14];
        ModuleCommandUtil3.doVoid_600();
        long l = longValue ^ 0x50C77A0B3C6BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00c6\u00a6p\u00b2\u0017\u00b1pl\u0094u\u000e\u00b6\u00b5\u0012o\u009ap\u009a\u001b\u00fe\u00ed\u00ddQ\u00b2\u00ef\u00ff\u0093\u00fe+\u00eb\u00c5;".getBytes("ISO-8859-1"));
                string = ModuleCommandUtil3.calcString_494(byArray3).intern();
                ModuleCommandUtil3.listOfString[5] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_494(byte[] byArray) {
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

    private static int calcInt_709(long l, long l2) {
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
            case 0 -> 44;
            case 1 -> 2;
            case 2 -> 60;
            case 3 -> 41;
            case 4 -> 36;
            case 5 -> 54;
            case 6 -> 39;
            case 7 -> 53;
            case 8 -> 12;
            case 9 -> 11;
            case 10 -> 16;
            case 11 -> 3;
            case 12 -> 49;
            case 13 -> 8;
            case 14 -> 20;
            case 15 -> 50;
            case 16 -> 59;
            case 17 -> 5;
            case 18 -> 57;
            case 19 -> 37;
            case 20 -> 29;
            case 21 -> 26;
            case 22 -> 56;
            case 23 -> 18;
            case 24 -> 48;
            case 25 -> 55;
            case 26 -> 28;
            case 27 -> 19;
            case 28 -> 21;
            case 29 -> 42;
            case 30 -> 38;
            case 31 -> 63;
            case 32 -> 43;
            case 33 -> 33;
            case 34 -> 30;
            case 35 -> 17;
            case 36 -> 61;
            case 37 -> 51;
            case 38 -> 25;
            case 39 -> 1;
            case 40 -> 10;
            case 41 -> 7;
            case 42 -> 27;
            case 43 -> 52;
            case 44 -> 32;
            case 45 -> 62;
            case 46 -> 23;
            case 47 -> 13;
            case 48 -> 0;
            case 49 -> 15;
            case 50 -> 9;
            case 51 -> 35;
            case 52 -> 24;
            case 53 -> 46;
            case 54 -> 22;
            case 55 -> 58;
            case 56 -> 14;
            case 57 -> 6;
            case 58 -> 40;
            case 59 -> 4;
            case 60 -> 47;
            case 61 -> 31;
            case 62 -> 34;
            default -> 45;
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
        ModuleCommandUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_600() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "9~9\u001dS!%d;AI55gpPM=3b*\u001d@$?\"8V@ #~;\u001dB;;a?]Ez7~9\u001dc89o5aD23~;]B1";
        objectArray[1] = "8TGu\u0017u3[V:jm \\_s";
        objectArray[2] = "jH`\u0006\u0019\bvRbZ\u0003\u001cfQ)K\u0007\u0014`Ts\u0006\u0002\u0010uV)\u022a";
        objectArray[3] = "fW\u0013\u007fBozM\u0011#X{jNZ2\\slK\u0000\u007fYwyIZ\u0419";
        objectArray[4] = "r5n6EOl=ty#[k<K2\u001f";
        objectArray[5] = Void.TYPE;
        ModuleCommandUtil3.listOfString[5] = "java/lang/Void";
        objectArray[6] = "gM,*6(yE6eP<~D\u0017*h";
        objectArray[7] = "hV.*\u0003JcY?ebDhR;?";
        objectArray[8] = "tQ]*\u0003<p\u0011\u0019|}:,\u0003O<}j(\u0015['\u0001)w\nMF";
        objectArray[9] = "C.Fap \u0014)K1@\u0240yx\u001d`9\"E(Xl'";
        objectArray[10] = "wA]A\u0010bt\u0018P!C\u0000pHWQ\u0006>uK\u0012Ko9pK\u001dHQ<s\u000e\u0007!";
        objectArray[11] = "C@`%*f\u0006\\g:T\u054dz\u0006s&41\u0019Qt+d";
        objectArray[12] = "luZ3\u00021<0V-cf3 R0c676F+\u001fuh)PJ";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "*\u000bKe0Z}\fF5\u0000\u01da\u0010Z\u0017~lG}^W::";
    }

    private static Class calcClass_529(long l, long l2) {
        Class<?> clazz = null;
        int n = ModuleCommandUtil3.calcInt_709(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ModuleCommandUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1587(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1588(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1589(long l, long l2) {
        int n = ModuleCommandUtil3.calcInt_709(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommandUtil3.calcClass_529(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommandUtil3.calcClass_529(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommandUtil3.calcField_1587(clazz3, string2, clazz2)) != null) {
                    ModuleCommandUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommandUtil3.calcField_1588(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommandUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommandUtil3.calcClass_529(519815023845820L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1587(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1588(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1589(long l, long l2) {
        int n = ModuleCommandUtil3.calcInt_709(l, l2);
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
                clazz3 = ModuleCommandUtil3.calcClass_529(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommandUtil3.calcClass_529(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommandUtil3.calcMethod_1587(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommandUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommandUtil3.calcClass_529(519815023845820L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommandUtil3.calcMethod_1588(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommandUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommandUtil3.calcClass_529(519815023845820L, 0L);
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

    private static MethodHandle calcMethodHandle_529(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'G' || c == '\u00eb' || c == 'c' || c == '\u00ce') {
                field = ModuleCommandUtil3.calcField_1589(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ModuleCommandUtil3.calcMethod_1589(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_703(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommandUtil3.calcMethodHandle_529(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_791(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommandUtil3.class, "calcObject_703", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

