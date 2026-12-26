/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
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
import org.rusherhack.client.impl.GameProfileUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public class StringBufferUtil3 {
    @SerializedName(value="error")
    public String string;
    @SerializedName(value="error_description")
    public String string_1;
    private static final long longValue = VectorUtil.calcUtil3_2(-4234062980622502065L, 7212069836564069802L, MethodHandles.lookup().lookupClass()).calcLong_10(210294093813759L);
    private static final Object[] listOfObject = new Object[11];
    private static final String[] listOfString = new String[11];

    public boolean isEnabled_731() {
        long l = longValue ^ 0x47E2C6738DEEL;
        boolean bl = GameProfileUtil.isEnabled_407();
        boolean bl2 = this.string.isEmpty();
        if (bl) {
            if (!bl2) {
                return (4 ^ 5) != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    public StringBufferUtil3() {
        long l = longValue ^ 0x58032B84F00AL;
        StringBufferUtil3 stringBufferUtil3 = this;
        stringBufferUtil3.string = "";
        stringBufferUtil3.string_1 = "";
    }

    static {
        StringBufferUtil3.doVoid_395();
    }

    private static IdentifierException calcclass_151_186(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_419(long l, long l2) {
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
            case 1 -> 44;
            case 2 -> 47;
            case 3 -> 5;
            case 4 -> 33;
            case 5 -> 24;
            case 6 -> 30;
            case 7 -> 38;
            case 8 -> 0;
            case 9 -> 40;
            case 10 -> 3;
            case 11 -> 6;
            case 12 -> 9;
            case 13 -> 50;
            case 14 -> 55;
            case 15 -> 46;
            case 16 -> 4;
            case 17 -> 17;
            case 18 -> 62;
            case 19 -> 43;
            case 20 -> 23;
            case 21 -> 19;
            case 22 -> 7;
            case 23 -> 26;
            case 24 -> 37;
            case 25 -> 2;
            case 26 -> 63;
            case 27 -> 29;
            case 28 -> 32;
            case 29 -> 41;
            case 30 -> 18;
            case 31 -> 61;
            case 32 -> 16;
            case 33 -> 34;
            case 34 -> 57;
            case 35 -> 12;
            case 36 -> 13;
            case 37 -> 14;
            case 38 -> 59;
            case 39 -> 49;
            case 40 -> 35;
            case 41 -> 21;
            case 42 -> 42;
            case 43 -> 8;
            case 44 -> 10;
            case 45 -> 48;
            case 46 -> 27;
            case 47 -> 51;
            case 48 -> 36;
            case 49 -> 15;
            case 50 -> 25;
            case 51 -> 53;
            case 52 -> 52;
            case 53 -> 20;
            case 54 -> 1;
            case 55 -> 22;
            case 56 -> 45;
            case 57 -> 39;
            case 58 -> 54;
            case 59 -> 28;
            case 60 -> 58;
            case 61 -> 60;
            case 62 -> 31;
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
        StringBufferUtil3.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_395() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "a>0C'>}$2\u001f=*m'y\u000e9\"k\"#C<&~ y\u0099";
        objectArray[1] = "o|J\u001dM\u0003ds[R0\u001bwtR\u001b";
        objectArray[2] = "\u007fMlh\\\"\u007fM{4P-e\u0006{*P8bw)s\u0000";
        objectArray[3] = "~x.-4Sbb,q.Grag`*Otd=-/Kafgh";
        objectArray[4] = Boolean.TYPE;
        StringBufferUtil3.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "8@_Bd\u001f3ON\r\u0005\u00118DJW";
        objectArray[6] = "\u0003ek\u001e\u0016\u0003Hex\u0010.\u047694z@L\u0000Zlc\u000bA~";
        objectArray[7] = "\u0007~\u001f<e)^+K[\u00e3\u0016^-\u00135ov\u0000}M$";
        objectArray[8] = "C2R<b\u000e\u001db\f-\u0004\u000f\u0001AV*x\u001fz6Ohf\u0010\u0019nV#kn";
        objectArray[9] = "5\u001fXE@*lJ\f\"\u0450\u0015lLTLJu2\u001c\n]";
        Object[] objectArray2 = objectArray;
        objectArray[10] = "\u000fy#\r\u001blV,wj\u001eSVl+S\fb\u001fy(\u0015wj\u0017qw\u0011F#\u0002r1j";
    }

    private static Class calcClass_352(long l, long l2) {
        Class<?> clazz = null;
        int n = StringBufferUtil3.calcInt_419(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringBufferUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1056(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1057(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1058(long l, long l2) {
        int n = StringBufferUtil3.calcInt_419(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = StringBufferUtil3.calcClass_352(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringBufferUtil3.calcClass_352(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringBufferUtil3.calcField_1056(clazz3, string2, clazz2)) != null) {
                    StringBufferUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringBufferUtil3.calcField_1057(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringBufferUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringBufferUtil3.calcClass_352(404052954330000L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1056(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1057(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1058(long l, long l2) {
        int n = StringBufferUtil3.calcInt_419(l, l2);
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
                clazz3 = StringBufferUtil3.calcClass_352(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringBufferUtil3.calcClass_352(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringBufferUtil3.calcMethod_1056(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringBufferUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringBufferUtil3.calcClass_352(404052954330000L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringBufferUtil3.calcMethod_1057(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringBufferUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringBufferUtil3.calcClass_352(404052954330000L, 0L);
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

    private static MethodHandle calcMethodHandle_352(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f6' || c == '\u00c1' || c == '\u00e1' || c == '\u00e0') {
                field = StringBufferUtil3.calcField_1058(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringBufferUtil3.calcMethod_1058(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'Q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_440(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringBufferUtil3.calcMethodHandle_352(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_471(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringBufferUtil3.class, "calcObject_440", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

