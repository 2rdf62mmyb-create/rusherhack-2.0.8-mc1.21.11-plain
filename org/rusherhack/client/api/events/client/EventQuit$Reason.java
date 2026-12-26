/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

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

public final class EventQuit$Reason
extends Enum<EventQuit$Reason> {
    private static final /* synthetic */ EventQuit$Reason[] CONST_10;
    public static final /* enum */ EventQuit$Reason GAME_QUIT;
    public static final /* enum */ EventQuit$Reason DISCONNECT;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static EventQuit$Reason valueOf(String string) {
        long l = longValue ^ 0x6EFB9CD89E95L;
        return Enum.valueOf(EventQuit$Reason.class, string);
    }

    private static /* synthetic */ EventQuit$Reason[] getEventQuitReasonArray() {
        long l = longValue ^ 0x2B75B811081BL;
        EventQuit$Reason[] eventQuit$ReasonArray = new EventQuit$Reason[2];
        eventQuit$ReasonArray[3 >> 2] = GAME_QUIT;
        eventQuit$ReasonArray[2 ^ 3] = DISCONNECT;
        return eventQuit$ReasonArray;
    }

    public static EventQuit$Reason[] values() {
        long l = longValue ^ 0x56F0D4FD3C5CL;
        return (EventQuit$Reason[])CONST_10.clone();
    }

    private EventQuit$Reason() {
        int n2 = n;
        EventQuit$Reason eventQuit$Reason = this;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(3691559687208041541L, 1300669386774426649L, MethodHandles.lookup().lookupClass()).calcLong_10(14828583075575L);
        long l = longValue ^ 0x4D0C62C988CDL;
        listOfObject = new Object[16];
        listOfString = new String[16];
        EventQuit$Reason.doVoid_12();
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
        String string = "\u008e\u0013\u00c8\u00ba0cO\u00c7\u00d2R\u00f3s\u00fc\u00b5\u00f3\u0092\u0010\u0082\t\u001f\u00a7'\u00fati94dy\u00ac\u0012\u0017\u00f5";
        int n2 = "\u008e\u0013\u00c8\u00ba0cO\u00c7\u00d2R\u00f3s\u00fc\u00b5\u00f3\u0092\u0010\u0082\t\u001f\u00a7'\u00fati94dy\u00ac\u0012\u0017\u00f5".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventQuit$Reason.calcString_10(byArray3).intern();
            if ((n4 += n3) >= n2) {
                GAME_QUIT = new EventQuit$Reason();
                DISCONNECT = new EventQuit$Reason();
                CONST_10 = EventQuit$Reason.getEventQuitReasonArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_10(byte[] byArray) {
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

    private static int calcInt_12(long l, long l2) {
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
            case 0 -> 26;
            case 1 -> 58;
            case 2 -> 42;
            case 3 -> 25;
            case 4 -> 61;
            case 5 -> 19;
            case 6 -> 30;
            case 7 -> 35;
            case 8 -> 56;
            case 9 -> 36;
            case 10 -> 6;
            case 11 -> 12;
            case 12 -> 10;
            case 13 -> 46;
            case 14 -> 45;
            case 15 -> 38;
            case 16 -> 29;
            case 17 -> 39;
            case 18 -> 60;
            case 19 -> 50;
            case 20 -> 3;
            case 21 -> 63;
            case 22 -> 62;
            case 23 -> 4;
            case 24 -> 15;
            case 25 -> 43;
            case 26 -> 54;
            case 27 -> 53;
            case 28 -> 1;
            case 29 -> 5;
            case 30 -> 49;
            case 31 -> 2;
            case 32 -> 33;
            case 33 -> 44;
            case 34 -> 9;
            case 35 -> 28;
            case 36 -> 8;
            case 37 -> 24;
            case 38 -> 41;
            case 39 -> 32;
            case 40 -> 31;
            case 41 -> 48;
            case 42 -> 22;
            case 43 -> 52;
            case 44 -> 14;
            case 45 -> 13;
            case 46 -> 0;
            case 47 -> 21;
            case 48 -> 23;
            case 49 -> 55;
            case 50 -> 18;
            case 51 -> 57;
            case 52 -> 20;
            case 53 -> 37;
            case 54 -> 11;
            case 55 -> 34;
            case 56 -> 27;
            case 57 -> 17;
            case 58 -> 16;
            case 59 -> 40;
            case 60 -> 59;
            case 61 -> 51;
            case 62 -> 47;
            default -> 7;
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
        EventQuit$Reason.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_12() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=G8N\u001ct!]:\u0012\u0006`1^q\u0003\u0002h7[+N\u000fq;\u001b:\u0016\u000bo&Fq\u0003\u0002h7[+N+w7[+1\u001bh&\u0011\r\u0005\u000fr=[";
        objectArray[1] = "\u0018vW\u007fsK\u0004lU#i_\u0014o\u001e2nL\u0012*E%hR\u0004*}0uV\"pY=r";
        objectArray[2] = "Z\r,(\u0016\u0005Q\u0002=gk\u001dB\u00054.";
        objectArray[3] = "\u0018jHhtS1STrv\u000f+GDq=\u001e/OBtgS\"VN4v\u000b&HSi=\u001e/OBtgS\u0006PBtg,6OS>A\u0018\"UHt(";
        objectArray[4] = "Byy\u001bM-^c{GW9N`0VP*H%{CZ6Y%m@]+NywWZv~~|F\\*Di{G}9^n";
        objectArray[5] = "Y\u001c\u0016t\t\u0016p%\nn\u000bJj1\u001am@[n9\u001ch\u001a\u0016c \u0010(\u000bNg>\ru@[n9\u001ch\u001a\u0016G&\u001ch\u001aiw9\r\"<]c#\u0016hU";
        objectArray[6] = "8\u000eH@\u0017\u00013\u0001Y\u000f|\u0003'\u0002";
        objectArray[7] = "*o\fWgi!`\u001d\u0018\ni!}\t";
        objectArray[8] = "{vQ<,;py@sM5{rD)";
        objectArray[9] = "Rt@.H\u0015HfTV\u026e{\u0002|K<\u000b\u001eP\"W)w";
        objectArray[10] = "\u007f\tPOu:e\u001bD7\u0005\u001dQ/hn\u0017\u0015HbT\\%,+\fNN1";
        objectArray[11] = "\u001c\u0018\u001bXp\t\u0010Z\u001bT\u0019FI\u0006]T^V _\u0011\\xJ@\u0019KDd8\u0019\u0002X] \u0000\u001e][X\u0019\u0004ZYAP(\b\u0018YM9";
        objectArray[12] = "rC_1u\u0013hQKI\u0230}\"KT#6\u0018p\u0015H6";
        objectArray[13] = "\u0001L}QY_\u001b^i)*p1lUo |!{\u0012B\r^\u0012\u0018|X\u001fJ";
        objectArray[14] = "\bc\u000f@!SKs\u0001\u0015\u0018\r10^V|\u0018\t7\u0001Uy!\biFJ!\u0019\u000f6EO\u0018";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "MS$}yVO\u0013;,\u001aFw\u00145j~SO\u0013ji{jNM-v#RI\u0012.s\u001a";
    }

    private static Class calcClass_12(long l, long l2) {
        Class<?> clazz = null;
        int n = EventQuit$Reason.calcInt_12(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventQuit$Reason.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_36(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_37(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_38(long l, long l2) {
        int n = EventQuit$Reason.calcInt_12(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventQuit$Reason.calcClass_12(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventQuit$Reason.calcClass_12(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventQuit$Reason.calcField_36(clazz3, string2, clazz2)) != null) {
                    EventQuit$Reason.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventQuit$Reason.calcField_37(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventQuit$Reason.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventQuit$Reason.calcClass_12(586188534319850L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_36(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_37(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_38(long l, long l2) {
        int n = EventQuit$Reason.calcInt_12(l, l2);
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
                clazz3 = EventQuit$Reason.calcClass_12(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventQuit$Reason.calcClass_12(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventQuit$Reason.calcMethod_36(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventQuit$Reason.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventQuit$Reason.calcClass_12(586188534319850L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventQuit$Reason.calcMethod_37(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventQuit$Reason.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventQuit$Reason.calcClass_12(586188534319850L, 0L);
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

    private static MethodHandle calcMethodHandle_12(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'P' || c == '\u00f3' || c == 'U' || c == '\u00ca') {
                field = EventQuit$Reason.calcField_38(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventQuit$Reason.calcMethod_38(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_17(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventQuit$Reason.calcMethodHandle_12(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_17(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventQuit$Reason.class, "calcObject_17", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

