/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.internal;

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

public final class EventKeybindPress$Type
extends Enum<EventKeybindPress$Type> {
    public static final /* enum */ EventKeybindPress$Type KEYBOARD;
    public static final /* enum */ EventKeybindPress$Type MOUSE;
    private static final /* synthetic */ EventKeybindPress$Type[] CONST_44;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static EventKeybindPress$Type valueOf(String string) {
        long l = longValue ^ 0x5B8A5BDC387CL;
        return Enum.valueOf(EventKeybindPress$Type.class, string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-608689181644922372L, 7842478375706038705L, MethodHandles.lookup().lookupClass()).calcLong_10(175737571662751L);
        long l = longValue ^ 0x143A14FCDCC4L;
        listOfObject = new Object[14];
        listOfString = new String[14];
        EventKeybindPress$Type.doVoid_30();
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
        String string = "\u0089\u00ec\"\u0090x\u00cb% \u0010G\u0017\u00f0\u0092ud\u00d0\u00f6\u00f3\u00e7W\u0083W\u0097Q\u00aa";
        int n2 = "\u0089\u00ec\"\u0090x\u00cb% \u0010G\u0017\u00f0\u0092ud\u00d0\u00f6\u00f3\u00e7W\u0083W\u0097Q\u00aa".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = EventKeybindPress$Type.calcString_11(byArray3).intern();
            if ((n4 += n3) >= n2) {
                KEYBOARD = new EventKeybindPress$Type();
                MOUSE = new EventKeybindPress$Type();
                CONST_44 = EventKeybindPress$Type.getEventKeybindPressTypeArray();
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private EventKeybindPress$Type() {
        int n2 = n;
        EventKeybindPress$Type eventKeybindPress$Type = this;
    }

    private static /* synthetic */ EventKeybindPress$Type[] getEventKeybindPressTypeArray() {
        long l = longValue ^ 0x6D7BE9EEF451L;
        EventKeybindPress$Type[] eventKeybindPress$TypeArray = new EventKeybindPress$Type[2];
        eventKeybindPress$TypeArray[2 & 5] = KEYBOARD;
        eventKeybindPress$TypeArray[5 >> 2] = MOUSE;
        return eventKeybindPress$TypeArray;
    }

    public static EventKeybindPress$Type[] values() {
        long l = longValue ^ 0x7BACA11EE4E9L;
        return (EventKeybindPress$Type[])CONST_44.clone();
    }

    private static String calcString_11(byte[] byArray) {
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

    private static int calcInt_30(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 59;
            case 2 -> 4;
            case 3 -> 25;
            case 4 -> 44;
            case 5 -> 13;
            case 6 -> 36;
            case 7 -> 60;
            case 8 -> 54;
            case 9 -> 53;
            case 10 -> 46;
            case 11 -> 15;
            case 12 -> 40;
            case 13 -> 14;
            case 14 -> 49;
            case 15 -> 26;
            case 16 -> 48;
            case 17 -> 56;
            case 18 -> 35;
            case 19 -> 61;
            case 20 -> 31;
            case 21 -> 0;
            case 22 -> 58;
            case 23 -> 34;
            case 24 -> 5;
            case 25 -> 63;
            case 26 -> 2;
            case 27 -> 11;
            case 28 -> 8;
            case 29 -> 30;
            case 30 -> 42;
            case 31 -> 10;
            case 32 -> 17;
            case 33 -> 43;
            case 34 -> 50;
            case 35 -> 18;
            case 36 -> 19;
            case 37 -> 52;
            case 38 -> 29;
            case 39 -> 51;
            case 40 -> 27;
            case 41 -> 33;
            case 42 -> 62;
            case 43 -> 32;
            case 44 -> 12;
            case 45 -> 37;
            case 46 -> 1;
            case 47 -> 45;
            case 48 -> 41;
            case 49 -> 16;
            case 50 -> 39;
            case 51 -> 9;
            case 52 -> 28;
            case 53 -> 6;
            case 54 -> 57;
            case 55 -> 7;
            case 56 -> 21;
            case 57 -> 24;
            case 58 -> 38;
            case 59 -> 23;
            case 60 -> 3;
            case 61 -> 47;
            case 62 -> 20;
            default -> 55;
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
        EventKeybindPress$Type.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_30() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "c3SLv\u0016h<B\u0003\u001d\u0014|?";
        objectArray[1] = "t\"+i__\u007f-:&2_\u007f0.";
        objectArray[2] = "It\u0000LB2B{\u0011\u0003?*Q|\u0018J";
        objectArray[3] = "\u00007P!Yb\u001c-R}Cv\f.\u0019lG~\n+C!Jg\u0006kRyNy\u001b6\u0019fEc\n7YnG9*3Ra_\\\n<UfEs?7R|X3;<Gj";
        objectArray[4] = "\u0007M\tZ\u0006{.t\u0015@\u0004'4`\u0005CO60h\u0003F\u0015{=q\u000f\u0006\u0004#9o\u0012[O<2u\u0003Z\u000f40/#^\u0004;(J\u0003Q\u0003<2e6Z\u0004&/%2Q\u00110g";
        objectArray[5] = "`j<\u001d\u0004q|p>A\u001eelsuP\u001amjv/\u001d\u0017tf6.G\u001fh|64Q\u001call(\u001d&hna>A?j\u007fm/";
        objectArray[6] = "\u001d$i]8y4\u001duG:%.\teDq4*\u0001cA+y'\u0018o\u0001:!#\u0006r\\q>(\u001cc]16*FCY:92#cV=>(\fV]:$5LRV/2}";
        objectArray[7] = "QV\u00017-{ZY\u0010xLuQR\u0014\"";
        objectArray[8] = ";9QV\u00143=\"K\u0003u\u0286\u0001nK\\K1l W]E\r";
        objectArray[9] = "Bb\r\u0015}\u001eDy\u0017@\u001ce?T1=\u001c\u001a\u0013n\u000f\u0011\"\u001c\btZ";
        objectArray[10] = "\rl8? <\u001ab\u0007/)#\u001cp@?@7Zo?)qx\u001a\u007f\u0007h/*\u0001rv ?#\u0005\u001dk \u007f)\u0001f|.@";
        objectArray[11] = "H\u000e\u001a'T J\u0014A/6`sLE'V#\u0002\u0004U.RLJ\u001aG*Y=\u0002\nN.6";
        objectArray[12] = "\u0012:\u000e2[4\u0014!\u0014g:Ie\u0000#\u0010sPdQS<]oIoU'G:";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "b:6=7\u0010d!,hV\u03a9Xm,7h\u00125#06f";
    }

    private static Class calcClass_30(long l, long l2) {
        Class<?> clazz = null;
        int n = EventKeybindPress$Type.calcInt_30(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EventKeybindPress$Type.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_90(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_91(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_92(long l, long l2) {
        int n = EventKeybindPress$Type.calcInt_30(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EventKeybindPress$Type.calcClass_30(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EventKeybindPress$Type.calcClass_30(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EventKeybindPress$Type.calcField_90(clazz3, string2, clazz2)) != null) {
                    EventKeybindPress$Type.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EventKeybindPress$Type.calcField_91(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EventKeybindPress$Type.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EventKeybindPress$Type.calcClass_30(539919596328125L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_90(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_91(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_92(long l, long l2) {
        int n = EventKeybindPress$Type.calcInt_30(l, l2);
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
                clazz3 = EventKeybindPress$Type.calcClass_30(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EventKeybindPress$Type.calcClass_30(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EventKeybindPress$Type.calcMethod_90(clazz, string, clazz2, n2, classArray2)) != null) {
                        EventKeybindPress$Type.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EventKeybindPress$Type.calcClass_30(539919596328125L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EventKeybindPress$Type.calcMethod_91(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EventKeybindPress$Type.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EventKeybindPress$Type.calcClass_30(539919596328125L, 0L);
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

    private static MethodHandle calcMethodHandle_30(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == '\u00e7' || c == 'v' || c == '\u00fe') {
                field = EventKeybindPress$Type.calcField_92(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EventKeybindPress$Type.calcMethod_92(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'f' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ff' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_35(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EventKeybindPress$Type.calcMethodHandle_30(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_35(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EventKeybindPress$Type.class, "calcObject_35", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

