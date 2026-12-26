/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.CipherUtil38;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil3;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class VoidUtil4
extends VoidUtil3 {
    private boolean boolValue;
    private float floatValue;
    private static final long longValue = VectorUtil.calcUtil3_2(-4174540340310129925L, -4956049148625626324L, MethodHandles.lookup().lookupClass()).calcLong_10(115656021848215L);
    private static final Object[] listOfObject = new Object[36];
    private static final String[] listOfString = new String[36];

    @Override
    public void render(RenderContext object, double d, double d2) {
        float f;
        Object object2;
        block9: {
            int n;
            int n2;
            ColorSetting colorSetting;
            boolean bl;
            block10: {
                block11: {
                    long l = longValue ^ 0x18AA9088A81CL;
                    bl = VoidUtil3.isEnabled_830();
                    VoidUtil4 voidUtil4 = object2;
                    object2 = object;
                    Object object3 = object = voidUtil4;
                    object2 = ((VoidUtil3)object3).getRenderer();
                    colorSetting = ((VoidUtil3)object3).cipherUtil38_1.colorSetting;
                    n2 = ((VoidUtil4)object3).boolValue;
                    if (!bl) break block10;
                    if (n2 == 0) break block11;
                    n2 = colorSetting.isRainbow();
                    if (!bl) break block10;
                    if (n2 != 0) {
                        ((VoidUtil4)object).boolValue = 3 & 4;
                    }
                }
                n2 = ((VoidUtil4)object).boolValue;
            }
            if (bl) {
                if (n2 != 0) {
                    float f2;
                    double d3 = ((VoidUtil3)object).cipherUtil38_1.getDouble_31();
                    double d4 = MathUtils.clamp(d - d3, 0.0, ((VoidUtil3)object).method() - 1.0);
                    ((VoidUtil4)object).floatValue = f2 = (float)(d4 / ((VoidUtil3)object).method());
                    colorSetting.setHue(((VoidUtil4)object).floatValue);
                }
                n2 = Color.getHSBColor(0.0f, 1.0f, 1.0f).getRGB();
            }
            int n3 = n2;
            int n4 = n = 3 ^ 3;
            while ((double)n4 < ((VoidUtil3)object).method()) {
                f = (float)((double)(n + (5 >> 2)) / ((VoidUtil3)object).method());
                if (bl) {
                    int n5 = Color.getHSBColor(f, 1.0f, 1.0f).getRGB();
                    double d4 = n;
                    d4 = (float)n + 1.0f;
                    int n6 = n3;
                    n3 = n5;
                    object2.drawGradientRectangle(d3, ((VoidUtil3)object).doubleValue, d4, 0.0, 1.1f, ((VoidUtil4)object).getDouble_28(), n6, n3);
                    n4 = ++n;
                    continue;
                }
                break block9;
            }
            f = ((VoidUtil4)object).getFloat_27();
        }
        double d7 = (double)f * ((VoidUtil3)object).method();
        object2.drawRectangle(d7 - 0.75, ((VoidUtil3)object).doubleValue, 1.0, 6.0, -1);
    }

    public float getFloat_27() {
        long l = longValue ^ 0x61EA65D3B1BFL;
        boolean bl = VoidUtil3.isEnabled_830();
        VoidUtil4 voidUtil4 = this;
        if (bl) {
            if (voidUtil4.cipherUtil38_1.colorSetting.isRainbow()) {
                return this.cipherUtil38_1.colorSetting.getHue();
            }
            voidUtil4 = this;
        }
        return voidUtil4.floatValue;
    }

    public VoidUtil4(CipherUtil38 cipherUtil38, double d, CipherUtil38 iClickable) {
        long l = longValue ^ 0x14ED31991C6DL;
        VoidUtil4 voidUtil4 = iClickable2;
        IClickable iClickable2 = iClickable;
        IClickable iClickable3 = iClickable = voidUtil4;
        IClickable iClickable4 = iClickable;
        super(cipherUtil38, d, (CipherUtil38)iClickable2);
        ((VoidUtil4)iClickable3).boolValue = 3 ^ 3;
        ((VoidUtil4)iClickable3).floatValue = ((VoidUtil3)iClickable4).cipherUtil38_1.colorSetting.getHue();
    }

    @Override
    public double getDouble_28() {
        return 6.0;
    }

    public int calcInt_509(double d, double d2) {
        double d3;
        block4: {
            block5: {
                double d4;
                block2: {
                    block3: {
                        long l = longValue ^ 0x44E1A6CF1A79L;
                        boolean bl = VoidUtil3.isEnabled_830();
                        double d5 = d - 0.0;
                        d4 = d5 == 0.0 ? 0 : (d5 < 0.0 ? -1 : 1);
                        if (!bl) break block2;
                        if (d4 < 0) break block3;
                        double d6 = d - this.method();
                        d4 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                        if (!bl) break block2;
                        if (d4 > 0) break block3;
                        double d7 = d2 - 0.0;
                        d4 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                        if (!bl) break block2;
                        if (d4 < 0) break block3;
                        double d8 = d2 - this.method();
                        d3 = d8 == 0.0 ? 0 : (d8 > 0.0 ? 1 : -1);
                        if (!bl) break block4;
                        if (d3 <= 0) break block5;
                    }
                    d4 = 0.0;
                }
                return (int)d4;
            }
            d2 = 1.0 - d2 / this.method();
            d3 = Color.HSBtoRGB(this.floatValue, (float)(d /= this.method()), (float)d2);
        }
        return (int)d3;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x21CE261AD82EL;
        int n2 = n;
        VoidUtil4 voidUtil4 = this;
        voidUtil4.boolValue = 3 & 5;
        super.mouseClicked(d, d2, n2);
        return (2 ^ 3) != 0;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = longValue ^ 0x29B39C9C305AL;
        int n2 = n;
        VoidUtil4 voidUtil4 = this;
        voidUtil4.boolValue = 3 ^ 3;
    }

    static {
        VoidUtil4.doVoid_460();
    }

    private static IdentifierException calcclass_151_219(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_510(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 29;
            case 2 -> 43;
            case 3 -> 0;
            case 4 -> 20;
            case 5 -> 50;
            case 6 -> 48;
            case 7 -> 4;
            case 8 -> 59;
            case 9 -> 36;
            case 10 -> 8;
            case 11 -> 51;
            case 12 -> 54;
            case 13 -> 46;
            case 14 -> 52;
            case 15 -> 30;
            case 16 -> 38;
            case 17 -> 57;
            case 18 -> 31;
            case 19 -> 26;
            case 20 -> 3;
            case 21 -> 25;
            case 22 -> 18;
            case 23 -> 63;
            case 24 -> 44;
            case 25 -> 5;
            case 26 -> 1;
            case 27 -> 62;
            case 28 -> 6;
            case 29 -> 60;
            case 30 -> 37;
            case 31 -> 19;
            case 32 -> 14;
            case 33 -> 27;
            case 34 -> 34;
            case 35 -> 7;
            case 36 -> 40;
            case 37 -> 61;
            case 38 -> 32;
            case 39 -> 24;
            case 40 -> 13;
            case 41 -> 35;
            case 42 -> 22;
            case 43 -> 15;
            case 44 -> 11;
            case 45 -> 49;
            case 46 -> 9;
            case 47 -> 21;
            case 48 -> 10;
            case 49 -> 58;
            case 50 -> 12;
            case 51 -> 45;
            case 52 -> 17;
            case 53 -> 16;
            case 54 -> 47;
            case 55 -> 39;
            case 56 -> 55;
            case 57 -> 53;
            case 58 -> 33;
            case 59 -> 56;
            case 60 -> 28;
            case 61 -> 23;
            case 62 -> 41;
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
        VoidUtil4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_460() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";p\u0011~=='j\u0013\"')7iX3#!1l\u0002~&%$nX\u0119";
        objectArray[1] = Boolean.TYPE;
        VoidUtil4.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "N\rv e,R\u0017t|\u007f8B\u0014?m{0D\u0011e ~4Q\u0013?\u0547";
        objectArray[3] = "-\u007f8PM21e:\fW&!fq\u001dS.'c+P^7+#,\u001bK3+c8P|(.b--Z36d1\u0019";
        objectArray[4] = "(\fF5Ox4\u0016DiUl$\u0015\u000fxQd\"\u0010U5\\}.PS~Si\"\f\u000fRoh)\u001aDiX\u007fu:";
        objectArray[5] = Double.TYPE;
        VoidUtil4.listOfString[5] = "java/lang/Double";
        objectArray[6] = Integer.TYPE;
        VoidUtil4.listOfString[6] = "java/lang/Integer";
        objectArray[7] = Void.TYPE;
        VoidUtil4.listOfString[7] = "java/lang/Void";
        objectArray[8] = "gNDr\u0005:z[\u001cPD7b]";
        objectArray[9] = Float.TYPE;
        VoidUtil4.listOfString[9] = "java/lang/Float";
        objectArray[10] = "\u000e;\"7\u007f,\u0012! ke8\u0002\"kza0\u0004'17d4\u0011%k\u0131";
        objectArray[11] = "(\u001eq\u000bzi4\u0004sW`}$\u00078Fgn\"BcQap4B[D|t\u0012\u0018\u007fI{";
        objectArray[12] = ":K(F\u0007\u0000:K?\u001a\u000b\u000f \u0000?\u0004\u000b\u001a'qm][";
        objectArray[13] = "36*&v%/,(zl1?/ckh99*9&m=,(c\u0155";
        objectArray[14] = "y\fI6[^r\u0003Xy:Py\b\\#";
        objectArray[15] = "L@Y7zn\u0011\t\u001e7\u0010C*{\u001b6JL;1Y!-~\u000e@\u000elhdq\u000f\u0017lm|\u0000XZ)w\u0003OAZ,or\u0018\f\u001f6\u0010?\bJ\u0004:v\u007fHZ\u001aQ";
        objectArray[16] = "6\u001fZ\u000f\u00136}\u0016\u0000\u001e\u007f\u0209\u000fG\t\u0014\u001b5?\u0017\u0011\u001d\u001d";
        objectArray[17] = "*\u0012m}F\u0001kE1!4\u0014k@vWN\u0011}Hd~H\"|BuqR\u0017uD\t#R\u0000jMn{\u000b@u)2~L\u0003uNj'\f\u001c\u0011\u0012o`O\u001cvJ6 Px*OqcP\u001fr\u00161|4CwQr|S\u001b.\u0011m\u0018\u000f\u001eiRm\u007fWG)M\t$M\u0003rBod\r\u0013l)5aO\u001bzOu!_\u0005\u0011\u00146!H\u0006uJl\u007f\tx";
        objectArray[18] = "!<9[ `t&-'\u01f2\u0001;=.C604?,";
        objectArray[19] = "\u0013m?Ci0Fw+?\u01afQCm=D`6\u001b4}[\u0004";
        objectArray[20] = "\\Xrx;~\u0001\u00115xQ|\fU\fE\u001bX\u0006M+dQ-\u0011\u00141a z\\Q+\u001eoc\\T3o8.\u0019NL !.\u001cV=wlk\u0006)qoou\u000bD,&(ua";
        objectArray[21] = "B\u001bl|?v\u001eI0qGs\u0010_Ws!p\u0010Y`dG'FGhl>f\u0011\u001b4\u001e";
        objectArray[22] = "oK/lcO \u000b62\tB;\u001d1u\t\u00129\f/inJ`L0\r2O'\u000f0jj\u0016g\u0010T6oQ$\u00103n6\u0011;tokqR;\u0013721M_";
        objectArray[23] = "qm9\u0013\u0011%,$~\u0013{'!`]:1Hpe|\u0016\u0010.0%l\b{";
        objectArray[24] = "d\u001duF0>%J)\u001aB+%Ony/,#OwL&*_\u001dw[9#8E.\u001b&Gd@iX& <\u0019)GB|9^jG%$`\u001eu#y!']uD!xgB\u0011\u001f;<<Mw_{,\"&,\u001c{;!BrF%z_";
        objectArray[25] = "*\u001dN)\u0003\u0000z\u0005G/9Qk-B,_Zw\b+<^]t\f\u001a3\\_\u0010";
        objectArray[26] = "tSf[Y\n!Ir']k/U%\u001fZ\u000evWlC4[\u007f\f$IQ\u0002}Ex'";
        objectArray[27] = "W_Za2\u001b\u000b\r\u0006lJ\u01dbh^Y:4\u001dQ\u0015P`%";
        objectArray[28] = "'_(Z?r\u007f\t5\u0005\u0004\u01a8\u0016X1\u001f\u007fjq\u0000h_`\u000e";
        objectArray[29] = "$^\u0011A\u0002KqD\u0005=\u03fa*qHV@\u0010[&\u0005\u0013Zo";
        objectArray[30] = "mI(~Ri1\u001bts*\u041cR\u0000.qNxc\u000f,s*";
        objectArray[31] = ":\u000f\\zg.o\u0015H\u0006\u012eOo\u0019\u001b{u>8T^a";
        objectArray[32] = "HG\u001erRS\u0014\u0015B\u007f*\u04d9wD\u0019hQ]\u0010\u001c@(N9";
        objectArray[33] = "{\u0019/fl\r+\u0001&`VR,\u000f\n\u007f;=\u007f\u0003w\u007f)L(N2eV";
        objectArray[34] = "B\u007fR\u0011V\u0004\u001e-\u000e\u001c.\u01f2}|U\u000bU\n\u001a$\fKJ";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "o4\u001cEN:?,\u0015Ctq8\"9\\\u0019\nk.D\\\u000b{<c\u0001Ft7jg\u0005_\u0010i09D!";
    }

    private static Class calcClass_407(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil4.calcInt_510(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1221(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1222(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1223(long l, long l2) {
        int n = VoidUtil4.calcInt_510(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil4.calcClass_407(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil4.calcClass_407(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil4.calcField_1221(clazz3, string2, clazz2)) != null) {
                    VoidUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil4.calcField_1222(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil4.calcClass_407(1021479212351807L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1221(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1222(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1223(long l, long l2) {
        int n = VoidUtil4.calcInt_510(l, l2);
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
                clazz3 = VoidUtil4.calcClass_407(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil4.calcClass_407(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil4.calcMethod_1221(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil4.calcClass_407(1021479212351807L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil4.calcMethod_1222(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil4.calcClass_407(1021479212351807L, 0L);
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

    private static MethodHandle calcMethodHandle_407(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == 'V' || c == '\u00cf' || c == 'u') {
                field = VoidUtil4.calcField_1223(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'V' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cf' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil4.calcMethod_1223(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_523(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil4.calcMethodHandle_407(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_574(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil4.class, "calcObject_523", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

