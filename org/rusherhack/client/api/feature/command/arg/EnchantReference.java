/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command.arg;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.resources.ResourceKey;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EnchantReference
extends Record {
    private final ResourceKey<Enchantment>[] listOfclass_5321;
    private final int[] listOfInt;
    private static int[] listOfInt_1;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public ResourceKey<Enchantment>[] enchantments() {
        long l = longValue ^ 0x56FE946766L;
        return this.listOfclass_5321;
    }

    public EnchantReference(ResourceKey<Enchantment>[] class_5321Array, int[] object) {
        EnchantReference enchantReference = object2;
        Object object2 = object;
        object = enchantReference;
        object.listOfclass_5321 = class_5321Array;
        object.listOfInt = (int[])object2;
    }

    public int[] levels() {
        long l = longValue ^ 0x2244F6310758L;
        return this.listOfInt;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{EnchantReference.class, "\u0262;\u01f0", "listOfclass_5321", "listOfInt"}, this);
    }

    public static String calcString_21(String string) {
        long l = longValue ^ 0x6E18BAD4C8F4L;
        String string2 = string;
        int n = 3 >> 1;
        int n2 = string2.length();
        int n3 = n2 - (2 ^ 3);
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ 3 >> 1;
        int cfr_ignored_0 = (2 ^ 3) << 3 ^ 3 & 5;
        int n5 = n3;
        int n6 = 4 << 4 ^ n << n;
        while (n5 >= 0) {
            int n7 = n3--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n6);
            if (n3 < 0) break;
            int n8 = n3--;
            cArray[n8] = (char)(string2.charAt(n8) ^ n4);
            n5 = n3;
        }
        return new String(cArray);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{EnchantReference.class, "\u0262;\u01f0", "listOfclass_5321", "listOfInt"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        EnchantReference enchantReference = object2;
        Object object2 = object;
        object = enchantReference;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{EnchantReference.class, "\u0262;\u01f0", "listOfclass_5321", "listOfInt"}, object, object2);
    }

    public EnchantReference(ResourceKey<Enchantment> class_53212, int n) {
        long l = longValue ^ 0x31B2BCA305A1L;
        int n2 = n;
        EnchantReference enchantReference = this;
        ResourceKey[] class_5321Array = new ResourceKey[2 ^ 3];
        class_5321Array[3 & 4] = class_53212;
        int[] nArray = new int[3 & 5];
        nArray[3 ^ 3] = n2;
        enchantReference(class_5321Array, nArray);
        int n3 = BlockReference.getInt_4();
        if (n3 != 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static void setIntArray_6(int[] nArray) {
        listOfInt_1 = nArray;
    }

    public static int[] getIntArray_6() {
        return listOfInt_1;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-5415710561443350092L, 5301545247191593452L, MethodHandles.lookup().lookupClass()).calcLong_10(94727051604041L);
        long l = longValue ^ 0x51B68B139858L;
        listOfObject = new Object[24];
        listOfString = new String[24];
        EnchantReference.doVoid_67();
        if (EnchantReference.getIntArray_6() != null) {
            EnchantReference.setIntArray_6(new int[1]);
        }
    }

    private static IdentifierException calcclass_151_27(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_67(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 55;
            case 2 -> 48;
            case 3 -> 47;
            case 4 -> 4;
            case 5 -> 18;
            case 6 -> 22;
            case 7 -> 7;
            case 8 -> 51;
            case 9 -> 19;
            case 10 -> 20;
            case 11 -> 62;
            case 12 -> 1;
            case 13 -> 57;
            case 14 -> 25;
            case 15 -> 33;
            case 16 -> 34;
            case 17 -> 15;
            case 18 -> 40;
            case 19 -> 6;
            case 20 -> 39;
            case 21 -> 0;
            case 22 -> 43;
            case 23 -> 24;
            case 24 -> 14;
            case 25 -> 52;
            case 26 -> 31;
            case 27 -> 61;
            case 28 -> 10;
            case 29 -> 11;
            case 30 -> 56;
            case 31 -> 50;
            case 32 -> 8;
            case 33 -> 53;
            case 34 -> 59;
            case 35 -> 32;
            case 36 -> 27;
            case 37 -> 26;
            case 38 -> 60;
            case 39 -> 23;
            case 40 -> 13;
            case 41 -> 63;
            case 42 -> 54;
            case 43 -> 21;
            case 44 -> 37;
            case 45 -> 9;
            case 46 -> 29;
            case 47 -> 30;
            case 48 -> 28;
            case 49 -> 17;
            case 50 -> 58;
            case 51 -> 44;
            case 52 -> 45;
            case 53 -> 49;
            case 54 -> 2;
            case 55 -> 3;
            case 56 -> 41;
            case 57 -> 46;
            case 58 -> 42;
            case 59 -> 12;
            case 60 -> 16;
            case 61 -> 36;
            case 62 -> 5;
            default -> 35;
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
        EnchantReference.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_67() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "czw*/\u000f\u007f`uv5\u001boc>g1\u0013ifd*<\ne&va<\u000eyzu*>\u0015aeqj9Tmzw*\u0018\u0014o`qj)(inuv8\u0014om";
        objectArray[1] = "qe\u001c\u0010\u0016*G@\u001c\u0010\u0001vKO\u0006[\u0001hKZ\u0001*W7\u0018\u0018I";
        objectArray[2] = "V~\\#+ Jd^\u007f14Zg\u0015n6'\\\"Hh-!Pb\\#\n0MxRc>";
        objectArray[3] = Boolean.TYPE;
        EnchantReference.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "hks\u001ezStqqB`Gdr:SdObw`\u001eiVn7rUiRrkq\u001ekIjtu^l\bfks\u001eJJhz\u007fbm@bkq^kC";
        objectArray[5] = Integer.TYPE;
        EnchantReference.listOfString[5] = "java/lang/Integer";
        objectArray[6] = "m\u0007\u0010\u0018JVm\u0007\u0007DFYwL\u0007ZFLp=U\u0003\u0016";
        objectArray[7] = Void.TYPE;
        EnchantReference.listOfString[7] = "java/lang/Void";
        objectArray[8] = "Y0rn:\u000fR?c!G\u0017A8jh";
        objectArray[9] = Character.TYPE;
        EnchantReference.listOfString[9] = "java/lang/Character";
        objectArray[10] = "C(";
        objectArray[11] = "\u0013j";
        objectArray[12] = "(i";
        objectArray[13] = "$\u0004\u0006(>{/\u000b\u0017g_u$\u0000\u0013=";
        objectArray[14] = "[\u0019n\u0019Q\u0016]XvH>\u0012\u0005N~nBy^\\uJZ\u0005^Un_>G\u0000JcH]\u001f\u001dNi'";
        objectArray[15] = "xDe\u000bIM~\u0005}Z&F+\u001c`IF\"}\u0001~XB^}\beM&";
        objectArray[16] = "L~@\u000b\u0000\u001d\u000e/Ve\u0016pM.R]\u001d\u0019\brR\u0007\u007fLLo\u0016\u0007\u0016\t\u0010oLe";
        objectArray[17] = "\u0006\u0016cFMm\u0001EfB.\u01b6?N5\u001cU5\u0002\u0005uW_R\u0002NcBE8@Jb\u001b.";
        objectArray[18] = "y}x\"|u~.}&\u001f\u0391@%.xd-}nn3nJ";
        objectArray[19] = "/cJ\u0007\u001e\u0011m2\\i\u020b|`e\u0015\u000f^\u0011s1F";
        objectArray[20] = "(\u0002gV;YjSq8\u01bc4%\u00151\u0004<FgS`\u0000";
        objectArray[21] = "f\u001cM\u00060~$M[h\u02cd\u0013k\u000b\u001bT7a)MJPO";
        objectArray[22] = "iZd_C\u001d=\u0011i]{\u020fRX\u007fO\u0016\u001e.XvT\u0003z";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "/#\"#%$mr4M*I\"4tq\";`r%uZt(((&06,)qM";
    }

    private static Class calcClass_67(long l, long l2) {
        Class<?> clazz = null;
        int n = EnchantReference.calcInt_67(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EnchantReference.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_201(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_202(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_203(long l, long l2) {
        int n = EnchantReference.calcInt_67(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = EnchantReference.calcClass_67(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EnchantReference.calcClass_67(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EnchantReference.calcField_201(clazz3, string2, clazz2)) != null) {
                    EnchantReference.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EnchantReference.calcField_202(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EnchantReference.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EnchantReference.calcClass_67(927647758310463L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_201(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_202(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_203(long l, long l2) {
        int n = EnchantReference.calcInt_67(l, l2);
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
                clazz3 = EnchantReference.calcClass_67(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EnchantReference.calcClass_67(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EnchantReference.calcMethod_201(clazz, string, clazz2, n2, classArray2)) != null) {
                        EnchantReference.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EnchantReference.calcClass_67(927647758310463L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EnchantReference.calcMethod_202(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EnchantReference.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EnchantReference.calcClass_67(927647758310463L, 0L);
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

    private static MethodHandle calcMethodHandle_67(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00c1' || c == 'a' || c == '\u00c2') {
                field = EnchantReference.calcField_203(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EnchantReference.calcMethod_203(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_74(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EnchantReference.calcMethodHandle_67(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_74(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EnchantReference.class, "calcObject_74", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

