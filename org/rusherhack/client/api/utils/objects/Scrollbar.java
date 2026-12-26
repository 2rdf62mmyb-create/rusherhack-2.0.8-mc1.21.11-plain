/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class Scrollbar {
    private double doubleValue;
    private final Animation animation;
    private double doubleValue_1;
    private static int[] listOfInt;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public double getRenderHeight(double d, double d2, double d3) {
        return d3 * (d /= d2);
    }

    public void scroll(double d) {
        long l = longValue ^ 0x4AA9C683F12EL;
        this.scroll(d, (4 ^ 5) != 0);
    }

    public Scrollbar(Animation object) {
        long l = longValue ^ 0x1B0F75BDF72EL;
        Scrollbar scrollbar = object2;
        Object object2 = object;
        Object object3 = object = scrollbar;
        object();
        ((Scrollbar)object).doubleValue_1 = 0.0;
        ((Scrollbar)object3).doubleValue = 0.0;
        ((Scrollbar)object3).animation = object2;
    }

    public void scroll(double d, boolean bl) {
        long l = longValue ^ 0xF11A4FE714AL;
        String string = PlayerInput.getString();
        boolean bl2 = bl;
        Scrollbar scrollbar = this;
        if (string == null) {
            if (bl2) {
                Scrollbar scrollbar2 = scrollbar;
                scrollbar2.doubleValue += d;
                scrollbar2.animation.restart().play();
                return;
            }
            Scrollbar scrollbar3 = scrollbar;
            scrollbar3.doubleValue_1 += d;
            scrollbar3.doubleValue = scrollbar3.doubleValue_1;
        }
    }

    public static String calcString_118(String string) {
        long l = longValue ^ 0x2DC24241AE20L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 >> 1);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ (2 ^ 5) << (3 >> 1);
        int cfr_ignored_0 = 5 << 3 ^ 3;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ 4;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public double getScrollOffset() {
        long l = longValue ^ 0x4E6165895E84L;
        return this.doubleValue_1;
    }

    public void update() {
        long l = longValue ^ 0x3B1969E34561L;
        this.doubleValue_1 = MathUtils.interpolate(this.doubleValue, this.doubleValue_1, this.animation.get());
    }

    public void clamp(boolean bl, double d, double d2) {
        long l = longValue ^ 0x72682741F0D2L;
        boolean bl2 = bl;
        Scrollbar scrollbar = this;
        double d3 = MathUtils.clamp(scrollbar.doubleValue, d, d2);
        String string = PlayerInput.getString();
        if (string == null) {
            if (bl2) {
                scrollbar.doubleValue = d3;
                scrollbar.doubleValue_1 = MathUtils.clamp(scrollbar.doubleValue_1, d, d2);
                return;
            }
            scrollbar.doubleValue = MathUtils.interpolate(d3, scrollbar.doubleValue, 0.15);
        }
    }

    public void setScrollOffset(double d) {
        long l = longValue ^ 0xEAFD0582F6DL;
        this.doubleValue = d;
    }

    public double getRenderOffset(double d, double d2) {
        long l = longValue ^ 0x596138DB633DL;
        double d3 = d;
        return this.getRenderOffset(d3, d2, d3);
    }

    public double getRenderHeight(double d, double d2) {
        long l = longValue ^ 0x1740CD1031B4L;
        double d3 = d;
        return this.getRenderHeight(d3, d2, d3);
    }

    public double getRenderOffset(double d, double d2, double d3) {
        long l = longValue ^ 0x3814A29B893L;
        d2 = d / d2;
        d2 = this.doubleValue_1 * d2;
        d = d3 / d;
        return d2 * d;
    }

    public static void setIntArray_12(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_12() {
        return listOfInt;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7542254157010141831L, -8533006604024983251L, MethodHandles.lookup().lookupClass()).calcLong_10(114731516029009L);
        long l = longValue ^ 0x145CA42AAE3DL;
        listOfObject = new Object[31];
        listOfString = new String[31];
        Scrollbar.doVoid_192();
        if (Scrollbar.getIntArray_12() == null) {
            Scrollbar.setIntArray_12(new int[4]);
        }
    }

    private static IdentifierException calcclass_151_109(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_204(long l, long l2) {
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
            case 0 -> 19;
            case 1 -> 4;
            case 2 -> 15;
            case 3 -> 43;
            case 4 -> 23;
            case 5 -> 58;
            case 6 -> 56;
            case 7 -> 28;
            case 8 -> 9;
            case 9 -> 30;
            case 10 -> 16;
            case 11 -> 21;
            case 12 -> 48;
            case 13 -> 11;
            case 14 -> 1;
            case 15 -> 24;
            case 16 -> 31;
            case 17 -> 20;
            case 18 -> 10;
            case 19 -> 50;
            case 20 -> 25;
            case 21 -> 18;
            case 22 -> 0;
            case 23 -> 55;
            case 24 -> 6;
            case 25 -> 17;
            case 26 -> 34;
            case 27 -> 13;
            case 28 -> 12;
            case 29 -> 29;
            case 30 -> 51;
            case 31 -> 7;
            case 32 -> 32;
            case 33 -> 57;
            case 34 -> 38;
            case 35 -> 44;
            case 36 -> 41;
            case 37 -> 3;
            case 38 -> 46;
            case 39 -> 26;
            case 40 -> 22;
            case 41 -> 54;
            case 42 -> 63;
            case 43 -> 33;
            case 44 -> 62;
            case 45 -> 5;
            case 46 -> 14;
            case 47 -> 52;
            case 48 -> 60;
            case 49 -> 36;
            case 50 -> 27;
            case 51 -> 42;
            case 52 -> 8;
            case 53 -> 53;
            case 54 -> 47;
            case 55 -> 45;
            case 56 -> 2;
            case 57 -> 39;
            case 58 -> 49;
            case 59 -> 35;
            case 60 -> 40;
            case 61 -> 61;
            case 62 -> 37;
            default -> 59;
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
        Scrollbar.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_192() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "S`C1;ZXoR~FBKh[7";
        objectArray[1] = Integer.TYPE;
        Scrollbar.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        Scrollbar.listOfString[2] = "java/lang/Character";
        objectArray[3] = "AZ\u00193tG]@\u001bonSMCP~j[KF\n3gBG\u0006\u000bio^]\u0006\u0011\u007flWM\\\r3UQ\\G\u0012qdS\\";
        objectArray[4] = "lb1k\u0004~lb&7\bqv)&)\bdqXtpX";
        objectArray[5] = "\u0002sw_7D\u001eiu\u0003-P\u000ej>\u0012*C\b/e\u0005,]\u001e/]\u00101Y8uy\u001d6";
        objectArray[6] = Double.TYPE;
        Scrollbar.listOfString[6] = "java/lang/Double";
        objectArray[7] = "6c\t\u001b/\u001d*y\u000bG5\t:z@V1\u0001<\u007f\u001a\u001b<\u00180?\u001bA4\u0004*?\u0001W7\r:e\u001d\u001b\r\u00048h\u000bG\u0014\u0006)d\u001a";
        objectArray[8] = ":5";
        objectArray[9] = "mY";
        objectArray[10] = Void.TYPE;
        Scrollbar.listOfString[10] = "java/lang/Void";
        objectArray[11] = "}~\u0006f-Vad\u0004:7BqgO+0Qw\"\u0000&6Nsx\b'1\rSb\b%>W{c\u000f";
        objectArray[12] = Boolean.TYPE;
        Scrollbar.listOfString[12] = "java/lang/Boolean";
        objectArray[13] = "ElwXfKNcf\u0017\u0007EEhbM";
        objectArray[14] = "\u001dkH(\u0005\u0019\u001coGe<\u001cJmsxZ\u001fJkix]\u001cGm))S\u001f\u0018|Be\u0007\u001a@\u0011\u0015zPLJzY.U\u0014'-Fy\u0003\u001eLa\u0012|[s\u001b~E*Q\u0018W*@r<";
        objectArray[15] = ".!j!H\ry'i\u001b]\u000e)`Og6\u0010\u007f|~{G\u000e.}\u0006\"T\u001f&x{dP\rq\u001a";
        objectArray[16] = "~\u000ff\u0006GW\"Vq\u0002*]#\u0017b\u0016R[!\u0002s\u0001*\u0000*\u00070\u0001AL~\u0002hl\u0016S)Tb\u0007Z\u0007,\f\u000fPEPz\u0006d\u001c\u0011U\"k3\u0003F\u0003(\u0000\u007fWC[E";
        objectArray[17] = "uD\n,<\u0004,\u0004\n,\u0003\u001f.V\u000bJ<\u001c:YE)e\\:Yz";
        objectArray[18] = "`qPq\u001b~au_<\"{7wk!Dx7qv\"Lo7w1pMxefZ<\u0019}=\u000b\r#N+7`AwKsZ7^ \u001dy1{\n%E\u0014fd]sO\u007f*0X+\"";
        objectArray[19] = "\u0015\u0018@\u001a#W\u0014\u001cOW\u001a\u01d2/^NK%PD\u0012\u001aN}";
        objectArray[20] = "^\u000b&7QH_\u000f)zh\u0271dOvhV\u001dU\r-oV\"";
        objectArray[21] = "rP}\u001e\u001et1\u0000xI/\u0518OP{\u0018\u0015;,\u0007}\u001b/";
        objectArray[22] = "rf=y\u0003u+&=y<l f1vFjM\"6oZ).{voZ\u0016";
        objectArray[23] = "L\u0002\u0007\u0004A1\u0015B\u0007\u0004~=\u001e\u0005w^\u0011>L\u0014\u001c\u0012E;\u0014y";
        objectArray[24] = "\u0002r\u0019~g\u000e^+\u000ez\n\u000e]\u007f\u0015l\nYVzOya\u0015\u0002\u007f\u0017\u00146\nU)\u001d\u007fz^Pqp(e\t\u0006{\u001bd1\f^\u0016L{fZT}\u0000/c\u00029";
        objectArray[25] = "Du8\u00137&Eq7^\u000e%~45K\u007f&OufTuLEc<_d}\u00040#U\u000e";
        objectArray[26] = "_xV\\>D^|Y\u0011\u0007\u021ee<\u0006\u00039\u0011T~]\u00049.Zf\\\u000e{\u001e\u0018~ZZ\u0007";
        objectArray[27] = "Y\u0004[p\\\u0000X\u0000T=e\u0106cBU!Z\u0007\b\u000e\u0001$\u0002";
        objectArray[28] = "hP\u0004E~+?V\u0007\u007fd%`\u0004\u0014\u001f\u000069\r\u0010\u001fq(h\fh";
        objectArray[29] = "j0\u001fA\u0018Jk4\u0010\f!\u025ePu\u0005\fG\u001f3,E\fG";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "'>.C\u0012F&:!\u000e+Wv>(\u001aO,!+#AFGm\u007f&\u0019+\u001cd/$\u001aG\u001dv;\u007f~\u0014Hv+3NVPp\u007fO";
    }

    private static Class calcClass_192(long l, long l2) {
        Class<?> clazz = null;
        int n = Scrollbar.calcInt_204(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Scrollbar.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_576(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_577(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_578(long l, long l2) {
        int n = Scrollbar.calcInt_204(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Scrollbar.calcClass_192(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Scrollbar.calcClass_192(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Scrollbar.calcField_576(clazz3, string2, clazz2)) != null) {
                    Scrollbar.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Scrollbar.calcField_577(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Scrollbar.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Scrollbar.calcClass_192(969604196297267L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_576(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_577(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_578(long l, long l2) {
        int n = Scrollbar.calcInt_204(l, l2);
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
                clazz3 = Scrollbar.calcClass_192(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Scrollbar.calcClass_192(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Scrollbar.calcMethod_576(clazz, string, clazz2, n2, classArray2)) != null) {
                        Scrollbar.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Scrollbar.calcClass_192(969604196297267L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Scrollbar.calcMethod_577(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Scrollbar.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Scrollbar.calcClass_192(969604196297267L, 0L);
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

    private static MethodHandle calcMethodHandle_192(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == '\u00ef' || c == '\u00c3' || c == '\u00eb') {
                field = Scrollbar.calcField_578(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ef' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Scrollbar.calcMethod_578(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_230(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Scrollbar.calcMethodHandle_192(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_237(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Scrollbar.class, "calcObject_230", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

