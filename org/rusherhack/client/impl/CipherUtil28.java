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
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil28
extends SettingUtil {
    private static final long longValue = VectorUtil.calcUtil3_2(3296008235086080915L, 4356973339057002849L, MethodHandles.lookup().lookupClass()).calcLong_10(193428833705975L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public String getString_6() {
        long l = longValue ^ 0x271A79C6F43DL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        if (settingArray != null) {
            if (class_7462 == null) {
                return PlayerInput.calcString_111(string);
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            class_7462 = MonsterRoomFeature.player;
        }
        LocalPlayer ChatTypeDecoration = class_7462;
        return ((Player)ChatTypeDecoration).method_5477().getString();
    }

    public CipherUtil28(RichPresence richPresence, String object) {
        CipherUtil28 cipherUtil28 = object2;
        Object object2 = object;
        object = cipherUtil28;
        ((SettingUtil)object)((String)object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[18];
        listOfString = new String[18];
        CipherUtil28.doVoid_903();
        long l = longValue ^ 0x36409B54CE1AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0007\u0005b\u00dbr\u00de\u0015\u00d5".getBytes("ISO-8859-1"));
                string = CipherUtil28.calcString_895(byArray3).intern();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_423(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_895(byte[] byArray) {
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

    private static int calcInt_1113(long l, long l2) {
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
            case 0 -> 59;
            case 1 -> 6;
            case 2 -> 52;
            case 3 -> 12;
            case 4 -> 16;
            case 5 -> 51;
            case 6 -> 24;
            case 7 -> 15;
            case 8 -> 4;
            case 9 -> 40;
            case 10 -> 57;
            case 11 -> 3;
            case 12 -> 37;
            case 13 -> 42;
            case 14 -> 5;
            case 15 -> 36;
            case 16 -> 2;
            case 17 -> 26;
            case 18 -> 38;
            case 19 -> 50;
            case 20 -> 17;
            case 21 -> 13;
            case 22 -> 31;
            case 23 -> 39;
            case 24 -> 22;
            case 25 -> 63;
            case 26 -> 43;
            case 27 -> 10;
            case 28 -> 53;
            case 29 -> 8;
            case 30 -> 35;
            case 31 -> 48;
            case 32 -> 23;
            case 33 -> 21;
            case 34 -> 55;
            case 35 -> 7;
            case 36 -> 33;
            case 37 -> 1;
            case 38 -> 29;
            case 39 -> 27;
            case 40 -> 47;
            case 41 -> 58;
            case 42 -> 0;
            case 43 -> 19;
            case 44 -> 62;
            case 45 -> 34;
            case 46 -> 54;
            case 47 -> 44;
            case 48 -> 28;
            case 49 -> 30;
            case 50 -> 9;
            case 51 -> 61;
            case 52 -> 32;
            case 53 -> 45;
            case 54 -> 25;
            case 55 -> 14;
            case 56 -> 11;
            case 57 -> 18;
            case 58 -> 46;
            case 59 -> 60;
            case 60 -> 49;
            case 61 -> 56;
            case 62 -> 20;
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
        CipherUtil28.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_903() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "U\u0005quZhU\u0005f)VgONf7VrH?6j\u0007";
        objectArray[1] = "?kE\u0014G\t?kRHK\u0006% RVK\u0013\"Q\u0006\u000e\u001c";
        objectArray[2] = "n36v|6r)4*f\"b*\u007f;b*d/%vo3ho$,g/ro>:d&b5\"v^/`84*G-q4%";
        objectArray[3] = "_}\u0011_^xTr\u0000\u0010#`Gu\tY";
        objectArray[4] = "0#V\u001d~n0#AAra*hA_rt-\u0019\u0010\u0006%6";
        objectArray[5] = "\n\u0000:Kg=\u0016\u001a8\u0017})\u0006\u0019s\u0006y!\u0000\u001c)K|%\u0015\u001es\u023c";
        objectArray[6] = "_e!\u0018;Yv\\=\u00029\u0005lH-\u0001r\u0014k[+D/\u0012p]'\u0004;YWL:\u001e5\u0019c\u0012";
        objectArray[7] = "n#S&<\"r9Qz&6b:\u001ak\">d?@&':q=\u001a\u0453";
        objectArray[8] = "\u0014\r\"|\u0001N\u0014\r5 \rA\u000eF5>\rT\t7gg]";
        objectArray[9] = "ln?z;5pt=&!!`wv7%)fr,z(0j2\u001f8&\"bp+";
        objectArray[10] = "6&Hn\u0013\u000f=)Y!r\u00016\"]{";
        objectArray[11] = "z|(7\u0019K?:~bd\u001cG}3$\u0004N|\"0aXuz2;>_N%1~bd";
        objectArray[12] = "5'6mrs:/z\\%v4s+\u000br(c+Getn3'!l-yh";
        objectArray[13] = "X#cF.)\u0006\"~^\u001ekaikJ\"xZ/4EqG[7c\u001a!|\u001dhlI\u001e";
        objectArray[14] = "\u0014\u0014V\u007f\u001dt\u001dMA$-w@WOrAE\u0010\u0017\u0010*-)\u0011\u0013Se\u0014kJ\u0013J\u0015";
        objectArray[15] = "~\n\u0015\u00170\u00112\u001aU\u001fJL+p\u0006\u001e;\u0018y\u0014\t\u0016w";
        objectArray[16] = "s\u0001;Y)&9\u0003\"\u0018T\u02d7H@%O?67\u001f:H(T";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "qLzv;_3\u0017zoK\t'\f\u0019v1\u0007,\u001fB0/\nvOyvp\u0005%p";
    }

    private static Class calcClass_805(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil28.calcInt_1113(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil28.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2415(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2416(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2417(long l, long l2) {
        int n = CipherUtil28.calcInt_1113(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil28.calcClass_805(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil28.calcClass_805(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil28.calcField_2415(clazz3, string2, clazz2)) != null) {
                    CipherUtil28.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil28.calcField_2416(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil28.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil28.calcClass_805(725602712432388L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2415(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2416(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2417(long l, long l2) {
        int n = CipherUtil28.calcInt_1113(l, l2);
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
                clazz3 = CipherUtil28.calcClass_805(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil28.calcClass_805(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil28.calcMethod_2415(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil28.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil28.calcClass_805(725602712432388L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil28.calcMethod_2416(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil28.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil28.calcClass_805(725602712432388L, 0L);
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

    private static MethodHandle calcMethodHandle_805(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == 'u' || c == 'o' || c == '\u00cf') {
                field = CipherUtil28.calcField_2417(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'o' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil28.calcMethod_2417(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00db' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1120(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil28.calcMethodHandle_805(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1276(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil28.class, "calcObject_1120", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

