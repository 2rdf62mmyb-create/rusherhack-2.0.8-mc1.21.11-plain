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
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.HolderUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class StringBufferUtil2
implements IInteractions {
    public static final StringBufferUtil2 CONST_4175;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    static {
        longValue = VectorUtil.calcUtil3_2(3338087513149718179L, 4061866874608398398L, MethodHandles.lookup().lookupClass()).calcLong_10(195404198654271L);
        listOfObject = new Object[14];
        listOfString = new String[14];
        StringBufferUtil2.doVoid_1117();
        CONST_4175 = new StringBufferUtil2();
    }

    @Override
    @Nullable
    public BlockHitResult getBlockHitResult(BlockPos class_23382, boolean bl, boolean bl2, double d) {
        long l = longValue ^ 0x44E2EDD56578L;
        boolean bl3 = bl2;
        StringBufferUtil2 stringBufferUtil2 = this;
        double d2 = d;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        BlockPos class_23383 = class_23382;
        return HolderUtil.calcclass_3965_7(class_23383, bl5, bl4, d2);
    }

    @Override
    public boolean useBlock(BlockPos class_23382, InteractionHand class_12682, boolean bl, boolean bl2) {
        long l = longValue ^ 0x61C7EE7D7ACL;
        boolean bl3 = bl2;
        StringBufferUtil2 stringBufferUtil2 = this;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        InteractionHand class_12683 = class_12682;
        BlockPos class_23383 = class_23382;
        return HolderUtil.calcBool_160(class_23383, class_12683, bl5, bl4);
    }

    @Override
    @Nullable
    public BlockHitResult getBlockPlaceHitResult(BlockPos class_23382, boolean bl, boolean bl2, double d) {
        long l = longValue ^ 0x78E926E9F586L;
        boolean bl3 = bl2;
        StringBufferUtil2 stringBufferUtil2 = this;
        double d2 = d;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        BlockPos class_23383 = class_23382;
        return HolderUtil.calcclass_3965_11(class_23383, bl5, bl4, d2);
    }

    private StringBufferUtil2() {
    }

    @Override
    public boolean placeBlock(BlockPos class_23382, InteractionHand class_12682, boolean bl) {
        long l = longValue ^ 0x730CA1A3E5D8L;
        boolean bl2 = bl;
        StringBufferUtil2 stringBufferUtil2 = this;
        boolean bl3 = bl2;
        boolean bl4 = 3 & 5;
        InteractionHand class_12683 = class_12682;
        BlockPos class_23383 = class_23382;
        return HolderUtil.calcBool_166(class_23383, class_12683, bl4, bl3);
    }

    @Override
    public boolean useEntity(Entity class_12972, InteractionHand object) {
        long l = longValue ^ 0x583BA69B94C4L;
        StringBufferUtil2 stringBufferUtil2 = stringBufferUtil22;
        StringBufferUtil2 stringBufferUtil22 = object;
        object = stringBufferUtil2;
        StringBufferUtil2 stringBufferUtil23 = stringBufferUtil22;
        Entity class_12973 = class_12972;
        return HolderUtil.calcBool_167(class_12973, (InteractionHand)stringBufferUtil23);
    }

    @Override
    public boolean useBlock(BlockHitResult class_39652, InteractionHand class_12682, boolean bl) {
        long l = longValue ^ 0x6EC005A44CD2L;
        boolean bl2 = bl;
        StringBufferUtil2 stringBufferUtil2 = this;
        boolean bl3 = bl2;
        InteractionHand class_12683 = class_12682;
        BlockHitResult class_39653 = class_39652;
        return HolderUtil.calcBool_163(class_39653, class_12683, bl3);
    }

    private static int calcInt_1400(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 54;
            case 2 -> 43;
            case 3 -> 2;
            case 4 -> 59;
            case 5 -> 63;
            case 6 -> 46;
            case 7 -> 56;
            case 8 -> 45;
            case 9 -> 11;
            case 10 -> 38;
            case 11 -> 30;
            case 12 -> 29;
            case 13 -> 14;
            case 14 -> 26;
            case 15 -> 52;
            case 16 -> 35;
            case 17 -> 17;
            case 18 -> 24;
            case 19 -> 58;
            case 20 -> 57;
            case 21 -> 37;
            case 22 -> 51;
            case 23 -> 4;
            case 24 -> 23;
            case 25 -> 7;
            case 26 -> 8;
            case 27 -> 31;
            case 28 -> 32;
            case 29 -> 3;
            case 30 -> 60;
            case 31 -> 12;
            case 32 -> 44;
            case 33 -> 34;
            case 34 -> 6;
            case 35 -> 21;
            case 36 -> 40;
            case 37 -> 53;
            case 38 -> 25;
            case 39 -> 55;
            case 40 -> 42;
            case 41 -> 15;
            case 42 -> 16;
            case 43 -> 22;
            case 44 -> 41;
            case 45 -> 62;
            case 46 -> 27;
            case 47 -> 9;
            case 48 -> 61;
            case 49 -> 39;
            case 50 -> 18;
            case 51 -> 47;
            case 52 -> 1;
            case 53 -> 19;
            case 54 -> 33;
            case 55 -> 10;
            case 56 -> 50;
            case 57 -> 5;
            case 58 -> 36;
            case 59 -> 0;
            case 60 -> 28;
            case 61 -> 49;
            case 62 -> 13;
            default -> 20;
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
        StringBufferUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1117() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001c\u000e\rO!a\u0000\u0014\u000f\u0013;u\u0010\u0017D\u0002?}\u0016\u0012\u001eO\u0099";
        objectArray[1] = "\u0014~K#1{\u0014~\\\u007f=t\u000e5\\a=a\tD\r>o*";
        objectArray[2] = "c:\\\u0005d}c:KYhryqKGhg~\u0000\u0019\u0019?,";
        objectArray[3] = Boolean.TYPE;
        StringBufferUtil2.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "\u0010Y^ALf\u0010YI\u001d@i\n\u0012I\u0003@|\rc\u001b]\u00188";
        objectArray[5] = Double.TYPE;
        StringBufferUtil2.listOfString[5] = "java/lang/Double";
        objectArray[6] = "e~\u000fRi\u001fe~\u0018\u000ee\u0010\u007f5\u0018\u0010e\u0005xDHE2C";
        objectArray[7] = "r%D\u007f4ty*U0Uzr!Qj";
        objectArray[8] = "\u0006\tS=[SM\u000bHE\u02637\u000f]O!\u0012N\u000b\u001cFx*\r\bUX$L\rD]VE\u0010\t\u0007\u0016K#\u0010E\u000f\u0018*y\u0016U\\^IyCG\td\u0016,SZ\f\u001dV:LY6";
        objectArray[9] = "\u0011C0\u0012bfZA+j\u0440\u0002\u001a\u001fx\u0016jfLI#\u001a\u0013;]Sx\u0010/~L\u0015.j)<\u0010\\(\f)p\u0018RI";
        objectArray[10] = "\b\u0015p\u00007wC\u0017kx\u042b\u0013\u0001Al\u001c~j\u0005\u0000eEF)\u0006I{\u0019 )JAux|-\t\nh\u001e|a\u0001\u0004\tDzqRBjD/c\u0007x5\u0011?~\u0002\u0001u\u0007 }8";
        objectArray[11] = "z\t5\u0012-51\u000b.j\u0134Qs])\u000ed(w\u001c W\\h6\u0019}\u0010`-'_+jfo{\u0016-\ff#s\u0018LPb`8\u0005*P.h6dvTm#+\u0002v\u0018e-J";
        objectArray[12] = "P\u007f\u0000\u0014P3\u001b}\u001bl\u0244WY+\u001c\b\u0019.]j\u0015Q!n\u001coH\u0016\u001d+\r)\u001el\u001biQ`\u0018\n\u001b%YnyV\u001ff\u0012s\u001fVSn\u001c\u0012CR\u0010%\u0001tC\u001e\u0018+`";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "\u0006\u001d[u;\u000eM\u001f@\r\u010cj\n\u0019[`p\u0013J\u000fDcJSJ\r\u0013wv\u0016[KE\rpT\u0007\u0002Ckp\u0018\u000f\f\"7t[D\u0011D78SJp";
    }

    private static Class calcClass_1001(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil2.calcInt_1400(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3003(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3004(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3005(long l, long l2) {
        int n = StringBufferUtil2.calcInt_1400(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil2.calcClass_1001(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil2.calcClass_1001(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil2.calcField_3003(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil2.calcField_3004(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil2.calcClass_1001(495502289726421L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3003(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3004(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3005(long l, long l2) {
        int n = StringBufferUtil2.calcInt_1400(l, l2);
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
                clazz3 = StringBufferUtil2.calcClass_1001(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil2.calcClass_1001(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil2.calcMethod_3003(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil2.calcClass_1001(495502289726421L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil2.calcMethod_3004(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil2.calcClass_1001(495502289726421L, 0L);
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

    private static MethodHandle calcMethodHandle_1001(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == 'C' || c == '\u00dd' || c == 'B') {
                field = StringBufferUtil2.calcField_3005(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'C' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil2.calcMethod_3005(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1411(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil2.calcMethodHandle_1001(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1611(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil2.class, "calcObject_1411", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

