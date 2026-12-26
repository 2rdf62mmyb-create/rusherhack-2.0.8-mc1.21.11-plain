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
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ColorUtil;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.client.impl.render.Vec3class_2350sData;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil20
extends ColorUtil {
    private final ColorSetting colorSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(-4987913325359053991L, -1086721494386182164L, MethodHandles.lookup().lookupClass()).calcLong_10(83098406516350L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x65F0460B7734L;
        boolean bl = VoidUtil3.isEnabled_830();
        int n2 = n;
        CipherUtil20 cipherUtil20 = this;
        int n3 = cipherUtil20.calcBool_49(d, d2);
        if (!bl) return n3 != 0;
        if (n3 != 0) {
            n3 = n2;
            if (!bl) return n3 != 0;
            if (n3 == 0) {
                CipherUtil20 cipherUtil202 = cipherUtil20;
                int n4 = cipherUtil202.colorSetting.isThemeSync();
                if (bl) {
                    n4 = n4 == 0 ? 5 >> 2 : 0;
                }
                cipherUtil202.colorSetting.setThemeSync(n4 != 0);
                return (2 ^ 3) != 0;
            }
        }
        n3 = super.mouseClicked(d, d2, n2) ? 1 : 0;
        return n3 != 0;
    }

    public CipherUtil20(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, ColorSetting object) {
        CipherUtil20 cipherUtil20 = object2;
        Object object2 = object;
        object = cipherUtil20;
        ((ColorUtil)object)(panelBase, iPanelItemUtil);
        ((CipherUtil20)object).colorSetting = object2;
    }

    @Override
    public boolean isEnabled() {
        long l = longValue ^ 0x22B188F35AA0L;
        return this.colorSetting.isThemeSync();
    }

    @Override
    public String getString_0() {
        long l = longValue ^ 0x4BC1F94E3166L;
        return Vec3class_2350sData.calcString_188(string);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[17];
        listOfString = new String[17];
        CipherUtil20.doVoid_676();
        long l = longValue ^ 0x384A5273F2EFL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00b5\u000b\u0089\u0081\u0015\u00e2\u00da;\u00c5\u00ea#\u000b-|\u00c8{".getBytes("ISO-8859-1"));
                string = CipherUtil20.calcString_604(byArray3).intern();
                CipherUtil20.listOfString[5] = "java/lang/Double";
                CipherUtil20.listOfString[6] = "java/lang/Boolean";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_312(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_604(byte[] byArray) {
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

    private static int calcInt_808(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 56;
            case 2 -> 54;
            case 3 -> 28;
            case 4 -> 62;
            case 5 -> 1;
            case 6 -> 20;
            case 7 -> 30;
            case 8 -> 9;
            case 9 -> 29;
            case 10 -> 53;
            case 11 -> 63;
            case 12 -> 15;
            case 13 -> 58;
            case 14 -> 23;
            case 15 -> 26;
            case 16 -> 34;
            case 17 -> 45;
            case 18 -> 5;
            case 19 -> 3;
            case 20 -> 51;
            case 21 -> 36;
            case 22 -> 57;
            case 23 -> 19;
            case 24 -> 0;
            case 25 -> 47;
            case 26 -> 16;
            case 27 -> 17;
            case 28 -> 55;
            case 29 -> 42;
            case 30 -> 35;
            case 31 -> 44;
            case 32 -> 25;
            case 33 -> 40;
            case 34 -> 8;
            case 35 -> 11;
            case 36 -> 31;
            case 37 -> 48;
            case 38 -> 37;
            case 39 -> 2;
            case 40 -> 52;
            case 41 -> 7;
            case 42 -> 39;
            case 43 -> 4;
            case 44 -> 49;
            case 45 -> 38;
            case 46 -> 59;
            case 47 -> 61;
            case 48 -> 60;
            case 49 -> 43;
            case 50 -> 6;
            case 51 -> 46;
            case 52 -> 50;
            case 53 -> 18;
            case 54 -> 10;
            case 55 -> 33;
            case 56 -> 14;
            case 57 -> 12;
            case 58 -> 22;
            case 59 -> 41;
            case 60 -> 13;
            case 61 -> 27;
            case 62 -> 32;
            default -> 24;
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
        CipherUtil20.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_676() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|\u0004\u001fM]\u0012`\u001e\u001d\u0011G\u0006p\u001dV\u0000C\u000ev\u0018\fMF\nc\u001aV\u0011J\tw\u0013\nM\u0136";
        objectArray[1] = "`z*|&\u0014ku;3[\fxr2z";
        objectArray[2] = "\u0003{Kr\u001ba\u001faI.\u0001u\u000fb\u0002?\u0005}\tgXr\u0000y\u001ce\u0002\u0231";
        objectArray[3] = "^\u0006x\f5q^\u0006oP9~DMoN9kC<=\u0017i";
        objectArray[4] = "*A&J%,6[$\u0016?8&Xo\u0007;0 ]5J>45_o\u0139";
        objectArray[5] = Double.TYPE;
        CipherUtil20.listOfString[5] = "java/lang/Double";
        objectArray[6] = Boolean.TYPE;
        CipherUtil20.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "bkM4w\u001a~qOhm\u000enr\u0004yi\u0006hw^4l\u0002}u\u0004\u0132";
        objectArray[8] = "!V\u0016X\u001aB=L\u0014\u0004\u0000V-O_\u0015\u0004^+J\u0005X\tG'\n\u0002\u0013\u001cC'J\u0016X+X\"K\u0003%\rC:M\u001f\u0011";
        objectArray[9] = "J:D|\u0002;A5U3c5J>Qi";
        objectArray[10] = "7(Gs\u0017#vk\u00140q:\u000ek\u00116\u001e<6*B'OS4:\u0005&\u001ekui\u0014wq";
        objectArray[11] = "}P\u0017BCa=C\u000b\u0016(b-O1NE|-h\u001cHC\u0019|RUNTh;\u0003RU($#I\u0001EPd0UU.";
        objectArray[12] = "Mo[\u0003QP\r|GW:I\u000bPA\u0002_E+}G\u0004:\u0014\u00114A\u0013KS@3Zo";
        objectArray[13] = "O)<\u000b\u000e+O5-y\u04d4F_v>\u0017U/\u0015)-yKxJ&5\u0010\u0001'YH";
        objectArray[14] = "\u001c*:KhiVi2E\u000b\u0367')>FvrDr;\u0000f\u0018\u001b)?\u0006a{@,y\u0016\u000b$F-b\u0007zc\u0017*y{";
        objectArray[15] = "\u001d\u0001L\u0016!\u000e\\B\u001fUG\u045d$E\u0012V+\u0015\\\u0005\u0001J\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "\u0006,y:\u001eO\u0007%$t \u0421;)}<@BJn,;[>";
    }

    private static Class calcClass_598(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil20.calcInt_808(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil20.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1794(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1795(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1796(long l, long l2) {
        int n = CipherUtil20.calcInt_808(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil20.calcClass_598(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil20.calcClass_598(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil20.calcField_1794(clazz3, string2, clazz2)) != null) {
                    CipherUtil20.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil20.calcField_1795(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil20.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil20.calcClass_598(693037459172097L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1794(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1795(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1796(long l, long l2) {
        int n = CipherUtil20.calcInt_808(l, l2);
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
                clazz3 = CipherUtil20.calcClass_598(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil20.calcClass_598(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil20.calcMethod_1794(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil20.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil20.calcClass_598(693037459172097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil20.calcMethod_1795(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil20.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil20.calcClass_598(693037459172097L, 0L);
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

    private static MethodHandle calcMethodHandle_598(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c6' || c == '\u00e6' || c == 'F' || c == '\u00c1') {
                field = CipherUtil20.calcField_1796(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil20.calcMethod_1796(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_808(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil20.calcMethodHandle_598(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_910(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil20.class, "calcObject_808", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

