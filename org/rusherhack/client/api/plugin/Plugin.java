/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.plugin;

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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Plugin
implements IPlugin {
    public final ILogger logger;
    private static int intValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    @Override
    public ILogger getLogger() {
        long l = longValue ^ 0x6FB6960E5AE7L;
        return this.logger;
    }

    public Plugin() {
        long l = longValue ^ 0x7F9FB6CE3CD6L;
        Plugin plugin = this;
        plugin.logger = RusherHackAPI.createLogger(plugin.getClass().getSimpleName());
        boolean bl = false;
        if (bl) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    public static void setInt_5(int n) {
        intValue = n;
    }

    public static int getInt_10() {
        return intValue;
    }

    public static int getInt_11() {
        int n = 13;
        return 0;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-4923067058401871882L, -6571745794722380685L, MethodHandles.lookup().lookupClass()).calcLong_10(97323474725197L);
        long l = longValue ^ 0x68283134B513L;
        listOfObject = new Object[19];
        listOfString = new String[19];
        Plugin.doVoid_95();
    }

    private static IdentifierException calcclass_151_42(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_101(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 32;
            case 2 -> 31;
            case 3 -> 54;
            case 4 -> 40;
            case 5 -> 10;
            case 6 -> 43;
            case 7 -> 24;
            case 8 -> 16;
            case 9 -> 45;
            case 10 -> 39;
            case 11 -> 26;
            case 12 -> 3;
            case 13 -> 22;
            case 14 -> 37;
            case 15 -> 61;
            case 16 -> 36;
            case 17 -> 35;
            case 18 -> 11;
            case 19 -> 57;
            case 20 -> 0;
            case 21 -> 53;
            case 22 -> 1;
            case 23 -> 29;
            case 24 -> 59;
            case 25 -> 42;
            case 26 -> 19;
            case 27 -> 44;
            case 28 -> 23;
            case 29 -> 48;
            case 30 -> 15;
            case 31 -> 8;
            case 32 -> 5;
            case 33 -> 46;
            case 34 -> 50;
            case 35 -> 30;
            case 36 -> 28;
            case 37 -> 12;
            case 38 -> 25;
            case 39 -> 51;
            case 40 -> 41;
            case 41 -> 55;
            case 42 -> 2;
            case 43 -> 38;
            case 44 -> 47;
            case 45 -> 14;
            case 46 -> 49;
            case 47 -> 13;
            case 48 -> 6;
            case 49 -> 20;
            case 50 -> 62;
            case 51 -> 33;
            case 52 -> 18;
            case 53 -> 4;
            case 54 -> 58;
            case 55 -> 60;
            case 56 -> 34;
            case 57 -> 9;
            case 58 -> 27;
            case 59 -> 63;
            case 60 -> 56;
            case 61 -> 52;
            case 62 -> 7;
            default -> 21;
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
        Plugin.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_95() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Ew\bI,+Ym\n\u00156?InA\u000427Ok\u001bI?.C+\u001f\u000b+9CkA72+Ml\u0001";
        objectArray[1] = "\u0006D8+\u0002o\u001a^:w\u0018{\n]qf\u001fh\f\u00183j\u0017}\u0000X8+9V\u0006Q8`\u0002";
        objectArray[2] = "^w\u0006\u0019\u0012!Ux\u0017V\u007f!Ue\u0003";
        objectArray[3] = "mxC<\rOfwRspWup[:";
        objectArray[4] = "iO\bN\u001b\u0005iO\u001f\u0012\u0017\ns\u0004\u001f\f\u0017\u001ftuMUG";
        objectArray[5] = "\tz4&UO\u0015`6zO[\u0005c}kHH\u0003& mSN\u000ff4&t_\u0012|:f@";
        objectArray[6] = Boolean.TYPE;
        Plugin.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = Integer.TYPE;
        Plugin.listOfString[7] = "java/lang/Integer";
        objectArray[8] = "e\u0015t-F:y\u000fvq\\.i\f=`X&o\tg-U?cIAvG'o\u0015[bW$K7Z";
        objectArray[9] = Void.TYPE;
        Plugin.listOfString[9] = "java/lang/Void";
        objectArray[10] = "\b\u0000<\u001b\u0019$\u0003\u000f-Tx*\b\u0004)\u000e";
        objectArray[11] = "vT09\u0013\u0003qZw j\n\"OU<\u000f\u001d+^H4\u000f\bO\t4/\u0012\u0014v\u000b32\u0012e";
        objectArray[12] = "j2m|\\Eoss\u0011K!:6n}\u001a\u0010zv`n\"\u001b|6~)\u0013[<8m\u0011";
        objectArray[13] = "\u0002\u001c\u007f5\r\u0015I\u0011|bc\u019e9Dg6\u000e\u0018\u0002\n=5\bz\u0007H}0\u0000\u0014\\\u0000acc";
        objectArray[14] = "0\b\u0017D\u0015\u0012{\u0005\u0014\u0013{\u03a6\u000bP\u000fG\u0016\u001f0\u001eUD\u0010}";
        objectArray[15] = "H\u0019-\u0018\u0006!MX3u\u0491E\u001e\u001f0\u001fEy^\u001c5Mx";
        objectArray[16] = "\u001d\u0001\u001c_4\u001d\u001d\u0001X[R\u0010Z\u000e\n\u001b??G\f\f\n({\u001aY\u0011\u001f#B\u0018^\f\u001fR\u0003\u001b\u0011RVk\u0012^Yc";
        objectArray[17] = "jf=\u0007;So'#j\u04937<` \u0000x\u000b|c%RE\t0g~\t+Rx{-j";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\nS\u0017b<\u000e\u000f\u0012\t\u000f&\r\u000fD\u0005uB\u0012[YY>{\u0003\u001e\u0011";
    }

    private static Class calcClass_95(long l, long l2) {
        Class<?> clazz = null;
        int n = Plugin.calcInt_101(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Plugin.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_285(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_286(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_287(long l, long l2) {
        int n = Plugin.calcInt_101(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = Plugin.calcClass_95(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Plugin.calcClass_95(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Plugin.calcField_285(clazz3, string2, clazz2)) != null) {
                    Plugin.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Plugin.calcField_286(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Plugin.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Plugin.calcClass_95(713176090621178L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_285(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_286(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_287(long l, long l2) {
        int n = Plugin.calcInt_101(l, l2);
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
                clazz3 = Plugin.calcClass_95(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Plugin.calcClass_95(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Plugin.calcMethod_285(clazz, string, clazz2, n2, classArray2)) != null) {
                        Plugin.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Plugin.calcClass_95(713176090621178L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Plugin.calcMethod_286(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Plugin.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Plugin.calcClass_95(713176090621178L, 0L);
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

    private static MethodHandle calcMethodHandle_95(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a2' || c == '\u00c9' || c == '\u00e3' || c == '\u00c1') {
                field = Plugin.calcField_287(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c9' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Plugin.calcMethod_287(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ea' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_113(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Plugin.calcMethodHandle_95(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_116(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Plugin.class, "calcObject_113", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

