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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class drawnCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public drawnCommand() {
        long l = longValue ^ 0x2E9AD590F4D4L;
        long cfr_ignored_0 = 0x6907003520B7D264L ^ l;
        long cfr_ignored_1 = 0x4A7DC80A035CE910L ^ l;
        super("drawn", "Toggle visibility of a module in the FeatureList");
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"module"})
    public String calcString_756(Module globals) {
        Globals globals2;
        long l = longValue ^ 0x7750491CBD1BL;
        String string = MobEffectInstanceUtil.getString();
        drawnCommand drawnCommand2 = globals2;
        globals2 = globals;
        globals = drawnCommand2;
        Globals globals3 = globals2;
        int n = ((Module)globals3).isDrawn();
        if (string != null) {
            n = n == 0 ? 3 >> 1 : 0;
        }
        ((Module)globals3).setDrawn(n != 0);
        String string2 = ((Module)globals2).getName();
        int n2 = ((Module)globals2).isDrawn();
        if (string != null) {
            n2 = !n2 ? 4 ^ 5 : 0;
        }
        long cfr_ignored_1 = 0xFED2B104B48E86FL ^ l;
        cfr_ignored_1 = 0x1289A567A1238C5EL ^ l;
        return "Set visibility of " + string2 + " to " + (n2 != 0);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                drawnCommand.longValue = VectorUtil.calcUtil3_2(-8929384469581848500L, -2713882637058137581L, MethodHandles.lookup().lookupClass()).calcLong_10(111830307702198L);
                drawnCommand.listOfObject = new Object[13];
                drawnCommand.listOfString_2 = new String[13];
                drawnCommand.doVoid_797();
                drawnCommand.map = new HashMap<K, V>(13);
                var0 = drawnCommand.longValue ^ 40063877075407L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "T\u00de\u00bd\u00cd\u00cdk\u0097\u00cdi\u00f3\u00f0\u0081\u001d\u00ad3,Xo\u00d0E\\8\u0099\u00fa\u0017\u00f4\u00d0\u0088q\u00f4\u00d9\u0095\u00c9we\u00edUH\u000e\u00ca\u00daBU\\/A\u00faF=\u009b\u00d7d\u009f\u00bc\u00b4\u00e0-\u00d2|_#\u0081\u00f9\u00b9\u0019m\u0083\u00e1p\u0014\u008d#\u00c6SH\u0084!\u00c8?\u00b5'o\u00f1+\u00f8\u0082\u0083\u0014\u0014\u00a1\u00f9\u00a2!\u00c9\u009f\u000b.\u0018\u00d2[\u008f\u00f9\u00e8-\u00df";
                var8_6 = "T\u00de\u00bd\u00cd\u00cdk\u0097\u00cdi\u00f3\u00f0\u0081\u001d\u00ad3,Xo\u00d0E\\8\u0099\u00fa\u0017\u00f4\u00d0\u0088q\u00f4\u00d9\u0095\u00c9we\u00edUH\u000e\u00ca\u00daBU\\/A\u00faF=\u009b\u00d7d\u009f\u00bc\u00b4\u00e0-\u00d2|_#\u0081\u00f9\u00b9\u0019m\u0083\u00e1p\u0014\u008d#\u00c6SH\u0084!\u00c8?\u00b5'o\u00f1+\u00f8\u0082\u0083\u0014\u0014\u00a1\u00f9\u00a2!\u00c9\u009f\u000b.\u0018\u00d2[\u008f\u00f9\u00e8-\u00df".length();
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
                    var9_3[var7_4++] = drawnCommand.calcString_757(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0098\\\u00f9\u00de\u0007p\u00e9\u00f2[[\u00c4\u0011&\u00ff\u009e\u00f6(\u009f\f\u0007\u000b\u00edNd%\u0091\u00cf\u0016`)\u0082\u00cd\u0019\u008e\u00dd\"\u00b1\u00cd_\u00c8\u0002\f\u0091\u00f8\u00c7\b(EQ\u008e>o\"\u00d7\u00a5d-";
                    var8_6 = "\u0098\\\u00f9\u00de\u0007p\u00e9\u00f2[[\u00c4\u0011&\u00ff\u009e\u00f6(\u009f\f\u0007\u000b\u00edNd%\u0091\u00cf\u0016`)\u0082\u00cd\u0019\u008e\u00dd\"\u00b1\u00cd_\u00c8\u0002\f\u0091\u00f8\u00c7\b(EQ\u008e>o\"\u00d7\u00a5d-".length();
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
                    var9_3[var7_4++] = drawnCommand.calcString_757(var10_9).intern();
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
        drawnCommand.listOfString = var9_3;
        drawnCommand.listOfString_1 = new String[4];
        drawnCommand.listOfString_2[3] = "java/lang/Boolean";
        drawnCommand.listOfString_2[6] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_376(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_757(byte[] byArray) {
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

    private static String calcString_758(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x25AE;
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
            drawnCommand.listOfString_1[n2] = drawnCommand.calcString_757(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_973(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = drawnCommand.calcString_758(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1103(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_969(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 25;
            case 2 -> 45;
            case 3 -> 9;
            case 4 -> 13;
            case 5 -> 43;
            case 6 -> 46;
            case 7 -> 8;
            case 8 -> 32;
            case 9 -> 51;
            case 10 -> 40;
            case 11 -> 53;
            case 12 -> 12;
            case 13 -> 0;
            case 14 -> 59;
            case 15 -> 47;
            case 16 -> 44;
            case 17 -> 10;
            case 18 -> 48;
            case 19 -> 2;
            case 20 -> 19;
            case 21 -> 26;
            case 22 -> 24;
            case 23 -> 11;
            case 24 -> 22;
            case 25 -> 30;
            case 26 -> 58;
            case 27 -> 60;
            case 28 -> 36;
            case 29 -> 37;
            case 30 -> 57;
            case 31 -> 41;
            case 32 -> 49;
            case 33 -> 38;
            case 34 -> 21;
            case 35 -> 14;
            case 36 -> 17;
            case 37 -> 50;
            case 38 -> 35;
            case 39 -> 31;
            case 40 -> 23;
            case 41 -> 33;
            case 42 -> 54;
            case 43 -> 61;
            case 44 -> 5;
            case 45 -> 3;
            case 46 -> 34;
            case 47 -> 52;
            case 48 -> 55;
            case 49 -> 4;
            case 50 -> 15;
            case 51 -> 29;
            case 52 -> 6;
            case 53 -> 28;
            case 54 -> 20;
            case 55 -> 16;
            case 56 -> 62;
            case 57 -> 27;
            case 58 -> 1;
            case 59 -> 42;
            case 60 -> 18;
            case 61 -> 56;
            case 62 -> 39;
            default -> 63;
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
        drawnCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_797() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\reT\u000fh7\u0011\u007fVSr#\u0001|\u001dBv+\u0007yG\u000fs/\u0012{\u001d\u009b";
        objectArray[1] = "\u0018}n:\u0003`\u0013r\u007fu~x\u0000uv<";
        objectArray[2] = "L@D\u0013\u0004\u001bPZFO\u001e\u000f@Y\r^\u001a\u0007F\\W\u0013\u0017\u001eJ\u001cEX\u0017\u001aV@F\u0013\u001b\u0001GGOXX#LVVQ\u0013";
        objectArray[3] = Boolean.TYPE;
        drawnCommand.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "h;i3F6t!ko\\\"d\" ~X*b'z3].w% \u03d9";
        objectArray[5] = "1'SZPC1'D\u0006\\L+lD\u0018\\Y,\u001d\u0016A\f";
        objectArray[6] = Void.TYPE;
        drawnCommand.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "_ D<*$T/UsK*_$Q)";
        objectArray[8] = "\u0003,!\ty\u000bNf#m\u025eo\u00057*\u0010k_C2,P\u0000";
        objectArray[9] = "q\u0019E\u001eL\t:\u001d]Q,B%\u001esYEF.b\u0005\u0012]G2X\u000fCC@H^UYGA!]\u000fN]9";
        objectArray[10] = "vW}\n\u0010\u0007=SeEpX\"PA^\u0015ZO\u0015m^\r\\\u007fShXM7";
        objectArray[11] = "*\u0006\u0010kb]a\u0002\b$\u0002\fh1\u0010?}\u000b\u0013G['|\u0017)M\n9{m";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "lsX8pC21Fq\tTWqLw3\u0004+qL1l=l%]30Al%\u001bl\t";
    }

    private static Class calcClass_707(long l, long l2) {
        Class<?> clazz = null;
        int n = drawnCommand.calcInt_969(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            drawnCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2121(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2122(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2123(long l, long l2) {
        int n = drawnCommand.calcInt_969(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = drawnCommand.calcClass_707(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = drawnCommand.calcClass_707(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = drawnCommand.calcField_2121(clazz3, string2, clazz2)) != null) {
                    drawnCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = drawnCommand.calcField_2122(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        drawnCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = drawnCommand.calcClass_707(503735377398231L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2121(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2122(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2123(long l, long l2) {
        int n = drawnCommand.calcInt_969(l, l2);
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
                clazz3 = drawnCommand.calcClass_707(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = drawnCommand.calcClass_707(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = drawnCommand.calcMethod_2121(clazz, string, clazz2, n2, classArray2)) != null) {
                        drawnCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = drawnCommand.calcClass_707(503735377398231L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = drawnCommand.calcMethod_2122(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        drawnCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = drawnCommand.calcClass_707(503735377398231L, 0L);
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

    private static MethodHandle calcMethodHandle_707(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d6' || c == '\u00ee' || c == 'a' || c == '\u00d5') {
                field = drawnCommand.calcField_2123(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = drawnCommand.calcMethod_2123(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_974(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = drawnCommand.calcMethodHandle_707(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1104(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(drawnCommand.class, "calcObject_973", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(drawnCommand.class, "calcObject_974", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

