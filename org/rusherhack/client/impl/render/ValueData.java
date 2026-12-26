/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.DynamicUniformStorage;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.VertexConsumerStringData;
import org.rusherhack.local.LocalAccess;

public final class ValueData
extends Record
implements DynamicUniformStorage.class_11281 {
    private final boolean boolValue;
    private final float floatValue;
    private final float floatValue_1;
    private final boolean boolValue_1;
    private final boolean boolValue_2;
    private final float floatValue_2;
    private final float floatValue_3;
    private final float floatValue_4;
    private final boolean boolValue_3;
    private final int intValue;
    private final int intValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-1726149201901478763L, 7683991086050298053L, MethodHandles.lookup().lookupClass()).calcLong_10(107522234108118L);
    private static final Object[] listOfObject = new Object[27];
    private static final String[] listOfString = new String[27];

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ValueData.class, "\u0449;\u017a;\u00f6;\u0276;\u0230;\u0443;\u0245;\u0167;\u03e4;\u0293;\u0532", "floatValue_2", "floatValue_1", "boolValue_1", "floatValue", "intValue", "boolValue_2", "intValue_1", "boolValue", "boolValue_3", "floatValue_3", "floatValue_4"}, this);
    }

    public float getFloat_17() {
        long l = longValue ^ 0x204316ED16EFL;
        return this.floatValue;
    }

    public float getFloat_18() {
        long l = longValue ^ 0x68FD050348F4L;
        return this.floatValue_3;
    }

    public int getInt_38() {
        long l = longValue ^ 0x7FE56715823L;
        return this.intValue;
    }

    public void method_71104(ByteBuffer object) {
        Object object2;
        long l = longValue ^ 0x433A6260432L;
        String string = VertexConsumerStringData.getString();
        ValueData valueData = object2;
        object2 = object;
        Object object3 = object = valueData;
        Std140Builder std140Builder = Std140Builder.intoBuffer((ByteBuffer)object2).putVec2(((ValueData)object3).floatValue_2, ((ValueData)object3).floatValue_1);
        int n = ((ValueData)object).boolValue_1;
        if (string != null) {
            n = n != 0 ? 2 ^ 3 : 0;
        }
        Std140Builder std140Builder2 = std140Builder.putInt(n).putFloat(((ValueData)object).floatValue).putInt(((ValueData)object).intValue);
        int n2 = ((ValueData)object).boolValue_2;
        if (string != null) {
            n2 = n2 != 0 ? 3 >> 1 : 0;
        }
        Std140Builder std140Builder3 = std140Builder2.putInt(n2).putInt(((ValueData)object).intValue_1);
        int n3 = ((ValueData)object).boolValue;
        if (string != null) {
            n3 = n3 != 0 ? 5 >> 2 : 0;
        }
        Std140Builder std140Builder4 = std140Builder3.putInt(n3);
        int n4 = ((ValueData)object).boolValue_3;
        if (string != null) {
            n4 = n4 != 0 ? 5 >> 2 : 0;
        }
        std140Builder4.putInt(n4).putFloat(((ValueData)object).floatValue_3).putFloat(((ValueData)object).floatValue_4);
    }

    public float getFloat_19() {
        long l = longValue ^ 0x2B96E77BBFD5L;
        return this.floatValue_1;
    }

    public float getFloat_20() {
        long l = longValue ^ 0x78FC791E20L;
        return this.floatValue_2;
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ValueData.class, "\u0449;\u017a;\u00f6;\u0276;\u0230;\u0443;\u0245;\u0167;\u03e4;\u0293;\u0532", "floatValue_2", "floatValue_1", "boolValue_1", "floatValue", "intValue", "boolValue_2", "intValue_1", "boolValue", "boolValue_3", "floatValue_3", "floatValue_4"}, this);
    }

    public boolean isEnabled_507() {
        long l = longValue ^ 0x5524033F22B6L;
        return this.boolValue_2;
    }

    public boolean isEnabled_508() {
        long l = longValue ^ 0x6919ECC7FA1AL;
        return this.boolValue;
    }

    public boolean isEnabled_509() {
        long l = longValue ^ 0x333F70349EC1L;
        return this.boolValue_3;
    }

    @Override
    public final boolean equals(Object object) {
        ValueData valueData = object2;
        Object object2 = object;
        object = valueData;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ValueData.class, "\u0449;\u017a;\u00f6;\u0276;\u0230;\u0443;\u0245;\u0167;\u03e4;\u0293;\u0532", "floatValue_2", "floatValue_1", "boolValue_1", "floatValue", "intValue", "boolValue_2", "intValue_1", "boolValue", "boolValue_3", "floatValue_3", "floatValue_4"}, object, object2);
    }

    public float getFloat_21() {
        long l = longValue ^ 0x1056F79BE355L;
        return this.floatValue_4;
    }

    public boolean isEnabled_511() {
        long l = longValue ^ 0xF4CA8688F7CL;
        return this.boolValue_1;
    }

    public int getInt_39() {
        long l = longValue ^ 0x731D325C4512L;
        return this.intValue_1;
    }

    private ValueData(float f, float f2, boolean bl, float f3, int n, boolean bl2, int n2, boolean bl3, boolean bl4, float f4, float f5) {
        ValueData valueData;
        float f6 = f5;
        ValueData valueData2 = valueData = this;
        ValueData valueData3 = valueData;
        ValueData valueData4 = valueData;
        ValueData valueData5 = valueData;
        ValueData valueData6 = valueData;
        valueData.floatValue_2 = f;
        valueData6.floatValue_1 = f2;
        valueData6.boolValue_1 = bl;
        valueData5.floatValue = f3;
        valueData5.intValue = n;
        valueData4.boolValue_2 = bl2;
        valueData4.intValue_1 = n2;
        valueData3.boolValue = bl3;
        valueData3.boolValue_3 = bl4;
        valueData2.floatValue_3 = f4;
        valueData2.floatValue_4 = f6;
    }

    static {
        ValueData.doVoid_316();
    }

    private static IdentifierException calcclass_151_148(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_329(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 33;
            case 2 -> 31;
            case 3 -> 53;
            case 4 -> 3;
            case 5 -> 26;
            case 6 -> 36;
            case 7 -> 4;
            case 8 -> 46;
            case 9 -> 47;
            case 10 -> 51;
            case 11 -> 20;
            case 12 -> 0;
            case 13 -> 55;
            case 14 -> 1;
            case 15 -> 8;
            case 16 -> 22;
            case 17 -> 59;
            case 18 -> 48;
            case 19 -> 6;
            case 20 -> 50;
            case 21 -> 10;
            case 22 -> 44;
            case 23 -> 38;
            case 24 -> 25;
            case 25 -> 60;
            case 26 -> 39;
            case 27 -> 52;
            case 28 -> 43;
            case 29 -> 62;
            case 30 -> 27;
            case 31 -> 13;
            case 32 -> 58;
            case 33 -> 11;
            case 34 -> 34;
            case 35 -> 32;
            case 36 -> 56;
            case 37 -> 23;
            case 38 -> 37;
            case 39 -> 7;
            case 40 -> 49;
            case 41 -> 12;
            case 42 -> 63;
            case 43 -> 19;
            case 44 -> 24;
            case 45 -> 15;
            case 46 -> 41;
            case 47 -> 17;
            case 48 -> 42;
            case 49 -> 18;
            case 50 -> 16;
            case 51 -> 61;
            case 52 -> 54;
            case 53 -> 30;
            case 54 -> 5;
            case 55 -> 35;
            case 56 -> 29;
            case 57 -> 21;
            case 58 -> 45;
            case 59 -> 40;
            case 60 -> 14;
            case 61 -> 9;
            case 62 -> 28;
            default -> 2;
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
        ValueData.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_316() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+\u001d)\u001a\tL7\u0007+F\u0013X'\u0004`W\u0017P!\u0001:\u001a\u0012T4\u0003`F\u001eW \n<\u001a\u025a";
        objectArray[1] = Float.TYPE;
        ValueData.listOfString[1] = "java/lang/Float";
        objectArray[2] = Boolean.TYPE;
        ValueData.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = Integer.TYPE;
        ValueData.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\u001a\u0003\u0019\u0011t\f\u0013\r\u001aX7\u0001\u0015\r\u000eZ*\u0007W\u000e\u0001Y\u007f\u0006\u000b\u001fZlm\u0007HXD}l\n\u0015\b\u0011M";
        objectArray[5] = ";COtP\u001b8M\u0017W\u0007\u00014`Ls\u0018\u0010#";
        objectArray[6] = "b\u001an\rP~~\u0000lQJjn\u0003'@Nbh\u0006}\rKf}\u0004'QGei\r{\r\u010b";
        objectArray[7] = "\u0001OK/sU\n@Z`\u000eM\u0019GS)";
        objectArray[8] = "<Jya_5<Jn=S:&\u0001n#S/!p<z\u0003";
        objectArray[9] = "8sk[\u0006j3|z\u0014gd8w~N";
        objectArray[10] = "CD>\nR%\u001fWhw\u0213B\u001dX7\u0014\u001b,IC4\u000b";
        objectArray[11] = "Z\fV\u007f\u0014\u0011\u0006\u001f\u0000\u0002\u0426v\u0007\u0012\u000bk\u001d\u001aYM_h";
        objectArray[12] = " 5\u0006/@H|&PR\u014b/=~]7\u0003D!q\t";
        objectArray[13] = "V}iT7U\nn?)\u02302K62LtYW9f";
        objectArray[14] = "vCw@F5*P!=\u0150R+]*TO>u\u0002~W";
        objectArray[15] = "2M'\u00006Zn^q}\u02d4=/\u0006|\u0018uV3\t(";
        objectArray[16] = "#t\r\r\u0015;\u007fg[p\u0092\\~jP\u0019\u001c0 5\u0004\u001a";
        objectArray[17] = "\";:\f\u0012\\~(lq\u0387;\u007f%g\u0018\u001bW!z3\u001b";
        objectArray[18] = "W\u0019\nQ\u0000}\u0011\u0010UF`b\u0011\u000e1Z\u000b l\u000b^\n\u0005 \u0007\u0017Q^`c]O\n\r\u000b\u007fR\u001bo\f\u000b\u007f\n\u0012\bJ\u0002 \u001dr";
        objectArray[19] = "^0%!pO\u00189z6\u0010I\u0003''\rmF\u000b6:G+R\u0001<~(}Z\u001b?@|{M\u0003;':r\u0012\u0014[";
        objectArray[20] = "\u0018#:\u001fD3D0lb\u0270TF?3\u0001\r:\u0012$0\u001e";
        objectArray[21] = "{z%fEj=szq%u=m\u0001fY\rzw/c\u0015c.l,|%6+t&`Bp\"+1\u0000";
        objectArray[22] = "F\u0019\u001a[27J\u0006\u000f_\f\u0515zK\tOc2\u0011HYIm\r";
        objectArray[23] = "`\u0011\u000b%`+<\u0002]X\u0458L}ZP=#'aU\u0004";
        objectArray[24] = "4:x\u001aC\u000fr3'\r#\u0010r-S\u0018D\u0001sQdM\u001e\r5:xBJh4:x\u001aC\u000fr3'\r#";
        objectArray[25] = "\t\u0014\u001a(~GU\u0007LUn P\u000b\u001d18]\u0000W\u001b9\u0007\u001d\b\u000f\u0018jzMT\t\u0010U";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "B\u0014\u0005R\"m\u001e\u0007S/\u0561\n__^JaaCP\n";
    }

    private static Class calcClass_286(long l, long l2) {
        Class<?> clazz = null;
        int n = ValueData.calcInt_329(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ValueData.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_858(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_859(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_860(long l, long l2) {
        int n = ValueData.calcInt_329(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ValueData.calcClass_286(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ValueData.calcClass_286(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ValueData.calcField_858(clazz3, string2, clazz2)) != null) {
                    ValueData.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ValueData.calcField_859(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ValueData.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ValueData.calcClass_286(651066743663928L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_858(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_859(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_860(long l, long l2) {
        int n = ValueData.calcInt_329(l, l2);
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
                clazz3 = ValueData.calcClass_286(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ValueData.calcClass_286(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ValueData.calcMethod_858(clazz, string, clazz2, n2, classArray2)) != null) {
                        ValueData.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ValueData.calcClass_286(651066743663928L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ValueData.calcMethod_859(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ValueData.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ValueData.calcClass_286(651066743663928L, 0L);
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

    private static MethodHandle calcMethodHandle_286(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == 'Y' || c == 'T' || c == '\u00df') {
                field = ValueData.calcField_860(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ValueData.calcMethod_860(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_352(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ValueData.calcMethodHandle_286(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_373(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ValueData.class, "calcObject_352", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

