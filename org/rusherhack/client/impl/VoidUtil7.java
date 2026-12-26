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
import java.util.Arrays;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class VoidUtil7
implements TextSerializable {
    public final List<String> list;
    private static final long longValue = VectorUtil.calcUtil3_2(5327378581845033133L, 1184765846339689198L, MethodHandles.lookup().lookupClass()).calcLong_10(32846354232704L);
    private static final Object[] listOfObject = new Object[36];
    private static final String[] listOfString = new String[36];

    public VoidUtil7() {
        VoidUtil7 voidUtil7 = this;
        voidUtil7.list = new ArrayList<String>();
    }

    public String getString() {
        String string;
        block2: {
            long l = longValue ^ 0x7FA3C7C99A6FL;
            VoidUtil7 voidUtil7 = this;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = PlayerInfoUtil.getString_4();
            Object object = this = voidUtil7.list.iterator();
            while (object.hasNext()) {
                string = (String)this.next();
                if (string2 == null) {
                    String string3 = string;
                    object = this;
                    stringBuilder.append(string3).append("\n");
                    continue;
                }
                break block2;
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    public boolean calcBool_96(String object) {
        long l = longValue ^ 0x2FE45671621DL;
        VoidUtil7 voidUtil7 = stringArray;
        String[] stringArray = object;
        Object object2 = object = voidUtil7;
        ((VoidUtil7)object2).list.clear();
        stringArray = stringArray.replace(EnchantReference.calcString_21("O"), "").split("\n");
        ((VoidUtil7)object2).list.addAll(Arrays.asList(stringArray));
        return (2 ^ 3) != 0;
    }

    public List<String> getList() {
        long l = longValue ^ 0x1C156A0FC45DL;
        VoidUtil7 voidUtil7 = arrayList;
        ArrayList<String> arrayList = new ArrayList<String>(voidUtil7.list);
        arrayList.removeIf(String::isBlank);
        return arrayList;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        long l = longValue ^ 0x772379725E8DL;
        String string = PlayerInfoUtil.getString_4();
        boolean bl2 = bl;
        VoidUtil7 voidUtil7 = this;
        boolean bl3 = bl2;
        if (string == null) {
            if (!bl3) {
                return (2 ^ 3) != 0;
            }
            bl3 = false;
        }
        return bl3;
    }

    static {
        VoidUtil7.doVoid_722();
    }

    private static IdentifierException calcclass_151_334(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_869(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 33;
            case 2 -> 56;
            case 3 -> 61;
            case 4 -> 36;
            case 5 -> 40;
            case 6 -> 15;
            case 7 -> 5;
            case 8 -> 24;
            case 9 -> 35;
            case 10 -> 45;
            case 11 -> 20;
            case 12 -> 28;
            case 13 -> 58;
            case 14 -> 48;
            case 15 -> 52;
            case 16 -> 51;
            case 17 -> 27;
            case 18 -> 18;
            case 19 -> 13;
            case 20 -> 26;
            case 21 -> 31;
            case 22 -> 3;
            case 23 -> 30;
            case 24 -> 19;
            case 25 -> 55;
            case 26 -> 6;
            case 27 -> 54;
            case 28 -> 14;
            case 29 -> 2;
            case 30 -> 11;
            case 31 -> 32;
            case 32 -> 37;
            case 33 -> 9;
            case 34 -> 12;
            case 35 -> 47;
            case 36 -> 46;
            case 37 -> 57;
            case 38 -> 21;
            case 39 -> 41;
            case 40 -> 39;
            case 41 -> 29;
            case 42 -> 8;
            case 43 -> 53;
            case 44 -> 63;
            case 45 -> 10;
            case 46 -> 43;
            case 47 -> 1;
            case 48 -> 49;
            case 49 -> 17;
            case 50 -> 38;
            case 51 -> 23;
            case 52 -> 16;
            case 53 -> 60;
            case 54 -> 4;
            case 55 -> 22;
            case 56 -> 7;
            case 57 -> 50;
            case 58 -> 44;
            case 59 -> 0;
            case 60 -> 59;
            case 61 -> 42;
            case 62 -> 34;
            default -> 62;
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
        VoidUtil7.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_722() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "9@72'3%Z5n='5Y~\u007f9/3\\$2<+&^~\u02be";
        objectArray[1] = "\u0018@\u001d\u001f1\u000f\u0006H\u0007PS\u0013\u0001U";
        objectArray[2] = "sLI\u0017EpxCXX8hkDQ\u0011";
        objectArray[3] = "\u0019\u0003?\u0011@\u007fl#4\u001eQ0\u0011;'\u0019Xyy";
        objectArray[4] = "\u0005\"#?-X\u001b*9pB_\u001d\",-";
        objectArray[5] = "E\u0019f\u0002,_09m\r=\u0010Q7f\u00069J%";
        objectArray[6] = "cq9\n\u0016\u001bh~(E{\u001fhb\u001c\u000eI\u0002l~,\u000e";
        objectArray[7] = "\rU\u001a5?\u0003\u0013]\u0000zR\u0019\u000bX\t7e\u001f\bZ";
        objectArray[8] = Boolean.TYPE;
        VoidUtil7.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = Void.TYPE;
        VoidUtil7.listOfString[9] = "java/lang/Void";
        objectArray[10] = ";V\u0015p}2'L\u0017,g&7O\\=c.1J\u0006pn7=\n\u0000;a#1V\\\u001a}&#i\u001d:j";
        objectArray[11] = ">Mn\u007f\u00197\"Wl#\u0003#2T'2\u0007+4Q}\u007f\n28\u0011o4\n6$Ml\u007f\b-<Rh?\u000fl0Mn\u007f.,2Wh?\u001f\u00104Yl#\u000e,2Z";
        objectArray[12] = "%\u0006Q\u001b6H;\u000eKT~H!\u0004S\u0013wSa7U\u001f|T,\u0006S\u001f";
        objectArray[13] = "^\u0019$\u0004\u0017jU\u00165KjrF\u0011<\u0002{s]\u00146\u0000K";
        objectArray[14] = "!\u0019\u000b\b\u0018;!\u0019\u001cT\u00144;R\u001cJ\u0014!<#N\u0013D";
        objectArray[15] = "\u0014\u0011B@U>\b\u000b@\u001cO*\u0018\b\u000b\rK\"\u001e\rQ@N&\u000b\u000f\u000b\u0247";
        objectArray[16] = "le\u000b]H\u0005rm\u0011\u0012/\u0004cv\u001cH\t\u0002";
        objectArray[17] = "q+l)dpz$}f\u0005~q/y<";
        objectArray[18] = "\u0019-]sw?\u001dsB\u0019\u0537@K|Izs&Nt@)";
        objectArray[19] = "J\u0012\u00123hA\u0014\u0017@aR\u0005\u000b\fN&RG\tUF`m\u0019\f\u0007\u0014Zh\u001fB\u0016_0*\u000e\u001eX/";
        objectArray[20] = "=\u0016\u000f3\u0010%8\u001e\u0006`)9i\u001a\r.D\u0002j\u007fZ;Mr8\u0012\u0016i\u0012:\u0004AS*\u0011;9\u0011\f LC";
        objectArray[21] = "wz52:3\"k$k\u0003(!@1-b2)\u001bt->=|$*(loF";
        objectArray[22] = "\u0013d\u001a3%h\u0017:\u0005Yq\u0017\u0011a\u0016+x'CdS \u0018~E!\u00199(,@d\u0012Y";
        objectArray[23] = "Fe1xqgB;.\u0012\u008c\u0018\u0014'}{v'J\"/)L";
        objectArray[24] = "\u0013\u0004sF\u0018CF\u000f\u007fBz\u0019zSw\u0010\u0013BE\rrBAx";
        objectArray[25] = ",q\u0010@\u0013o(/\u000f*\u0159\u0010~3\\C\u0014/ 6\u000e\u0011..~3YR\u0013~!9\u0004*";
        objectArray[26] = "L+%C+uK,6^QvK5)9:)\\#*XonH'U";
        objectArray[27] = "?7pa\u000fac$;?f8~\u0002  \u001aQ9z?2\u000b,{4?:fhl#\"b\u0000md*q[";
        objectArray[28] = "\u007f\u0012Ew'~*\u0003T.\u001ep6\u000bPtr\u0019w\t\u0000{$&)\fR)\u001e(/\u000bX+y}>\u001a\u0001\u0012";
        objectArray[29] = "J\u001d\u000f\u0018}W\u0014\u0018]JG\u0012\u001e\u001fV\u0018,\u0005s[RO;U\u0018\u0000\bJ$hO\u0007\f\rz\u0003\u0014]\t\u0012GQ\tZ[Kx\u000f\f\b\tq";
        objectArray[30] = "\u0014(\u0007\u007fXV\u0011 \u000e,aQQ,\u0018u\u001dWWA\br\u0011JW$\u000fu\u0002W-";
        objectArray[31] = "\u0015^{Osj\u0010Vr\u001cJe@[WH.\f\u0011\b'T:k\u0017UaWJ2\u0015M&TwbJG{,";
        objectArray[32] = "|*Us i{-FnZl\u007f?cd*p\u0016z\u001csbt+*Cy?\f";
        objectArray[33] = "UA.J\u0002CPI'\u0019;N\bE\"S;\u001b\nP*KZU\u000fY-)";
        objectArray[34] = "&9T\\0\u0007 nL\u0019K\u001a\u00199W^\"\f&gR\fp6 z\u0010\nq\t~\u007fBXK";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "\u000f@\u0010Y-8X\u0003\u001e\u001f\u0013x?B\u000b_zn\u0000\u001c\u000e\r(T\u0006\u0001L\u000b)kX\u0004\u001eY\u0013";
    }

    private static Class calcClass_639(long l, long l2) {
        Class<?> clazz = null;
        int n = VoidUtil7.calcInt_869(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VoidUtil7.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1917(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1918(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1919(long l, long l2) {
        int n = VoidUtil7.calcInt_869(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VoidUtil7.calcClass_639(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VoidUtil7.calcClass_639(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VoidUtil7.calcField_1917(clazz3, string2, clazz2)) != null) {
                    VoidUtil7.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VoidUtil7.calcField_1918(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VoidUtil7.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VoidUtil7.calcClass_639(1223708453824159L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1917(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1918(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1919(long l, long l2) {
        int n = VoidUtil7.calcInt_869(l, l2);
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
                clazz3 = VoidUtil7.calcClass_639(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VoidUtil7.calcClass_639(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VoidUtil7.calcMethod_1917(clazz, string, clazz2, n2, classArray2)) != null) {
                        VoidUtil7.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VoidUtil7.calcClass_639(1223708453824159L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VoidUtil7.calcMethod_1918(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VoidUtil7.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VoidUtil7.calcClass_639(1223708453824159L, 0L);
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

    private static MethodHandle calcMethodHandle_639(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e3' || c == 'T' || c == 'l' || c == 'N') {
                field = VoidUtil7.calcField_1919(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'T' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VoidUtil7.calcMethod_1919(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_867(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VoidUtil7.calcMethodHandle_639(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_981(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VoidUtil7.class, "calcObject_867", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

