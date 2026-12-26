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
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.ColorUtil2;
import org.rusherhack.client.impl.IFeatureUtil;
import org.rusherhack.client.impl.IModuleUtil;
import org.rusherhack.client.impl.SettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.local.LocalAccess;

public final class AnimationUtil3
extends ColorUtil2 {
    public final /* synthetic */ IModuleUtil iModuleUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(-6370872888907744493L, -1411800538058021464L, MethodHandles.lookup().lookupClass()).calcLong_10(234499115529238L);
    private static final String string;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block2: {
            AnimationUtil3 animationUtil3;
            block3: {
                ColorUtil2 colorUtil2;
                block4: {
                    long l = longValue ^ 0xE48235E0FA7L;
                    animationUtil3 = colorUtil22;
                    ColorUtil2 colorUtil22 = animationUtil3.iModuleUtil.hashMap.get(ModuleCategory.CLIENT);
                    int n = IFeatureUtil.getInt_90();
                    if (n != 0) break block2;
                    if (!((Boolean)SettingUtil4.CONST_3935.getValue()).booleanValue()) break block3;
                    colorUtil2 = colorUtil22;
                    if (n != 0) break block4;
                    if (colorUtil2.isHidden()) break block3;
                    colorUtil2 = colorUtil22;
                }
                AnimationUtil3 animationUtil32 = animationUtil3;
                animationUtil32.setX(colorUtil22.getX());
                animationUtil32.setY(colorUtil2.getY() + colorUtil22.getHeight() + 3.0);
            }
            super.render(renderContext, d, d2);
        }
    }

    public AnimationUtil3(IModuleUtil iModuleUtil, IModuleUtil iDraggable) {
        long l = longValue ^ 0x4BF2FFF9628FL;
        AnimationUtil3 animationUtil3 = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = animationUtil3;
        ((AnimationUtil3)iDraggable).iModuleUtil = iModuleUtil;
        super((PanelHandlerBase<ColorUtil2>)iDraggable2, NameFix.fix(Animation.calcString_1176(string)));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[33];
        listOfString = new String[33];
        AnimationUtil3.doVoid_658();
        long l = longValue ^ 0x115B12EEE79BL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00f1K\u00c0\u0014\u00ac\u00c7T](zXg\u008f!\u0014P".getBytes("ISO-8859-1"));
                string = AnimationUtil3.calcString_577(byArray3).intern();
                AnimationUtil3.listOfString[6] = "java/lang/Double";
                AnimationUtil3.listOfString[11] = "java/lang/Boolean";
                AnimationUtil3.listOfString[13] = "java/lang/Void";
                AnimationUtil3.listOfString[16] = "java/lang/Integer";
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_303(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_577(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int calcInt_785(long l, long l2) {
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
            case 1 -> 39;
            case 2 -> 50;
            case 3 -> 18;
            case 4 -> 60;
            case 5 -> 35;
            case 6 -> 25;
            case 7 -> 12;
            case 8 -> 57;
            case 9 -> 8;
            case 10 -> 36;
            case 11 -> 54;
            case 12 -> 45;
            case 13 -> 47;
            case 14 -> 51;
            case 15 -> 4;
            case 16 -> 56;
            case 17 -> 0;
            case 18 -> 32;
            case 19 -> 27;
            case 20 -> 28;
            case 21 -> 2;
            case 22 -> 49;
            case 23 -> 30;
            case 24 -> 1;
            case 25 -> 53;
            case 26 -> 10;
            case 27 -> 48;
            case 28 -> 59;
            case 29 -> 52;
            case 30 -> 62;
            case 31 -> 61;
            case 32 -> 58;
            case 33 -> 34;
            case 34 -> 24;
            case 35 -> 9;
            case 36 -> 6;
            case 37 -> 21;
            case 38 -> 40;
            case 39 -> 44;
            case 40 -> 63;
            case 41 -> 14;
            case 42 -> 5;
            case 43 -> 22;
            case 44 -> 31;
            case 45 -> 20;
            case 46 -> 19;
            case 47 -> 37;
            case 48 -> 17;
            case 49 -> 15;
            case 50 -> 23;
            case 51 -> 43;
            case 52 -> 55;
            case 53 -> 13;
            case 54 -> 29;
            case 55 -> 11;
            case 56 -> 7;
            case 57 -> 16;
            case 58 -> 3;
            case 59 -> 41;
            case 60 -> 42;
            case 61 -> 46;
            case 62 -> 33;
            default -> 26;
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
        AnimationUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_658() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "n&M>h:r<Obr.b?\u0004sv&d:^>s\"q8\u0004\u0244";
        objectArray[1] = "'pw\u0011~c'p`Mrl=;`Sry:J2\n\"";
        objectArray[2] = "CqK)H\u0019_kIuR\rOh\u0002dV\u0005ImX)[\u001cE-Jb[\u0018YqI)W\u0003Hv@b\u0014!CgYk_/MwI`U\u001eU";
        objectArray[3] = "3\u0010QO+Q/\nS\u00131E?\t\u0018\u00026V9LE\u0004-P5\fQO\nA(\u0016_\u000f>";
        objectArray[4] = "*c7R\u0014H!l&\u001duF*g\"G";
        objectArray[5] = "xEf\u0013:9d_dO -t\\/^$%rYu\u0013!!g[/\u00cd";
        objectArray[6] = Double.TYPE;
        AnimationUtil3.listOfString[6] = "java/lang/Double";
        objectArray[7] = "H\u000f\u001fm\u000e\u0014V\u0007\u0005\"h\u0000Q\u0006$mP";
        objectArray[8] = "HKzC$&TQx\u001f>2DR3\u000e::BWiC?>WU3\u0529";
        objectArray[9] = "\u001c\u0011.\r\n%\u0000\u000b,Q\u00101\u0010\bg@\u0017\"\u0016M:F\f$\u001a\r.\r:?\u001c\u000f,B\u0016\u0003\u0016\u0017=J\u00167";
        objectArray[10] = "\u0001XB=;L\nWSrWO\u0004UQ={";
        objectArray[11] = Boolean.TYPE;
        AnimationUtil3.listOfString[11] = "java/lang/Boolean";
        objectArray[12] = ">%\u001d`X\u001a\"?\u001f<B\u000e2<T-F\u000649\u000e`K\u001f8y\u000f'\u0004*=2\u0017+D\u001b\u00136\t+";
        objectArray[13] = Void.TYPE;
        AnimationUtil3.listOfString[13] = "java/lang/Void";
        objectArray[14] = "t \b5gHh:\ni}\\x9AxyT~<\u001b5|Pk>A\u00d5";
        objectArray[15] = "\u00158H^\u0013\"\t\"J\u0002\t6\u0019!\u0001\u0013\r>\u001f$[^\b:\n&\u0001\u04fa";
        objectArray[16] = Integer.TYPE;
        AnimationUtil3.listOfString[16] = "java/lang/Integer";
        objectArray[17] = "*hn Q@6rl|KT&q'mO\\ t} BE,4|g\rE$tlb\re$tlbaT6\u007f";
        objectArray[18] = "gMB\u0003\u00128jY\u0007~\u001dJb\u0004G@L;:T\u0003Bpsb\u0001EB\u0001+2EG~";
        objectArray[19] = "\u001d\byn3\u007fHA!f\u0003Q`9UF_\u001a\u001d\byn3\u007fHA!f";
        objectArray[20] = "ii\u000bC\u0007I>i\u0000Z>\u001c>z4MZ\u000e>\u0006PYZ\u0019c7WGX\u001dS";
        objectArray[21] = "y\u00018Kvv;\u0016(\u0017\f!/\u0004\tGm!\"\u0004I\u0016u\u007f|Ft\u0013b0~x";
        objectArray[22] = "\u0016&\u000bH$&\u0011&\\W\u001e)Fd1\u000ec\"A(\u0000\t} E\u0018\u000bIz,\u001b)\fWx(+";
        objectArray[23] = "\u001b sQ\u0002\u0013^`pT?\u05e6%'oQTP\u001bc?DC";
        objectArray[24] = " \u001eX!!Gn\u001dPc\u001bMxB^rrAAL^bv'/\u001dZ.yEt\u001aB%\u001b";
        objectArray[25] = "\u0018J,BC&\u0012\u001e&Oy=ER\u000fsE?\u0019\u0010`N@(V\u0012^B\u0010vHL=\u001e\u001a\u007fZ.";
        objectArray[26] = "&\u001bl\u0011h>,Of\u001cR1{\u0003O n''A \u001dk0hC\u001e";
        objectArray[27] = "m\" \u0014Tlgv*\u0019nw0:\u0002%Rulxl\u0018Wb#zR\u0014\u0007<=$1H\r5/F";
        objectArray[28] = "6\u000b\u0012{\u00079<_\u0018v=6k\u00130J\u0001 7Q^w\u00047xS`";
        objectArray[29] = "|\u0016q\\:hq\u00024!\u012e\u001a)_p\u0019?\u007f=\b/Y";
        objectArray[30] = "@UMKs\u000bWE\u0005F\u000f\u0444)A]]r\u0016DHMPbz";
        objectArray[31] = "K(EDq\u001d\u0019.A[\u0015\u0016[\u0004[Uy\u001aFD\n\u0001uFB&Q\u0006mM ";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "M0A\nGrYg\u001eJ \u01be$4G\b\\-D3G_C";
    }

    private static Class calcClass_582(long l, long l2) {
        Class<?> clazz = null;
        int n = AnimationUtil3.calcInt_785(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AnimationUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1746(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1747(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1748(long l, long l2) {
        int n = AnimationUtil3.calcInt_785(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = AnimationUtil3.calcClass_582(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AnimationUtil3.calcClass_582(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AnimationUtil3.calcField_1746(clazz3, string2, clazz2)) != null) {
                    AnimationUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AnimationUtil3.calcField_1747(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AnimationUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AnimationUtil3.calcClass_582(289423301718219L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1746(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1747(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1748(long l, long l2) {
        int n = AnimationUtil3.calcInt_785(l, l2);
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
                clazz3 = AnimationUtil3.calcClass_582(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AnimationUtil3.calcClass_582(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AnimationUtil3.calcMethod_1746(clazz, string, clazz2, n2, classArray2)) != null) {
                        AnimationUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AnimationUtil3.calcClass_582(289423301718219L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AnimationUtil3.calcMethod_1747(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AnimationUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AnimationUtil3.calcClass_582(289423301718219L, 0L);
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

    private static MethodHandle calcMethodHandle_582(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == '\u00a2' || c == '\u00aa' || c == '\u00f3') {
                field = AnimationUtil3.calcField_1748(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AnimationUtil3.calcMethod_1748(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ee' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_783(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AnimationUtil3.calcMethodHandle_582(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_882(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AnimationUtil3.class, "calcObject_783", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

