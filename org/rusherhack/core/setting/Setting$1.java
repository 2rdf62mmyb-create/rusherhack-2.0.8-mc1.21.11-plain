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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3Util2;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.local.LocalAccess;

public final class Setting$1
extends Setting$SettingCommand<Setting<T>> {
    private static final long longValue = VectorUtil.calcUtil3_2(-1528161799111862137L, -6491128598982470701L, MethodHandles.lookup().lookupClass()).calcLong_10(36497502171048L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public Setting$1(Setting setting, AbstractCommand abstractCommand, Setting iFeature) {
        Setting$1 setting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = setting$1;
        super(abstractCommand, iFeature2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"value"})
    private String calcString_1243(Setting$ValueHolder object) {
        long l = longValue ^ 0x11806770514BL;
        Setting$1 setting$1 = object2;
        Object object2 = object;
        object = setting$1;
        ((Setting)((Setting$SettingCommand)object).setting).setValueObj(((Setting$ValueHolder)object2).value());
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = ((Setting)((Setting$SettingCommand)object).setting).getName();
        objectArray[3 & 5] = ((Setting)((Setting$SettingCommand)object).setting).getDisplayValue();
        return String.format(Vec3Util2.calcString_208(string), objectArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[15];
        listOfString = new String[15];
        Setting$1.doVoid_1203();
        long l = longValue ^ 0x645358CD078CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00ee\u0081\u00b3\u00eaa\u00ee\u00b0W\u0081\u00d8\u00b0\n/\u008ew=".getBytes("ISO-8859-1"));
                string = Setting$1.calcString_1244(byArray3).intern();
                Setting$1.listOfString[2] = "java/lang/Void";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String calcString_1244(byte[] byArray) {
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

    private static int calcInt_1494(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 27;
            case 2 -> 24;
            case 3 -> 17;
            case 4 -> 12;
            case 5 -> 37;
            case 6 -> 50;
            case 7 -> 49;
            case 8 -> 23;
            case 9 -> 43;
            case 10 -> 1;
            case 11 -> 21;
            case 12 -> 63;
            case 13 -> 54;
            case 14 -> 4;
            case 15 -> 44;
            case 16 -> 22;
            case 17 -> 13;
            case 18 -> 14;
            case 19 -> 31;
            case 20 -> 46;
            case 21 -> 34;
            case 22 -> 36;
            case 23 -> 2;
            case 24 -> 38;
            case 25 -> 7;
            case 26 -> 48;
            case 27 -> 0;
            case 28 -> 52;
            case 29 -> 59;
            case 30 -> 11;
            case 31 -> 16;
            case 32 -> 55;
            case 33 -> 32;
            case 34 -> 33;
            case 35 -> 53;
            case 36 -> 15;
            case 37 -> 57;
            case 38 -> 58;
            case 39 -> 40;
            case 40 -> 62;
            case 41 -> 42;
            case 42 -> 10;
            case 43 -> 3;
            case 44 -> 47;
            case 45 -> 8;
            case 46 -> 45;
            case 47 -> 51;
            case 48 -> 56;
            case 49 -> 18;
            case 50 -> 20;
            case 51 -> 5;
            case 52 -> 39;
            case 53 -> 41;
            case 54 -> 25;
            case 55 -> 29;
            case 56 -> 28;
            case 57 -> 35;
            case 58 -> 30;
            case 59 -> 26;
            case 60 -> 19;
            case 61 -> 60;
            case 62 -> 61;
            default -> 6;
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
        Setting$1.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1203() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "`#Sn5\u001f|9Q2/\u000bl:\u001a#(\u0018j\u007fG%3\u001ef?Sn\u0014\u000f{%]. ";
        objectArray[1] = "\u001d\u0011#\bEY\u0016\u001e2G$W\u001d\u00156\u001d";
        objectArray[2] = Void.TYPE;
        Setting$1.listOfString[2] = "java/lang/Void";
        objectArray[3] = "g2\u001cG{o{(\u001e\u001ba{k+U\nfhmn\b\f}na.\u001cGZ\u007f|4\u0012\u0007n>[%\u000f\u001d`to\u0003\u0014\u0004d{f$";
        objectArray[4] = "VCP\u0004t\u0002JYRXn\u0016ZZ\u0019Ij\u001e\\_C\u0004o\u001aI]\u0019Xc\u0019]TE\u0004\u0527";
        objectArray[5] = "uTK7Km~[Zx6um\\S1";
        objectArray[6] = "\u000bQN\u001bZ&\u0017KLG@2\u0007H\u0007VG!\u0001\rZP\\'\rMN\u001b{6\u0010W@[Ow2BE@M\u001b\u000bOMPZ";
        objectArray[7] = "$\\\u001fu3tQ|\u0014z\";0r\u001fq&aD";
        objectArray[8] = "\u0010\u0000Q{!\"\u0012\tGeS<E\u0001HxS>S\\Uy<:G\u00065";
        objectArray[9] = "~b\u0013\n\u0017ev:\u001akPa`Z\u0003\u000fVa[n\bkWs%d\u0006\u0004Sg\u007f\u0004PRE3ce\u0003\u0015Dr\u001c";
        objectArray[10] = "\u0017,D\u0015W\u001b\u001ftMt\u0004\u001f\t\u0006\\\u000f\u0013\u0016\u001c;c\u001d\u000f\u000f\u0018J\u0001OQM\u000f;L\u000b\u0013Bu";
        objectArray[11] = "X;(\u0019\u0005z]f<\u0015c?\u000f&+D\u0005+b81\\\u0002x\u000b0iU";
        objectArray[12] = "HC\b>#1\u0013\u0007A?\u001b\u01a1sB\u0003;$7\u0002\u000fGy+MOE\u0002>a<\u0002\u0001@1\u001b";
        objectArray[13] = "MpB,B E(KM\u0011$SPR(\u0013I\u0013-\u0001r\u00048^iC}~";
        Object[] objectArray2 = objectArray;
        objectArray[14] = ">\u0016\u001d\u0012\u0013isR_\u001diveWBD\u0015\u0018>\u0016\u001d\u0012\u0013isR_\u001di%=@]V\u0004`d@\u0016-U#8\u0012]\\\u0018gz\u001d'";
    }

    private static Class calcClass_1084(long l, long l2) {
        Class<?> clazz = null;
        int n = Setting$1.calcInt_1494(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Setting$1.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3252(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3253(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3254(long l, long l2) {
        int n = Setting$1.calcInt_1494(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Setting$1.calcClass_1084(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Setting$1.calcClass_1084(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Setting$1.calcField_3252(clazz3, string2, clazz2)) != null) {
                    Setting$1.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Setting$1.calcField_3253(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Setting$1.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Setting$1.calcClass_1084(84323067888980L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3252(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3253(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3254(long l, long l2) {
        int n = Setting$1.calcInt_1494(l, l2);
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
                clazz3 = Setting$1.calcClass_1084(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Setting$1.calcClass_1084(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Setting$1.calcMethod_3252(clazz, string, clazz2, n2, classArray2)) != null) {
                        Setting$1.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Setting$1.calcClass_1084(84323067888980L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Setting$1.calcMethod_3253(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Setting$1.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Setting$1.calcClass_1084(84323067888980L, 0L);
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

    private static MethodHandle calcMethodHandle_1084(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == '\u00fc' || c == 'x' || c == 't') {
                field = Setting$1.calcField_3254(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'x' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Setting$1.calcMethod_3254(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1514(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Setting$1.calcMethodHandle_1084(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1720(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Setting$1.class, "calcObject_1514", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

