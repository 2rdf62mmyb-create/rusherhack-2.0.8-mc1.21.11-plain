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
import java.util.List;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.ListSettingUtil4;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListViewUtil4
extends ListView<ListSettingUtil4> {
    private static final long longValue = VectorUtil.calcUtil3_2(5383942477429536591L, 4677471793135461600L, MethodHandles.lookup().lookupClass()).calcLong_10(11545524453628L);
    private static final Object[] listOfObject = new Object[16];
    private static final String[] listOfString = new String[16];

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListViewUtil4(ListSettingUtil2 iScrollable, String string, Window window, List list) {
        long l = longValue ^ 0x1D100CAC6BFL;
        ListViewUtil4 listViewUtil4 = iNamed;
        INamed iNamed = iScrollable;
        IScrollable iScrollable2 = iScrollable = listViewUtil4;
        super(string, window, list);
        iNamed = ((ListView)iScrollable2).addColumn(((ListSetting)((ListSettingUtil2)iNamed).listSettingUtil3.getSetting()).getElementAttributes(null)[3 & 4]);
        ((ListView)iScrollable).sortByColumn((ListView$Column)iNamed);
    }

    static {
        ListViewUtil4.doVoid_783();
    }

    private static int calcInt_952(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 32;
            case 2 -> 41;
            case 3 -> 51;
            case 4 -> 31;
            case 5 -> 9;
            case 6 -> 42;
            case 7 -> 1;
            case 8 -> 40;
            case 9 -> 5;
            case 10 -> 12;
            case 11 -> 60;
            case 12 -> 58;
            case 13 -> 21;
            case 14 -> 63;
            case 15 -> 10;
            case 16 -> 34;
            case 17 -> 62;
            case 18 -> 38;
            case 19 -> 26;
            case 20 -> 43;
            case 21 -> 46;
            case 22 -> 16;
            case 23 -> 0;
            case 24 -> 37;
            case 25 -> 15;
            case 26 -> 8;
            case 27 -> 11;
            case 28 -> 18;
            case 29 -> 23;
            case 30 -> 50;
            case 31 -> 2;
            case 32 -> 52;
            case 33 -> 54;
            case 34 -> 27;
            case 35 -> 56;
            case 36 -> 47;
            case 37 -> 49;
            case 38 -> 30;
            case 39 -> 59;
            case 40 -> 61;
            case 41 -> 33;
            case 42 -> 39;
            case 43 -> 25;
            case 44 -> 14;
            case 45 -> 20;
            case 46 -> 29;
            case 47 -> 19;
            case 48 -> 35;
            case 49 -> 28;
            case 50 -> 7;
            case 51 -> 45;
            case 52 -> 36;
            case 53 -> 22;
            case 54 -> 53;
            case 55 -> 17;
            case 56 -> 4;
            case 57 -> 57;
            case 58 -> 24;
            case 59 -> 44;
            case 60 -> 6;
            case 61 -> 13;
            case 62 -> 3;
            default -> 48;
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
        ListViewUtil4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_783() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "-*l]\rA10n\u0001\u0017U!3%\u0010\u0013]'6\u007f]\u001eD+v~\u001aQC+6o\u001c\b\u001a41n\u0004Qx++\u007f%\u0016Q5";
        objectArray[1] = "flg1SXmcv~.@~d\u007f7";
        objectArray[2] = "!?8X[G=%:\u0004AS-&q\u0015E[+#+XHB'c*\u001f\u0007E'#;\u0019^\u001c8$:\u0001\u0007~'>+ @W9i\u001c\u0019EG##";
        objectArray[3] = "L\u0004ieUXP\u001ek9OL@\u001d (H_FX}.SYJ\u0018iekDP\u0002].SYJ\u0018i";
        objectArray[4] = ".*\u000eC\u001cq%%\u001f\f}\u007f..\u001bV";
        objectArray[5] = "\u0017:\u0001\u0001j\"b\u001a\n\u000e{m\u001f\u0002\u0019\tr$w";
        objectArray[6] = Void.TYPE;
        ListViewUtil4.listOfString[6] = "java/lang/Void";
        objectArray[7] = ")/q\u001aF\u001455sF\\\u0000%68WX\b#3b\u001a]\f618\u0535";
        objectArray[8] = "-_dI>-1Ef\u0015$9!F-\u0004#*'\u0003p\u00028,+CdI\u001f=6Yj\t+";
        objectArray[9] = "\u0016`\u0015rJC\nz\u0017.PW\u001ay\\?T_\u001c|\u0006rQ[\t~\\\u027f";
        objectArray[10] = "\u000bZc]x\u000b\u0017@a\u0001b\u001f\u0007C*\u0010f\u0017\u0001Fp]c\u0013\u0014D*\u041c";
        objectArray[11] = "&\u0011zc\u000b\u0004q\u0014e7h\u0531\u001bA83\u0001\u0017!No&\u001ah";
        objectArray[12] = "\u001f4yig{\u00026|\u0005\u007f*\u0017\u0014\"ak#\u001d_|5.>\u00181&byx{e|=g{F!%elF";
        objectArray[13] = "\u0018*\b,X=\u0012v\u0013wd2Oh%p\t8Or\u0014]\u0018!Xu\u0002i\u00180Y\u0014S$\u0014lCu\u001a*\u0019d\"/\t.Zg\u0018(\t%]]";
        objectArray[14] = "\u0000`Rr\b\n\u001dbW\u001e\u0002P\u001ew$o2P\u0000v\u000bxy\r]3\u001f#DI\u0004k\u0014\u001eE^\u001duWu\u0002YYvn";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "hdb#\u0010\u0004=mu}m\u019cV>g.\u0006\u0002of{\"\u0012";
    }

    private static Class calcClass_694(long l, long l2) {
        Class<?> clazz = null;
        int n = ListViewUtil4.calcInt_952(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListViewUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2082(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2083(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2084(long l, long l2) {
        int n = ListViewUtil4.calcInt_952(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListViewUtil4.calcClass_694(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListViewUtil4.calcClass_694(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListViewUtil4.calcField_2082(clazz3, string2, clazz2)) != null) {
                    ListViewUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListViewUtil4.calcField_2083(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListViewUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListViewUtil4.calcClass_694(329855477987161L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2082(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2083(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2084(long l, long l2) {
        int n = ListViewUtil4.calcInt_952(l, l2);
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
                clazz3 = ListViewUtil4.calcClass_694(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListViewUtil4.calcClass_694(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListViewUtil4.calcMethod_2082(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListViewUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListViewUtil4.calcClass_694(329855477987161L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListViewUtil4.calcMethod_2083(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListViewUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListViewUtil4.calcClass_694(329855477987161L, 0L);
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

    private static MethodHandle calcMethodHandle_694(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'K' || c == 'y' || c == '\u00c2' || c == '\u00a3') {
                field = ListViewUtil4.calcField_2084(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'K' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListViewUtil4.calcMethod_2084(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'g' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_954(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListViewUtil4.calcMethodHandle_694(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1082(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListViewUtil4.class, "calcObject_954", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

