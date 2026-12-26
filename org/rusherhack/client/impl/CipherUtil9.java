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
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil9
extends SettingUtil {
    private static final long longValue = VectorUtil.calcUtil3_2(2240429813147257876L, 3219210867222656559L, MethodHandles.lookup().lookupClass()).calcLong_10(211508005244554L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public String getString_6() {
        long l = longValue ^ 0x62BCF17BEC8EL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        if (settingArray != null) {
            if (class_7462 == null) {
                return Scrollbar.calcString_118(string);
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            class_7462 = MonsterRoomFeature.player;
        }
        LocalPlayer ChatTypeDecoration = class_7462;
        return String.valueOf(((Player)ChatTypeDecoration).method_7344().method_7589());
    }

    public CipherUtil9(RichPresence richPresence, String object) {
        CipherUtil9 cipherUtil9 = object2;
        Object object2 = object;
        object = cipherUtil9;
        ((SettingUtil)object)((String)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[20];
        listOfString = new String[20];
        CipherUtil9.doVoid_470();
        long l = longValue ^ 0x19A24928B64AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00d3=M\u00f2\u0081\u009b)#".getBytes("ISO-8859-1"));
                string = CipherUtil9.calcString_343(byArray3).intern();
                CipherUtil9.listOfString[1] = "java/lang/Float";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_222(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_343(byte[] byArray) {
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

    private static int calcInt_524(long l, long l2) {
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
            case 0 -> 58;
            case 1 -> 38;
            case 2 -> 14;
            case 3 -> 43;
            case 4 -> 40;
            case 5 -> 32;
            case 6 -> 59;
            case 7 -> 44;
            case 8 -> 25;
            case 9 -> 26;
            case 10 -> 11;
            case 11 -> 7;
            case 12 -> 3;
            case 13 -> 1;
            case 14 -> 16;
            case 15 -> 23;
            case 16 -> 35;
            case 17 -> 29;
            case 18 -> 54;
            case 19 -> 0;
            case 20 -> 52;
            case 21 -> 50;
            case 22 -> 30;
            case 23 -> 27;
            case 24 -> 28;
            case 25 -> 19;
            case 26 -> 37;
            case 27 -> 53;
            case 28 -> 46;
            case 29 -> 22;
            case 30 -> 49;
            case 31 -> 20;
            case 32 -> 17;
            case 33 -> 12;
            case 34 -> 61;
            case 35 -> 34;
            case 36 -> 18;
            case 37 -> 5;
            case 38 -> 48;
            case 39 -> 45;
            case 40 -> 60;
            case 41 -> 6;
            case 42 -> 33;
            case 43 -> 42;
            case 44 -> 51;
            case 45 -> 31;
            case 46 -> 56;
            case 47 -> 8;
            case 48 -> 24;
            case 49 -> 2;
            case 50 -> 39;
            case 51 -> 55;
            case 52 -> 47;
            case 53 -> 10;
            case 54 -> 36;
            case 55 -> 21;
            case 56 -> 15;
            case 57 -> 13;
            case 58 -> 4;
            case 59 -> 57;
            case 60 -> 63;
            case 61 -> 62;
            case 62 -> 9;
            default -> 41;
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
        CipherUtil9.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_470() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\\\u0004K-N5\\\u0004\\qB:FO\\oB/A>\u000e4\u0013n";
        objectArray[1] = Float.TYPE;
        CipherUtil9.listOfString[1] = "java/lang/Float";
        objectArray[2] = "gEA>(.gEVb$!}\u000eV|$4z\u007f\u0006!u";
        objectArray[3] = "+\u000elFU/+\u000e{\u001aY 1E{\u0004Y564/\\\u000e";
        objectArray[4] = "W\u0014\u0001\u0017R\tK\u000e\u0003KH\u001d[\rHZL\u0015]\b\u0012\u0017I\u0011H\nH\u0260";
        objectArray[5] = "?,\u0001\b\u0013c\u0016\u0015\u001d\u0012\u0011?\f\u0001\r\u0011Z.\u000b\u0012\u000bT\u0007(\u0010\u0014\u0007\u0014\u0013c7\u0005\u001a\u000e\u001d#\u0003[";
        objectArray[6] = "&5lkH\u0012-:}$5\n>=tm";
        objectArray[7] = "\rqs\u0016_\u007f\u0011kqJEk\u0001h:[Ac\u0007m`\u0016Dg\u0012o:\u016f";
        objectArray[8] = "pcSiB\u000fpcD5N\u0000j(D+N\u0015mY\u0016r\u001e";
        objectArray[9] = "GXTVOV[BV\nUBKA\u001d\u001bQJMDGV\\SA\u0004t\u0014RAIF@";
        objectArray[10] = "\u0010@~t(\u000b\fZ|(2\u001f\u001cY796\u0017\u001a\\mt;\u000e\u0016\u001cl.3\u0012\f\u001cv80\u001b\u001cFjt\t\u001d\r]u68\u001f\r";
        objectArray[11] = "rP4\u007f\u0017\u001ay_%0v\u0014rT!j";
        objectArray[12] = "\u0017\u001a\u000e}W+N\u0001\u0004}7/@\f\ny[\u001d\u0012KV\"7(AJU\"\u00072O\u0002j";
        objectArray[13] = "PeO&3rJk\u0007\u0019j/Ni\u0012uX}\u000f9D\u00196yLiI}i<\u00039u";
        objectArray[14] = ",8\u0019g\u0019'i`\u0019v'\"t7Ffpu*`\u001e\n\u001d&q9BkD={9";
        objectArray[15] = "M\u0011\u0002\\q,\t\u0010\u001cY\f#q\\\r\u00065#\r\u001d\u0007\u001f|JL\u0013\u0019Ye6\r\u0019\u0000\u0010\f";
        objectArray[16] = "3c\u0012TVR}\u007f\u0005UjJf\u0007PMQB3l\u0015\u0015QS";
        objectArray[17] = "Kc\u000fJ\u001d`\u001er\u0000\u001a|\u02d8q%\u001eEL \u0014f\u0003@B[";
        objectArray[18] = "\u000b[.\u0000\u00039[\b-\u0019~)^Sj\u0013997\u000e,\u0000\u001ekSQiONW\u000b[.\u0000\u00039[\b-\u0019~";
        Object[] objectArray2 = objectArray;
        objectArray[19] = ">{\u0004\u0006\u0014H:>\u0011\u000e*\u0019\u0001x\u0004RTHo(WQM5=(Q\u0015W[m{R\f*";
    }

    private static Class calcClass_417(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil9.calcInt_524(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil9.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1251(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1252(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1253(long l, long l2) {
        int n = CipherUtil9.calcInt_524(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil9.calcClass_417(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil9.calcClass_417(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil9.calcField_1251(clazz3, string2, clazz2)) != null) {
                    CipherUtil9.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil9.calcField_1252(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil9.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil9.calcClass_417(834215525956532L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1251(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1252(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1253(long l, long l2) {
        int n = CipherUtil9.calcInt_524(l, l2);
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
                clazz3 = CipherUtil9.calcClass_417(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil9.calcClass_417(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil9.calcMethod_1251(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil9.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil9.calcClass_417(834215525956532L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil9.calcMethod_1252(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil9.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil9.calcClass_417(834215525956532L, 0L);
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

    private static MethodHandle calcMethodHandle_417(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'R' || c == 'P' || c == '\u00e0' || c == 'p') {
                field = CipherUtil9.calcField_1253(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'R' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil9.calcMethod_1253(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_536(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil9.calcMethodHandle_417(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_589(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil9.class, "calcObject_536", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

