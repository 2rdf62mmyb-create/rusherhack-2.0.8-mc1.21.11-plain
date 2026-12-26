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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ColorUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public abstract class ElementBaseUtil
extends ElementBase
implements IRenderable2D {
    private int intValue;
    private final ColorUtil4 colorUtil4;
    private static final long longValue = VectorUtil.calcUtil3_2(5830927753699226504L, 963546273283164130L, MethodHandles.lookup().lookupClass()).calcLong_10(190718772663656L);
    private static final Object[] listOfObject = new Object[24];
    private static final String[] listOfString = new String[24];

    public void doIRenderer2D(IRenderer2D iRenderer2D, boolean bl, double d, int n) {
        long l = longValue ^ 0x14EE4AE54D0CL;
        int n2 = n;
        ElementBaseUtil elementBaseUtil = this;
        n2 = elementBaseUtil.intValue = ColorUtils.interpolateColor(elementBaseUtil.intValue, n2, 0.3f);
        boolean bl2 = ColorUtil4.isEnabled_2009();
        if (!bl2) {
            if (bl) {
                iRenderer2D.drawRoundedRectangle(0.0, 0.0, elementBaseUtil.getWidth(), elementBaseUtil.getHeight(), d, n2);
                return;
            }
            iRenderer2D.drawRectangle(0.0, 0.0, elementBaseUtil.getWidth(), elementBaseUtil.getHeight(), n2);
        }
    }

    public abstract void method();

    @Override
    public IFontRenderer getFontRenderer() {
        long l = longValue ^ 0xC07E3536AE5L;
        return this.colorUtil4.getFontRenderer();
    }

    @Override
    public IRenderer2D getRenderer() {
        long l = longValue ^ 0x35CF475574FBL;
        return this.colorUtil4.getRenderer();
    }

    public ElementBaseUtil(ColorUtil4 elementBase) {
        long l = longValue ^ 0x3F7C8D6227A9L;
        ElementBaseUtil elementBaseUtil = elementBase2;
        ElementBase elementBase2 = elementBase;
        ElementBase elementBase3 = elementBase = elementBaseUtil;
        ((ElementBaseUtil)elementBase3).intValue = 3 >> 1;
        ((ElementBaseUtil)elementBase3).colorUtil4 = elementBase2;
    }

    public boolean isEnabled_3() {
        return (2 & 5) != 0;
    }

    static {
        ElementBaseUtil.doVoid_394();
    }

    private static IdentifierException calcclass_151_185(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_418(long l, long l2) {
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
            case 1 -> 63;
            case 2 -> 32;
            case 3 -> 61;
            case 4 -> 62;
            case 5 -> 14;
            case 6 -> 37;
            case 7 -> 11;
            case 8 -> 33;
            case 9 -> 7;
            case 10 -> 38;
            case 11 -> 0;
            case 12 -> 60;
            case 13 -> 28;
            case 14 -> 16;
            case 15 -> 46;
            case 16 -> 50;
            case 17 -> 39;
            case 18 -> 4;
            case 19 -> 22;
            case 20 -> 53;
            case 21 -> 27;
            case 22 -> 40;
            case 23 -> 36;
            case 24 -> 10;
            case 25 -> 49;
            case 26 -> 1;
            case 27 -> 30;
            case 28 -> 52;
            case 29 -> 29;
            case 30 -> 45;
            case 31 -> 12;
            case 32 -> 44;
            case 33 -> 2;
            case 34 -> 59;
            case 35 -> 42;
            case 36 -> 26;
            case 37 -> 41;
            case 38 -> 43;
            case 39 -> 35;
            case 40 -> 54;
            case 41 -> 19;
            case 42 -> 31;
            case 43 -> 47;
            case 44 -> 34;
            case 45 -> 15;
            case 46 -> 57;
            case 47 -> 13;
            case 48 -> 6;
            case 49 -> 20;
            case 50 -> 23;
            case 51 -> 51;
            case 52 -> 5;
            case 53 -> 3;
            case 54 -> 48;
            case 55 -> 17;
            case 56 -> 25;
            case 57 -> 18;
            case 58 -> 24;
            case 59 -> 56;
            case 60 -> 9;
            case 61 -> 8;
            case 62 -> 55;
            default -> 58;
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
        ElementBaseUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_394() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "MIXT0TQSZ\b*@AP\u0011\u0019.HGUKT#QK\u0015M\u001f,EGI\u00113\u0010DL_Z\b#CN^\r>";
        objectArray[1] = "Rf<)i$N|>us0^\u007fudw8Xz/)z!T:)bu5XfuNI4Sp>u~#\u000fP";
        objectArray[2] = ".\u000f%\u0001Z\"2\u0015']@6\"\u0016lLD>$\u00136\u0001A:1\u0011l\u00dc";
        objectArray[3] = "\u000eX!\t]H\u0012B#UG\\\u0002AhDCT\u0004D2\tFP\u0011Fh\u0498";
        objectArray[4] = "\u0005g\u0016\u000b\n\u001a\u0019}\u0014W\u0010\u000e\t~_F\u0014\u0006\u000f{\u0005\u000b\u0019\u001f\u0003;\u0003@\u0016\u000b\u000fg_C\u0017\u0001\u001e;8c\u0017\u0001\u001eG\u0014K\u001c\n\u0018p\u0003";
        objectArray[5] = Integer.TYPE;
        ElementBaseUtil.listOfString[5] = "java/lang/Integer";
        objectArray[6] = Double.TYPE;
        ElementBaseUtil.listOfString[6] = "java/lang/Double";
        objectArray[7] = Void.TYPE;
        ElementBaseUtil.listOfString[7] = "java/lang/Void";
        objectArray[8] = "\u0005.\u0018O\u0015e\u00194\u001a\u0013\u000fq\t7Q\u0002\bb\u000fr\n\u0015\u000e|\u0019r<\u000e\u000b\u007f\u0018\t\u000b\b\u000bc";
        objectArray[9] = "\u001c?S\u0015@;\u001c?DIL4\u0006tDWL!\u0001\u0005\u0016\u000e\u001c";
        objectArray[10] = ",!\u001816B0;\u001am,V 8Q|(^&=\u000b1%G*}\nvjr/6\u0012z*C\u00012\fz";
        objectArray[11] = Boolean.TYPE;
        ElementBaseUtil.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = "ppkGwc{\u007fz\b\u0016mpt~R";
        objectArray[13] = "#*\u0004^M%2xRo\u001956@V\t\u001a50wAoOb#$K\u0014\u0007?;x;";
        objectArray[14] = "-l\u001cW\u0019n<>JfM~8\u0012D\u0000^I):O\u000bX~>\\\u0018_H~(7S\u001dCxD";
        objectArray[15] = "\u0006zx\u0012=H\u000e'&\r\u0006\u0417?'\"\u0018lWBp~Rd";
        objectArray[16] = "\u001eO^I\u0017\u0017V\u0012F\u0015g\u0000]\u001cH-\u0000\u0011A\u0019Z\u001b=\u0001L\t^\u0011\b\bJu\u000b\u0013\u0006\u0002B\u0017QL\u0006\u0005'IS\u0016\t\tE\u0013\f\u0016\u000el\u001b\u0011V\u0019\u0002\u000eANV\u001egPC\u0014Y\u0012\u0005\n\u001c\u0014^w[\bF\u001bR\u0015\u0001WF\u001c7K\\\u001cM\rJ\u001c\u0000VEu\nM\u0016\u000fH\u000e\u0006\u0005[\u0010'";
        objectArray[17] = "yh#qj\u0001q5}nQ\f@7-d>\t\"`-g)f~f-d>\u0004)f.sQ";
        objectArray[18] = "8Xiftip\u0005q:\u0004~{\u000b\u007f\u0002iy}\u000bf7`\u007f\u0001^d9jwc\u0004;9m\u0012=\u0006a6apgYa1\u0004.e\u0003n=ft:\u0003iX8v`\fe:b)`\u000b\u0000d?bk\u001a}3c(cb=buqn\u00191*8n\u0001";
        objectArray[19] = "od=T*r9n=\u001e\u0016{=r\u000eNzh0\u000emKwz5l7\u0014w}P";
        objectArray[20] = "E\\p\u0016\u0018AM\u0001.\t#\u04c4|\u0007z\u0001M\u001e\u0002_vP_";
        objectArray[21] = "\tt\r\t\u0004<Qx\\\u001b<\u02233/]VY{Z'\u000b\bBB";
        objectArray[22] = "a\u0011d\fq?n\u0015%N\u0016$9Wq\u0004n\";B`\u0013]\";Lf~*~/Ad\u0003}\"eI\u001cB-55Sa\u0015q\u007f=+ \u001aw+:IzEw,_\u0017'\u000e|=\"@{DtE";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "ZP\u0000cwQ\fZ\u0000)KX\bF,u*X\u0005Fl$/V\u000b_\u000e~pV\f:";
    }

    private static Class calcClass_351(long l, long l2) {
        Class<?> clazz = null;
        int n = ElementBaseUtil.calcInt_418(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ElementBaseUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1053(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1054(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1055(long l, long l2) {
        int n = ElementBaseUtil.calcInt_418(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ElementBaseUtil.calcClass_351(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ElementBaseUtil.calcClass_351(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ElementBaseUtil.calcField_1053(clazz3, string2, clazz2)) != null) {
                    ElementBaseUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ElementBaseUtil.calcField_1054(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ElementBaseUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ElementBaseUtil.calcClass_351(876490166923802L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1053(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1054(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1055(long l, long l2) {
        int n = ElementBaseUtil.calcInt_418(l, l2);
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
                clazz3 = ElementBaseUtil.calcClass_351(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ElementBaseUtil.calcClass_351(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ElementBaseUtil.calcMethod_1053(clazz, string, clazz2, n2, classArray2)) != null) {
                        ElementBaseUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ElementBaseUtil.calcClass_351(876490166923802L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ElementBaseUtil.calcMethod_1054(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ElementBaseUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ElementBaseUtil.calcClass_351(876490166923802L, 0L);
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

    private static MethodHandle calcMethodHandle_351(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f9' || c == '\u00b5' || c == 'p' || c == '\u00e7') {
                field = ElementBaseUtil.calcField_1055(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00b5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ElementBaseUtil.calcMethod_1055(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_439(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ElementBaseUtil.calcMethodHandle_351(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_470(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ElementBaseUtil.class, "calcObject_439", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

