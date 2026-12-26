/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class StringArg
implements IArg<String> {
    private static final long longValue = VectorUtil.calcUtil3_2(-8614482862678801632L, -1975982473094698895L, MethodHandles.lookup().lookupClass()).calcLong_10(214410018223923L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public String parse(CommandProcessingSink commandProcessingSink, String object) {
        long l = longValue ^ 0x6CF6B628E3C5L;
        int n = StringCapturerArg.getInt_106();
        StringArg stringArg = object2;
        Object object2 = object;
        object = stringArg;
        Object object3 = object2;
        if (n == 0) {
            if (object3 == null) {
                throw new ArgumentException(WindowContentHandlerBase.calcString_90(string));
            }
            object3 = object2;
        }
        return object3;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[12];
        listOfString = new String[12];
        StringArg.doVoid_1158();
        long l = longValue ^ 0x55A0965B8D5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00ff\u00e5\u00e8\u00d6\u00c6\u008e\u00ea}\rj\u00a6\u00ee\u001b(\u001b\u00bb\u009b?\u00be\u00bc\u0080\u0094\u009b*".getBytes("ISO-8859-1"));
                string = StringArg.calcString_1194(byArray3).intern();
                StringArg.listOfString[3] = "java/lang/Integer";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_554(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1194(byte[] byArray) {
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

    private static int calcInt_1449(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 49;
            case 2 -> 53;
            case 3 -> 11;
            case 4 -> 22;
            case 5 -> 15;
            case 6 -> 19;
            case 7 -> 37;
            case 8 -> 47;
            case 9 -> 29;
            case 10 -> 13;
            case 11 -> 48;
            case 12 -> 62;
            case 13 -> 20;
            case 14 -> 61;
            case 15 -> 10;
            case 16 -> 63;
            case 17 -> 60;
            case 18 -> 36;
            case 19 -> 5;
            case 20 -> 56;
            case 21 -> 26;
            case 22 -> 27;
            case 23 -> 41;
            case 24 -> 55;
            case 25 -> 54;
            case 26 -> 40;
            case 27 -> 3;
            case 28 -> 18;
            case 29 -> 21;
            case 30 -> 7;
            case 31 -> 17;
            case 32 -> 42;
            case 33 -> 50;
            case 34 -> 44;
            case 35 -> 6;
            case 36 -> 52;
            case 37 -> 23;
            case 38 -> 35;
            case 39 -> 1;
            case 40 -> 33;
            case 41 -> 25;
            case 42 -> 34;
            case 43 -> 8;
            case 44 -> 12;
            case 45 -> 28;
            case 46 -> 0;
            case 47 -> 39;
            case 48 -> 31;
            case 49 -> 51;
            case 50 -> 43;
            case 51 -> 45;
            case 52 -> 57;
            case 53 -> 2;
            case 54 -> 32;
            case 55 -> 38;
            case 56 -> 14;
            case 57 -> 24;
            case 58 -> 46;
            case 59 -> 30;
            case 60 -> 9;
            case 61 -> 59;
            case 62 -> 58;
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
        StringArg.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1158() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "wE\u0019\u00057lk_\u001bY-x{\\PH*k}\u0019\u001dD(tyY\u001a\u0005$k\u007fB\u0013N+m6G\u001fY6|j\u0019\u0017F5u6d\nY,w\u007fv\fL";
        objectArray[1] = "F\u000eL\u0006\u0005}F\u000e[Z\tr\\E[D\tg[4\t\u001dY";
        objectArray[2] = ":CN\t\u001c\u0012&YLU\u0006\u00066Z\u0007D\u0001\u00150\u001fJH\u0003\n4_M\t\u000f\u00152DDB\u0000\u0013{AHU\u001d\u0002'\u001f@J\u001e\u000b{b]U\u0007\t2rHW\u001a\u0012'T[f\u001c\u0000";
        objectArray[3] = Integer.TYPE;
        StringArg.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\u001051w(1\f/3+2%\u001c,x:6-\u001a)\"w;4\u0016i#0t3\u0016)26-j(.8=53<(8-?*\u000b\u000f77>(\u001a5\u00148)!";
        objectArray[5] = "f:)IEkm58\u00068s~21O";
        objectArray[6] = "Q\u0003Lc\u0014\u0019M\u0019N?\u000e\r]\u001a\u0005.\t\u001e[_H\"\u000b\u0001_\u001fOc\u0016\u001eQ\u0012N>\u0015\u0005P\u0016\u0005\u000e\t\u0001S\u0010E)6\u001eQ\u0012N>\u0015\u0005P\u0016x$\b\u0007";
        objectArray[7] = "!Ag\u00124t*Nv]Uz!Er\u0007";
        objectArray[8] = "\u0018y\u0015k*=\u0003=\u000fU QCi\u001a-p=@3\u001b;Ih\u0010h\tl%kJi\u001fU";
        objectArray[9] = "a=]|es;<[wY\u0270XgT6a.c4\u0000m$O";
        objectArray[10] = "s3=S\u0000\u000b/'i\u0012`[He4M\u0003\u00069=)Z\u0002ws=9@\u0011\u0006+ .A`";
        Object[] objectArray2 = objectArray;
        objectArray[11] = "e\u001c/yp\"~X5Gk'}\u001d&G/6nX+y#%:ZK|p d\u0017:$m7efp$}-v\u0017(9j,\u0007";
    }

    private static Class calcClass_1039(long l, long l2) {
        Class<?> clazz = null;
        int n = StringArg.calcInt_1449(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringArg.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3117(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3118(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3119(long l, long l2) {
        int n = StringArg.calcInt_1449(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringArg.calcClass_1039(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringArg.calcClass_1039(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringArg.calcField_3117(clazz3, string2, clazz2)) != null) {
                    StringArg.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringArg.calcField_3118(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringArg.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringArg.calcClass_1039(510334880917969L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3117(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3118(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3119(long l, long l2) {
        int n = StringArg.calcInt_1449(l, l2);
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
                clazz3 = StringArg.calcClass_1039(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringArg.calcClass_1039(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringArg.calcMethod_3117(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringArg.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringArg.calcClass_1039(510334880917969L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringArg.calcMethod_3118(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringArg.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringArg.calcClass_1039(510334880917969L, 0L);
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

    private static MethodHandle calcMethodHandle_1039(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == '\u00c3' || c == 'n' || c == '\u00a5') {
                field = StringArg.calcField_3119(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringArg.calcMethod_3119(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ed' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1456(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringArg.calcMethodHandle_1039(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1662(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringArg.class, "calcObject_1456", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

