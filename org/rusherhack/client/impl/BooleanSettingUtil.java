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
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class BooleanSettingUtil
extends CipherUtil34<BooleanSetting> {
    private static final long longValue = VectorUtil.calcUtil3_2(1733462361919140421L, 2570892909932255982L, MethodHandles.lookup().lookupClass()).calcLong_10(23438547074688L);
    private static final Object[] listOfObject = new Object[19];
    private static final String[] listOfString = new String[19];

    @Override
    public boolean isEnabled() {
        long l = longValue ^ 0x2882011B9AEDL;
        return (Boolean)((BooleanSetting)this.setting).getValue();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x6FC3CFE3B779L;
        boolean bl = ListSettingUtil2.isEnabled_1253();
        int n2 = n;
        BooleanSettingUtil booleanSettingUtil = this;
        int n3 = booleanSettingUtil.calcBool_49(d, d2);
        if (!bl) return n3 != 0;
        if (n3 != 0) {
            n3 = n2;
            if (!bl) return n3 != 0;
            if (n3 == 0) {
                BooleanSetting booleanSetting = (BooleanSetting)booleanSettingUtil.setting;
                int n4 = ((Boolean)((BooleanSetting)booleanSettingUtil.setting).getValue()).booleanValue();
                if (bl) {
                    n4 = n4 == 0 ? 4 ^ 5 : 0;
                }
                booleanSetting.setValue(n4 != 0);
                return (2 ^ 3) != 0;
            }
        }
        n3 = super.mouseClicked(d, d2, n2) ? 1 : 0;
        return n3 != 0;
    }

    public BooleanSettingUtil(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, BooleanSetting cipherUtil34) {
        BooleanSettingUtil booleanSettingUtil = cipherUtil342;
        CipherUtil34<Object> cipherUtil342 = cipherUtil34;
        cipherUtil34 = booleanSettingUtil;
        cipherUtil34(panelBase, iPanelItemUtil, cipherUtil342);
    }

    static {
        BooleanSettingUtil.doVoid_755();
    }

    private static IdentifierException calcclass_151_357(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_915(long l, long l2) {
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
            case 0 -> 52;
            case 1 -> 46;
            case 2 -> 36;
            case 3 -> 4;
            case 4 -> 11;
            case 5 -> 17;
            case 6 -> 45;
            case 7 -> 30;
            case 8 -> 39;
            case 9 -> 62;
            case 10 -> 10;
            case 11 -> 41;
            case 12 -> 40;
            case 13 -> 20;
            case 14 -> 44;
            case 15 -> 12;
            case 16 -> 9;
            case 17 -> 25;
            case 18 -> 21;
            case 19 -> 34;
            case 20 -> 50;
            case 21 -> 32;
            case 22 -> 60;
            case 23 -> 22;
            case 24 -> 16;
            case 25 -> 63;
            case 26 -> 28;
            case 27 -> 53;
            case 28 -> 51;
            case 29 -> 13;
            case 30 -> 61;
            case 31 -> 26;
            case 32 -> 48;
            case 33 -> 23;
            case 34 -> 19;
            case 35 -> 57;
            case 36 -> 8;
            case 37 -> 42;
            case 38 -> 15;
            case 39 -> 54;
            case 40 -> 3;
            case 41 -> 18;
            case 42 -> 59;
            case 43 -> 6;
            case 44 -> 56;
            case 45 -> 49;
            case 46 -> 29;
            case 47 -> 27;
            case 48 -> 31;
            case 49 -> 2;
            case 50 -> 38;
            case 51 -> 58;
            case 52 -> 33;
            case 53 -> 7;
            case 54 -> 24;
            case 55 -> 47;
            case 56 -> 55;
            case 57 -> 0;
            case 58 -> 1;
            case 59 -> 5;
            case 60 -> 43;
            case 61 -> 14;
            case 62 -> 37;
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
        BooleanSettingUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_755() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0001Nz\u0000-~\u001dTx\\7j\rW3M3b\u000bRi\u00006f\u001eP3\u020d";
        objectArray[1] = Boolean.TYPE;
        BooleanSettingUtil.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = "\u00035o\u007f\u0005N\u001f/m#\u001fZ\u000f,&2\u001bR\t)|\u007f\u001eV\u001c+&\u0550";
        objectArray[3] = "X^G[.fDDE\u00074rTG\u000e\u00163aR\u0002S\u0010(g^BG[\u000fvCXI\u001b;";
        objectArray[4] = ",:Pw\fD'5A8mJ,>Eb";
        objectArray[5] = Void.TYPE;
        BooleanSettingUtil.listOfString[5] = "java/lang/Void";
        objectArray[6] = "<CL\u0007{~ YN[aj0Z\u0005Jeb6__\u0007`f#]\u0005\u0174";
        objectArray[7] = Double.TYPE;
        BooleanSettingUtil.listOfString[7] = "java/lang/Double";
        objectArray[8] = "]Pk|q\u0016V_z3\u001d\u0015X]x|1";
        objectArray[9] = "K*\"\u000e\u0010wW0 R\ncG3kC\u000ekA61\u000e\u000boT4k\u03a6";
        objectArray[10] = "b\u0002\u0000{5lb\u0002\u0017'9cxI\u001799v\u007f8E`i";
        objectArray[11] = "n@g\rH+/@mm\u0468\u0011hQbQ\u0004m*\u0000u\u001dt";
        objectArray[12] = "B\u001d:G\u0004C\u001fFrCn\u01b6{Cp]\u0010X\u0019C.@T";
        objectArray[13] = "\u0010\buh\r\u001cC_i6r\u000bIVod\u001b\u0007pXot\u001fa\u0017Xu5\u0002\u001dU\tbyr";
        objectArray[14] = "^T\"3W}^\n?w1d\t\u0013\u0002$Ub\tog!\fu\u0018\u001e-5_pdT$?\u0001z\u0006\u0006$!M\u001f";
        objectArray[15] = "qv9s//q($7I\"&1\u0019d-0&M|at'7<6u'\"K";
        objectArray[16] = "\u0011>\u0001U-LU#\\B\\\u030e-o\u0006C2JCoXI2q\u0010mBVg\u001f\u00103HV\\HD,\u0005H \n\u0015;I8";
        objectArray[17] = "u,Ik\u001c'&{U5c$\"qJg$4K,^t_*7n\u000fc\u0013Zu,Ik\u001c'&{U5c";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "ze\u0007E\u0016\u000f9o\u000eLt\u0000D!YZO\u001b+oF\u0014\bi{qD\u0013\u0006\u00065n\nTt";
    }

    private static Class calcClass_669(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanSettingUtil.calcInt_915(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanSettingUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2007(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2008(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2009(long l, long l2) {
        int n = BooleanSettingUtil.calcInt_915(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSettingUtil.calcClass_669(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSettingUtil.calcClass_669(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSettingUtil.calcField_2007(clazz3, string2, clazz2)) != null) {
                    BooleanSettingUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSettingUtil.calcField_2008(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSettingUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSettingUtil.calcClass_669(341771876473660L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2007(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2008(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2009(long l, long l2) {
        int n = BooleanSettingUtil.calcInt_915(l, l2);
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
                clazz3 = BooleanSettingUtil.calcClass_669(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSettingUtil.calcClass_669(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSettingUtil.calcMethod_2007(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSettingUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSettingUtil.calcClass_669(341771876473660L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSettingUtil.calcMethod_2008(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSettingUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSettingUtil.calcClass_669(341771876473660L, 0L);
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

    private static MethodHandle calcMethodHandle_669(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == 'B' || c == 'J' || c == '\u00c1') {
                field = BooleanSettingUtil.calcField_2009(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanSettingUtil.calcMethod_2009(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_917(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSettingUtil.calcMethodHandle_669(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1039(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSettingUtil.class, "calcObject_917", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

