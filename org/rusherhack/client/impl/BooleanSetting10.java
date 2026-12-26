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
import org.rusherhack.client.impl.AnimationUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class BooleanSetting10
extends BooleanSetting {
    public final /* synthetic */ AnimationUtil animationUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(-3454686121574610630L, 3865809072279618460L, MethodHandles.lookup().lookupClass()).calcLong_10(4810767326318L);
    private static final Object[] listOfObject = new Object[30];
    private static final String[] listOfString = new String[30];

    public BooleanSetting10(AnimationUtil animationUtil, String string, Boolean object) {
        BooleanSetting10 booleanSetting10 = object2;
        Object object2 = object;
        object = booleanSetting10;
        ((BooleanSetting10)object).animationUtil = animationUtil;
        ((BooleanSetting)object)(string, (Boolean)object2);
    }

    public void setBoolean(Boolean bl) {
        long l = longValue ^ 0x9E4AB943CB9L;
        BooleanSetting10 booleanSetting10 = this;
        boolean bl2 = booleanSetting10.animationUtil.hashMap_1.values().stream().anyMatch(booleanSetting -> {
            long l = longValue ^ 0x12F5A86C2C50L;
            int n = VoidUtil8.getInt_78();
            boolean bl = (Boolean)booleanSetting.getValue();
            if (n == 0) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        Object object = this = booleanSetting10.animationUtil.hashMap_1.values().iterator();
        while (object.hasNext()) {
            ((BooleanSetting)this.next()).setValue(bl2);
            object = this;
        }
    }

    static {
        BooleanSetting10.doVoid_990();
    }

    private static IdentifierException calcclass_151_471(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1231(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 60;
            case 2 -> 30;
            case 3 -> 58;
            case 4 -> 18;
            case 5 -> 25;
            case 6 -> 57;
            case 7 -> 53;
            case 8 -> 23;
            case 9 -> 9;
            case 10 -> 54;
            case 11 -> 34;
            case 12 -> 2;
            case 13 -> 38;
            case 14 -> 20;
            case 15 -> 55;
            case 16 -> 5;
            case 17 -> 47;
            case 18 -> 42;
            case 19 -> 0;
            case 20 -> 14;
            case 21 -> 4;
            case 22 -> 46;
            case 23 -> 41;
            case 24 -> 56;
            case 25 -> 40;
            case 26 -> 10;
            case 27 -> 51;
            case 28 -> 16;
            case 29 -> 26;
            case 30 -> 37;
            case 31 -> 19;
            case 32 -> 17;
            case 33 -> 6;
            case 34 -> 24;
            case 35 -> 45;
            case 36 -> 36;
            case 37 -> 22;
            case 38 -> 7;
            case 39 -> 31;
            case 40 -> 33;
            case 41 -> 52;
            case 42 -> 59;
            case 43 -> 44;
            case 44 -> 28;
            case 45 -> 8;
            case 46 -> 3;
            case 47 -> 50;
            case 48 -> 61;
            case 49 -> 13;
            case 50 -> 39;
            case 51 -> 29;
            case 52 -> 15;
            case 53 -> 49;
            case 54 -> 48;
            case 55 -> 35;
            case 56 -> 12;
            case 57 -> 62;
            case 58 -> 43;
            case 59 -> 1;
            case 60 -> 21;
            case 61 -> 32;
            case 62 -> 63;
            default -> 11;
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
        BooleanSetting10.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_990() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[\u0005\u001b>*\u001dG\u001f\u0019b0\tW\u001cRs7\u001aQY\u000fu,\u001c]\u0019\u001b>\u000b\r@\u0003\u0015~?";
        objectArray[1] = "OD\u0005\u001d*\u001dDK\u0014RK\u0013O@\u0010\b";
        objectArray[2] = "f/\u001c1uaz5\u001emouj6U|k}l3\u000f1nyy1U\u0363";
        objectArray[3] = Integer.TYPE;
        BooleanSetting10.listOfString[3] = "java/lang/Integer";
        objectArray[4] = "\u001d^4tO \u0016Q%;##\u0018S't\u000f";
        objectArray[5] = Boolean.TYPE;
        BooleanSetting10.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "\u0006\u0012K*#n\u001a\bIv9z\n\u000b\u0002g=r\f\u000eX*8v\u0019\f\u0002\u04ee";
        objectArray[7] = "\t\u001fkS(\n\t\u001f|\u000f$\u0005\u0013T|\u0011$\u0010\u0014%.Ht";
        objectArray[8] = Void.TYPE;
        BooleanSetting10.listOfString[8] = "java/lang/Void";
        objectArray[9] = "n_\u0013\u0001jtrE\u0011]p`bFZLthdC\u0000\u0001qlqAZ\\";
        objectArray[10] = "*3jU7k4;p\u001ajj27}Y7M4 yUt";
        objectArray[11] = " s\u000b\u001dN\u001f>{\u0011R\u0006\u001f$q\t\u0015\u000f\u0004dB\u000f\u0019\u0004\u0003)s\t\u0019";
        objectArray[12] = "\u0018^\r}M_\u0006V\u00172*^\u0017M\u001ah\fX";
        objectArray[13] = "dT1wDqz\\+8\"e}]\nw\u001a";
        objectArray[14] = " o#\u001cY\u0019>g9S4\u0003&b0\u001e\u0003\u0005%`";
        objectArray[15] = "<_v\u001f,7~[6g44~9e\u000324\u0002^`_,3x\u0007o\u0015(Y?\u001ce\u0004- z\u0018`\u0015O";
        objectArray[16] = "\u0001\f\\Wp+C\b\u001c/|(CjOKn(?\rJ\u0017p/ETE]tE";
        objectArray[17] = "lwjlB1mw`39\u024eP&oyS?kyldX";
        objectArray[18] = "\f^BP)\rA\u000e\rRJ\u0006UO6F6\u0004S>C\u0011z\u001e\b\u0002\u000eT!\u00013\u0005\rWt\u000e]\u0007\tT o";
        objectArray[19] = "t\"p\t!/0=h\rBo':|\u001f\u0005\u007fNe\u007f\n|p g{\t(\u0011t\"p\t!/0=h\rB";
        objectArray[20] = "+&k\u0012\"\u0017}s?\u001dF\u01bc\u0012y;N T/14\u0001#l";
        objectArray[21] = "-\u001447\u0017\u001c&E#?{\u001ap\t.\u0007B\u0010%\u001a8}\u001b\u001fo\u001eR";
        objectArray[22] = "a_{Fl{`_q\u0019\u0017\u025f]\n`Rl&cN\u007fJhE`Ku@u<%OpQ\u0017";
        objectArray[23] = "O\u007f\u0001\u0019f \u000b`\u0019\u001d\u0005t\u0012d\u0014\u000flx+j\u0014\u001fh\u001eN}\b\\dpLy\u000b\b\u0005";
        objectArray[24] = ":B\r\u00179\u001beA\u0010\u001c\t\u03fb\u0004\u0011C\u0000lO~MMBl";
        objectArray[25] = "7*:1\u001a\u0019%n99u\u0019\"~->\t\u001f$\u0013g:\u0013H2slk\u0004@^";
        objectArray[26] = "Pd\u0004hvcB \u0007`\u0019yE'\u0004g|\u0002\u0006=Xqz`Km\u0017s\u0019";
        objectArray[27] = "QX.;7kPX$dL>m\n%grd\u000b\\\"b/UP[p`}3\u0006\\u=L";
        objectArray[28] = "IHAIG1B\u0019VA+1\u0010^a\u0014[-y\u001eY\u0001\u00150\u0017\u001c]\u0002AQ";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "fI9\u001cT+:G{\u001c;/>\u00139\u0014@Q>N)\u001fT0,\n*\u0017;";
    }

    private static Class calcClass_888(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanSetting10.calcInt_1231(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanSetting10.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2664(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2665(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2666(long l, long l2) {
        int n = BooleanSetting10.calcInt_1231(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting10.calcClass_888(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting10.calcClass_888(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting10.calcField_2664(clazz3, string2, clazz2)) != null) {
                    BooleanSetting10.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting10.calcField_2665(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting10.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting10.calcClass_888(138278632409988L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2664(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2665(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2666(long l, long l2) {
        int n = BooleanSetting10.calcInt_1231(l, l2);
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
                clazz3 = BooleanSetting10.calcClass_888(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting10.calcClass_888(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting10.calcMethod_2664(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting10.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting10.calcClass_888(138278632409988L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting10.calcMethod_2665(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting10.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting10.calcClass_888(138278632409988L, 0L);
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

    private static MethodHandle calcMethodHandle_888(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cd' || c == '\u00ff' || c == '\u00e2' || c == 'B') {
                field = BooleanSetting10.calcField_2666(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanSetting10.calcMethod_2666(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1242(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSetting10.calcMethodHandle_888(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1415(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting10.class, "calcObject_1242", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

