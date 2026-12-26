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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.JsonElementUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IBindableUtil {
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public boolean calcBool_108(String object) {
        long l = longValue ^ 0x7E5D16AB38ADL;
        Setting[] settingArray = IBindableUtil.getSettingArray_23();
        IBindableUtil iBindableUtil = object2;
        Object object2 = object;
        object = iBindableUtil;
        Object object3 = object2 = ((IBindableUtil)object).calcJsonElementUtil_2((String)object2);
        if (settingArray != null) {
            if (object3 == null) {
                return 3 >> 2;
            }
            object3 = JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().remove(object2);
        }
        return (4 ^ 5) != 0;
    }

    public List<JsonElementUtil> getList() {
        ArrayList<JsonElementUtil> arrayList;
        block2: {
            long l = longValue ^ 0x130C841BCBBAL;
            IBindableUtil iBindableUtil = jsonElementUtil;
            arrayList = new ArrayList<JsonElementUtil>();
            Setting[] settingArray = IBindableUtil.getSettingArray_23();
            for (Object object : JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().keySet()) {
                if (settingArray != null) {
                    if (!(object instanceof JsonElementUtil)) continue;
                    object = jsonElementUtil;
                }
                JsonElementUtil jsonElementUtil = (JsonElementUtil)object;
                arrayList.add(jsonElementUtil);
                if (settingArray != null) continue;
            }
            if (Setting.isEnabled_2550()) break block2;
            IBindableUtil.setSettingArray_23(new Setting[4]);
        }
        return arrayList;
    }

    public JsonElementUtil calcJsonElementUtil_1(String string) {
        long l = longValue ^ 0x130122D240AFL;
        Setting[] settingArray = IBindableUtil.getSettingArray_23();
        IBindableUtil iBindableUtil = jsonElementUtil2;
        JsonElementUtil jsonElementUtil = iBindableUtil.calcJsonElementUtil_2(string);
        if (settingArray != null) {
            if (jsonElementUtil != null) {
                return null;
            }
            jsonElementUtil = new JsonElementUtil();
        }
        JsonElementUtil jsonElementUtil2 = jsonElementUtil;
        jsonElementUtil.setString(string);
        JsonElementUtil jsonElementUtil3 = jsonElementUtil2;
        JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().register(jsonElementUtil3);
        return jsonElementUtil3;
    }

    public boolean calcBool_109(JsonElementUtil object) {
        long l = longValue ^ 0x377FB82A9C43L;
        IBindableUtil iBindableUtil = object2;
        Object object2 = object;
        object = iBindableUtil;
        JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().unregister((IBindable)object2);
        return (3 & 5) != 0;
    }

    public JsonElementUtil calcJsonElementUtil_2(String string) {
        long l = longValue ^ 0x75388A4FACE4L;
        IBindableUtil iBindableUtil = iterator;
        Iterator<JsonElementUtil> iterator = iBindableUtil.getList().iterator();
        Setting[] settingArray = IBindableUtil.getSettingArray_23();
        while (iterator.hasNext()) {
            JsonElementUtil jsonElementUtil = (JsonElementUtil)iterator.next();
            while (jsonElementUtil.getName().equalsIgnoreCase(string)) {
                JsonElementUtil jsonElementUtil2;
                jsonElementUtil = jsonElementUtil2;
                if (settingArray == null) continue;
                return jsonElementUtil;
            }
        }
        return null;
    }

    public static String calcString_731(String string) {
        long l = longValue ^ 0x47BF07AFF79EL;
        String string2 = string;
        int n = 2 ^ 3;
        int n2 = string2.length();
        int n3 = n2 - (3 & 5);
        char[] cArray = new char[n2];
        int n4 = 3 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 4 << 4 ^ n << n;
        int n5 = n3;
        int n6 = 4 << 3 ^ (3 ^ 5);
        while (n5 >= 0) {
            int n7 = n3--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n6);
            if (n3 < 0) break;
            int n8 = n3--;
            cArray[n8] = (char)(string2.charAt(n8) ^ n4);
            n5 = n3;
        }
        return new String(cArray);
    }

    public static void setSettingArray_23(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_23() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(5631323127300010618L, 6751697772302365104L, MethodHandles.lookup().lookupClass()).calcLong_10(187428666414878L);
        long l = longValue ^ 0x633CC51446B6L;
        listOfObject = new Object[45];
        listOfString = new String[45];
        IBindableUtil.doVoid_778();
        if (IBindableUtil.getSettingArray_23() == null) {
            IBindableUtil.setSettingArray_23(new Setting[3]);
        }
    }

    private static IdentifierException calcclass_151_367(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_943(long l, long l2) {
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
            case 2 -> 17;
            case 3 -> 31;
            case 4 -> 40;
            case 5 -> 57;
            case 6 -> 43;
            case 7 -> 58;
            case 8 -> 33;
            case 9 -> 49;
            case 10 -> 13;
            case 11 -> 50;
            case 12 -> 3;
            case 13 -> 20;
            case 14 -> 12;
            case 15 -> 5;
            case 16 -> 16;
            case 17 -> 7;
            case 18 -> 46;
            case 19 -> 2;
            case 20 -> 29;
            case 21 -> 21;
            case 22 -> 32;
            case 23 -> 52;
            case 24 -> 35;
            case 25 -> 9;
            case 26 -> 47;
            case 27 -> 28;
            case 28 -> 24;
            case 29 -> 59;
            case 30 -> 19;
            case 31 -> 23;
            case 32 -> 10;
            case 33 -> 26;
            case 34 -> 60;
            case 35 -> 25;
            case 36 -> 51;
            case 37 -> 61;
            case 38 -> 53;
            case 39 -> 54;
            case 40 -> 27;
            case 41 -> 62;
            case 42 -> 8;
            case 43 -> 56;
            case 44 -> 1;
            case 45 -> 14;
            case 46 -> 63;
            case 47 -> 34;
            case 48 -> 44;
            case 49 -> 36;
            case 50 -> 30;
            case 51 -> 15;
            case 52 -> 55;
            case 53 -> 4;
            case 54 -> 48;
            case 55 -> 11;
            case 56 -> 45;
            case 57 -> 18;
            case 58 -> 6;
            case 59 -> 37;
            case 60 -> 42;
            case 61 -> 0;
            case 62 -> 22;
            default -> 41;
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
        IBindableUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_778() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "9\rf>Up2\u0002wq(h!\u0005~8";
        objectArray[1] = Integer.TYPE;
        IBindableUtil.listOfString[1] = "java/lang/Integer";
        objectArray[2] = Character.TYPE;
        IBindableUtil.listOfString[2] = "java/lang/Character";
        objectArray[3] = "! :I.&=:8\u001542-9s\u00040:+<)I5>>>s\u03ce";
        objectArray[4] = "[DCwf4[DT+j;A\u000fT5j.F~\u0006l:";
        objectArray[5] = "KOHX\nhbvTB\b4xbDAC%\u007fqB\u0004\u001e#dwND\nhCfS^\u0004(w8";
        objectArray[6] = ")b]O\b\u0013\u0000[AU\nO\u001aOQVA^\u001d\\W\u0013\u001cX\u0006Z[S\b\u0013!KFI\u0006S\u0015\u0015";
        objectArray[7] = Void.TYPE;
        IBindableUtil.listOfString[7] = "java/lang/Void";
        objectArray[8] = "f!Q~79z;S\"--j8\u00183*>l}T9+('\u0011_>!\u0001h=W7 >K2E5";
        objectArray[9] = "|l)IQ\u0002`v+\u0015K\u0016pu`\u0004L\u0005v0,\u000eM\u0013=W\f\u000eM\u0013r|\"\u0002";
        objectArray[10] = "\u0011\u0003\u0007\u0010X/\r\u0019\u0005LB;\u001d\u001aN]F3\u001b\u001f\u0014\u0010\u0475";
        objectArray[11] = "$?!M\b\f8%#\u0011\u0012\u0018(&h\u0000\u0016\u0010.#2M\u0013\u0014;!h\u0163";
        objectArray[12] = "n\tN i\u001dr\u0013L|s\tb\u0010\u0007mw\u0001d\u0015] r\u0005q\u0017\u0007\u01f5";
        objectArray[13] = "DR\u0005L7J@O\u0005]*J\u0003@JJ-VYOG\u00176AGCHM*\rbDA\\:W\u001fiIS<@YkJI";
        objectArray[14] = "a8\u0007\u00115!j7\u0016^T/a<\u0012\u0004";
        objectArray[15] = "\u000f\u0003~),0\u0011\u000bdfN,\u0016\u0016";
        objectArray[16] = Boolean.TYPE;
        IBindableUtil.listOfString[16] = "java/lang/Boolean";
        objectArray[17] = "0Dx\u001db=,^zAx)<]1P\u007f::\u0018lVd<6Xx\u001dC-+Bv]w";
        objectArray[18] = "\u0011Q\u000el\u0017,\u0015L\u000e}\n,VCAj\r0\fLL7\u0016'\u0012@Cm\nk7GJ|\u001a1+@T";
        objectArray[19] = "\u0017\u000f8V,\u0010\u0013\u00128G1\u0010P\u001dwP6\f\n\u0012z\r-\u001b\u0014\u001euW1W1\u0019|F!\r7\u000fsQ#\r\u0011\t";
        objectArray[20] = "g\u0012*K@\u0018y\u001a0\u0004'\u0019h\u0001=^\u0001\u001f";
        objectArray[21] = "<}e$\u001f\u0002 ggx\u0005\u00160d,i\u0001\u001e6av$\f\u0007:!`c\u0003\u0013}F@c\u0003\u0013\u001enlk\n\u0012!";
        objectArray[22] = "\u0002K#e\u0013 @P:\u001eD!WZ\u000bb/x\u000eI=\u007fH9O_|\u001e\u00169C]~rAz\u0006IB";
        objectArray[23] = "\u007fS0\u001a!K'C<P@\u04a0E\u0000'J;\t$B<S@\u0005?\u0007uW<\u0005=_(+";
        objectArray[24] = "\u000e\u0006&dR\u000b\b\u0004*9-\u001f\u000e\u0014;}Q\b\u0019{d6]U\u001f\u001a;dNZcFbt\u001cUZ\u001d;=\u0014e";
        objectArray[25] = "sJ\u000ef\rR+Z\u0002,l\u0148IOK7\tU7G\u0019;S,";
        objectArray[26] = "\u00029WY>g\nk[\u0003Gp\u0004l7Uw#\u000e?WC$b\u0015\u0000]\u0000zb\fbQ\u0005%kh";
        objectArray[27] = "\u0018\u0006cH{\u000e^KtFF\u000fH\bD[ \f\u007f\u0019a[=\u001c_\u0005\u000e\u000b|\u000f]DpX!^Dt";
        objectArray[28] = "i\u001f\u0002\t:-?UM\u0004^\u03cf\u0003\u0005AP%pa\tD\u000f,\u0014";
        objectArray[29] = " 3N.[t{k\rb$m7=M:Xk1P[5E='\"M/\u001bmK";
        objectArray[30] = "9(Oc%pa8C)D\u057a\u0003{^k*5;\u007fTl5\u000e";
        objectArray[31] = "O:\u007f\u001ah]\u001cg.\u0003X@\u0013qK\u000f$#\u0015ci\u001f'[N;*SX";
        objectArray[32] = "\nj34 \u000bHq*Oq\u0013Kh64]\u0005Pf(\"W\u0003MlRsw\u000bM=31l\u00126knrg\u000eTgk-nj";
        objectArray[33] = "`Pxc,&oIyyI9`Ad\u0000 o7W'`6<vL\u0018";
        objectArray[34] = "\u0010\"lCdTH2`\t\u0005\u0142*q}Kk\u0011\u0012uwLt*\u0017ubC5\u0013L,+K\u0005";
        objectArray[35] = ">m Jmo>ox\u0017\u0011\u042a\u000e+p\u0012j/oik\u000b\u0011.6e*C(uo,\"s";
        objectArray[36] = "6m\\\u007f;1tvE\u0004c=liAd\u0007i:oBe`({y\u0003\u0004";
        objectArray[37] = "\u000b\u001fz<.!MRm2\u00132P\u0017z!r4J\u0000mN-\u007fF]k/r-UR\u0017s+=\u0007].(rt\u000fm";
        objectArray[38] = "\u000e\u0006rXjt\u0006T~\u0002\u0013k\u0018RhTom\u001e?\u007f\\si\u0001FpErsd";
        objectArray[39] = "Lc\u0018R{?La@\u000f\u0007,\u0011ee\u0002b.|%H\n|\u007f\u001dgS\u0013\u0007";
        objectArray[40] = "HC-y\u0014AJ\u0018zj{\u0493w\u0010+s\u0005\u0013\u0005C\u007fr\u0015z";
        objectArray[41] = "W'\u0011\u0002\rvX>\u0010\u0018hoS=7\f\u0018s:,M\\\u0013kX H\u0003\u001a\u000f";
        objectArray[42] = "`dI<dtb?\u001e/\u000b\u0387_8\u0012o` d:I8s";
        objectArray[43] = "$[ix\u001e||Ke2\u007fk\u001e\u000f( \u0003:'\fj.\u0002\u0002%\t|5G;&Kr4\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "[O:\u001der\b\u0012k\u0004Uv\u0007\u00102\u001b8\f\u0003Eo\u0003jl\u0015\u0016.\u0018UeZO3Z5s\t\u000e(e";
    }

    private static Class calcClass_689(long l, long l2) {
        Class<?> clazz = null;
        int n = IBindableUtil.calcInt_943(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IBindableUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2067(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2068(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2069(long l, long l2) {
        int n = IBindableUtil.calcInt_943(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IBindableUtil.calcClass_689(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IBindableUtil.calcClass_689(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IBindableUtil.calcField_2067(clazz3, string2, clazz2)) != null) {
                    IBindableUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IBindableUtil.calcField_2068(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IBindableUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IBindableUtil.calcClass_689(1038375693602382L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2067(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2068(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2069(long l, long l2) {
        int n = IBindableUtil.calcInt_943(l, l2);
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
                clazz3 = IBindableUtil.calcClass_689(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IBindableUtil.calcClass_689(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IBindableUtil.calcMethod_2067(clazz, string, clazz2, n2, classArray2)) != null) {
                        IBindableUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IBindableUtil.calcClass_689(1038375693602382L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IBindableUtil.calcMethod_2068(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IBindableUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IBindableUtil.calcClass_689(1038375693602382L, 0L);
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

    private static MethodHandle calcMethodHandle_689(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == 'a' || c == 'F' || c == '\u00f5') {
                field = IBindableUtil.calcField_2069(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IBindableUtil.calcMethod_2069(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_946(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IBindableUtil.calcMethodHandle_689(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1072(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IBindableUtil.class, "calcObject_946", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

