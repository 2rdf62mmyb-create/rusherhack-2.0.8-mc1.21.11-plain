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
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.CipherUtil34;
import org.rusherhack.client.impl.IPanelItemUtil;
import org.rusherhack.client.impl.ListSettingUtil;
import org.rusherhack.client.impl.ListSettingUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListSettingUtil3<T>
extends CipherUtil34<ListSetting<T>> {
    private static final long longValue = VectorUtil.calcUtil3_2(8204822213201100467L, 6312542574017153306L, MethodHandles.lookup().lookupClass()).calcLong_10(142859939105453L);
    private static final Object[] listOfObject = new Object[23];
    private static final String[] listOfString = new String[23];

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        long l = longValue ^ 0x59F5624CAB81L;
        boolean bl = ListSettingUtil2.isEnabled_1252();
        int n2 = n;
        ListSettingUtil3 listSettingUtil3 = this;
        int n3 = ((ListSetting)listSettingUtil3.setting).isToggleable();
        if (bl) return n3 != 0;
        if (n3 != 0) {
            n3 = listSettingUtil3.calcBool_49(d, d2);
            if (bl) return n3 != 0;
            if (n3 != 0) {
                n3 = n2;
                if (bl) return n3 != 0;
                if (n3 == 0) {
                    ListSetting listSetting = (ListSetting)listSettingUtil3.setting;
                    int n4 = ((ListSetting)listSettingUtil3.setting).isToggled();
                    if (!bl) {
                        n4 = n4 == 0 ? 3 >> 1 : 0;
                    }
                    listSetting.setToggled(n4 != 0);
                    return 5 >> 2;
                }
            }
        }
        n3 = super.mouseClicked(d, d2, n2);
        return n3 != 0;
    }

    public static /* synthetic */ Setting calcSetting_1(ListSettingUtil3 listSettingUtil3) {
        long l = longValue ^ 0x28EA660F5BD9L;
        return listSettingUtil3.setting;
    }

    public ListSettingUtil3(PanelBase<?> panelBase, IPanelItemUtil iPanelItemUtil, ListSetting<T> cipherUtil34) {
        ListSettingUtil3 listSettingUtil3 = cipherUtil342;
        CipherUtil34<Object> cipherUtil342 = cipherUtil34;
        cipherUtil34 = listSettingUtil3;
        cipherUtil34(panelBase, iPanelItemUtil, cipherUtil342);
    }

    @Override
    public void setList(List<Setting<?>> object) {
        long l = longValue ^ 0x7D9A5E6D9957L;
        ListSettingUtil3 listSettingUtil3 = object2;
        Object object2 = object;
        Object object3 = object = listSettingUtil3;
        Object object4 = object;
        Object object5 = object;
        ((PanelItemBase)object3).addSubItem(new ListSettingUtil((ListSettingUtil3)object5, ((PanelItemBase)object).panel, (IPanelItemUtil)object5));
        super.setList((List<Setting<?>>)object2);
    }

    @Override
    public boolean isEnabled() {
        long l = longValue ^ 0x1EB4ACB48615L;
        return ((ListSetting)this.setting).isToggled();
    }

    public static /* synthetic */ Setting calcSetting_2(ListSettingUtil3 listSettingUtil3) {
        long l = longValue ^ 0xED7EF4422AL;
        return listSettingUtil3.setting;
    }

    static {
        ListSettingUtil3.doVoid_920();
    }

    private static IdentifierException calcclass_151_434(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1138(long l, long l2) {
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
            case 1 -> 37;
            case 2 -> 53;
            case 3 -> 49;
            case 4 -> 56;
            case 5 -> 26;
            case 6 -> 22;
            case 7 -> 30;
            case 8 -> 10;
            case 9 -> 6;
            case 10 -> 15;
            case 11 -> 58;
            case 12 -> 36;
            case 13 -> 31;
            case 14 -> 25;
            case 15 -> 24;
            case 16 -> 41;
            case 17 -> 17;
            case 18 -> 0;
            case 19 -> 52;
            case 20 -> 44;
            case 21 -> 2;
            case 22 -> 63;
            case 23 -> 60;
            case 24 -> 48;
            case 25 -> 4;
            case 26 -> 3;
            case 27 -> 40;
            case 28 -> 1;
            case 29 -> 55;
            case 30 -> 20;
            case 31 -> 42;
            case 32 -> 28;
            case 33 -> 29;
            case 34 -> 61;
            case 35 -> 18;
            case 36 -> 33;
            case 37 -> 50;
            case 38 -> 9;
            case 39 -> 21;
            case 40 -> 43;
            case 41 -> 54;
            case 42 -> 8;
            case 43 -> 39;
            case 44 -> 35;
            case 45 -> 7;
            case 46 -> 62;
            case 47 -> 5;
            case 48 -> 59;
            case 49 -> 47;
            case 50 -> 27;
            case 51 -> 23;
            case 52 -> 57;
            case 53 -> 13;
            case 54 -> 45;
            case 55 -> 19;
            case 56 -> 51;
            case 57 -> 34;
            case 58 -> 46;
            case 59 -> 11;
            case 60 -> 12;
            case 61 -> 16;
            case 62 -> 14;
            default -> 32;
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
        ListSettingUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_920() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "N7yh-\u0002R-{47\u0016B.0%3\u001eD+jh6\u001aQ)0\u0547";
        objectArray[1] = "R8Pp,yN\"R,6m^!\u0019=1~XdD;*xT$Pp\riI>^09";
        objectArray[2] = "X(P\u0015\u001f\u001bD2RI\u0005\u000fT1\u0019X\u0002\u001cRtD^\u0019\u001a^4P\u0015!\u0007D.d^\u0019\u001a^4P";
        objectArray[3] = Boolean.TYPE;
        ListSettingUtil3.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = "\u0000H?cGz\u001cR=?]n\fQv.Yf\nT,c\\b\u001fVv\u0110";
        objectArray[5] = Double.TYPE;
        ListSettingUtil3.listOfString[5] = "java/lang/Double";
        objectArray[6] = Void.TYPE;
        ListSettingUtil3.listOfString[6] = "java/lang/Void";
        objectArray[7] = "0Lm\u00064w,VoZ.c<U$K*k:P~\u0006/o/R$\u0447";
        objectArray[8] = "dK[\u0006$(dKLZ('~\u0000LD(2yq\u001e\u001dx";
        objectArray[9] = "-\u0003;\u0006~{1\u00199Zdo!\u001arK`g'\u001f(\u0006ec2\u001dr\u020b";
        objectArray[10] = "+\u001fhZz'7\u0005j\u0006`3'\u0006!\u0017d;!\u0003{Zi\"-Cz\u001d&\"%\u0003j\u0018&\u0002%\u0003j\u0018A&!\u0000M\u0015{7";
        objectArray[11] = "Om|\u007fURSw~#OFCt52KNEqo\u007fFWI1n8\tWAq~=\twAq~=eFSz";
        objectArray[12] = "e6Pdf%y,R8|1i/\u0019)x9o*Cdu cjB#: k*R&:\u0019Z%Y/x\u0019~!Z";
        objectArray[13] = "X\u0003S5qDS\fBz\u0010JX\u0007F ";
        objectArray[14] = "m.\t%wAm)\u0005-\t@90:%fT0!\nB3A;|\u0014-gF:wf~d\u000703\\ vB.L";
        objectArray[15] = ">`qG^ 9'4v\u01bd\u001ecg#\u0014\u000f|+a%\u001c";
        objectArray[16] = "2=-khQ2:!c\u0016Jp\u0003%cyOf3B6lD;--bkE0_";
        objectArray[17] = "WE0W(\u000e\u0014\u001d?\u000bL\u000f\u0001C0^LH\u0018Ug@1\u001e\u000e\u001fg";
        objectArray[18] = "|\u000b\u000fC\f0?S\u0000\u001fh /\u00079S\u0002\b?\u0006\u0007.X(/\n\u000eWRy'\bb\u0012\u0005u'\u0014XL\u001709k";
        objectArray[19] = ">G%Be\u0007n\u0018f\u000f\u001d\u0307\u0005Ff\u0003 Hg\u000b<\u000f'x9@ B-\u001at\u001a,E\u001dB\u007f\u0015l\rr\u0016x\u0014g\u007f";
        objectArray[20] = "\u001b8\u0003I;3M(^\rR:'w_\ti*^ Y_4S\u001a)\u0001\u000f+*M/WRR";
        objectArray[21] = "3a\u007fSq\f3fs[\u000f\u0017q_w[`\u0012gjzPbv0y\u007f\u0004}\u0019d~~\u000f\u000f";
        Object[] objectArray2 = objectArray;
        objectArray[22] = "Esu\u001fKZJ0iC.\u011f{0\u007f\u0016\u001eU\u0014dx\u0017\u0015'";
    }

    private static Class calcClass_822(long l, long l2) {
        Class<?> clazz = null;
        int n = ListSettingUtil3.calcInt_1138(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListSettingUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2466(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2467(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2468(long l, long l2) {
        int n = ListSettingUtil3.calcInt_1138(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSettingUtil3.calcClass_822(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSettingUtil3.calcClass_822(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSettingUtil3.calcField_2466(clazz3, string2, clazz2)) != null) {
                    ListSettingUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSettingUtil3.calcField_2467(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSettingUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSettingUtil3.calcClass_822(960622402859307L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2466(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2467(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2468(long l, long l2) {
        int n = ListSettingUtil3.calcInt_1138(l, l2);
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
                clazz3 = ListSettingUtil3.calcClass_822(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSettingUtil3.calcClass_822(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSettingUtil3.calcMethod_2466(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSettingUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSettingUtil3.calcClass_822(960622402859307L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSettingUtil3.calcMethod_2467(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSettingUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSettingUtil3.calcClass_822(960622402859307L, 0L);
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

    private static MethodHandle calcMethodHandle_822(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ee' || c == '\u00e5' || c == '\u00d4' || c == '\u00f8') {
                field = ListSettingUtil3.calcField_2468(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ee' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListSettingUtil3.calcMethod_2468(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1145(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListSettingUtil3.calcMethodHandle_822(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1305(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListSettingUtil3.class, "calcObject_1145", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

