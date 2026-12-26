/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin.util;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.font.glyphs.BakedGlyph;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Style;
import com.mojang.blaze3d.font.GlyphInfo;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.util.MatchExceptionUtil;

public final class ControlCharacterGlyph
implements BakedGlyph {
    private final GlyphInfo GlyphInfo;
    public static final ControlCharacterGlyph INSTANCE;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public TextRenderable.class_12238 method_73399(float f, float f2, int n, int n2, Style object, float f3, float f4) {
        MatchExceptionUtil matchExceptionUtil;
        block0: {
            long l = longValue ^ 0x2BA00FD8753DL;
            ControlCharacterGlyph controlCharacterGlyph = controlCharacterGlyph2;
            ControlCharacterGlyph controlCharacterGlyph2 = object;
            object = controlCharacterGlyph;
            float f5 = object.GlyphInfo.method_16798(controlCharacterGlyph2.method_10984());
            int n3 = MatchExceptionUtil.getInt_112();
            matchExceptionUtil = new MatchExceptionUtil(f, f2, f5, (Style)controlCharacterGlyph2);
            if (Setting.isEnabled_2550()) break block0;
            MatchExceptionUtil.setInt_42(++n3);
        }
        return matchExceptionUtil;
    }

    public GlyphInfo method_73398() {
        long l = longValue ^ 0x51BA62A47BD5L;
        return this.GlyphInfo;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(4767546552114025345L, -4974328755213431159L, MethodHandles.lookup().lookupClass()).calcLong_10(201042914244254L);
        listOfObject = new Object[19];
        listOfString = new String[19];
        ControlCharacterGlyph.doVoid_1215();
        INSTANCE = new ControlCharacterGlyph(9.0f);
    }

    private ControlCharacterGlyph(float f) {
        long l = longValue ^ 0x6BFB0143FFEBL;
        float f2 = f;
        ControlCharacterGlyph controlCharacterGlyph = this;
        controlCharacterGlyph.GlyphInfo = com.mojang.blaze3d.font.GlyphInfo.method_73329((float)f2);
    }

    private static IdentifierException calcclass_151_588(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1510(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 39;
            case 2 -> 57;
            case 3 -> 53;
            case 4 -> 54;
            case 5 -> 0;
            case 6 -> 17;
            case 7 -> 63;
            case 8 -> 60;
            case 9 -> 36;
            case 10 -> 42;
            case 11 -> 48;
            case 12 -> 24;
            case 13 -> 25;
            case 14 -> 9;
            case 15 -> 49;
            case 16 -> 51;
            case 17 -> 50;
            case 18 -> 55;
            case 19 -> 15;
            case 20 -> 2;
            case 21 -> 12;
            case 22 -> 38;
            case 23 -> 1;
            case 24 -> 11;
            case 25 -> 56;
            case 26 -> 16;
            case 27 -> 34;
            case 28 -> 62;
            case 29 -> 23;
            case 30 -> 33;
            case 31 -> 28;
            case 32 -> 21;
            case 33 -> 8;
            case 34 -> 32;
            case 35 -> 5;
            case 36 -> 3;
            case 37 -> 45;
            case 38 -> 44;
            case 39 -> 59;
            case 40 -> 46;
            case 41 -> 14;
            case 42 -> 43;
            case 43 -> 29;
            case 44 -> 52;
            case 45 -> 6;
            case 46 -> 41;
            case 47 -> 26;
            case 48 -> 35;
            case 49 -> 22;
            case 50 -> 4;
            case 51 -> 27;
            case 52 -> 30;
            case 53 -> 10;
            case 54 -> 31;
            case 55 -> 40;
            case 56 -> 20;
            case 57 -> 19;
            case 58 -> 47;
            case 59 -> 58;
            case 60 -> 7;
            case 61 -> 61;
            case 62 -> 37;
            default -> 13;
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
        ControlCharacterGlyph.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1215() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "XbHN42Xb_\u00128=B)_\f8(EX\u000eUah";
        objectArray[1] = Boolean.TYPE;
        ControlCharacterGlyph.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "C6E-\bw_,Gq\u0012cO/\f`\u0015pIjQf\u000evE*E-)gX0Km\u001d";
        objectArray[3] = "!.T\u0011WP=4VMMD-7\u001dRL]'2\u001dJQL\"r\u022c";
        objectArray[4] = Integer.TYPE;
        ControlCharacterGlyph.listOfString[4] = "java/lang/Integer";
        objectArray[5] = "\u001175 8\u0000\u00117\"|4\u000f\u000b|\"b4\u001a\f\rr9l";
        objectArray[6] = Float.TYPE;
        ControlCharacterGlyph.listOfString[6] = "java/lang/Float";
        objectArray[7] = "p8 h\u007fTl\"\"4e@|!i+dYv$i3yHsd\u0004)cUm%+\u0005e@m+$2hSX&>6e";
        objectArray[8] = "v-R\r\u001aBv-EQ\u0016MlfEO\u0016Xk\u0017\u0017\u0016F";
        objectArray[9] = Void.TYPE;
        ControlCharacterGlyph.listOfString[9] = "java/lang/Void";
        objectArray[10] = "QM\u0006\u000b\u0012YZB\u0017DsWQI\u0013\u001e";
        objectArray[11] = "=f>4v\u0015gyo7\u000f\u0521\u0007>j&n\u000fc??5am";
        objectArray[12] = "\fqF:\n\u0012\nw\rB^\u0007\u0011|\u0010.lSU-G~;SV|\n>B\n\u0001`\bB";
        objectArray[13] = "+-\u0005H-]b5\n\u0010UH}4\u0017\u00159z)vHCe-)s\u0017\u000f)Tp$\u000b\rU\u0011s'\u001a\u001be\u0016u9Nr";
        objectArray[14] = "pu4pAV4`p$:\u0004M$,uZ\u00143u!tJmpzu/C\u0013!wt?:";
        objectArray[15] = "1NQ0.\u000eu[\u0015dU\u0154\f\u0019O}oM|PWr7";
        objectArray[16] = "+x)@Q\u0018b`&\u0018)\r}a;\u001dE?/&`@\u0018h,~4\u0017@X+x*C)Suoa\u0002Y\u001am`9z";
        objectArray[17] = "a\t9\u0003}^$Os\u0000\u000f\u03fcXNr\u0006r[!\u0017%\u001ap'";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "NJ&\u0012Jg\u0014Uw\u00113\u0220t\u0012r\u0000R}\u0010\u0013'\u0013]\u001fJTg\u000fT|M@!\r3";
    }

    private static Class calcClass_1096(long l, long l2) {
        Class<?> clazz = null;
        int n = ControlCharacterGlyph.calcInt_1510(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ControlCharacterGlyph.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3288(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3289(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3290(long l, long l2) {
        int n = ControlCharacterGlyph.calcInt_1510(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ControlCharacterGlyph.calcClass_1096(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ControlCharacterGlyph.calcClass_1096(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ControlCharacterGlyph.calcField_3288(clazz3, string2, clazz2)) != null) {
                    ControlCharacterGlyph.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ControlCharacterGlyph.calcField_3289(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ControlCharacterGlyph.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ControlCharacterGlyph.calcClass_1096(755109233552594L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3288(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3289(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3290(long l, long l2) {
        int n = ControlCharacterGlyph.calcInt_1510(l, l2);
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
                clazz3 = ControlCharacterGlyph.calcClass_1096(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ControlCharacterGlyph.calcClass_1096(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ControlCharacterGlyph.calcMethod_3288(clazz, string, clazz2, n2, classArray2)) != null) {
                        ControlCharacterGlyph.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ControlCharacterGlyph.calcClass_1096(755109233552594L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ControlCharacterGlyph.calcMethod_3289(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ControlCharacterGlyph.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ControlCharacterGlyph.calcClass_1096(755109233552594L, 0L);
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

    private static MethodHandle calcMethodHandle_1096(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'q' || c == 'm' || c == 'e' || c == '\u00ee') {
                field = ControlCharacterGlyph.calcField_3290(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'm' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ControlCharacterGlyph.calcMethod_3290(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'N' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1528(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ControlCharacterGlyph.calcMethodHandle_1096(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1737(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ControlCharacterGlyph.class, "calcObject_1528", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

