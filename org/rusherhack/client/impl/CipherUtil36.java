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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.RichPresence;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil36
extends SettingUtil {
    public final /* synthetic */ RichPresence richPresence;
    private static final long longValue = VectorUtil.calcUtil3_2(6240146048237930742L, -3145990560290190036L, MethodHandles.lookup().lookupClass()).calcLong_10(117043336005280L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public CipherUtil36(RichPresence richPresence, String object) {
        CipherUtil36 cipherUtil36 = object2;
        Object object2 = object;
        object = cipherUtil36;
        ((CipherUtil36)object).richPresence = richPresence;
        ((SettingUtil)object)((String)object2);
    }

    @Override
    public String getString_6() {
        long l = longValue ^ 0x4295E02B3D4FL;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        int n = this.richPresence.intValue_1;
        if (settingArray != null) {
            if (n == -1) {
                return DispatchException.calcString_1200(string);
            }
            n = this.richPresence.intValue_1;
        }
        return String.valueOf(n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[15];
        listOfString = new String[15];
        CipherUtil36.doVoid_1033();
        long l = longValue ^ 0x21D5C2284771L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u0094\u00d6\u00f5\u00d4c\u0095\u0004\u00e7".getBytes("ISO-8859-1"));
                string = CipherUtil36.calcString_1042(byArray3).intern();
                CipherUtil36.listOfString[1] = "java/lang/Integer";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_492(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1042(byte[] byArray) {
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

    private static int calcInt_1289(long l, long l2) {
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
            case 0 -> 13;
            case 1 -> 41;
            case 2 -> 5;
            case 3 -> 30;
            case 4 -> 20;
            case 5 -> 31;
            case 6 -> 14;
            case 7 -> 40;
            case 8 -> 57;
            case 9 -> 8;
            case 10 -> 46;
            case 11 -> 21;
            case 12 -> 49;
            case 13 -> 3;
            case 14 -> 56;
            case 15 -> 34;
            case 16 -> 15;
            case 17 -> 4;
            case 18 -> 44;
            case 19 -> 58;
            case 20 -> 25;
            case 21 -> 0;
            case 22 -> 9;
            case 23 -> 17;
            case 24 -> 59;
            case 25 -> 50;
            case 26 -> 26;
            case 27 -> 6;
            case 28 -> 2;
            case 29 -> 18;
            case 30 -> 32;
            case 31 -> 62;
            case 32 -> 28;
            case 33 -> 22;
            case 34 -> 39;
            case 35 -> 63;
            case 36 -> 47;
            case 37 -> 11;
            case 38 -> 1;
            case 39 -> 42;
            case 40 -> 12;
            case 41 -> 43;
            case 42 -> 16;
            case 43 -> 27;
            case 44 -> 36;
            case 45 -> 29;
            case 46 -> 53;
            case 47 -> 52;
            case 48 -> 37;
            case 49 -> 60;
            case 50 -> 38;
            case 51 -> 48;
            case 52 -> 51;
            case 53 -> 24;
            case 54 -> 7;
            case 55 -> 33;
            case 56 -> 23;
            case 57 -> 45;
            case 58 -> 61;
            case 59 -> 19;
            case 60 -> 35;
            case 61 -> 10;
            case 62 -> 55;
            default -> 54;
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
        CipherUtil36.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1033() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "!6\u0005\u0007K\u001c*9\u0014H6\u00049>\u001d\u0001";
        objectArray[1] = Integer.TYPE;
        CipherUtil36.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "OJrk[]SPp7AICS;&EAEVak@EPT;\u021c";
        objectArray[3] = "n,*\u0004D@G\u00156\u001eF\u001c]\u0001&\u001d\r\rZ\u0012 XP\u000bA\u0014,\u0018D@f\u00051\u0002J\u0000R[";
        objectArray[4] = "\u001f;\u0002\u001f\u0004.\u0003!\u0000C\u001e:\u0013\"KR\u0019)\u0015g\u0006^\u001b6\u0011'\u0001\u001f\u0013#\u0013,\u0015E\u001f4\u001e:Ku\u001f(\u0000(\u0011R\u001e\u001e\b*\u0000A\u00022\u001f'";
        objectArray[5] = "\u0014\u001cze%\n\b\u0006x9?\u001e\u0018\u00053(;\u0016\u001e\u0000ie>\u0012\u000b\u00023\u0336";
        objectArray[6] = "\u0013J<\u0017)_\u000fP>K3K\u001fSuZ7C\u0019V/\u00172G\fTu\u0524";
        objectArray[7] = "1dg,\u001d$1dpp\u0011++/pn\u0011>,^\"7A";
        objectArray[8] = "NJj\n\u0011\u0012EE{Ep\u001cNN\u007f\u001f";
        objectArray[9] = "fXyJ.HfY)LQ\u01a7Z\u0005 Uh_d\u000f!E;";
        objectArray[10] = "B]p-7\u0005B\\ +H\n~\u0006ru$[\u000f\u00035.xcC\u0002q#p\u0012FE*\u007fH";
        objectArray[11] = "\"eCP-d$i\u000e>6}'rRy&\u0014<1N\u0007)jz?]>)~?aZN/rr\u000f";
        objectArray[12] = "J\u007f(e_r\u0002<,lb\u028cs=5e\u0010k\u00179h~\u0002\u000f";
        objectArray[13] = "A|y#\u0014!K/dyyaz\"j8\u0017(\n$fuy,\u0010?n!\t*\u001cr\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "\u00124\u0011\u007f]h\u00185\u0001,,\u0226))R7\u00157Wo\\$";
    }

    private static Class calcClass_925(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil36.calcInt_1289(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil36.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2775(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2776(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2777(long l, long l2) {
        int n = CipherUtil36.calcInt_1289(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil36.calcClass_925(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil36.calcClass_925(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil36.calcField_2775(clazz3, string2, clazz2)) != null) {
                    CipherUtil36.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil36.calcField_2776(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil36.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil36.calcClass_925(570016393409575L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2775(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2776(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2777(long l, long l2) {
        int n = CipherUtil36.calcInt_1289(l, l2);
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
                clazz3 = CipherUtil36.calcClass_925(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil36.calcClass_925(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil36.calcMethod_2775(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil36.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil36.calcClass_925(570016393409575L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil36.calcMethod_2776(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil36.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil36.calcClass_925(570016393409575L, 0L);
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

    private static MethodHandle calcMethodHandle_925(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d6' || c == '\u00f1' || c == 'F' || c == '\u00c1') {
                field = CipherUtil36.calcField_2777(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil36.calcMethod_2777(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'b' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1291(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil36.calcMethodHandle_925(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1475(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil36.class, "calcObject_1291", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

