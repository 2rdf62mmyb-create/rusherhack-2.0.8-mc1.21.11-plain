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
import java.util.HashMap;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IFieldRegistryUtil
implements IFieldRegistry {
    private final HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> hashMap;
    private static String[] listOfString;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString_1;

    @Override
    public void registerField(Object object, String string, IFieldRegistry$Accessor iFieldRegistry$Accessor) {
        block2: {
            long l = longValue ^ 0x7AF184ACFFDAL;
            String[] stringArray = IFieldRegistryUtil.getStringArray_13();
            IFieldRegistryUtil iFieldRegistryUtil = object2;
            Object object2 = object;
            object = iFieldRegistryUtil;
            HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> hashMap = ((IFieldRegistryUtil)object).hashMap;
            Object object3 = object2;
            if (stringArray == null) {
                if (!hashMap.containsKey(object3)) {
                    ((IFieldRegistryUtil)object).hashMap.put(object2, new HashMap());
                }
                hashMap = ((IFieldRegistryUtil)object).hashMap;
                object3 = object2;
            }
            hashMap.get(object3).put(string, iFieldRegistry$Accessor);
            if (Setting.isEnabled_2550()) break block2;
            IFieldRegistryUtil.setStringArray_13(new String[3]);
        }
    }

    public IFieldRegistryUtil() {
        IFieldRegistryUtil iFieldRegistryUtil = this;
        iFieldRegistryUtil.hashMap = new HashMap();
    }

    @Override
    public <T> T accessField(Object object, String string) {
        long l = longValue ^ 0xB55B71F6F03L;
        String[] stringArray = IFieldRegistryUtil.getStringArray_13();
        IFieldRegistryUtil iFieldRegistryUtil = hashMap;
        HashMap<String, IFieldRegistry$Accessor> hashMap = object;
        object = iFieldRegistryUtil;
        HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> hashMap2 = ((IFieldRegistryUtil)object).hashMap;
        HashMap<String, IFieldRegistry$Accessor> hashMap3 = hashMap;
        if (stringArray == null) {
            if (!hashMap2.containsKey(hashMap3)) {
                return null;
            }
            hashMap2 = ((IFieldRegistryUtil)object).hashMap;
            hashMap3 = hashMap;
        }
        HashMap<String, IFieldRegistry$Accessor> hashMap4 = hashMap = hashMap2.get(hashMap3);
        String string2 = string;
        if (stringArray == null) {
            if (!hashMap4.containsKey(string2)) {
                return null;
            }
            hashMap4 = hashMap;
            string2 = string;
        }
        return (T)hashMap4.get(string2).getValue();
    }

    public static void setStringArray_13(String[] stringArray) {
        listOfString = stringArray;
    }

    public static String[] getStringArray_13() {
        return listOfString;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-7647044923165626325L, -1588303696242076394L, MethodHandles.lookup().lookupClass()).calcLong_10(235238895935942L);
        long l = longValue ^ 0x71C05D142B0DL;
        listOfObject = new Object[19];
        listOfString_1 = new String[19];
        IFieldRegistryUtil.doVoid_536();
        if (IFieldRegistryUtil.getStringArray_13() != null) {
            IFieldRegistryUtil.setStringArray_13(new String[2]);
        }
    }

    private static IdentifierException calcclass_151_249(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_625(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_1[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 44;
            case 1 -> 3;
            case 2 -> 46;
            case 3 -> 36;
            case 4 -> 51;
            case 5 -> 0;
            case 6 -> 40;
            case 7 -> 57;
            case 8 -> 47;
            case 9 -> 34;
            case 10 -> 18;
            case 11 -> 22;
            case 12 -> 12;
            case 13 -> 33;
            case 14 -> 23;
            case 15 -> 26;
            case 16 -> 62;
            case 17 -> 45;
            case 18 -> 25;
            case 19 -> 20;
            case 20 -> 60;
            case 21 -> 41;
            case 22 -> 32;
            case 23 -> 38;
            case 24 -> 49;
            case 25 -> 19;
            case 26 -> 35;
            case 27 -> 58;
            case 28 -> 4;
            case 29 -> 52;
            case 30 -> 30;
            case 31 -> 54;
            case 32 -> 24;
            case 33 -> 10;
            case 34 -> 29;
            case 35 -> 50;
            case 36 -> 61;
            case 37 -> 16;
            case 38 -> 8;
            case 39 -> 53;
            case 40 -> 7;
            case 41 -> 31;
            case 42 -> 55;
            case 43 -> 15;
            case 44 -> 42;
            case 45 -> 6;
            case 46 -> 63;
            case 47 -> 27;
            case 48 -> 37;
            case 49 -> 21;
            case 50 -> 1;
            case 51 -> 13;
            case 52 -> 2;
            case 53 -> 11;
            case 54 -> 17;
            case 55 -> 9;
            case 56 -> 56;
            case 57 -> 43;
            case 58 -> 28;
            case 59 -> 5;
            case 60 -> 48;
            case 61 -> 39;
            case 62 -> 14;
            default -> 59;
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
        IFieldRegistryUtil.listOfString_1[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_536() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[Kl0`\u0014GQnlz\u0000WR%}~\bQW\u007f0{\fDU%\u01b6";
        objectArray[1] = "i\u0011\u001f\u001a{Rw\u0019\u0005U\u001dFp\u0018$\u001a%";
        objectArray[2] = "-,O+2)-,Xw>&7gXi>30\u0016\n0n";
        objectArray[3] = "*f.[\u0017g6|,\u0007\rs&\u007fg\u0016\n` ::\u0010\u0011f,z.[6w1` \u001b\u0002";
        objectArray[4] = Boolean.TYPE;
        IFieldRegistryUtil.listOfString_1[4] = "java/lang/Boolean";
        objectArray[5] = "M=1\u0017_JF2 X>DM9$\u0002";
        objectArray[6] = "!BX\u001f\u0018DTbS\u0010\t\u000b)z@\u0017\u0000BA";
        objectArray[7] = "w~ag,|\u0002^jh=3\u007fFyo4z\u0017";
        objectArray[8] = Void.TYPE;
        IFieldRegistryUtil.listOfString_1[8] = "java/lang/Void";
        objectArray[9] = "W\u0004\b5GGK\u001e\ni]S[\u001dAxY[]\u0018\u001b5TBQX\u001cbFF]\u001bARs[]\u001a\u000bIPUQ\u0005\u001biL\u0016y\u0015\f~FAW\u0004";
        objectArray[10] = "H^2-%@SQ$\\\u04b3-\u0017\\yb>\u0010\u0014\u0002p;\\";
        objectArray[11] = "]y\u0006d\u0004\bZqZl{\u0011\u0003sB}\u001a\u001c\u001fVSe{A\u0016d_r@\u0017\u001d.C\u0014@\u0013^eGh@\u0003\u0000%>";
        objectArray[12] = "[8U\u0015\"N@7Cd\u01b0#\u00004\u0017\u0014$Q\u0007<K\u001c";
        objectArray[13] = "\u00171j!1\u0017P:6 X\u0002D(\u00047<\u0010DTa,)\fOo7'c\u0010)";
        objectArray[14] = "\u0010Sv5\u0016)\u000b\\`D\u0006DKJ=9\u0015tJ\u000fb<o}\u000b\u0002q>_|N]tD";
        objectArray[15] = "Cd>Y\u000fW\u0003>z\u0016e\u03eeya,\u0013\u0015L\u0005a<MU5";
        objectArray[16] = "\bs>=JF\u0013|(L\u0245+WqurQ\u0016T/|+3\u0016\t,ut\r\u0016Zv.L";
        objectArray[17] = "xIziK\u0017\u007fA&a4\n,YB\"F\u0014 CytM^<%ykE\u0004'\u001e/`\u000f\u0018A";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "q}R-I\u0013vu\u000e%6\u00195mjfD\u0010)wQ0OZ5\u0011Q/G\u0000.*\u0007$\r\u001cH*\u0018,W\u0007s|\u0013fKa";
    }

    private static Class calcClass_471(long l, long l2) {
        Class<?> clazz = null;
        int n = IFieldRegistryUtil.calcInt_625(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IFieldRegistryUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_1[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1413(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1414(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1415(long l, long l2) {
        int n = IFieldRegistryUtil.calcInt_625(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_1[n];
            int n2 = string.indexOf(8);
            Class clazz = IFieldRegistryUtil.calcClass_471(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IFieldRegistryUtil.calcClass_471(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IFieldRegistryUtil.calcField_1413(clazz3, string2, clazz2)) != null) {
                    IFieldRegistryUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IFieldRegistryUtil.calcField_1414(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IFieldRegistryUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IFieldRegistryUtil.calcClass_471(406123676875434L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1413(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1414(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1415(long l, long l2) {
        int n = IFieldRegistryUtil.calcInt_625(l, l2);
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
                String string2 = listOfString_1[n];
                int n3 = string2.indexOf(8);
                clazz3 = IFieldRegistryUtil.calcClass_471(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IFieldRegistryUtil.calcClass_471(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IFieldRegistryUtil.calcMethod_1413(clazz, string, clazz2, n2, classArray2)) != null) {
                        IFieldRegistryUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IFieldRegistryUtil.calcClass_471(406123676875434L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IFieldRegistryUtil.calcMethod_1414(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IFieldRegistryUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IFieldRegistryUtil.calcClass_471(406123676875434L, 0L);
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

    private static MethodHandle calcMethodHandle_471(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'B' || c == 'y' || c == '\u00c9') {
                field = IFieldRegistryUtil.calcField_1415(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IFieldRegistryUtil.calcMethod_1415(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'M' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_619(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IFieldRegistryUtil.calcMethodHandle_471(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_694(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IFieldRegistryUtil.class, "calcObject_619", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

