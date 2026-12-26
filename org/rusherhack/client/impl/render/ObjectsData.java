/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil2;
import org.rusherhack.local.LocalAccess;

public final class ObjectsData
extends Record {
    private final int intValue;
    private final int intValue_1;
    private final double doubleValue;
    private final int intValue_2;
    private final double doubleValue_1;
    private final int intValue_3;
    private final double doubleValue_2;
    private final double doubleValue_3;
    private static final ObjectsData CONST_888;
    private final double doubleValue_4;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean isEnabled_514() {
        long l = longValue ^ 0x1878A9B7449DL;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        int n = this.intValue;
        if (stringArray == null) return n != 0;
        if (n <= 0) return 0 != 0;
        n = this.intValue_2;
        if (stringArray == null) return n != 0;
        if (n <= 0) return 0 != 0;
        return (2 ^ 3) != 0;
    }

    public int getInt_40() {
        long l = longValue ^ 0x7C7DE1DA7B3FL;
        return this.intValue_2;
    }

    public double getDouble_11() {
        long l = longValue ^ 0x61178916400CL;
        return this.doubleValue_1;
    }

    public double getDouble_12() {
        long l = longValue ^ 0x40974DC909CBL;
        return this.doubleValue_3;
    }

    private ObjectsData(int n, int n2, int n3, int n4, double d, double d2, double d3, double d4, double d5) {
        ObjectsData objectsData;
        int n5 = n4;
        ObjectsData objectsData2 = objectsData = this;
        ObjectsData objectsData3 = objectsData;
        ObjectsData objectsData4 = objectsData;
        ObjectsData objectsData5 = objectsData;
        objectsData.intValue_3 = n;
        objectsData5.intValue_1 = n2;
        objectsData5.intValue = n3;
        objectsData4.intValue_2 = n5;
        objectsData4.doubleValue = d;
        objectsData3.doubleValue_1 = d2;
        objectsData3.doubleValue_4 = d3;
        objectsData2.doubleValue_3 = d4;
        objectsData2.doubleValue_2 = d5;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ObjectsData.class, "\u04ee;\u0269;\u048c;\u01fd;\u010c;\u022a;\u03d6;\u0246;\u0420", "intValue_3", "intValue_1", "intValue", "intValue_2", "doubleValue", "doubleValue_1", "doubleValue_4", "doubleValue_3", "doubleValue_2"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ObjectsData.class, "\u04ee;\u0269;\u048c;\u01fd;\u010c;\u022a;\u03d6;\u0246;\u0420", "intValue_3", "intValue_1", "intValue", "intValue_2", "doubleValue", "doubleValue_1", "doubleValue_4", "doubleValue_3", "doubleValue_2"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        ObjectsData objectsData = object2;
        Object object2 = object;
        object = objectsData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ObjectsData.class, "\u04ee;\u0269;\u048c;\u01fd;\u010c;\u022a;\u03d6;\u0246;\u0420", "intValue_3", "intValue_1", "intValue", "intValue_2", "doubleValue", "doubleValue_1", "doubleValue_4", "doubleValue_3", "doubleValue_2"}, object, object2);
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-3054515608066610899L, -8185344744819723859L, MethodHandles.lookup().lookupClass()).calcLong_10(60403702391272L);
        listOfObject = new Object[18];
        listOfString = new String[18];
        ObjectsData.doVoid_318();
        int n = 3 >> 2;
        CONST_888 = new ObjectsData(n, n, 3 ^ 3, n, 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public double getDouble_13() {
        long l = longValue ^ 0x22D1BBC30CAFL;
        return this.doubleValue;
    }

    public int getInt_41() {
        long l = longValue ^ 0x58B6721EAAE3L;
        return this.intValue_3;
    }

    public int getInt_42() {
        long l = longValue ^ 0x4F5678DC2A08L;
        return this.intValue_1;
    }

    public double getDouble_14() {
        long l = longValue ^ 0x13D277C2B0B2L;
        return this.doubleValue_2;
    }

    public double getDouble_15() {
        long l = longValue ^ 0x3A16E0CE1035L;
        return this.doubleValue_4;
    }

    public int getInt_43() {
        long l = longValue ^ 0x636E2686BBAEL;
        return this.intValue;
    }

    private static IdentifierException calcclass_151_149(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_331(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 15;
            case 2 -> 38;
            case 3 -> 0;
            case 4 -> 56;
            case 5 -> 24;
            case 6 -> 25;
            case 7 -> 54;
            case 8 -> 28;
            case 9 -> 49;
            case 10 -> 21;
            case 11 -> 37;
            case 12 -> 48;
            case 13 -> 53;
            case 14 -> 5;
            case 15 -> 19;
            case 16 -> 27;
            case 17 -> 14;
            case 18 -> 40;
            case 19 -> 31;
            case 20 -> 3;
            case 21 -> 63;
            case 22 -> 51;
            case 23 -> 50;
            case 24 -> 55;
            case 25 -> 36;
            case 26 -> 58;
            case 27 -> 34;
            case 28 -> 39;
            case 29 -> 32;
            case 30 -> 59;
            case 31 -> 45;
            case 32 -> 4;
            case 33 -> 29;
            case 34 -> 12;
            case 35 -> 57;
            case 36 -> 60;
            case 37 -> 46;
            case 38 -> 9;
            case 39 -> 61;
            case 40 -> 22;
            case 41 -> 18;
            case 42 -> 8;
            case 43 -> 43;
            case 44 -> 20;
            case 45 -> 47;
            case 46 -> 33;
            case 47 -> 35;
            case 48 -> 13;
            case 49 -> 30;
            case 50 -> 17;
            case 51 -> 52;
            case 52 -> 2;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 7;
            case 56 -> 11;
            case 57 -> 26;
            case 58 -> 1;
            case 59 -> 6;
            case 60 -> 42;
            case 61 -> 16;
            case 62 -> 41;
            default -> 23;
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
        ObjectsData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_318() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "?7=_LB#-?\u0003VV3.t\u0012R^5+._WZ )t\u0003[Y4 (_\u0201";
        objectArray[1] = Double.TYPE;
        ObjectsData.listOfString[1] = "java/lang/Double";
        objectArray[2] = "=G2@h7!]0\u001cr#1^{\rv+7[!@s/\"Y{\u001c\u007f,6P'@\u0200";
        objectArray[3] = "x\u0005Q\u0019^\u0010\r%Z\u0016O_p=I\u0011F\u0016\u0018";
        objectArray[4] = Integer.TYPE;
        ObjectsData.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "\u0007\u000e*qsX\u0007\u000e=-\u007fW\u001dE=3\u007fB\u001a4oj/";
        objectArray[6] = "K\u0000/sb\u001f@\u000f><\u0003\u0011K\u0004:f";
        objectArray[7] = "{i4\u0016BSh~;s\u0411!!31\u0013\u0000G(\u007fp\u001f";
        objectArray[8] = "\u0016\r]\u00164Q\u0005\u001aRs\u04cb#N]\r\u0014rS\n\u0006\f\u0018";
        objectArray[9] = "\\\u000b\u000b4{^O\u001c\u0004Q\u03de,\u0006Q\u000e19J\u000f\u001dO=";
        objectArray[10] = "z2d0;'\u007fsx2_\u0430Cw9:n-,,w`&U";
        objectArray[11] = "K\u0016\u000exX{X\u0001\u0001\u001d\u01d6\t\u0013F^z\u001eyW\u001d_v";
        objectArray[12] = "\\_\u0002;NWOH\r^\u04d3%\u0004\u000fR9\bU@TS5";
        objectArray[13] = "\rr^@v\u0001\u001eeQ%\u026csU\"\u000eB0\u0003\u0011y\u000fN";
        objectArray[14] = "O\fF\u001d\u001c\u000b\\\u001bIx\u0163y\u0015VC\u0018^\u001f\u001c\u001a\u0002\u0014";
        objectArray[15] = "4K\u001a\u0000Ep'\\\u0015e\u0270\u0002n\u0011\u001f\u0005\u0007dg]^\t";
        objectArray[16] = "\u0003v;^\u001bu\u0010a4;\u0242\u0007Y,>[YaP`\u007fW";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "\u0019\u001b\f\u007f2\u0011\n\f\u0003\u001a cA\u000fJywX\u0018\u0014\txIX\u0005\tP$r\u0001\u001eJQ\u001a";
    }

    private static Class calcClass_288(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectsData.calcInt_331(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectsData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_864(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_865(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_866(long l, long l2) {
        int n = ObjectsData.calcInt_331(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectsData.calcClass_288(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectsData.calcClass_288(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectsData.calcField_864(clazz3, string2, clazz2)) != null) {
                    ObjectsData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectsData.calcField_865(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectsData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectsData.calcClass_288(490520959612822L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_864(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_865(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_866(long l, long l2) {
        int n = ObjectsData.calcInt_331(l, l2);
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
                clazz3 = ObjectsData.calcClass_288(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectsData.calcClass_288(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectsData.calcMethod_864(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectsData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectsData.calcClass_288(490520959612822L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectsData.calcMethod_865(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectsData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectsData.calcClass_288(490520959612822L, 0L);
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

    private static MethodHandle calcMethodHandle_288(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == '\u00e1' || c == 'r' || c == '\u00c1') {
                field = ObjectsData.calcField_866(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectsData.calcMethod_866(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_354(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectsData.calcMethodHandle_288(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_375(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectsData.class, "calcObject_354", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

