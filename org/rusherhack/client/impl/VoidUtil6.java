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
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.ColorUtil2;
import org.rusherhack.client.impl.ElementBaseUtil2;
import org.rusherhack.client.impl.IModuleUtil;
import org.rusherhack.client.impl.StringBufferUtil22;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil10;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class VoidUtil6
extends StringBufferUtil22 {
    private ColorUtil2 colorUtil2;
    private static final long longValue = VectorUtil.calcUtil3_2(2297117606670590072L, -921159563007353151L, MethodHandles.lookup().lookupClass()).calcLong_10(220739967776076L);
    private static final Object[] listOfObject = new Object[40];
    private static final String[] listOfString = new String[40];

    @Override
    public void method() {
        block4: {
            VoidUtil6 voidUtil6;
            block3: {
                PanelHandlerBase<?> panelHandlerBase;
                block2: {
                    PanelHandlerBase<?> panelHandlerBase2;
                    long l = longValue ^ 0x6895F8A35ECL;
                    voidUtil6 = iRenderable2D;
                    int[] nArray = VoidUtil10.getIntArray_24();
                    VoidUtil6 voidUtil62 = voidUtil6;
                    voidUtil62.colorUtil2.setVisible(voidUtil62.colorUtil2.isHidden());
                    int[] nArray2 = nArray;
                    panelHandlerBase = panelHandlerBase2 = JsonConfigurationUtil.jsonConfigurationUtil.getConfigurationManager().getClickGuiHandler();
                    if (nArray2 == null) break block2;
                    if (!(panelHandlerBase instanceof IModuleUtil)) break block3;
                    panelHandlerBase = panelHandlerBase2;
                }
                IRenderable2D iRenderable2D = (IModuleUtil)panelHandlerBase;
                ((PanelHandlerBase)iRenderable2D).moveElementToTop(voidUtil6.colorUtil2);
            }
            VoidUtil6 voidUtil63 = voidUtil6;
            voidUtil63.colorUtil2.setBool_18((4 ^ 5) != 0);
            float f = (float)Globals.Minecraft.method_22683().method_4506() / 1080.0f;
            double d = (float)Globals.Minecraft.method_22683().method_4489() / (2.0f * f);
            voidUtil63.colorUtil2.setX(d / 2.0);
            voidUtil63.colorUtil2.setY(20.0);
            if (!Setting.isEnabled_2549()) break block4;
            VoidUtil10.setIntArray_23(new int[4]);
        }
    }

    @Override
    public String getString() {
        long l = longValue ^ 0x3B0342FC7F68L;
        return this.colorUtil2.getDisplayName();
    }

    public VoidUtil6(ElementBaseUtil2 elementBaseUtil2, ColorUtil2 elementBase) {
        long l = longValue ^ 0x7BA587C74109L;
        VoidUtil6 voidUtil6 = elementBase2;
        ElementBase elementBase2 = elementBase;
        ElementBase elementBase3 = elementBase = voidUtil6;
        super(elementBaseUtil2);
        ((VoidUtil6)elementBase3).colorUtil2 = null;
        ((VoidUtil6)elementBase3).colorUtil2 = elementBase2;
    }

    @Override
    public boolean isEnabled_3() {
        long l = longValue ^ 0x47A415FFA37BL;
        int[] nArray = VoidUtil10.getIntArray_24();
        boolean bl = this.colorUtil2.isHidden();
        if (nArray != null) {
            if (!bl) {
                return 3 >> 1;
            }
            bl = false;
        }
        return bl;
    }

    static {
        VoidUtil6.doVoid_675();
    }

    private static IdentifierException calcclass_151_311(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_807(long l, long l2) {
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
            case 1 -> 28;
            case 2 -> 40;
            case 3 -> 23;
            case 4 -> 0;
            case 5 -> 59;
            case 6 -> 17;
            case 7 -> 11;
            case 8 -> 38;
            case 9 -> 42;
            case 10 -> 60;
            case 11 -> 39;
            case 12 -> 46;
            case 13 -> 49;
            case 14 -> 13;
            case 15 -> 24;
            case 16 -> 7;
            case 17 -> 16;
            case 18 -> 51;
            case 19 -> 6;
            case 20 -> 8;
            case 21 -> 20;
            case 22 -> 14;
            case 23 -> 50;
            case 24 -> 25;
            case 25 -> 62;
            case 26 -> 57;
            case 27 -> 29;
            case 28 -> 32;
            case 29 -> 3;
            case 30 -> 15;
            case 31 -> 37;
            case 32 -> 45;
            case 33 -> 47;
            case 34 -> 55;
            case 35 -> 19;
            case 36 -> 9;
            case 37 -> 58;
            case 38 -> 2;
            case 39 -> 27;
            case 40 -> 4;
            case 41 -> 12;
            case 42 -> 56;
            case 43 -> 34;
            case 44 -> 26;
            case 45 -> 10;
            case 46 -> 41;
            case 47 -> 33;
            case 48 -> 52;
            case 49 -> 35;
            case 50 -> 63;
            case 51 -> 44;
            case 52 -> 1;
            case 53 -> 18;
            case 54 -> 43;
            case 55 -> 61;
            case 56 -> 22;
            case 57 -> 36;
            case 58 -> 53;
            case 59 -> 30;
            case 60 -> 31;
            case 61 -> 54;
            case 62 -> 5;
            default -> 21;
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
        VoidUtil6.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_675() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "OJ)0$\u0010SP+l>\u0004CS`}9\u0017E\u0016={\"\u0011IV)0\u0005\u0000TL'p1";
        objectArray[1] = Boolean.TYPE;
        VoidUtil6.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "k8\u000bf\u0015}k8\u001c:\u0019rqs\u001c$\u0019gv\u0002NxL%";
        objectArray[3] = Integer.TYPE;
        VoidUtil6.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "l\u0013U\u0002\\vp\tW^Fb`\n\u001cOBjf\u000fF\u0002OsjOGE\u0000sb\u000fW@\u0000Sb\u000fW@lbp\u0004";
        objectArray[5] = Void.TYPE;
        VoidUtil6.listOfString[5] = "java/lang/Void";
        objectArray[6] = "\u0005H\f\u001bg]\u0019R\u000eG}I\tQEVyA\u000fT\u001f\u001b\u044a";
        objectArray[7] = "\u000b\u0000\u0019\f\u0011m\u0017\u001a\u001bP\u000by\u0007\u0019PA\u000fq\u0001\u001c\n\f\nu\u0014\u001eP\u0482";
        objectArray[8] = "\u0001-B?[|\u001d7@cAh\r4\u000brE`\u000b1Q?@d\u001e3\u000b\u027a";
        objectArray[9] = "\"\u0000}PV+>\u001a\u007f\fL?.\u00194\u001dH7(\u001cnPM3=\u001e4\u008e";
        objectArray[10] = "y)5n~ae372duu0|#`}s5&neyf7|\u0428";
        objectArray[11] = "M9";
        objectArray[12] = "r-\u001b,?\u001fn7\u0019p%\u000b~4Ra!\u0003x1\b,,\u001atq\tkc\u001a|1\u0019nc:|1\u0019n\u0005\u000bs;\u0010g?(|,\u0019";
        objectArray[13] = "B\nU6QE^\u0010WjKQN\u0013\u001c{OYH\u0016F6B@DVGq\ruA\u001d_}MDo\u0019A}";
        objectArray[14] = Double.TYPE;
        VoidUtil6.listOfString[14] = "java/lang/Double";
        objectArray[15] = "&A\u000eE:T&A\u0019\u00196[<\n\u0019\u00076N;{IZg";
        objectArray[16] = "#a\u0006t1\u0010#a\u0011(=\u001f9*\u00116=\n>[Com";
        objectArray[17] = ":1";
        objectArray[18] = "TWY^j8HM[\u0002p,XN\u0010\u0013t$^KJ^y=R\u000by\u001cw/ZIM";
        objectArray[19] = "#)\u0010@\u001e\u001d(&\u0001\u000fc\u0005;!\bF";
        objectArray[20] = "8\u0019YZ'&3\u0016H\u0015F(8\u001dLO";
        objectArray[21] = "\u000545A+\f\u001d%+3\u054drY3>\u0003u\nXc5UL";
        objectArray[22] = "\u00060g%\u000b\u001f\u0000\u007fa{2\u001aR=l\"^(\u0003}<t2E\u0000|t!H\u0003E=jE";
        objectArray[23] = "%yqe(\u0004g\"\u007fgM\u001as4Ac6\u0000t,r\u0002t\nrx&zuZy.\u001f96Z'%ph?]tH";
        objectArray[24] = "S2`0\t\u0015\u0017-v<t\u0545ojxjNJ\u00030n!\u001az";
        objectArray[25] = "%J\u000f\u0012\u0018\u0015#\u0005\tL!\u0010qG\u0004\u0015M\" \u0006\\L!O#\u0006\u001c\u0016[\tfG\u0002r";
        objectArray[26] = ".H}jI\u001b}A\u007f!r\u026f\u0013\u0014ci\u001e\f/W3\"\u0011";
        objectArray[27] = "k?\tY>\u000e8b\fP\u0004\u01cdTmS[t\u001dng\u0019\u001b|do}R\u001bi\u000b>tUH\u0004";
        objectArray[28] = "f\u0013-\u0017H#$H#\u0015-)0^\u000f\u0011V>9K26D#0\"/\u001fU(,Y$\b_9]";
        objectArray[29] = "\u0001X`16b\tCh}ZnVZd\u0001>fTIo0\u0006lmCqLko\rCxu07\u0001F\tw!0\bIf&(7[$";
        objectArray[30] = "yXav\nH\"\u0000ms{\n%@\f\u0011\u0012K5[ kC\u0000,\u0003]*\u0000JqQ2{\tM\"<";
        objectArray[31] = "2.\u001dM\"Qiv\u0011HS\u0013n6q*:R~-\\Pk\u0019gu!\u0011(S:'N@!TiJ";
        objectArray[32] = "\u0015\u0013\u001b\u001bQh\u0001FL[0l\u0011\u0001\u001cL\\^FGB\u001b\u000b\tE\f\u0017K\tiCC\u0011\u00150";
        objectArray[33] = "K\u0019:+S\u0002\bIq$5\u01f0uA +\u0005\u0007\r@p S>N\u0003p~XQ\u001f\nw-5";
        objectArray[34] = "\u00012]5V%[$\u0016af&P1'k\u0007\"^\u0002\u0011n& [!\bb\u001cI\r1\u0005r\n \u0005*\r>f";
        objectArray[35] = "_:n\u000b^\u007f\f3l@egb2!\u000b\u0018b\u001fiz\u0018U\u000e\bhc\u0004\tsS3pIe";
        objectArray[36] = "6V\u0004\u0005\u001a+e\u000b\u0001\f %\t\u0004^\u0007P83\u000e\u0014GXA";
        objectArray[37] = "]eu?\\<Y+;47=]\u0015n>PhWtzk\u0007(";
        objectArray[38] = "vdh!k\u00062{~-\u0016\u03a1J<k-}\u0014%xt;q";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "uu!;2X7./9W\\5\u0004.0;P(Dv7;\rw<wg0[N";
    }

    private static Class calcClass_597(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil6.calcInt_807(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil6.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1791(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1792(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1793(long l, long l2) {
        int n = VoidUtil6.calcInt_807(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil6.calcClass_597(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil6.calcClass_597(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil6.calcField_1791(clazz3, string2, clazz2)) != null) {
                    VoidUtil6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil6.calcField_1792(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil6.calcClass_597(1459919426984049L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1791(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1792(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1793(long l, long l2) {
        int n = VoidUtil6.calcInt_807(l, l2);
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
                clazz3 = VoidUtil6.calcClass_597(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil6.calcClass_597(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil6.calcMethod_1791(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil6.calcClass_597(1459919426984049L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil6.calcMethod_1792(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil6.calcClass_597(1459919426984049L, 0L);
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

    private static MethodHandle calcMethodHandle_597(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == 'y' || c == 't' || c == '\u00d1') {
                field = VoidUtil6.calcField_1793(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil6.calcMethod_1793(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ef' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_807(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil6.calcMethodHandle_597(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_909(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil6.class, "calcObject_807", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

