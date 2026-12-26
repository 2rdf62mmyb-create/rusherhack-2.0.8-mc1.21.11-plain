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
import java.util.Collection;
import net.minecraft.world.entity.player.Input;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public interface IServerState {
    public static final long longValue = VectorUtil.calcUtil3_2(-6208543168089308001L, 1760744890219996486L, MethodHandles.lookup().lookupClass()).calcLong_10(82222493661469L);
    public static final Object[] listOfObject = new Object[5];
    public static final String[] listOfString = new String[5];

    public float getPing();

    public int getPlayerSlot();

    default public float getTPS() {
        long l = longValue ^ 0x6ED2796E1EBFL;
        return this.getTPS(3 >> 1);
    }

    public float getPlayerPitch();

    public float getPlayerYaw();

    public Collection<net.minecraft.client.multiplayer.PlayerInfo> getOnlinePlayers();

    public long getLastUpdate();

    public float getTPS(boolean var1);

    public double getPlayerY();

    public net.minecraft.world.entity.player.Input getInput();

    public boolean isPlayerSprinting();

    public double getPlayerX();

    public double getPlayerZ();

    public String getServerIP();

    public boolean isPlayerSneaking();

    static {
        IServerState.doVoid_127();
    }

    private static int calcInt_133(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 22;
            case 2 -> 33;
            case 3 -> 36;
            case 4 -> 0;
            case 5 -> 16;
            case 6 -> 53;
            case 7 -> 9;
            case 8 -> 18;
            case 9 -> 17;
            case 10 -> 57;
            case 11 -> 32;
            case 12 -> 63;
            case 13 -> 41;
            case 14 -> 12;
            case 15 -> 5;
            case 16 -> 8;
            case 17 -> 55;
            case 18 -> 58;
            case 19 -> 62;
            case 20 -> 61;
            case 21 -> 34;
            case 22 -> 29;
            case 23 -> 46;
            case 24 -> 59;
            case 25 -> 24;
            case 26 -> 44;
            case 27 -> 52;
            case 28 -> 2;
            case 29 -> 60;
            case 30 -> 48;
            case 31 -> 31;
            case 32 -> 10;
            case 33 -> 15;
            case 34 -> 19;
            case 35 -> 51;
            case 36 -> 28;
            case 37 -> 26;
            case 38 -> 20;
            case 39 -> 56;
            case 40 -> 37;
            case 41 -> 13;
            case 42 -> 40;
            case 43 -> 30;
            case 44 -> 39;
            case 45 -> 14;
            case 46 -> 54;
            case 47 -> 50;
            case 48 -> 43;
            case 49 -> 35;
            case 50 -> 1;
            case 51 -> 21;
            case 52 -> 11;
            case 53 -> 47;
            case 54 -> 45;
            case 55 -> 42;
            case 56 -> 7;
            case 57 -> 49;
            case 58 -> 23;
            case 59 -> 25;
            case 60 -> 6;
            case 61 -> 27;
            case 62 -> 38;
            default -> 4;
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
        IServerState.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_127() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "r\u0010^Vuzn\n\\\non~\t\u0017\u001bkfx\fMVf\u007ftLJ\u0001t{x\u000f\u00171Tjo\u0014\\\nT{|\u0016\\";
        objectArray[1] = Boolean.TYPE;
        IServerState.listOfString[1] = "java/lang/Boolean";
        objectArray[2] = Float.TYPE;
        IServerState.listOfString[2] = "java/lang/Float";
        objectArray[3] = "\u000b\u0000`2O\u001a\u0000\u000fq}.\u0014\u000b\u0004u'";
        Object[] objectArray2 = objectArray;
        objectArray[4] = "tNV\u00185v'YCgaxayt<\u000e,vD\u0016\u0003rd#_Mg7t%YS\\>ufE,";
    }

    private static Class calcClass_127(long l, long l2) {
        Class<?> clazz = null;
        int n = IServerState.calcInt_133(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IServerState.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_381(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_382(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_383(long l, long l2) {
        int n = IServerState.calcInt_133(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = IServerState.calcClass_127(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IServerState.calcClass_127(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IServerState.calcField_381(clazz3, string2, clazz2)) != null) {
                    IServerState.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IServerState.calcField_382(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IServerState.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IServerState.calcClass_127(272574835310097L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_381(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_382(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_383(long l, long l2) {
        int n = IServerState.calcInt_133(l, l2);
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
                clazz3 = IServerState.calcClass_127(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IServerState.calcClass_127(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IServerState.calcMethod_381(clazz, string, clazz2, n2, classArray2)) != null) {
                        IServerState.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IServerState.calcClass_127(272574835310097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IServerState.calcMethod_382(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IServerState.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IServerState.calcClass_127(272574835310097L, 0L);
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

    private static MethodHandle calcMethodHandle_127(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00e2' || c == 'B' || c == 'e') {
                field = IServerState.calcField_383(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IServerState.calcMethod_383(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'q' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_156(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IServerState.calcMethodHandle_127(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_159(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IServerState.class, "calcObject_156", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

