/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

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

public final class EventTravel$Action
extends Enum<EventTravel$Action> {
    public static final /* enum */ EventTravel$Action JUMP;
    private static final /* synthetic */ EventTravel$Action[] CONST_74;
    public static final /* enum */ EventTravel$Action MOVE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static EventTravel$Action[] values() {
        long l = longValue ^ 0x3797A2F85D6FL;
        return (EventTravel$Action[])CONST_74.clone();
    }

    private EventTravel$Action() {
        int n2 = n;
        EventTravel$Action eventTravel$Action = this;
    }

    private static /* synthetic */ EventTravel$Action[] getEventTravelActionArray() {
        long l = longValue ^ 0x1AF0C56B6AFDL;
        EventTravel$Action[] eventTravel$ActionArray = new EventTravel$Action[2];
        eventTravel$ActionArray[3 >> 2] = MOVE;
        eventTravel$ActionArray[2 ^ 3] = JUMP;
        return eventTravel$ActionArray;
    }

    public static EventTravel$Action valueOf(String string) {
        long l = longValue ^ 0x1EB215473BD1L;
        return Enum.valueOf(EventTravel$Action.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-7591354143962021976L, -5006830995233049057L, MethodHandles.lookup().lookupClass()).calcLong_10(1514392435109L);
        long l = longValue ^ 0x2D20BC45D888L;
        listOfObject = new Object[16];
        listOfString = new String[16];
        EventTravel$Action.doVoid_44();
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
        String string = "a\u00b0~7\u00d0w{Z\b\u00b6\rZ\\\u009dS\u00a3R";
        int n2 = "a\u00b0~7\u00d0w{Z\b\u00b6\rZ\\\u009dS\u00a3R".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventTravel$Action.calcString_14(byArray3).intern();
            if ((n4 += n3) >= n2) {
                MOVE = new EventTravel$Action();
                JUMP = new EventTravel$Action();
                CONST_74 = EventTravel$Action.getEventTravelActionArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_14(byte[] byArray) {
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

    private static int calcInt_44(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 51;
            case 2 -> 31;
            case 3 -> 38;
            case 4 -> 55;
            case 5 -> 1;
            case 6 -> 46;
            case 7 -> 49;
            case 8 -> 19;
            case 9 -> 7;
            case 10 -> 20;
            case 11 -> 32;
            case 12 -> 14;
            case 13 -> 33;
            case 14 -> 30;
            case 15 -> 53;
            case 16 -> 45;
            case 17 -> 6;
            case 18 -> 36;
            case 19 -> 44;
            case 20 -> 43;
            case 21 -> 11;
            case 22 -> 22;
            case 23 -> 37;
            case 24 -> 26;
            case 25 -> 9;
            case 26 -> 28;
            case 27 -> 17;
            case 28 -> 25;
            case 29 -> 24;
            case 30 -> 10;
            case 31 -> 42;
            case 32 -> 18;
            case 33 -> 34;
            case 34 -> 29;
            case 35 -> 59;
            case 36 -> 56;
            case 37 -> 8;
            case 38 -> 4;
            case 39 -> 40;
            case 40 -> 54;
            case 41 -> 48;
            case 42 -> 3;
            case 43 -> 21;
            case 44 -> 63;
            case 45 -> 23;
            case 46 -> 60;
            case 47 -> 13;
            case 48 -> 61;
            case 49 -> 15;
            case 50 -> 50;
            case 51 -> 2;
            case 52 -> 39;
            case 53 -> 16;
            case 54 -> 62;
            case 55 -> 12;
            case 56 -> 5;
            case 57 -> 52;
            case 58 -> 47;
            case 59 -> 0;
            case 60 -> 58;
            case 61 -> 41;
            case 62 -> 35;
            default -> 57;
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
        EventTravel$Action.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_44() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O\u0014[VN`S\u000eY\nTtC\r\u0012\u001bP|E\bHV]eIHN\u001dRqE\u0014\u0012*Y{D\u0003N;S{T\u0003D\f";
        objectArray[1] = "\u001e><8S$\u00151-w.<\u00066$>";
        objectArray[2] = "l9>k\u0015\u0019p#<7\u000f\r` w&\u000b\u0005f%-k\u0006\u001cje,1\u000e\u0000pe\u00101\u0002\u0001V?0)\u0014";
        objectArray[3] = ")t.[\u0014P5n,\u0007\u000eD%mg\u0016\nL#h=[\u0007U/(,\u0003\u0003K2ug\u0005\nD?c;[#S#h=!\u0014D0c%Q'F2o&\u001b";
        objectArray[4] = "#PD3E\u0015\niX)GI\u0010}H*\fX\u0014uN/V\u0015\u0019lBoGM\u001dr_2\fK\u0014}R$P\u0015=jN/Vo\n}]$N\u001f9\u007f_(MUC";
        objectArray[5] = "\u0018\u0000YTTH19ENV\u0014+-UM\u001d\u0005/%SHGH\"<_\bV\u0010&\"BU\u001d\u0016/-OCAH\u0006:SHG21-@C_B\u0002/BO\\\bx";
        objectArray[6] = ">\u00027\u0010bb5\r&_\t`!\u000e";
        objectArray[7] = "Z&xV[nQ)i\u00196nQ4}";
        objectArray[8] = "^UZ\u0012%\u001eUZK]D\u0010^QO\u0007";
        objectArray[9] = "5Pu\u007fvj'V3\u001f\"\t`Rk~`n'\u0014sr\u000e0`\u000fnqiw&\u0017b\u001f";
        objectArray[10] = "pP\u0007>,47\u000e\t%PbI\tS91 .N\u0015!=Np\t\u000e<>)7O\u00160P";
        objectArray[11] = "\u0016`V\u0006\u0000&\u0010;BBo C4M\u0013(0*m\u000f\u0007\u0006b[\"[\u0006T^\u0013iT\u001f\u00019T/L\u0013ob\u001a6H\u0011\u0017dA\"\f~";
        objectArray[12] = "xf) \u0006:#;5,\u007f\u037cBj\u007fe\u00072-8#$E";
        objectArray[13] = "\u0012eY^[4I8ER\"\u040f(i\u000f\u001bZ<G;SZ\u0018\f";
        objectArray[14] = "\u0013WIi\u0001\u0005H\nUex\u007ft\"}\u0017B\rE\u0019\\/\u0019PY\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "\u0019XjJ_3B\u0005vF&Nd6K4\u001c;O\u0016\u007f\fGfS\u001a";
    }

    private static Class calcClass_44(long l, long l2) {
        Class<?> clazz = null;
        int n = EventTravel$Action.calcInt_44(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventTravel$Action.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_132(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_133(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_134(long l, long l2) {
        int n = EventTravel$Action.calcInt_44(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventTravel$Action.calcClass_44(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventTravel$Action.calcClass_44(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventTravel$Action.calcField_132(clazz3, string2, clazz2)) != null) {
                    EventTravel$Action.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventTravel$Action.calcField_133(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventTravel$Action.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventTravel$Action.calcClass_44(574620342457617L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_132(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_133(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_134(long l, long l2) {
        int n = EventTravel$Action.calcInt_44(l, l2);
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
                clazz3 = EventTravel$Action.calcClass_44(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventTravel$Action.calcClass_44(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventTravel$Action.calcMethod_132(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventTravel$Action.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventTravel$Action.calcClass_44(574620342457617L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventTravel$Action.calcMethod_133(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventTravel$Action.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventTravel$Action.calcClass_44(574620342457617L, 0L);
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

    private static MethodHandle calcMethodHandle_44(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == '\u00c4' || c == 's' || c == 'V') {
                field = EventTravel$Action.calcField_134(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventTravel$Action.calcMethod_134(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_49(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventTravel$Action.calcMethodHandle_44(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_49(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventTravel$Action.class, "calcObject_49", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

