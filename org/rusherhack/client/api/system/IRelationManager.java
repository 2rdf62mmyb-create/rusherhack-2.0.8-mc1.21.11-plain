/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.world.entity.Entity;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public interface IRelationManager {
    public static final long longValue = VectorUtil.calcUtil3_2(-3976838920863553225L, -304363387434985301L, MethodHandles.lookup().lookupClass()).calcLong_10(279796661956824L);
    public static final Object[] listOfObject = new Object[15];
    public static final String[] listOfString = new String[15];

    public void addEnemy(String var1);

    default public boolean isFriend(Entity object) {
        long l = longValue ^ 0x1EC579DCB85FL;
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        return object.isFriend(((Entity)iRelationManager3).method_5477().getString());
    }

    public boolean isFriend(String var1);

    public void addFriend(String var1);

    public void removeFriend(String var1);

    default public boolean isEnemy(Entity object) {
        long l = longValue ^ 0x71603C03DA79L;
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        return object.isEnemy(((Entity)iRelationManager3).method_5477().getString());
    }

    public boolean isEnemy(String var1);

    default public void addFriend(Entity object) {
        long l = longValue ^ 0x47381521F58DL;
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        object.addFriend(((Entity)iRelationManager3).method_5477().getString());
    }

    public List<PlayerRelation> getEnemies();

    default public void removeEnemy(Entity object) {
        long l = longValue ^ 0x69ADA7B28B5EL;
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        object.removeEnemy(((Entity)iRelationManager3).method_5477().getString());
    }

    default public void removeFriend(Entity object) {
        long l = longValue ^ 0x7D6BA0664B28L;
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        object.removeFriend(((Entity)iRelationManager3).method_5477().getString());
    }

    default public void addEnemy(Entity object) {
        long l = longValue ^ 0x6082CDF67D4L;
        IRelationManager iRelationManager = iRelationManager2;
        IRelationManager iRelationManager2 = object;
        object = iRelationManager;
        IRelationManager iRelationManager3 = iRelationManager2;
        object.addEnemy(((Entity)iRelationManager3).method_5477().getString());
    }

    public void removeEnemy(String var1);

    public List<PlayerRelation> getFriends();

    static {
        IRelationManager.doVoid_125();
    }

    private static int calcInt_131(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 55;
            case 2 -> 37;
            case 3 -> 44;
            case 4 -> 36;
            case 5 -> 33;
            case 6 -> 59;
            case 7 -> 30;
            case 8 -> 25;
            case 9 -> 12;
            case 10 -> 52;
            case 11 -> 7;
            case 12 -> 34;
            case 13 -> 9;
            case 14 -> 31;
            case 15 -> 27;
            case 16 -> 15;
            case 17 -> 13;
            case 18 -> 46;
            case 19 -> 39;
            case 20 -> 26;
            case 21 -> 48;
            case 22 -> 35;
            case 23 -> 2;
            case 24 -> 51;
            case 25 -> 43;
            case 26 -> 28;
            case 27 -> 40;
            case 28 -> 6;
            case 29 -> 38;
            case 30 -> 63;
            case 31 -> 16;
            case 32 -> 49;
            case 33 -> 1;
            case 34 -> 47;
            case 35 -> 24;
            case 36 -> 61;
            case 37 -> 19;
            case 38 -> 29;
            case 39 -> 17;
            case 40 -> 8;
            case 41 -> 18;
            case 42 -> 62;
            case 43 -> 10;
            case 44 -> 42;
            case 45 -> 50;
            case 46 -> 23;
            case 47 -> 5;
            case 48 -> 54;
            case 49 -> 58;
            case 50 -> 22;
            case 51 -> 21;
            case 52 -> 53;
            case 53 -> 45;
            case 54 -> 57;
            case 55 -> 20;
            case 56 -> 41;
            case 57 -> 3;
            case 58 -> 56;
            case 59 -> 60;
            case 60 -> 0;
            case 61 -> 14;
            case 62 -> 4;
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
        IRelationManager.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_125() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00032bY=p\u00032u\u00051\u007f\u0019yu\u001b1j\u001e\b'Ei.";
        objectArray[1] = "W\u001f~\u000497W\u001fiX58MTiF5-J%8\u001fbo";
        objectArray[2] = "/.\nph#34\b,r7#7C=v?%2\u0019p{&)r\u001e'i\"%1C\u0017H3,=\u00197u8\r=\u0003?}32";
        objectArray[3] = "<1Ve\u007f&7>G*\u0002>$9Nc";
        objectArray[4] = Boolean.TYPE;
        IRelationManager.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        IRelationManager.listOfString[5] = "java/lang/Void";
        objectArray[6] = "<=7 -g72&oLi<9\"5";
        objectArray[7] = "\u00199\u001e\u001eBsI;\u0004/Yy\\6\bCk)\u001ciP/\u0005+\u0011$T\u0011Z~_3o";
        objectArray[8] = "v\u0011qh\u0014J2Z ?r\u001f G\u0000b\u001f\u0013=+wm\u0015G2S5\u007fI\u001cL\u00103?\f\f3\u0014#x\u0016v";
        objectArray[9] = "B1o\u0003GM\u0006z>T!\u000b\u0015n4\u0011L<\u001ef6\u001e!K\u0011lb\u0011Y\t\u000309o\u001a\u000fCu)\u0010\u001e\u001f\u0004oS";
        objectArray[10] = "\bD`\u0004PpL\u000f1S6-I0&\t[*^~f\u0001Q}L\u0006$\u0013\r&2Em\u000bPpUC;\u0012]L";
        objectArray[11] = "\u0000@X\u0016\f\u0003D\u000b\tAjEW\u001f\u0003\u0004\u0007q@\u001b\t\u001c\u0006?\u0000\u0013\u0003K\u0014GB\u0001_\u0010j\u0004DA\u001a\u0000\u0015\u0000T\u0006\u0000z";
        objectArray[12] = "AdrTe>\u001e1<C^o\u0015'\u0018Z$a\u001e4C\u001c7gI%;^%;\u0012[";
        objectArray[13] = "\u000b%\\l\b\u001eOn\r;nK]s.z\u000fOWs`:\u0007E\u0000a\u0018x\u0015\u0019[\u001f[~U\\K`_n\u0012F1";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "\u001fB\u001bsT8[\tJ$2e^5ArWu%BNx\u0003z]\u0000\\$X\u0004\u001eIDy\u000ec\u0018\u001f]t2";
    }

    private static Class calcClass_125(long l, long l2) {
        Class<?> clazz = null;
        int n = IRelationManager.calcInt_131(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IRelationManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_375(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_376(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_377(long l, long l2) {
        int n = IRelationManager.calcInt_131(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IRelationManager.calcClass_125(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IRelationManager.calcClass_125(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IRelationManager.calcField_375(clazz3, string2, clazz2)) != null) {
                    IRelationManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IRelationManager.calcField_376(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IRelationManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IRelationManager.calcClass_125(439217502440867L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_375(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_376(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_377(long l, long l2) {
        int n = IRelationManager.calcInt_131(l, l2);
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
                clazz3 = IRelationManager.calcClass_125(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IRelationManager.calcClass_125(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IRelationManager.calcMethod_375(clazz, string, clazz2, n2, classArray2)) != null) {
                        IRelationManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IRelationManager.calcClass_125(439217502440867L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IRelationManager.calcMethod_376(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IRelationManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IRelationManager.calcClass_125(439217502440867L, 0L);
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

    private static MethodHandle calcMethodHandle_125(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00e7' || c == '\u00f3' || c == '\u00a5') {
                field = IRelationManager.calcField_377(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IRelationManager.calcMethod_377(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'f' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_154(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IRelationManager.calcMethodHandle_125(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_157(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IRelationManager.class, "calcObject_154", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

