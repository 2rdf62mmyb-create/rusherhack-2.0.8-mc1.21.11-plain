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
import java.util.function.Predicate;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.InputUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public abstract class VoidUtil8
implements ClientTooltipComponent,
TooltipComponent {
    private ItemStack ItemStack;
    private final Predicate<ItemStack> predicate;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public abstract void method(GuiGraphics var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9);

    public VoidUtil8(Predicate<ItemStack> object) {
        long l = longValue ^ 0x11202C736A35L;
        VoidUtil8 voidUtil8 = object2;
        Object object2 = object;
        Object object3 = object = voidUtil8;
        object3();
        ItemStack class_17992 = net.minecraft.world.item.ItemStack.EMPTY;
        Object object4 = object3;
        ((VoidUtil8)object4).ItemStack = class_17992;
        ((VoidUtil8)object3).predicate = object2;
    }

    public boolean calcBool_103(ItemStack object) {
        long l = longValue ^ 0x1D28FBA515DBL;
        int n = VoidUtil8.getInt_78();
        VoidUtil8 voidUtil8 = voidUtil82;
        VoidUtil8 voidUtil82 = object;
        object = voidUtil8;
        boolean bl = object.predicate.test((ItemStack)voidUtil82);
        if (n == 0) {
            if (bl) {
                VoidUtil8 voidUtil83 = voidUtil82;
                Object object2 = object;
                ((VoidUtil8)object2).ItemStack = voidUtil83;
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public ItemStack getclass_1799() {
        long l = longValue ^ 0x68D573D2F04DL;
        VoidUtil8 voidUtil8 = this;
        return voidUtil8.ItemStack;
    }

    public void method_32666(Font PackMetadataSection, int n, int n2, int n3, int n4, GuiGraphics object) {
        long l = longValue ^ 0x55A91F3C73EDL;
        VoidUtil8 voidUtil8 = voidUtil82;
        VoidUtil8 voidUtil82 = object;
        object = voidUtil8;
        PackMetadataSection = voidUtil82.method_51448();
        double d = InputUtils.getMouseX();
        double d2 = InputUtils.getMouseY();
        ((VoidUtil8)object).method((GuiGraphics)voidUtil82, (Matrix3x2fStack)PackMetadataSection, n, n2, d, d2);
    }

    public Predicate<ItemStack> getPredicate() {
        long l = longValue ^ 0x32C989476B98L;
        return this.predicate;
    }

    public float method() {
        return 1.0f;
    }

    public static void setInt_27(int n) {
        intValue = n;
    }

    public static int getInt_78() {
        return intValue;
    }

    public static int getInt_79() {
        int n = VoidUtil8.getInt_78();
        if (n == 0) {
            return 29;
        }
        return 0;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(3027189845205372956L, 8039216003043897421L, MethodHandles.lookup().lookupClass()).calcLong_10(69725368274209L);
        long l = longValue ^ 0xA3E85F41CF2L;
        listOfObject = new Object[24];
        listOfString = new String[24];
        VoidUtil8.doVoid_752();
        if (VoidUtil8.getInt_79() == 0) {
            VoidUtil8.setInt_27(2);
        }
    }

    private static IdentifierException calcclass_151_356(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_913(long l, long l2) {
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
            case 1 -> 55;
            case 2 -> 40;
            case 3 -> 56;
            case 4 -> 34;
            case 5 -> 37;
            case 6 -> 1;
            case 7 -> 29;
            case 8 -> 4;
            case 9 -> 12;
            case 10 -> 54;
            case 11 -> 42;
            case 12 -> 53;
            case 13 -> 59;
            case 14 -> 52;
            case 15 -> 27;
            case 16 -> 7;
            case 17 -> 58;
            case 18 -> 41;
            case 19 -> 51;
            case 20 -> 61;
            case 21 -> 18;
            case 22 -> 19;
            case 23 -> 25;
            case 24 -> 43;
            case 25 -> 44;
            case 26 -> 16;
            case 27 -> 32;
            case 28 -> 45;
            case 29 -> 3;
            case 30 -> 35;
            case 31 -> 30;
            case 32 -> 10;
            case 33 -> 48;
            case 34 -> 17;
            case 35 -> 57;
            case 36 -> 31;
            case 37 -> 63;
            case 38 -> 38;
            case 39 -> 8;
            case 40 -> 13;
            case 41 -> 20;
            case 42 -> 2;
            case 43 -> 46;
            case 44 -> 60;
            case 45 -> 21;
            case 46 -> 26;
            case 47 -> 36;
            case 48 -> 15;
            case 49 -> 11;
            case 50 -> 33;
            case 51 -> 39;
            case 52 -> 49;
            case 53 -> 50;
            case 54 -> 28;
            case 55 -> 22;
            case 56 -> 47;
            case 57 -> 14;
            case 58 -> 0;
            case 59 -> 6;
            case 60 -> 62;
            case 61 -> 5;
            case 62 -> 24;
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
        VoidUtil8.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_752() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001a}\f)ua\u0006g\u000euou\u0016dEdk}\u0010a\u001f)ny\u0005cE\u037b";
        objectArray[1] = Integer.TYPE;
        VoidUtil8.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Void.TYPE;
        VoidUtil8.listOfString[2] = "java/lang/Void";
        objectArray[3] = "n'\u001d552p/\u0007z}2j%\u001f=t)*\u0016\u00191\u007f.g'\u001f1";
        objectArray[4] = "\u0003\\+\u0012\u001b\u0019\u0003\\<N\u0017\u0016\u0019\u0017<P\u0017\u0003\u001efn\u000bOI";
        objectArray[5] = "H\u0001]LU?H\u0001J\u0010Y0RJJ\u000eY%U;\u001aQ\n";
        objectArray[6] = "jMPI\u0016{hS\u0019*\u001d`wVOT\u0004&clC\u0006\u001f\u007f";
        objectArray[7] = Double.TYPE;
        VoidUtil8.listOfString[7] = "java/lang/Double";
        objectArray[8] = "5\u00111v$0)\u000b3*>$9\bx;:,?\r\"v753M#,?))M\u001f6&0.6\"1:6";
        objectArray[9] = "F~eO\u001c_F~r\u0013\u0010P\\5r\r\u0010E[D T@";
        objectArray[10] = "FAkD\u000eHMNz\u000boFFE~Q";
        objectArray[11] = Boolean.TYPE;
        VoidUtil8.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = "X\u0003\u001eC#\u000bX\n\u0007~\u03ccvI@\u0004\u0013sM\fJ\u0017~ \u0012OV\u001eGe\u001dI\u0003x";
        objectArray[13] = "6\u00017-;m6\b.\u0010\u056d\u0010g\u00011kj !\\3l\u0001,j\u0001#kgu\"X!\u0010=akA)(:{4\u0003Q,p \"@i+j\u007f`8ma1i#\u0000j{n+[\u0004  xhc\u0003:\u007f:\u0010b\\+|g)'S-)\u0001";
        objectArray[14] = "\u0015sZ \u0010f\u0015zC\u001d\u04ca\u001bB)\u0007bX!H/U ";
        objectArray[15] = "g6.\u001c,\u0006g?7!\u04db{vu4L|@3\u007f'!";
        objectArray[16] = "n\u0014\u001f6\u0003\u0004)@Bcq\u00074C\u001bc&Ym\u0015@\u000fJS5\u0017\rb\r\u0007hB";
        objectArray[17] = "`K\u001d,\"U&\u0016\u001f+I\u00001\u000e\u001d0%2aKAkye`CD%2\u00039\u000b\u001d'I";
        objectArray[18] = "l\nz\u0014~,f\f(V\fj;\u0012=k3.j\u0006z\u001a|k*\u0016A[5tg\u000e\"\u000e||5i";
        objectArray[19] = "@+\u0005\u0001J\u000e@\"\u001c<\u001bs\u0013u\u0019[O\t\u0011c\u0013\u0006pMJh\u0004\u0003\nO\\bY<";
        objectArray[20] = "8t@t\u0007\u001aylA\"d\u001bhsz(\u0019\u000fh^?s\u0015D|w\u0007t\u000f\u001b>\u000f";
        objectArray[21] = "\\_Bb\u0005\u0019\\V[_\u01efdM\u001cX2U_\b\u0016K_";
        objectArray[22] = "$\u001b0\u0002(\u0013$\u0012)?\u0475nr\u00186\u0006`\u00035LkS";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "\u001bl\u0012G^,Zt\u0013\u0011=-Kk(\u001b@9KGm@Lr_oUGV-\u001d\u0017";
    }

    private static Class calcClass_667(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil8.calcInt_913(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil8.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2001(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2002(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2003(long l, long l2) {
        int n = VoidUtil8.calcInt_913(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil8.calcClass_667(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil8.calcClass_667(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil8.calcField_2001(clazz3, string2, clazz2)) != null) {
                    VoidUtil8.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil8.calcField_2002(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil8.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil8.calcClass_667(711268221937748L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2001(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2002(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2003(long l, long l2) {
        int n = VoidUtil8.calcInt_913(l, l2);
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
                clazz3 = VoidUtil8.calcClass_667(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil8.calcClass_667(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil8.calcMethod_2001(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil8.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil8.calcClass_667(711268221937748L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil8.calcMethod_2002(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil8.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil8.calcClass_667(711268221937748L, 0L);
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

    private static MethodHandle calcMethodHandle_667(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == 'A' || c == 'B' || c == 'X') {
                field = VoidUtil8.calcField_2003(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil8.calcMethod_2003(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fa' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'S' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_914(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil8.calcMethodHandle_667(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1035(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil8.class, "calcObject_914", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

