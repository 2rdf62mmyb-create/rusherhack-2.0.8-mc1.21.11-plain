/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.local.LocalAccess;

public final class EnumSetting$1
extends Setting$SettingCommand<EnumSetting<T>> {
    private static final long longValue = VectorUtil.calcUtil3_2(940240471058166238L, 2611154163504846960L, MethodHandles.lookup().lookupClass()).calcLong_10(85712231305899L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public EnumSetting$1(EnumSetting enumSetting, AbstractCommand abstractCommand, EnumSetting iFeature) {
        EnumSetting$1 enumSetting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = enumSetting$1;
        super(abstractCommand, iFeature2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"value"})
    private String calcString_1227(Optional<Setting$ValueHolder> object) {
        block4: {
            block3: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0x1CC8FAF3AB2L;
                    bl = BooleanSetting.isEnabled_2530();
                    EnumSetting$1 enumSetting$1 = object2;
                    Object object2 = object;
                    object = enumSetting$1;
                    if (bl) break block2;
                    if (!((Optional)object2).isPresent()) break block3;
                    ((EnumSetting)((Setting$SettingCommand)object).setting).setValueObj(((Setting$ValueHolder)((Optional)object2).get()).value());
                }
                if (!bl) break block4;
            }
            ((EnumSetting)((Setting$SettingCommand)object).setting).increment();
        }
        Object[] objectArray = new Object[2];
        objectArray[5 >> 3] = ((EnumSetting)((Setting$SettingCommand)object).setting).getName();
        objectArray[3 & 5] = ((EnumSetting)((Setting$SettingCommand)object).setting).getDisplayValue();
        return String.format(EnchantReference.calcString_21(string), objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[26];
        listOfString = new String[26];
        EnumSetting$1.doVoid_1191();
        long l = longValue ^ 0x734BD136430BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal(";5]\u00f4Vh)!\u00f5\u009c\u00fd}\u00e7\u0000@\u00c0".getBytes("ISO-8859-1"));
                string = EnumSetting$1.calcString_1228(byArray3).intern();
                EnumSetting$1.listOfString[1] = "java/lang/Void";
                EnumSetting$1.listOfString[7] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_576(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1228(byte[] byArray) {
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

    private static int calcInt_1482(long l, long l2) {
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
            case 0 -> 8;
            case 1 -> 62;
            case 2 -> 59;
            case 3 -> 48;
            case 4 -> 61;
            case 5 -> 33;
            case 6 -> 27;
            case 7 -> 13;
            case 8 -> 41;
            case 9 -> 20;
            case 10 -> 7;
            case 11 -> 53;
            case 12 -> 56;
            case 13 -> 21;
            case 14 -> 31;
            case 15 -> 5;
            case 16 -> 25;
            case 17 -> 11;
            case 18 -> 3;
            case 19 -> 60;
            case 20 -> 49;
            case 21 -> 46;
            case 22 -> 6;
            case 23 -> 23;
            case 24 -> 24;
            case 25 -> 39;
            case 26 -> 22;
            case 27 -> 40;
            case 28 -> 12;
            case 29 -> 37;
            case 30 -> 32;
            case 31 -> 43;
            case 32 -> 4;
            case 33 -> 51;
            case 34 -> 0;
            case 35 -> 44;
            case 36 -> 18;
            case 37 -> 54;
            case 38 -> 57;
            case 39 -> 34;
            case 40 -> 35;
            case 41 -> 16;
            case 42 -> 38;
            case 43 -> 14;
            case 44 -> 10;
            case 45 -> 26;
            case 46 -> 2;
            case 47 -> 52;
            case 48 -> 19;
            case 49 -> 55;
            case 50 -> 58;
            case 51 -> 17;
            case 52 -> 30;
            case 53 -> 42;
            case 54 -> 28;
            case 55 -> 45;
            case 56 -> 29;
            case 57 -> 1;
            case 58 -> 9;
            case 59 -> 47;
            case 60 -> 15;
            case 61 -> 36;
            case 62 -> 50;
            default -> 63;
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
        EnumSetting$1.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1191() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "8\u0019\u0015XHy$\u0003\u0017\u0004Rm4\u0000\\\u0015U~2E\u0001\u0013Nx>\u0005\u0015X\u007fb\"\u0006!\u0013Nx>\u0005\u0015";
        objectArray[1] = Void.TYPE;
        EnumSetting$1.listOfString[1] = "java/lang/Void";
        objectArray[2] = "e rr2Ry:p.(Fi9;?/Uo|f94Sc<rr\u0013B~&|2'";
        objectArray[3] = "\u0010&\u0003#K\r\u001b)\u0012l*\u0003\u0010\"\u00166";
        objectArray[4] = "R\u001bJB?\u001cN\u0001H\u001e%\b^\u0002\u0003\u000f\"\u001bXG^\t9\u001dT\u0007JB\u001e\fI\u001dD\u0002*Mn\fY\u0018$\u0007Z*B\u0001 \bS\r";
        objectArray[5] = "52\\5@5>=Mz=--:D3";
        objectArray[6] = "':&C\r[92<\fl^92?LBB";
        objectArray[7] = Boolean.TYPE;
        EnumSetting$1.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "\u0001XF\b\u0007J\u001dBDT\u001d^\rA\u000fE\u001aM\u000b\u0004RC\u0001K\u0007DF\b&Z\u001a^HH\u0012\u001b8KMS\u0010w\u0001FEC\u0007";
        objectArray[9] = "b\u0016D\u007f\u000eo~\fF#\u0014{n\u000f\r2\u0013hhJP4\bnd\nD\u007f>ub\bF0\u0012Ih\u0010W8\u0012}";
        objectArray[10] = "\u0016$]\u0013~=c\u0004V\u001cor\u0002\n]\u0017k(v";
        objectArray[11] = "ctU\f>$\u007fnWP$0om\u001cA##i(AG8%ehU\f\t?ykaG8%ehU\u0006}";
        objectArray[12] = "\u0012|Y$?/\u0012|Nx3 \b7Nf35\u000fF\u001c?c";
        objectArray[13] = "\f,\u0005k9\u0011\u00106\u00077#\u0005\u00005L&'\r\u00060\u0016k*\u0014\np\u0004 *\u0010\u0016,\u0007k(\u000b\u000e3\u0003+/J\u0002,\u0005k\u000e\n\u00006\u0003+?6\u00068\u00077.\n\u0000;";
        objectArray[14] = "y\u0006_\fr9z\u001fV\u0018\r=-\u001bH\u000e\ry \u0019P\u00197;|F^c";
        objectArray[15] = "`r~ <Di-/\\ G:9\"9,G-C=3>D+!*,,!";
        objectArray[16] = "$|0\u0014O\"```L. pgTFJ&p\\`M.ay}oU\u0014#%\"a/\\4b~pMK+p\u001b";
        objectArray[17] = "azxY\u0010\u000e9$/C*\u001108\u001e\u0004N\u00188>$F\u0012G6D";
        objectArray[18] = "My\u001b\f[!\u0010t\u000b\u0007ce\u001bo\u0018\u0016\u0005qv*\u0003MX\u007f\u000fn\u001f\u001d\u0000";
        objectArray[19] = "#2q!cJan5p\\\u0287\u001dn*.9Uf?(r`;";
        objectArray[20] = "\u0001<1)\u0010z\bc`U\u0002rLAa.\u0015{Y|^<\tb]\r;1\u0014#\u000fh0:U{0";
        objectArray[21] = "\u0018L~+\u001fN\\P.s~XLW\u0002y\u001bZ!\u0010 iB\bD\u001b+(\u001a7";
        objectArray[22] = "*\u0017\u0016\u001fYw!\u001cWGf|v\t\nJ\u001a\u0012*\u0017\u0016\u001fYw!\u001cWGf-z\u0016WJ\u001c*a\u001c\u0014#]vhOPFV})\u0017o";
        objectArray[23] = "whY\u0014\b\u0011/6\u000e\u000e2\u00000\u000eE\u001eI\f-*?NRP.8D\u001fP\fwV";
        objectArray[24] = "\u0011@\u0011PuF]\u0016X\u0000JO!LE\u0000.OPMD\ru&\u0011\u0019K\u000f#W\u0010\u0018FTJ";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "\u0018+\u001c8fmV(H.\\#)}H0`0LvCq8\u000f\u0012\"Uucj\u0019)\u0014-\\";
    }

    private static Class calcClass_1072(long l, long l2) {
        Class<?> clazz = null;
        int n = EnumSetting$1.calcInt_1482(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EnumSetting$1.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3216(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3217(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3218(long l, long l2) {
        int n = EnumSetting$1.calcInt_1482(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EnumSetting$1.calcClass_1072(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EnumSetting$1.calcClass_1072(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EnumSetting$1.calcField_3216(clazz3, string2, clazz2)) != null) {
                    EnumSetting$1.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EnumSetting$1.calcField_3217(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EnumSetting$1.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EnumSetting$1.calcClass_1072(264215123491440L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3216(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3217(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3218(long l, long l2) {
        int n = EnumSetting$1.calcInt_1482(l, l2);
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
                clazz3 = EnumSetting$1.calcClass_1072(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EnumSetting$1.calcClass_1072(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EnumSetting$1.calcMethod_3216(clazz, string, clazz2, n2, classArray2)) != null) {
                        EnumSetting$1.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EnumSetting$1.calcClass_1072(264215123491440L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EnumSetting$1.calcMethod_3217(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EnumSetting$1.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EnumSetting$1.calcClass_1072(264215123491440L, 0L);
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

    private static MethodHandle calcMethodHandle_1072(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'E' || c == '\u00c9' || c == '\u00aa' || c == 'u') {
                field = EnumSetting$1.calcField_3218(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EnumSetting$1.calcMethod_3218(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'o' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1498(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EnumSetting$1.calcMethodHandle_1072(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1704(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnumSetting$1.class, "calcObject_1498", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

