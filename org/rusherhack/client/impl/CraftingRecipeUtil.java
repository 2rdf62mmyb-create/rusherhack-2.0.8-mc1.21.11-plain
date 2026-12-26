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
import net.minecraft.IdentifierException;
import net.minecraft.advancements.Advancement;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.resources.ResourceKey;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.data.recipes.RecipeOutput;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.ExtraCraft;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.local.LocalAccess;

public final class CraftingRecipeUtil
implements RecipeOutput {
    public final /* synthetic */ ExtraCraft extraCraft;
    private static final long longValue = VectorUtil.calcUtil3_2(-6255484092500207661L, -5326489717776920502L, MethodHandles.lookup().lookupClass()).calcLong_10(11528269511132L);
    private static final Object[] listOfObject = new Object[19];
    private static final String[] listOfString = new String[19];

    public CraftingRecipeUtil(ExtraCraft object) {
        CraftingRecipeUtil craftingRecipeUtil = object2;
        Object object2 = object;
        object = craftingRecipeUtil;
        ((CraftingRecipeUtil)object).extraCraft = object2;
        object();
    }

    public void method_53819(ResourceKey<Recipe<?>> class_53212, Recipe<?> class_87862, @Nullable AdvancementHolder class_87792) {
        long l = longValue ^ 0x56F87A47BE50L;
        int n = VoidUtil8.getInt_78();
        RecipeHolder class_87863 = class_87864;
        RecipeHolder class_87864 = class_87862;
        class_87862 = class_87863;
        RecipeHolder class_87865 = class_87864;
        if (n == 0 && class_87865 instanceof CraftingRecipe) {
            CraftingRecipe cfr_ignored_0 = (CraftingRecipe)class_87864;
            class_87865 = class_87862.extraCraft.hashMap.put(class_53212.method_29177().method_12832(), new RecipeHolder(class_53212, class_87864));
        }
    }

    public Advancement.class_162 method_53818() {
        long l = longValue ^ 0x6C8198FD57BL;
        return Advancement.class_162.method_707();
    }

    public void method_62738() {
    }

    static {
        CraftingRecipeUtil.doVoid_576();
    }

    private static IdentifierException calcclass_151_266(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_675(long l, long l2) {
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
            case 1 -> 14;
            case 2 -> 19;
            case 3 -> 4;
            case 4 -> 37;
            case 5 -> 16;
            case 6 -> 61;
            case 7 -> 56;
            case 8 -> 11;
            case 9 -> 55;
            case 10 -> 27;
            case 11 -> 38;
            case 12 -> 2;
            case 13 -> 5;
            case 14 -> 39;
            case 15 -> 17;
            case 16 -> 40;
            case 17 -> 21;
            case 18 -> 54;
            case 19 -> 47;
            case 20 -> 6;
            case 21 -> 25;
            case 22 -> 49;
            case 23 -> 50;
            case 24 -> 52;
            case 25 -> 22;
            case 26 -> 18;
            case 27 -> 12;
            case 28 -> 1;
            case 29 -> 60;
            case 30 -> 41;
            case 31 -> 62;
            case 32 -> 13;
            case 33 -> 53;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 32;
            case 37 -> 63;
            case 38 -> 28;
            case 39 -> 33;
            case 40 -> 3;
            case 41 -> 15;
            case 42 -> 51;
            case 43 -> 42;
            case 44 -> 7;
            case 45 -> 45;
            case 46 -> 8;
            case 47 -> 30;
            case 48 -> 0;
            case 49 -> 57;
            case 50 -> 9;
            case 51 -> 58;
            case 52 -> 36;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 35;
            case 56 -> 31;
            case 57 -> 23;
            case 58 -> 59;
            case 59 -> 26;
            case 60 -> 34;
            case 61 -> 24;
            case 62 -> 29;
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
        CraftingRecipeUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_576() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001bJ\u001f<)M\u0007P\u001d`3Y\u0017SVq7Q\u0011V\f<2U\u0004TV\u01cc";
        objectArray[1] = "##q\u0015//##fI# 9hfW#5>\u00194\u000es";
        objectArray[2] = "C9VzP<_#T&J(O \u001f7N I%EzK$\\'\u001f\u0561";
        objectArray[3] = "\"sW9II>iUeS].j\u001etWU(oD9RQ=m\u001e\u036b";
        objectArray[4] = Integer.TYPE;
        CraftingRecipeUtil.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "(\u0015<|ZV6\u001d&3<B1\u001c\u0007|\u0004";
        objectArray[6] = "3my|\u0012-3mn \u001e\")&n>\u001e7.W?kIt";
        objectArray[7] = "\u0015Qe)h\f\u001e^tf\u0015\u0014\rY}/";
        objectArray[8] = "o5\u0003\u0001\u0018\u001bo5\u0014]\u0014\u0014u~\u0014C\u0014\u0001r\u000fB\u001cGC";
        objectArray[9] = "$}\u0015J&i/r\u0004\u0005Gg$y\u0000_";
        objectArray[10] = "L~\u0005\u0016h\nL~\u0012Jd\u0005V5\u0012Td\u0010QD@\u000e4GAw\u0010Kv<\u0013-C";
        objectArray[11] = "'1bS:ipalQ[\u018e\u001d09M$0ve7Q>";
        objectArray[12] = "?p4i\r\u0003/vo\u0012\u0014=/bkm\u001b\u0000&k`\u0012\rO:oh/\u0004F1\u0010";
        objectArray[13] = "_@`26.OF;I\u03d5\u0010\u0005\u001ad-'wRJj/";
        objectArray[14] = "1\u001d\b\u00171CjL\n\fI\u0016`\r\u0013\u0001%$4KC]ss1\u000eN\u0000x\b1\u001b\u0011ZI";
        objectArray[15] = "Z\u001d|l5#\u000eL-wG\u0194`Gwk|;\u001f\u001dr|yD";
        objectArray[16] = "F~bIyF\u001fl/\u0018\u001fO\u0016{3Ds}A6j\u001c *Gk(Rg\u001a\u001c:*I\u001f";
        objectArray[17] = "jbX\u000fL!kwM\u000b&:8z\\\u0014J\bj>\u0003s\u0019;1zV\r\u0018.$~<";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u001b<\u000ft_\u0014N2\u0013na\u0007]%u5\u000f\u0005\u001e;\u001f;\u0000\u001cZYKe\u001bAB3Ej\u0002\u0005 g\u001bq_\u001dJi\u0014h\u001b\u007f";
    }

    private static Class calcClass_509(long l, long l2) {
        Class<?> clazz = null;
        int n = CraftingRecipeUtil.calcInt_675(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CraftingRecipeUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1527(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1528(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1529(long l, long l2) {
        int n = CraftingRecipeUtil.calcInt_675(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = CraftingRecipeUtil.calcClass_509(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CraftingRecipeUtil.calcClass_509(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CraftingRecipeUtil.calcField_1527(clazz3, string2, clazz2)) != null) {
                    CraftingRecipeUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CraftingRecipeUtil.calcField_1528(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CraftingRecipeUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CraftingRecipeUtil.calcClass_509(653806449477387L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1527(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1528(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1529(long l, long l2) {
        int n = CraftingRecipeUtil.calcInt_675(l, l2);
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
                clazz3 = CraftingRecipeUtil.calcClass_509(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CraftingRecipeUtil.calcClass_509(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CraftingRecipeUtil.calcMethod_1527(clazz, string, clazz2, n2, classArray2)) != null) {
                        CraftingRecipeUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CraftingRecipeUtil.calcClass_509(653806449477387L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CraftingRecipeUtil.calcMethod_1528(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CraftingRecipeUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CraftingRecipeUtil.calcClass_509(653806449477387L, 0L);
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

    private static MethodHandle calcMethodHandle_509(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == 'z' || c == '\u00e5' || c == 'G') {
                field = CraftingRecipeUtil.calcField_1529(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CraftingRecipeUtil.calcMethod_1529(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_676(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CraftingRecipeUtil.calcMethodHandle_509(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_758(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CraftingRecipeUtil.class, "calcObject_676", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

