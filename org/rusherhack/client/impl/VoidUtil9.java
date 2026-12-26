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
import org.rusherhack.client.impl.CipherUtil39;
import org.rusherhack.client.impl.ItemUtilsUtil;
import org.rusherhack.client.impl.Mode35;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class VoidUtil9 {
    public final /* synthetic */ ItemUtilsUtil itemUtilsUtil;
    public CipherUtil39 cipherUtil39;
    public CipherUtil39 cipherUtil39_1;
    public double doubleValue;
    public double doubleValue_1;
    private static final long longValue = VectorUtil.calcUtil3_2(4030606452639918104L, 3755243937229489426L, MethodHandles.lookup().lookupClass()).calcLong_10(10576539130632L);
    private static final Object[] listOfObject = new Object[43];
    private static final String[] listOfString = new String[43];
    private static /* synthetic */ CallSite siteCS_1730;
    private static /* synthetic */ CallSite siteCS_1731;

    public void doLong(long l, float f) {
        VoidUtil9 voidUtil9;
        VoidUtil9 voidUtil92;
        float f2;
        block10: {
            double d;
            block9: {
                long l2 = longValue ^ 0x701453840B4L;
                Setting[] settingArray = SettingUtil.getSettingArray_22();
                f2 = f;
                voidUtil92 = this;
                double d2 = voidUtil92.cipherUtil39.doubleValue_1 - 0.0;
                d = d2 == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);
                if (settingArray != null) {
                    double d3;
                    if (d < 0) {
                        voidUtil92.cipherUtil39.doubleValue_1 = 1000.0;
                    }
                    d = (d3 = voidUtil92.cipherUtil39.doubleValue - 0.0) == 0.0 ? 0 : (d3 < 0.0 ? -1 : 1);
                }
                if (settingArray != null) {
                    double d4;
                    if (d < 0) {
                        voidUtil92.cipherUtil39.doubleValue = 1000.0;
                    }
                    d = (d4 = voidUtil92.cipherUtil39.doubleValue_1 - 1000.0) == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                }
                if (settingArray == null) break block9;
                if (d > 0) {
                    voidUtil92.cipherUtil39.doubleValue_1 = 0.0;
                }
                voidUtil9 = voidUtil92;
                if (settingArray == null) break block10;
                double d5 = voidUtil9.cipherUtil39.doubleValue - 1000.0;
                d = d5 == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
            }
            if (d > 0) {
                voidUtil92.cipherUtil39.doubleValue = 0.0;
            }
            l = System.currentTimeMillis() - l;
            voidUtil9 = voidUtil92;
        }
        double d = voidUtil9.doubleValue / 50.0 * (double)l;
        voidUtil9.cipherUtil39 = new CipherUtil39(voidUtil92.cipherUtil39.doubleValue_1 % 1001.0, voidUtil92.cipherUtil39.doubleValue % 1001.0);
        voidUtil9.cipherUtil39 = voidUtil92.cipherUtil39.calcCipherUtil39_2(voidUtil92.cipherUtil39_1.calcCipherUtil39_6(d));
        voidUtil9.doubleValue = MathUtils.interpolate(voidUtil9.doubleValue_1, voidUtil92.doubleValue, f2);
    }

    public void doInt_11(int n, int n2, float f) {
        VoidUtil9 voidUtil9;
        long l = longValue ^ 0x35F2B4201B19L;
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        int n3 = n;
        VoidUtil9 voidUtil92 = voidUtil9 = this;
        if (settingArray != null) {
            if (((Mode35)((Object)voidUtil92.itemUtilsUtil.enumSetting.getValue())).equals((Object)Mode35.REPEL)) {
                double d;
                VoidUtil9 voidUtil93 = voidUtil9;
                CipherUtil39 cipherUtil39 = VoidUtil9.plainSite_1730(voidUtil9.itemUtilsUtil, voidUtil93.cipherUtil39, 3368214148028980759L, l);
                double d2 = cipherUtil39.doubleValue_1;
                double d3 = cipherUtil39.doubleValue;
                d2 = (double)n3 - d2;
                d3 = (double)n2 - d3;
                double d4 = VoidUtil9.plainSite_1731(voidUtil93.itemUtilsUtil, voidUtil9.cipherUtil39, 3368214148028980759L, l).calcDouble_15(new CipherUtil39(n3, n2));
                if (d > (double)((Float)voidUtil9.itemUtilsUtil.numberSetting_5.getValue()).floatValue()) {
                    VoidUtil9 voidUtil94 = voidUtil9;
                    voidUtil94.doLong(voidUtil94.itemUtilsUtil.longValue, f);
                    return;
                }
                CipherUtil39 cipherUtil392 = new CipherUtil39(d2 / d4, d3 / d4).calcCipherUtil39_6(-1.0);
                voidUtil9.doubleValue *= (double)((Float)voidUtil9.itemUtilsUtil.numberSetting_4.getValue()).floatValue();
                voidUtil9.cipherUtil39_1 = cipherUtil392;
            }
            voidUtil92 = voidUtil9;
        }
        voidUtil92.doLong(voidUtil92.itemUtilsUtil.longValue, f);
    }

    public VoidUtil9 calcVoidUtil9(double d) {
        long l = longValue ^ 0x236EC94966B0L;
        this.doubleValue_1 = d;
        return this;
    }

    public VoidUtil9 calcVoidUtil9_1(CipherUtil39 object) {
        long l = longValue ^ 0x266E2756196AL;
        VoidUtil9 voidUtil9 = object2;
        Object object2 = object;
        object = voidUtil9;
        ((VoidUtil9)object).cipherUtil39_1 = object2;
        return object;
    }

    public VoidUtil9(ItemUtilsUtil itemUtilsUtil, CipherUtil39 object) {
        long l = longValue ^ 0x41D6C02E2AD3L;
        VoidUtil9 voidUtil9 = object2;
        Object object2 = object;
        object = voidUtil9;
        ((VoidUtil9)object).itemUtilsUtil = itemUtilsUtil;
        object();
        ((VoidUtil9)object).cipherUtil39 = object2;
    }

    static {
        VoidUtil9.doVoid_768();
    }

    private static IdentifierException calcclass_151_364(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_932(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 25;
            case 2 -> 29;
            case 3 -> 37;
            case 4 -> 58;
            case 5 -> 43;
            case 6 -> 48;
            case 7 -> 13;
            case 8 -> 1;
            case 9 -> 46;
            case 10 -> 6;
            case 11 -> 12;
            case 12 -> 56;
            case 13 -> 63;
            case 14 -> 20;
            case 15 -> 42;
            case 16 -> 38;
            case 17 -> 36;
            case 18 -> 23;
            case 19 -> 2;
            case 20 -> 59;
            case 21 -> 45;
            case 22 -> 5;
            case 23 -> 16;
            case 24 -> 62;
            case 25 -> 21;
            case 26 -> 17;
            case 27 -> 35;
            case 28 -> 0;
            case 29 -> 8;
            case 30 -> 54;
            case 31 -> 49;
            case 32 -> 55;
            case 33 -> 14;
            case 34 -> 7;
            case 35 -> 31;
            case 36 -> 9;
            case 37 -> 52;
            case 38 -> 27;
            case 39 -> 19;
            case 40 -> 44;
            case 41 -> 3;
            case 42 -> 15;
            case 43 -> 40;
            case 44 -> 50;
            case 45 -> 28;
            case 46 -> 4;
            case 47 -> 41;
            case 48 -> 53;
            case 49 -> 33;
            case 50 -> 47;
            case 51 -> 30;
            case 52 -> 51;
            case 53 -> 18;
            case 54 -> 57;
            case 55 -> 11;
            case 56 -> 24;
            case 57 -> 26;
            case 58 -> 32;
            case 59 -> 10;
            case 60 -> 22;
            case 61 -> 60;
            case 62 -> 61;
            default -> 34;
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
        VoidUtil9.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_768() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "K\u001b\u001c#eVW\u0001\u001e\u007f\u007fBG\u0002Un{JA\u0007\u000f#~NT\u0005U\u039a";
        objectArray[1] = "a\u0007\u0011\nG|}\u001d\u0013V]hm\u001eXGY`k\u001b\u0002\n\\d~\u0019X\u0540";
        objectArray[2] = Double.TYPE;
        VoidUtil9.listOfString[2] = "java/lang/Double";
        objectArray[3] = "nh\u0019k\b^rr\u001b7\u0012JbqP&\u0015Yd4\u000b1\u0013Gr43$\u000eCTn\u0017)\t";
        objectArray[4] = "?'9\u0017c\b4((X\u001e\u001d&2*\u001b";
        objectArray[5] = Long.TYPE;
        VoidUtil9.listOfString[5] = "java/lang/Long";
        objectArray[6] = "\u0002\u0000\\!W\u0004\u0002\u0000K}[\u000b\u0018KKc[\u001e\u001f:\u0019:\u000b";
        objectArray[7] = "5\u0004UH>-)\u001eW\u0014$99\u001d\u001c\u0005 1?\u0018FH%5*\u001a\u001c\u023f";
        objectArray[8] = "j!;yCdC\u0018'cA8Y\f7`\n)^\u001f1%W/E\u0019=eCdb\b \u007fM$VV";
        objectArray[9] = ";\tdu\t.'\u0013f)\u0013:7\u0010-8\u001721\u0015wu\u00126$\u0017-\u0091";
        objectArray[10] = "@_\u001d,\u0012A\\E\u001fp\bULFTa\u000fFJ\u0003\tg\u0014@FC\u001d,%ZZ@)g\u0014@FC\u001d";
        objectArray[11] = "rC\u0007\u0006=}nY\u0005Z'i~ZNK zx\u001f\u0013M;|t_\u0007\u0006\u001cmiE\tF(";
        objectArray[12] = "Z\u000bq\u000eieQ\u0004`A\bkZ\u000fd\u001b";
        objectArray[13] = "Nxm)\u0006*Rbou\u001c>Ba$d\u001b-D$yb\u0000+Hdm):*Lhou':U~ci\u0013";
        objectArray[14] = Float.TYPE;
        VoidUtil9.listOfString[14] = "java/lang/Float";
        objectArray[15] = Void.TYPE;
        VoidUtil9.listOfString[15] = "java/lang/Void";
        objectArray[16] = "\u007fWhCM\u0000cMj\u001fW\u0014sN!\u000eS\u001cuK{CV\u0018`I!\u044c";
        objectArray[17] = "v_A\u0016rk}PPY\u001aks_C";
        objectArray[18] = Boolean.TYPE;
        VoidUtil9.listOfString[18] = "java/lang/Boolean";
        objectArray[19] = "l:-\u001a5\u0017| )b\u0370i>;1\t;\u0015a1\u007f^";
        objectArray[20] = "n=\u0019s\u0004M.-_t{\u00132-\u000b4\u0003\u001508\u001a#{K%.\r\u007f\u0007\u0014/`ZNB\u0003+:W2\u001d\temfw\n\r?`\u001a(\u0000ChQ_?\u0004\u0019e-\u00005JNT";
        objectArray[21] = "hy\u00046Uv8\u007f\u001f-4\u03c6V8MyH&gh\u00146\u000b";
        objectArray[22] = "\"w\nv3\u00182m\u000e\u000e\u046efpv\u0016e=\u001a/|X2";
        objectArray[23] = "^\u0004(A\u0015:\u000eZ8\u0011x\u0220g\u00072Q\u0013o\u001bX8\u001fD";
        objectArray[24] = "ctx\u0016\u00073ilx\u0001hh$qk\u0014\u000e\u007f\u0005jt\u0014-b=op\u0002h8$prB\u001a{<f-y";
        objectArray[25] = "l\u0003]on\u0018<\u0005Ft\u000f\u0549RFPdlL \u0005Hr3";
        objectArray[26] = "\u0003\\^!\u0018\u0003X\u0019V#tWQ\\d,\u0010EQ \n:\u0005\u0002V[DuKS<";
        objectArray[27] = "\u001efl\u0007C}N8|W.\u048f'ev\u0017E([:|Y\u0012";
        objectArray[28] = "y\u0012en\u0015Ii\ba\u0016C7.\f=sU\tm\u0005bu*\u000b|Yci\u0014Hu\u0006e\u0016";
        objectArray[29] = "s~A\u0014L&#xZ\u000f-\u0126M1^\u000bS\"-pX[N";
        objectArray[30] = "\u0002\u0010\\jWi\\\u0001\\g*\u0291>S\u001edC{F\\Vo\u0010\u0012";
        objectArray[31] = "T\rBd\u0003hD\u0017F\u001c\u0103\u0016\u0004\u0000Z\u007f\u0007dG\u0018L <'O\r\u0019|\u0004/\u000fBP\u001cUkVD^$].\u0005\u001a!";
        objectArray[32] = "@\rV#\u0019s\u0010SFst\u0294y\u000eL3\u001f&\u0005QF}H\u0017@\rV#\u0019s\u0010SFst";
        objectArray[33] = "SQ\rU\t-CK\t-\u02a9S\u0001\u001b\u0005B[7QE\u0015\u0012";
        objectArray[34] = "wOCP\\\u001cgUG(\u02c9b%\u0005KG\u000e\u0006u[[\u0017";
        objectArray[35] = "\u007fM;gl\u0003/K |\r\u051bA\u0002$xs\u0007!C\"(n";
        objectArray[36] = "u4Y\rsL%jI]\u001e\u0568L7\b\tqE(gV\u0019!(u\u007fM\t/T*u\u0003^\u001e";
        objectArray[37] = "m=\n\u0018\u0011\u0017=c\u001aH|5T>[\u001c\u0013\u001e0n\u0005\fCsm=\n\u0018\u0011\u0017=c\u001aH|";
        objectArray[38] = "W>\f\u0013`\u0013OkM\u001a\u0006vp\nq2\u0006FQbY\u00109^\u0004#P";
        objectArray[39] = "RNM+#\u0017VH[(QE]\u0011]7\u000fB]\u000bYK`[INTsh\u001b\u0006\u00074";
        objectArray[40] = "\u0006<S\u000bZ\u0012V:H\u0010;\u012e8{\u0019\u0010T\u0010\\+G\u0000\u0004}\u0001xH\u0014V\u0019Q&XD;";
        objectArray[41] = "\u0002\u0000\bhe\"\u0012\u001a\f\u0010\u00ac\\W\u000e\u001b`;3\u0007\b\u0000{";
        Object[] objectArray2 = objectArray;
        objectArray[42] = "N;\n9d\u000eVnK0\u0002\\]*S8y1\u0014(KfhJZg\u00057\u0002ZC3_,a[\u0014i]\\";
    }

    private static Class calcClass_680(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil9.calcInt_932(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil9.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2040(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2041(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2042(long l, long l2) {
        int n = VoidUtil9.calcInt_932(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil9.calcClass_680(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil9.calcClass_680(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil9.calcField_2040(clazz3, string2, clazz2)) != null) {
                    VoidUtil9.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil9.calcField_2041(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil9.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil9.calcClass_680(905424619144008L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2040(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2041(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2042(long l, long l2) {
        int n = VoidUtil9.calcInt_932(l, l2);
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
                clazz3 = VoidUtil9.calcClass_680(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil9.calcClass_680(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil9.calcMethod_2040(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil9.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil9.calcClass_680(905424619144008L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil9.calcMethod_2041(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil9.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil9.calcClass_680(905424619144008L, 0L);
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

    private static MethodHandle calcMethodHandle_680(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == 'W' || c == '\u00e6' || c == '\u00ca') {
                field = VoidUtil9.calcField_2042(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil9.calcMethod_2042(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'u' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_933(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil9.calcMethodHandle_680(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1058(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ CallSite plainSite_1730_init() {
        return VoidUtil9.calcCallSite_1058(MethodHandles.lookup(), "$", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/CipherUtil39;", null));
    }

    private static /* synthetic */ CipherUtil39 plainSite_1730(Object object, Object object2, long l, long l2) {
        return ((ItemUtilsUtil)object).calcCipherUtil39((CipherUtil39)object2);
    }

    private static /* synthetic */ CallSite plainSite_1731_init() {
        return VoidUtil9.calcCallSite_1058(MethodHandles.lookup(), "$", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/CipherUtil39;", null));
    }

    private static /* synthetic */ CipherUtil39 plainSite_1731(Object object, Object object2, long l, long l2) {
        return ((ItemUtilsUtil)object).calcCipherUtil39((CipherUtil39)object2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil9.class, "calcObject_933", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

