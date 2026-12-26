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
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class ToggleableModuleUtil3
extends ToggleableModule {
    private static final long longValue = VectorUtil.calcUtil3_2(8022541539943009841L, -134260734612851660L, MethodHandles.lookup().lookupClass()).calcLong_10(157602302365990L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ToggleableModuleUtil3() {
        long l = longValue ^ 0x115C3035D4D2L;
        long cfr_ignored_0 = 0x236410FFF15DBF73L ^ l;
        long cfr_ignored_1 = 0x24AF7DBBF868CC6CL ^ l;
        super("ChatColors", "Shows chat colors in chat clientside", ModuleCategory.CHAT);
    }

    @Subscribe
    private void setEventAddChat(EventAddChat eventAddChat) {
        block0: {
            long l = longValue ^ 0x473AC33F1910L;
            ToggleableModuleUtil3 toggleableModuleUtil3 = string;
            String string = eventAddChat.getChatComponent().getString();
            if (!string.contains("&")) break block0;
            eventAddChat.setChatComponent((Component)Component.method_43470((String)string.replace("&", "\u00a7")));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[23];
        listOfString_2 = new String[23];
        ToggleableModuleUtil3.doVoid_578();
        map = new HashMap(13);
        long l = longValue ^ 0x6B0AE7F6888DL;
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
        String string = "\u00d5\u00fad@h\u00b7L\u008c{\u00c4\u00e6\u00c4\u009fC\u00cbX\u00e5R\u00b9\u0083\u0003p\u00e2\u00dai\u001f6\u00e6\u000f#J\u00dc@T\u00d3\u00a5\u00f9g\u0017\u00c2\u00e3\u00a2\\U\u00d9<@58\u009dLx\u000b\u00fd7\u00c5\u00f9A\u0090m_\u00fbE\u00b3EY\u00fd0\u00ed\u0002\u00bc\u00a9\u00e8\u00d9PV\u0014'\u00db\u0019]\u0089A\u00c9\u00af^\u00c5\u008d\u00d79\u00f0r\u00dd\u0094v\u008er";
        int n2 = "\u00d5\u00fad@h\u00b7L\u008c{\u00c4\u00e6\u00c4\u009fC\u00cbX\u00e5R\u00b9\u0083\u0003p\u00e2\u00dai\u001f6\u00e6\u000f#J\u00dc@T\u00d3\u00a5\u00f9g\u0017\u00c2\u00e3\u00a2\\U\u00d9<@58\u009dLx\u000b\u00fd7\u00c5\u00f9A\u0090m_\u00fbE\u00b3EY\u00fd0\u00ed\u0002\u00bc\u00a9\u00e8\u00d9PV\u0014'\u00db\u0019]\u0089A\u00c9\u00af^\u00c5\u008d\u00d79\u00f0r\u00dd\u0094v\u008er".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ToggleableModuleUtil3.calcString_474(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                ToggleableModuleUtil3.listOfString_2[4] = "java/lang/Void";
                ToggleableModuleUtil3.listOfString_2[9] = "java/lang/Boolean";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_267(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_474(byte[] byArray) {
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

    private static String calcString_475(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5F7D;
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
            ToggleableModuleUtil3.listOfString_1[n2] = ToggleableModuleUtil3.calcString_474(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_678(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModuleUtil3.calcString_475(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_760(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_677(long l, long l2) {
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
            case 0 -> 30;
            case 1 -> 62;
            case 2 -> 24;
            case 3 -> 45;
            case 4 -> 11;
            case 5 -> 21;
            case 6 -> 49;
            case 7 -> 29;
            case 8 -> 23;
            case 9 -> 18;
            case 10 -> 22;
            case 11 -> 56;
            case 12 -> 25;
            case 13 -> 59;
            case 14 -> 31;
            case 15 -> 50;
            case 16 -> 44;
            case 17 -> 63;
            case 18 -> 10;
            case 19 -> 57;
            case 20 -> 58;
            case 21 -> 46;
            case 22 -> 12;
            case 23 -> 55;
            case 24 -> 48;
            case 25 -> 20;
            case 26 -> 34;
            case 27 -> 7;
            case 28 -> 26;
            case 29 -> 36;
            case 30 -> 3;
            case 31 -> 60;
            case 32 -> 42;
            case 33 -> 19;
            case 34 -> 39;
            case 35 -> 38;
            case 36 -> 15;
            case 37 -> 14;
            case 38 -> 8;
            case 39 -> 28;
            case 40 -> 2;
            case 41 -> 13;
            case 42 -> 41;
            case 43 -> 9;
            case 44 -> 37;
            case 45 -> 0;
            case 46 -> 61;
            case 47 -> 4;
            case 48 -> 6;
            case 49 -> 16;
            case 50 -> 35;
            case 51 -> 5;
            case 52 -> 27;
            case 53 -> 40;
            case 54 -> 47;
            case 55 -> 32;
            case 56 -> 17;
            case 57 -> 33;
            case 58 -> 51;
            case 59 -> 52;
            case 60 -> 53;
            case 61 -> 1;
            case 62 -> 54;
            default -> 43;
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
        ToggleableModuleUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_578() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "r\u000ebvp)n\u0014`*j=~\u0017+;n5x\u0012qvc,tR`.g2i\u000f+;n5x\u0012qva4|\b+\u001dt9s\bD<f\u001fu\u001dq";
        objectArray[1] = "o!Vl\\^o!A0PQujA.PDr\u001b\u0010w\u0007\u0006";
        objectArray[2] = "vIRz\u0017\u0015jSP&\r\u0001zP\u001b7\t\t|UAz\f\riW\u001b&\u0000\u000e}^Gz\u0544";
        objectArray[3] = "~\u0013e>QBu\u001ctq,Zf\u001b}8";
        objectArray[4] = Void.TYPE;
        ToggleableModuleUtil3.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "~P.K:\u0019~P9\u00176\u0016d\u001b9\t6\u0003cjoWb@";
        objectArray[6] = "\u0006\u0014r\t\u0005o\r\u001bcFhk\r\u0007W\rZv\t\u001bg\r";
        objectArray[7] = "\u0019X@\u0017\t\u001c\u0005BBK\u0013\b\u0015A\tZ\u0017\u0000\u0013DS\u0017\u0012\u0004\u0006F\t\u01d9";
        objectArray[8] = "[i;^\u001e\n[i,\u0002\u0012\u0005A\",\u001c\u0012\u0010FS~EB";
        objectArray[9] = Boolean.TYPE;
        ToggleableModuleUtil3.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "c\u001cUsb\u0017\u007f\u0006W/x\u0003o\u0005\u001c>|\u000bi\u0000Fsy\u000f|\u0002\u001c\u0121";
        objectArray[11] = "-)c[C~13a\u0007Yj!0*\u0016]b'5p[P{+ub\u0010P\u007f7)a[\\d&.h\u0010\u001fF-?q\u0019TH#/a\u0012^y;";
        objectArray[12] = "@\u0011Y\u0002x9K\u001eHM\u00197@\u0015L\u0017";
        objectArray[13] = "nlVX=6=3\fJ\u0001\u0017\u001e\u001bh51b<?\b_b=f-";
        objectArray[14] = "\u0013n'+\u0011/V=74|2G.63\u0010\u0000\u0016ijkDW\u0010?:1\u000eg\u0017b-)|lU\"<kL.\u0013mhT";
        objectArray[15] = "q*i!hvvw~9\u001a<&?a-q+K{4|{~r|<~{Fwv=%\"\u007fp~?%\u001a|&+`6*{{<xD";
        objectArray[16] = ")G'\u0014n\rd\u0013pL\u001c\t\u0014EzNvYm\u0002g\\-`)\u001bzG%\u0019n\u0006h\u001c\u001c";
        objectArray[17] = "\u001c'07Dy\u001bz'/6\"A, ;W/]J`c\u000e(\u001esgk\f(&t==M;_#5h\nI";
        objectArray[18] = "Zr>dxB[q=\u0006-\u0016CZbo>0Xtza$\u0016Ym\u0002?~\n@|zz-\u001a_\u0011";
        objectArray[19] = "N8'\u0003 d\u000f<xQ@\u0171q?)R%*A8tE=XKh([2hL5?C@";
        objectArray[20] = "Vbl*m\u0011\u000fyj\"\u0006\u0192o n-c\f_'3:{~Uwo$tNR*x<\u0006";
        objectArray[21] = "^\u0018\t\u0002zH\u001bK\u0019\u001d\u0017_\nX#\u0001mQ\u0001KxGz\\\u0002VH@'K\u001a$";
        Object[] objectArray2 = objectArray;
        objectArray[22] = ".h\"Y\u0007\u007f/k!;F+7@~RA\r,nf\\[+-w\u001e\u0002\u000174ffGR'+\u000b$KOz33 \u0002\u0006vK";
    }

    private static Class calcClass_511(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModuleUtil3.calcInt_677(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModuleUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1533(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1534(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1535(long l, long l2) {
        int n = ToggleableModuleUtil3.calcInt_677(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModuleUtil3.calcClass_511(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModuleUtil3.calcClass_511(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModuleUtil3.calcField_1533(clazz3, string2, clazz2)) != null) {
                    ToggleableModuleUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModuleUtil3.calcField_1534(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModuleUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModuleUtil3.calcClass_511(860616344732034L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1533(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1534(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1535(long l, long l2) {
        int n = ToggleableModuleUtil3.calcInt_677(l, l2);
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
                clazz3 = ToggleableModuleUtil3.calcClass_511(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModuleUtil3.calcClass_511(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModuleUtil3.calcMethod_1533(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModuleUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModuleUtil3.calcClass_511(860616344732034L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModuleUtil3.calcMethod_1534(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModuleUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModuleUtil3.calcClass_511(860616344732034L, 0L);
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

    private static MethodHandle calcMethodHandle_511(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00aa' || c == 'S' || c == '\u00ff' || c == '\u00cf') {
                field = ToggleableModuleUtil3.calcField_1535(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00aa' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'S' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModuleUtil3.calcMethod_1535(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_679(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModuleUtil3.calcMethodHandle_511(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_761(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil3.class, "calcObject_678", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModuleUtil3.class, "calcObject_679", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

