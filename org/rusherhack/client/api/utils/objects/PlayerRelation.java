/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.IBindableUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class PlayerRelation
extends Record
implements JsonSerializable {
    private final String string;
    private final PlayerRelation$State playerRelationState;
    private final String string_1;
    private static final long longValue = VectorUtil.calcUtil3_2(5518987949963732117L, -6804599380393452914L, MethodHandles.lookup().lookupClass()).calcLong_10(206996813678350L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PlayerRelation$State state() {
        long l = longValue ^ 0x155922FC0E40L;
        return this.playerRelationState;
    }

    public String alias() {
        long l = longValue ^ 0x3C65CC83058CL;
        return this.string_1;
    }

    @Override
    public final boolean equals(Object object) {
        PlayerRelation playerRelation = object2;
        Object object2 = object;
        object = playerRelation;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{PlayerRelation.class, "\u047e;\u04c7;\u039f", "string", "string_1", "playerRelationState"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{PlayerRelation.class, "\u047e;\u04c7;\u039f", "string", "string_1", "playerRelationState"}, this);
    }

    public String username() {
        long l = longValue ^ 0x7D8F6E67E5A8L;
        return this.string;
    }

    public PlayerRelation(String string, String string2, PlayerRelation$State object) {
        PlayerRelation playerRelation = object2;
        Object object2 = object;
        Object object3 = object = playerRelation;
        ((PlayerRelation)object).string = string;
        ((PlayerRelation)object3).string_1 = string2;
        ((PlayerRelation)object3).playerRelationState = object2;
    }

    @Override
    public JsonElement serialize() {
        long l = longValue ^ 0x5EDA469F776EL;
        PlayerRelation playerRelation = playerRelation2;
        PlayerRelation playerRelation2 = new JsonObject();
        long cfr_ignored_0 = 0x21708613C3F7516DL ^ l;
        PlayerRelation playerRelation3 = playerRelation2;
        long cfr_ignored_1 = 0x47CFB2FA9598E327L ^ l;
        long cfr_ignored_2 = 0x43FFC869A380B190L ^ l;
        playerRelation2.addProperty("username", playerRelation.string);
        playerRelation3.addProperty(IBindableUtil.calcString_731("GsO~U"), playerRelation.string_1);
        playerRelation3.addProperty(EnchantReference.calcString_21("1E#E'"), playerRelation.playerRelationState.name());
        return playerRelation3;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        PlayerRelation playerRelation = playerRelation2;
        PlayerRelation playerRelation2 = object;
        object = playerRelation;
        return 5 >> 3;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{PlayerRelation.class, "\u047e;\u04c7;\u039f", "string", "string_1", "playerRelationState"}, this);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[19];
        listOfString_2 = new String[19];
        PlayerRelation.doVoid_190();
        map = new HashMap(13);
        long l = longValue ^ 0xBDF497C9F76L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00e6w\u00a5\u00f5\u0092*G\u0082D\u0092do\u00d2\u00d0W\u0091\u0018`\u00f1\u00b5\u00fd\u009em1\u0001I{~\u008e\\\u0091i\u00a7z\u00e4\rW\u00f3\u00fb k\u0010\u0083\u00df\u00cc\u00ab!9\u00f5\u00ee\u0018\nR\u00b0\u00d8\u00c1.m";
        int n2 = "\u00e6w\u00a5\u00f5\u0092*G\u0082D\u0092do\u00d2\u00d0W\u0091\u0018`\u00f1\u00b5\u00fd\u009em1\u0001I{~\u008e\\\u0091i\u00a7z\u00e4\rW\u00f3\u00fb k\u0010\u0083\u00df\u00cc\u00ab!9\u00f5\u00ee\u0018\nR\u00b0\u00d8\u00c1.m".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PlayerRelation.calcString_115(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                PlayerRelation.listOfString[2] = "d\u00b5w\u00cf\u00d5D\u00dd\u00f7";
                PlayerRelation.listOfString_2[3] = "java/lang/Void";
                PlayerRelation.listOfString_2[8] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_115(byte[] byArray) {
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

    private static String calcString_116(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x14DA;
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
            PlayerRelation.listOfString_1[n2] = PlayerRelation.calcString_115(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_227(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerRelation.calcString_116(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_234(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_202(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 46;
            case 2 -> 61;
            case 3 -> 0;
            case 4 -> 49;
            case 5 -> 47;
            case 6 -> 51;
            case 7 -> 2;
            case 8 -> 37;
            case 9 -> 44;
            case 10 -> 43;
            case 11 -> 22;
            case 12 -> 45;
            case 13 -> 27;
            case 14 -> 57;
            case 15 -> 59;
            case 16 -> 9;
            case 17 -> 54;
            case 18 -> 63;
            case 19 -> 5;
            case 20 -> 7;
            case 21 -> 40;
            case 22 -> 1;
            case 23 -> 28;
            case 24 -> 17;
            case 25 -> 41;
            case 26 -> 4;
            case 27 -> 53;
            case 28 -> 8;
            case 29 -> 20;
            case 30 -> 60;
            case 31 -> 21;
            case 32 -> 13;
            case 33 -> 14;
            case 34 -> 39;
            case 35 -> 10;
            case 36 -> 23;
            case 37 -> 52;
            case 38 -> 6;
            case 39 -> 48;
            case 40 -> 50;
            case 41 -> 38;
            case 42 -> 32;
            case 43 -> 36;
            case 44 -> 62;
            case 45 -> 55;
            case 46 -> 24;
            case 47 -> 56;
            case 48 -> 33;
            case 49 -> 30;
            case 50 -> 11;
            case 51 -> 16;
            case 52 -> 25;
            case 53 -> 15;
            case 54 -> 26;
            case 55 -> 35;
            case 56 -> 42;
            case 57 -> 3;
            case 58 -> 34;
            case 59 -> 19;
            case 60 -> 29;
            case 61 -> 12;
            case 62 -> 31;
            default -> 18;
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
        PlayerRelation.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_190() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "w\u0018\u001aH`\u0000k\u0002\u0018\u0014z\u0014{\u0001S\u0005~\u001c}\u0004\tH{\u0018h\u0006S\u03cf";
        objectArray[1] = "/F2%W\u0015$I#j*\r7N*#";
        objectArray[2] = "\u0013\u0011\u0014$J\u000b\u001f\u0019\u0015o\u0003\u0003\u0003\u0011\u0017$g\u0017\u001f\u00106hG\u0001\u0013\n";
        objectArray[3] = Void.TYPE;
        PlayerRelation.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "rH}^DEnR\u007f\u0002^Q~Q4\u0013ZYxTn^W@t\u0014o\u0004_\\n\u0014u\u0012\\U~Ni^f\\|C\u007f\u0002dUq[n\u0019Y^";
        objectArray[5] = "<{%*s) a'vi=0blgm56g6*`,:'7ph0 '-fk90}1*Q02p'vS9?h6mn2wZ6eu9";
        objectArray[6] = "gs$g*'{i&;03kjm*4;mo7g9\"a/%,9&}s&g;=el\"'<|is$g\u001d<ki\"',\u0000mg&;=<kd";
        objectArray[7] = "rA1\u000b\b3~I0@A;bA2\u000b%/~@\u0019I\n1t@(";
        objectArray[8] = Boolean.TYPE;
        PlayerRelation.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "\u001fUeH\u001e\u001b\u0014Zt\u0007\u007f\u0015\u001fQp]";
        objectArray[10] = "o2@,\u000bV;#Y|d\u04e6U2\u0005)\u0004J?3S0";
        objectArray[11] = "CG\u001a\u0007\u001bd\u0017V\u0003Wt`\u0014F\u0006\u0000\u0010z\u000bQgTN`\u001fX\u000e\u000b\u000evB<";
        objectArray[12] = "|x!\u0015.!&%$D\u001f{.}1$d%,x?Nes5\u0018";
        objectArray[13] = "h@y'9<<Q`wV\u0435R@<\"6 8Aj;";
        objectArray[14] = "b\u0016UX*Y6\u0007L\bE\u03b1XVHKt\u0017d\f\u0015N%";
        objectArray[15] = "!^>\u001768uO'GY+v^.\u00038.\u007fD1\u0014Yz!^%\u001d0%aHxyd$*\u001d*D;6f_C";
        objectArray[16] = "\u00189\u000ew  \u0010a\u0018O\u0017JSg\u0018/) R1\u0001O1rC?\u0010%0$Z_";
        objectArray[17] = "@b+wN1Akmf7&\u0015mLnP7\u0014{he74Ajtw]5\u0017s\u0014o\u000f$\u0019b~nY=y;(n\b%\u001c>)sKO";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\n)i\u0019\u001d`Lse\u001d|\"6c:\u000e\u001cm\\bl\u0017|u\u000esb\u0006\u0016tXj\u0002";
    }

    private static Class calcClass_190(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerRelation.calcInt_202(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerRelation.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_570(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_571(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_572(long l, long l2) {
        int n = PlayerRelation.calcInt_202(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerRelation.calcClass_190(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerRelation.calcClass_190(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerRelation.calcField_570(clazz3, string2, clazz2)) != null) {
                    PlayerRelation.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerRelation.calcField_571(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerRelation.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerRelation.calcClass_190(639222821679917L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_570(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_571(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_572(long l, long l2) {
        int n = PlayerRelation.calcInt_202(l, l2);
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
                clazz3 = PlayerRelation.calcClass_190(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerRelation.calcClass_190(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerRelation.calcMethod_570(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerRelation.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerRelation.calcClass_190(639222821679917L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerRelation.calcMethod_571(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerRelation.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerRelation.calcClass_190(639222821679917L, 0L);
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

    private static MethodHandle calcMethodHandle_190(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'L' || c == 'R' || c == 'c' || c == '\u00d8') {
                field = PlayerRelation.calcField_572(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'R' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'c' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerRelation.calcMethod_572(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00df' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_228(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerRelation.calcMethodHandle_190(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_235(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerRelation.class, "calcObject_227", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerRelation.class, "calcObject_228", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

