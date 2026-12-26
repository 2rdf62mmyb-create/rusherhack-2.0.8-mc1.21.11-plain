/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.LanguageUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.local.LocalAccess;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VoidUtil2
implements ILog {
    private Logger logger;
    private final org.rusherhack.core.logging.Logger logger_1;
    private static final long longValue = VectorUtil.calcUtil3_2(743748535710361472L, -5726496978083653751L, MethodHandles.lookup().lookupClass()).calcLong_10(258818907563817L);
    private static final Object[] listOfObject = new Object[20];
    private static final String[] listOfString = new String[20];

    private /* synthetic */ void lambda$new$0(org.rusherhack.core.logging.Logger iLog) {
        long l = longValue ^ 0x651FEE199A61L;
        VoidUtil2 voidUtil2 = iLog2;
        ILog iLog2 = iLog;
        iLog = voidUtil2;
        ((VoidUtil2)iLog).logger = LoggerFactory.getLogger((String)((org.rusherhack.core.logging.Logger)iLog2).getName());
    }

    @Override
    public void error(String object) {
        long l = longValue ^ 0x1AD01CDAAAC9L;
        VoidUtil2 voidUtil2 = object2;
        Object object2 = object;
        object = voidUtil2;
        ((VoidUtil2)object).logger.error((String)object2);
    }

    public VoidUtil2(org.rusherhack.core.logging.Logger iLog) {
        long l = longValue ^ 0x1AC4E71FB15DL;
        VoidUtil2 voidUtil2 = iLog2;
        ILog iLog2 = iLog;
        iLog = voidUtil2;
        ((VoidUtil2)iLog).logger_1 = iLog2;
        LanguageUtil.setRunnable(() -> ((VoidUtil2)iLog).lambda$new$0((org.rusherhack.core.logging.Logger)iLog2));
    }

    @Override
    public void debug(String object) {
        long l = longValue ^ 0x39B82ECA74EBL;
        VoidUtil2 voidUtil2 = object2;
        Object object2 = object;
        object = voidUtil2;
        ((VoidUtil2)object).logger.debug((String)object2);
    }

    @Override
    public void info(String object) {
        long l = longValue ^ 0x7F2D63508A49L;
        VoidUtil2 voidUtil2 = object2;
        Object object2 = object;
        object = voidUtil2;
        ((VoidUtil2)object).logger.info((String)object2);
    }

    public ILogger getILogger() {
        long l = longValue ^ 0x3FA37EDD07DEL;
        return this.logger_1.getParent();
    }

    @Override
    public void warn(String object) {
        long l = longValue ^ 0x28F30561EA46L;
        VoidUtil2 voidUtil2 = object2;
        Object object2 = object;
        object = voidUtil2;
        ((VoidUtil2)object).logger.warn((String)object2);
    }

    static {
        VoidUtil2.doVoid_1126();
    }

    private static int calcInt_1411(long l, long l2) {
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
            case 1 -> 61;
            case 2 -> 52;
            case 3 -> 21;
            case 4 -> 19;
            case 5 -> 18;
            case 6 -> 20;
            case 7 -> 22;
            case 8 -> 4;
            case 9 -> 60;
            case 10 -> 17;
            case 11 -> 43;
            case 12 -> 58;
            case 13 -> 24;
            case 14 -> 41;
            case 15 -> 14;
            case 16 -> 34;
            case 17 -> 44;
            case 18 -> 1;
            case 19 -> 12;
            case 20 -> 37;
            case 21 -> 7;
            case 22 -> 16;
            case 23 -> 10;
            case 24 -> 35;
            case 25 -> 38;
            case 26 -> 62;
            case 27 -> 48;
            case 28 -> 5;
            case 29 -> 30;
            case 30 -> 2;
            case 31 -> 23;
            case 32 -> 63;
            case 33 -> 26;
            case 34 -> 6;
            case 35 -> 59;
            case 36 -> 13;
            case 37 -> 9;
            case 38 -> 49;
            case 39 -> 0;
            case 40 -> 8;
            case 41 -> 42;
            case 42 -> 56;
            case 43 -> 31;
            case 44 -> 40;
            case 45 -> 53;
            case 46 -> 29;
            case 47 -> 57;
            case 48 -> 39;
            case 49 -> 32;
            case 50 -> 50;
            case 51 -> 15;
            case 52 -> 28;
            case 53 -> 55;
            case 54 -> 45;
            case 55 -> 51;
            case 56 -> 54;
            case 57 -> 33;
            case 58 -> 47;
            case 59 -> 3;
            case 60 -> 25;
            case 61 -> 27;
            case 62 -> 36;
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
        VoidUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1126() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u007fG\u001f\u0005%Rc]\u001dY?Fs^VH;Nu[\f\u0005\u0458";
        objectArray[1] = "dG\u00018\u0016#m\u0001\f8) lR\u0003d";
        objectArray[2] = "H<&WqCC37\u0018\f[P4>Q";
        objectArray[3] = Void.TYPE;
        VoidUtil2.listOfString[3] = "java/lang/Void";
        objectArray[4] = "\u0010\u007f|\u0011\n\u000b\fe~M\u0010\u001f\u001cf5\\\u0014\u0017\u001aco\u0011?";
        objectArray[5] = "S\u0019#L\r\u001dX\u00162\u0003q\u0004W\u00164OO\u0014";
        objectArray[6] = "<*`GR6 0b\u001bH\"03)\nO16vk\u0006G$:6`Gl,4?b\u001b";
        objectArray[7] = "A\u00058}/T]\u001f:!5@M\u001cq02SKY3<:FG\u00198}\u0014mA\u001086/";
        objectArray[8] = "8\u0003LOX]1EAOg^0\u0016N\u0013mP4\u0005D\u0013R";
        objectArray[9] = "_!hzf\u0012T.y5\u0007\u001c_%}o";
        objectArray[10] = "j-|Uky7s*]\u0010`5~u1)z.}|I|;-l\u0012\u000b a+nb_);/\u0010";
        objectArray[11] = "^\u007fy\u000ept[$-\u0017\u000f%\r;P\r`%\r=\u0014St7\r)l\u000654\u001cG-Wa.\u001b?p\t7&`";
        objectArray[12] = "\u000f|\rnwL_rVo\f\u02b859\u000ew`JY;\u001esh5\u000f2\fnrE[;Vj\f";
        objectArray[13] = ":w`D>\u0019pr\u001f\u0425TH.,t\u001cl\u0013<jp";
        objectArray[14] = "H\u0000[2\u0002<\u0002\u0005$\u0456hh\u000f\u000f@w\u00105QYH";
        objectArray[15] = "\u0005\t#K\u00068XWuC}?UN+/D;AY#W\u0011zBHM\u0015M DJ=ADz@4";
        objectArray[16] = "\u0016L)4\u0018=K\u0012\u007f<c(U\u000b *c|T\f*>\u001b)\u0015\u000f;PYuO\t9 \r|\u0015\rG";
        objectArray[17] = "mkZ\u0002\bg6y\u001c\u0006n0<y8\u0000\u001427y`TW&*t]W\u00145h\u0005";
        objectArray[18] = "ax.\u0014\u007f\u0003:jh\u0010\u0019T0jR\u0016|V]/o\u0002tU%z.\u0001e;";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "iY\u0019G-)4\u0007OOV==\u000e\nLVh+\u0019\u001aM.=j\u001a\u000b#la0\u001c\tS8hj\u0018w";
    }

    private static Class calcClass_1010(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil2.calcInt_1411(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3030(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3031(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3032(long l, long l2) {
        int n = VoidUtil2.calcInt_1411(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil2.calcClass_1010(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil2.calcClass_1010(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil2.calcField_3030(clazz3, string2, clazz2)) != null) {
                    VoidUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil2.calcField_3031(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil2.calcClass_1010(696798918698240L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3030(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3031(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3032(long l, long l2) {
        int n = VoidUtil2.calcInt_1411(l, l2);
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
                clazz3 = VoidUtil2.calcClass_1010(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil2.calcClass_1010(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil2.calcMethod_3030(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil2.calcClass_1010(696798918698240L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil2.calcMethod_3031(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil2.calcClass_1010(696798918698240L, 0L);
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

    private static MethodHandle calcMethodHandle_1010(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'X' || c == 's' || c == 'U' || c == '\u00ed') {
                field = VoidUtil2.calcField_3032(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 's' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil2.calcMethod_3032(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1422(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil2.calcMethodHandle_1010(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1623(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil2.class, "calcObject_1422", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

