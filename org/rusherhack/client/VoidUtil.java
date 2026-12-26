/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.IdentifierException;
import org.rusherhack.client.FileInputStreamUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingGetter;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyVisitor;

public final class VoidUtil
implements TinyVisitor {
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public void pushField(MappingGetter object, String string) {
        long l = longValue ^ 0x7F36E93E56F2L;
        VoidUtil voidUtil = object2;
        Object object2 = object;
        object = voidUtil;
        Object object3 = object2;
        object2 = object3.get(3 & 4);
        string = object3.get(4 ^ 5);
        FileInputStreamUtil.CONST_4132.put((String)object2, string);
    }

    @Override
    public void pushMethod(MappingGetter object, String string) {
        long l = longValue ^ 0x3D8C0C58CA64L;
        VoidUtil voidUtil = object2;
        Object object2 = object;
        object = voidUtil;
        Object object3 = object2;
        object2 = object3.get(5 >> 3);
        string = object3.get(5 >> 2);
        FileInputStreamUtil.CONST_4131.put((String)object2, string);
    }

    @Override
    public void pushClass(MappingGetter object) {
        long l = longValue ^ 0x5BDD8B290C56L;
        VoidUtil voidUtil = object2;
        Object object2 = object;
        object = voidUtil;
        Object object3 = object2;
        object2 = object3.get(3 & 4);
        String string = object3.get(5 >> 2);
        boolean bl = VoidUtil.isEnabled_2372();
        FileInputStreamUtil.CONST_4134.put((String)object2, string);
        if (Setting.isEnabled_2549()) {
            VoidUtil.setBool_43(!bl);
        }
    }

    public static void setBool_43(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_2372() {
        return boolValue;
    }

    public static boolean isEnabled_2373() {
        boolean bl = VoidUtil.isEnabled_2372();
        return !bl;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-8544072921339171889L, 8838212266346981571L, MethodHandles.lookup().lookupClass()).calcLong_10(257568926885431L);
        long l = longValue ^ 0xC8A79803D92L;
        listOfObject = new Object[21];
        listOfString = new String[21];
        VoidUtil.doVoid_1110();
        if (!VoidUtil.isEnabled_2373()) {
            VoidUtil.setBool_43(true);
        }
    }

    private static IdentifierException calcclass_151_530(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1390(long l, long l2) {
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
            case 1 -> 55;
            case 2 -> 28;
            case 3 -> 0;
            case 4 -> 30;
            case 5 -> 11;
            case 6 -> 32;
            case 7 -> 40;
            case 8 -> 4;
            case 9 -> 31;
            case 10 -> 52;
            case 11 -> 49;
            case 12 -> 37;
            case 13 -> 34;
            case 14 -> 58;
            case 15 -> 27;
            case 16 -> 60;
            case 17 -> 59;
            case 18 -> 15;
            case 19 -> 61;
            case 20 -> 23;
            case 21 -> 1;
            case 22 -> 38;
            case 23 -> 24;
            case 24 -> 8;
            case 25 -> 25;
            case 26 -> 21;
            case 27 -> 16;
            case 28 -> 13;
            case 29 -> 6;
            case 30 -> 3;
            case 31 -> 18;
            case 32 -> 46;
            case 33 -> 7;
            case 34 -> 48;
            case 35 -> 19;
            case 36 -> 63;
            case 37 -> 17;
            case 38 -> 45;
            case 39 -> 41;
            case 40 -> 33;
            case 41 -> 10;
            case 42 -> 5;
            case 43 -> 9;
            case 44 -> 44;
            case 45 -> 43;
            case 46 -> 20;
            case 47 -> 29;
            case 48 -> 35;
            case 49 -> 22;
            case 50 -> 54;
            case 51 -> 39;
            case 52 -> 47;
            case 53 -> 62;
            case 54 -> 53;
            case 55 -> 36;
            case 56 -> 50;
            case 57 -> 57;
            case 58 -> 14;
            case 59 -> 12;
            case 60 -> 2;
            case 61 -> 51;
            case 62 -> 26;
            default -> 56;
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
        VoidUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1110() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0006\u0010\rmj6\u0018\u0018\u0017\"\t\"\u001c";
        objectArray[1] = "B\u0014=P\u0001\u0018I\u001b,\u001f`\u0016B\u0010(E";
        objectArray[2] = "\u0012\u001cp@so\u000e\u0006r\u001ci{\u001e\u00059\u0000dnS\bv\fss\u001e\u0003t@l{\r\u001e~\u0000f4\u000f\u000bv\ndhS\u0018%@L{\r\u001e~\u0000f]\u0018\u001ac\u000bs";
        objectArray[3] = Integer.TYPE;
        VoidUtil.listOfString[3] = "java/lang/Integer";
        objectArray[4] = ":b*\u000b\\X1m;D!@\"j2\r";
        objectArray[5] = "\\A4\u0001$X@[6]>LPX}L:DV]'\u0001\u017e";
        objectArray[6] = "Gi\u0012\u000b\u001d\u0011[s\u0010W\u0007\u0005Kp[F\u0000\u0016M5\u0006@\u001b\u0010Au\u0012\u000b<\u0001\\o\u001cK\b";
        objectArray[7] = Boolean.TYPE;
        VoidUtil.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "EjMd}TYpO8g@Is\u0004)cHOv^d\u01d0";
        objectArray[9] = "^qVx4y^qA$8vD:A:8cCK\u0013ch";
        objectArray[10] = Void.TYPE;
        VoidUtil.listOfString[10] = "java/lang/Void";
        objectArray[11] = "S\u001fT\u0014{N\n_U\u0010\u0003\u0573oX\u001aU<\r\t\u001a\u0002\u001cqr";
        objectArray[12] = "rQ;(.l+\u0014$,\u0017\u0124N\r+)mw\u007f\u00000'";
        objectArray[13] = "0%hXNH1\"uZ4\u0577\rzu]\u000bOk8m\u0014F02+v^O]l4:K4";
        objectArray[14] = ">>*^zyg{5ZC\u017e\u0002b:_9b3o!Q";
        objectArray[15] = "qnIAWapiTC-pL3DYLt!n\u0016\u0003C\u0019rcN\\@t/1\u0014S-";
        objectArray[16] = "|-\u007f)'fq6qS$*`Lx95&z.|9$l\u001cu+:-1~q++gW%&(\":5!&9h\\";
        objectArray[17] = "\u0000I\u0017tw|Y\f\bpN\u0103<\u0015\u0007u4g\r\u0018\u001c{";
        objectArray[18] = "$PIQ1\u0016%WTSK\u021c\u0019\u000fTTt\u0011\u007fML\u001d9n";
        objectArray[19] = "=8fvE<<?{t?\u0139\u0000g{s\u0000;f%c:MD";
        Object[] objectArray2 = objectArray;
        objectArray[20] = "yWD}\u0004@qTHstQ-E%xD]<\u0005F;\u001d\u000109\u001f>E\\{_\u00182\u0006O@";
    }

    private static Class calcClass_994(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil.calcInt_1390(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2982(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2983(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2984(long l, long l2) {
        int n = VoidUtil.calcInt_1390(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil.calcClass_994(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil.calcClass_994(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil.calcField_2982(clazz3, string2, clazz2)) != null) {
                    VoidUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil.calcField_2983(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil.calcClass_994(133451240774007L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2982(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2983(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2984(long l, long l2) {
        int n = VoidUtil.calcInt_1390(l, l2);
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
                clazz3 = VoidUtil.calcClass_994(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil.calcClass_994(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil.calcMethod_2982(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil.calcClass_994(133451240774007L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil.calcMethod_2983(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil.calcClass_994(133451240774007L, 0L);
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

    private static MethodHandle calcMethodHandle_994(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == 'p' || c == '\u00e8' || c == '\u00fd') {
                field = VoidUtil.calcField_2984(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil.calcMethod_2984(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1401(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil.calcMethodHandle_994(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1600(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil.class, "calcObject_1401", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

