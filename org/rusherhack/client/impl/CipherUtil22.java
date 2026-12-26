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
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ServerData;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil22
extends SettingUtil {
    private static final long longValue = VectorUtil.calcUtil3_2(3390573720877755945L, -1744329436683066440L, MethodHandles.lookup().lookupClass()).calcLong_10(265426775373674L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CipherUtil22(RichPresence richPresence, String object) {
        CipherUtil22 cipherUtil22 = object2;
        Object object2 = object;
        object = cipherUtil22;
        ((SettingUtil)object)((String)object2);
    }

    @Override
    public String getString_6() {
        long l = longValue ^ 0x1882178F1F01L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        Minecraft class_3102 = Globals.Minecraft;
        if (settingArray != null) {
            Minecraft MonsterRoomFeature = class_3102;
            if (MonsterRoomFeature.level == null) {
                long cfr_ignored_0 = 0x11E068D270D4EA82L ^ l;
                return "Unknown";
            }
            class_3102 = Globals.Minecraft;
        }
        ServerData class_6422 = class_3102.method_1558();
        if (settingArray != null) {
            if (class_6422 == null) {
                long cfr_ignored_1 = 0x16F4F95873A17892L ^ l;
                return "Singleplayer";
            }
            class_6422 = Globals.Minecraft.method_1558();
        }
        return class_6422.ip;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[20];
        listOfString_2 = new String[20];
        CipherUtil22.doVoid_796();
        map = new HashMap(13);
        long l = longValue ^ 0x9ED3649F06FL;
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
        String string = "\u0013\u00174\u0097\u00a6\u00e3+\u00a1\u008dJ\u00d3\u00aaf\u00c6\u00b9\u00cf\u0018B\u00e2\u0096\u00b1\u00b3\u00a6e\u000by\u001a\u00d5\u00bf\u00b4\u008c:_h\u00c4\u00f8\u00ac\u00c9\u00e4\u0091\u00a9";
        int n2 = "\u0013\u00174\u0097\u00a6\u00e3+\u00a1\u008dJ\u00d3\u00aaf\u00c6\u00b9\u00cf\u0018B\u00e2\u0096\u00b1\u00b3\u00a6e\u000by\u001a\u00d5\u00bf\u00b4\u008c:_h\u00c4\u00f8\u00ac\u00c9\u00e4\u0091\u00a9".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil22.calcString_754(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_375(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_754(byte[] byArray) {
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

    private static String calcString_755(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x216;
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
            CipherUtil22.listOfString_1[n2] = CipherUtil22.calcString_754(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_971(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil22.calcString_755(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1101(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_968(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 36;
            case 2 -> 35;
            case 3 -> 1;
            case 4 -> 5;
            case 5 -> 62;
            case 6 -> 43;
            case 7 -> 63;
            case 8 -> 10;
            case 9 -> 59;
            case 10 -> 23;
            case 11 -> 57;
            case 12 -> 17;
            case 13 -> 6;
            case 14 -> 39;
            case 15 -> 4;
            case 16 -> 15;
            case 17 -> 21;
            case 18 -> 31;
            case 19 -> 8;
            case 20 -> 3;
            case 21 -> 38;
            case 22 -> 40;
            case 23 -> 22;
            case 24 -> 61;
            case 25 -> 24;
            case 26 -> 53;
            case 27 -> 2;
            case 28 -> 25;
            case 29 -> 7;
            case 30 -> 50;
            case 31 -> 46;
            case 32 -> 55;
            case 33 -> 51;
            case 34 -> 58;
            case 35 -> 33;
            case 36 -> 9;
            case 37 -> 56;
            case 38 -> 13;
            case 39 -> 34;
            case 40 -> 52;
            case 41 -> 26;
            case 42 -> 37;
            case 43 -> 0;
            case 44 -> 11;
            case 45 -> 19;
            case 46 -> 12;
            case 47 -> 20;
            case 48 -> 54;
            case 49 -> 47;
            case 50 -> 32;
            case 51 -> 27;
            case 52 -> 18;
            case 53 -> 29;
            case 54 -> 60;
            case 55 -> 41;
            case 56 -> 45;
            case 57 -> 30;
            case 58 -> 48;
            case 59 -> 28;
            case 60 -> 44;
            case 61 -> 14;
            case 62 -> 49;
            default -> 16;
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
        CipherUtil22.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_796() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "mjH\u0013\n\u007fmj_O\u0006pw!_Q\u0006epP\n\tU";
        objectArray[1] = ">Pn\u0019\\\u00195_\u007fV!\u0001&Xv\u001f";
        objectArray[2] = "wqu3\u001dqwqbo\u0011~m:bq\u0011kjK2,@";
        objectArray[3] = "qau5LJm{wiV^}x<xRV{}f5WRn\u007f<\u0242";
        objectArray[4] = "\u0017?v\u0014\u00195>\u0006j\u000e\u001bi$\u0012z\rPx#\u0001|H\r~8\u0007p\b\u00195\u001f\u0016m\u0012\u0017u+H";
        objectArray[5] = "\u0005&\u0010/\r;\u0019<\u0012s\u0017/\t?Yb\u0010<\u000fz\u0014n\u0012#\u000b:\u0013/\u001a6\t1\u0007u\u0016!\u0004'YE\u0016=\u001a5\u0003b\u0017\u000b\u00127\u0012q\u000b'\u0005:";
        objectArray[6] = "2`b\u0000Vc.z`\\Lw>y+MKd8<pZMz.<HOP~\bflBW";
        objectArray[7] = ".\u001d\u0015&>8.\u001d\u0002z274V\u0002d2\"3'W;k";
        objectArray[8] = "\u0004s}_Bn\u0018i\u007f\u0003Xz\bj4\u0012\\r\u000eon_Yv\u001bm4\u03b3";
        objectArray[9] = "\u0003\fYbrQ\u0003\fN>~^\u0019GN ~K\u001e6\u001cy.";
        objectArray[10] = "\u0010K\u000fg\u0014$\fQ\r;\u000e0\u001cRF*\n8\u001aW\u001cg\u0007!\u0016\u0017/%\t3\u001eU\u001b";
        objectArray[11] = "k\u0002(\u000by\u0005`\r9D\u0018\u000bk\u0006=\u001e";
        objectArray[12] = "Lr 9L\u000b\n6`j=\u0015\u0014bt7jBK?/[\u0001\u0004Lha'\f\u001bEi";
        objectArray[13] = "+z\u00161mA|j\u0010PbN(a\u0000\u00077\u0010{<l,cP7;R?4L";
        objectArray[14] = ")Q\u0013\u0013\t6tS\u0003\u001c{8\u0014\n\u0007\u001a\u001a(iQ\u0017^\u0019Q*]VC\u0002,qM\u0012@{";
        objectArray[15] = ">[#b*1>Ps'N>j? \"~9pOff>j";
        objectArray[16] = "]JD5\u0010;\u001b\u000e\u0004fa.\tK\u00140\r\u001c]\nIga%\u001bM\u00156\u000fr\u000bKt";
        objectArray[17] = "\u0017d.\u00048\u0011G&/\u001eT\u02e3-&9]=\u0010Ra3\u001d?`";
        objectArray[18] = "\u0013\u00136T+|E\u00180\u0006P-(\u001d9\u0013\"?\u0016\u000en\u000fP}G\u001e$Rnn\u0010\u0002V";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\u001b*)6\b\u0011F~80cY'9,t\u0011K\u0019*{hc\tH:15]\u001a\u001f&C";
    }

    private static Class calcClass_706(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil22.calcInt_968(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil22.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2118(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2119(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2120(long l, long l2) {
        int n = CipherUtil22.calcInt_968(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil22.calcClass_706(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil22.calcClass_706(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil22.calcField_2118(clazz3, string2, clazz2)) != null) {
                    CipherUtil22.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil22.calcField_2119(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil22.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil22.calcClass_706(797077468740102L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2118(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2119(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2120(long l, long l2) {
        int n = CipherUtil22.calcInt_968(l, l2);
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
                clazz3 = CipherUtil22.calcClass_706(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil22.calcClass_706(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil22.calcMethod_2118(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil22.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil22.calcClass_706(797077468740102L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil22.calcMethod_2119(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil22.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil22.calcClass_706(797077468740102L, 0L);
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

    private static MethodHandle calcMethodHandle_706(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'V' || c == 'n' || c == '\u00c3' || c == 'e') {
                field = CipherUtil22.calcField_2120(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'V' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil22.calcMethod_2120(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_972(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil22.calcMethodHandle_706(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1102(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil22.class, "calcObject_971", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil22.class, "calcObject_972", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

