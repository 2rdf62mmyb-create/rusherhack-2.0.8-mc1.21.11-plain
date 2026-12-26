/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class Colors$ColorMode
extends Enum<Colors$ColorMode> {
    public static final /* enum */ Colors$ColorMode STATIC;
    public static final /* enum */ Colors$ColorMode DISTANCE;
    private static final /* synthetic */ Colors$ColorMode[] CONST_226;
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    private Colors$ColorMode() {
        int n2 = n;
        Colors$ColorMode colors$ColorMode = this;
    }

    public static Colors$ColorMode valueOf(String string) {
        long l = longValue ^ 0x7D9DB0154B11L;
        return Enum.valueOf(Colors$ColorMode.class, string);
    }

    private static /* synthetic */ Colors$ColorMode[] getColorsColorModeArray() {
        long l = longValue ^ 0x530423F859AEL;
        Colors$ColorMode[] colors$ColorModeArray = new Colors$ColorMode[2];
        colors$ColorModeArray[3 >> 2] = STATIC;
        colors$ColorModeArray[3 >> 1] = DISTANCE;
        return colors$ColorModeArray;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2156740623744114148L, -6011846057393106098L, MethodHandles.lookup().lookupClass()).calcLong_10(214834793770899L);
        long l = longValue ^ 0x3DD8BD6C1EB0L;
        listOfObject = new Object[20];
        listOfString = new String[20];
        Colors$ColorMode.doVoid_123();
        if (Colors$ColorMode.getBool()) {
            Colors$ColorMode.setBool_3(true);
        }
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
        String string = "\u00fe\u00eb\u008a\u00cb?\u0007\u00c7x\u0010\u00aee\u00d2\u00b1\u00c3=\u00e2\u00de\u0092\u00e9\u00a9\u00df[\u0086\u00ceT";
        int n2 = "\u00fe\u00eb\u008a\u00cb?\u0007\u00c7x\u0010\u00aee\u00d2\u00b1\u00c3=\u00e2\u00de\u0092\u00e9\u00a9\u00df[\u0086\u00ceT".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Colors$ColorMode.calcString_79(byArray3).intern();
            if ((n4 += n3) >= n2) {
                STATIC = new Colors$ColorMode();
                DISTANCE = new Colors$ColorMode();
                CONST_226 = Colors$ColorMode.getColorsColorModeArray();
                Colors$ColorMode.listOfString[5] = "java/lang/Boolean";
                Colors$ColorMode.listOfString[6] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static Colors$ColorMode[] values() {
        long l = longValue ^ 0x1F7383FC6A29L;
        return (Colors$ColorMode[])CONST_226.clone();
    }

    public static void setBool_3(boolean bl) {
        boolValue = bl;
    }

    public static boolean getBool() {
        return boolValue;
    }

    public static boolean isEnabled_106() {
        boolean bl = Colors$ColorMode.getBool();
        return !bl;
    }

    private static IdentifierException calcclass_151_61(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_79(byte[] byArray) {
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

    private static int calcInt_129(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 8;
            case 2 -> 29;
            case 3 -> 57;
            case 4 -> 31;
            case 5 -> 26;
            case 6 -> 51;
            case 7 -> 43;
            case 8 -> 6;
            case 9 -> 22;
            case 10 -> 32;
            case 11 -> 13;
            case 12 -> 9;
            case 13 -> 24;
            case 14 -> 50;
            case 15 -> 30;
            case 16 -> 1;
            case 17 -> 18;
            case 18 -> 34;
            case 19 -> 7;
            case 20 -> 17;
            case 21 -> 5;
            case 22 -> 12;
            case 23 -> 16;
            case 24 -> 52;
            case 25 -> 58;
            case 26 -> 59;
            case 27 -> 56;
            case 28 -> 23;
            case 29 -> 61;
            case 30 -> 0;
            case 31 -> 55;
            case 32 -> 36;
            case 33 -> 38;
            case 34 -> 4;
            case 35 -> 39;
            case 36 -> 20;
            case 37 -> 48;
            case 38 -> 40;
            case 39 -> 3;
            case 40 -> 47;
            case 41 -> 49;
            case 42 -> 41;
            case 43 -> 35;
            case 44 -> 60;
            case 45 -> 21;
            case 46 -> 62;
            case 47 -> 37;
            case 48 -> 28;
            case 49 -> 44;
            case 50 -> 10;
            case 51 -> 25;
            case 52 -> 42;
            case 53 -> 2;
            case 54 -> 27;
            case 55 -> 14;
            case 56 -> 15;
            case 57 -> 63;
            case 58 -> 33;
            case 59 -> 19;
            case 60 -> 45;
            case 61 -> 54;
            case 62 -> 53;
            default -> 11;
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
        Colors$ColorMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_123() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001d\u0004.\u000fOk\u0001\u001e,SU\u007f\u0011\u001dgBQw\u0017\u0018=\u000f\\n\u001bX:XNj\u0017\u001bgbRr\u001d\u0004:\u0005~q\u001e\u0019;lRz\u0017";
        objectArray[1] = "QS$T7Dxj8N5\u0018b~(M~\tfv.H$Dko\"\b#\u0013yk.K~)es$T#NIp'I\"'e{.\u001d";
        objectArray[2] = "-\u001d\u000e<{\r&\u0012\u001fs\u0010\u000f2\u0011";
        objectArray[3] = " \u0011\u0012- B+\u001e\u0003bMB+\u0003\u0017";
        objectArray[4] = "EcU}eeNlD2\u0018}]kM{";
        objectArray[5] = Boolean.TYPE;
        Colors$ColorMode.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = Void.TYPE;
        Colors$ColorMode.listOfString[6] = "java/lang/Void";
        objectArray[7] = "J'J\\d,c\u001eVFfpy\nFE-a}\u0002@@w,p\u001bL\u0000p{b\u001f@C-A~\u0007J\\p&R\u0004IAqO~\u000f@\u0015";
        objectArray[8] = "\u000byF\n0\u0003\u0017cDV*\u0017\u0007`\u000fG-\u0004\u0001%OK6\u001f\u0002bBE6\u001f\u000be\u000fP;\u0006\u0001%oK6\u001f\u0002bBE6\u001f\u000be";
        objectArray[9] = ":W}mp1&M\u007f1j%6N4 m60\u000by,o)4K~mr6:F\u007f0q-;B4\u0000m)8Dt'R6:F\u007f0q-;BI*l/";
        objectArray[10] = "&y| \u001cG-vmo}I&}i5";
        objectArray[11] = ":W\u000b|UP&\u0001]\u0006\u00e3`jZ\b:^^:T\u0010~8";
        objectArray[12] = "\\bq1j*@4'K\u00de\u001a\forwa$\\aj3";
        objectArray[13] = "3\rH\u0007F%t\u0004\u0003E?$c\tEPx4\nW\bEF`w\u0012ASUZ1\u0006GEQ+hP@Q?cj\u001d\u0002D@$cV@=";
        objectArray[14] = "+.=\u0005wos\";\u0001O:\u0016ih\u00067xg0>\u0001#\u0016-9|\u0001!gto{\u0015O";
        objectArray[15] = "t`/{ysh6y\u0001O\u001fP\u0000\bJ\u0014.%:3l$2sl";
        objectArray[16] = "\u0007C)Yab\u001b\u0015\u007f#\u0416RQ\u0002/Ir>\u0016\u001auI\fn\u0006\u0010~J`0\u000b\u001eu#";
        objectArray[17] = "mx\u0019^R;q.O$d\u000b;9\u001fNAg|!EN?";
        objectArray[18] = "\u0015P\u0000_P\u0007O\t\u000fG=Z+\f\u0002JE\u0018ZUTMQv\u0010\\\u0016MS\u0007I\n\u0011Y=";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "} P8\u001d`av\u0006B<\u0011K@\u007f\u0004;\u001d\u0010q\n$\n= m\\r";
    }

    private static Class calcClass_123(long l, long l2) {
        Class<?> clazz = null;
        int n = Colors$ColorMode.calcInt_129(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Colors$ColorMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_369(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_370(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_371(long l, long l2) {
        int n = Colors$ColorMode.calcInt_129(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Colors$ColorMode.calcClass_123(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Colors$ColorMode.calcClass_123(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Colors$ColorMode.calcField_369(clazz3, string2, clazz2)) != null) {
                    Colors$ColorMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Colors$ColorMode.calcField_370(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Colors$ColorMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Colors$ColorMode.calcClass_123(734078736952659L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_369(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_370(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_371(long l, long l2) {
        int n = Colors$ColorMode.calcInt_129(l, l2);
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
                clazz3 = Colors$ColorMode.calcClass_123(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Colors$ColorMode.calcClass_123(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Colors$ColorMode.calcMethod_369(clazz, string, clazz2, n2, classArray2)) != null) {
                        Colors$ColorMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Colors$ColorMode.calcClass_123(734078736952659L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Colors$ColorMode.calcMethod_370(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Colors$ColorMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Colors$ColorMode.calcClass_123(734078736952659L, 0L);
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

    private static MethodHandle calcMethodHandle_123(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'm' || c == '\u00fa' || c == 'v' || c == '\u00f1') {
                field = Colors$ColorMode.calcField_371(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'm' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'v' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Colors$ColorMode.calcMethod_371(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_152(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Colors$ColorMode.calcMethodHandle_123(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_155(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Colors$ColorMode.class, "calcObject_152", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

