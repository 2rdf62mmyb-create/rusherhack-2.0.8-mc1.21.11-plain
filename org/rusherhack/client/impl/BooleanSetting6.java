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
import org.rusherhack.client.impl.AutoEat;
import org.rusherhack.client.impl.PacketLogger;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.local.LocalAccess;

public final class BooleanSetting6
extends BooleanSetting {
    public final /* synthetic */ PacketLogger packetLogger;
    private static final long longValue = VectorUtil.calcUtil3_2(-2640085316340278607L, -7971587359112426602L, MethodHandles.lookup().lookupClass()).calcLong_10(29291549910610L);
    private static final Object[] listOfObject = new Object[30];
    private static final String[] listOfString = new String[30];

    public BooleanSetting6(PacketLogger packetLogger, String string, Boolean object) {
        BooleanSetting6 booleanSetting6 = object2;
        Object object2 = object;
        object = booleanSetting6;
        ((BooleanSetting6)object).packetLogger = packetLogger;
        ((BooleanSetting)object)(string, (Boolean)object2);
    }

    public void setBoolean(Boolean bl) {
        long l = longValue ^ 0x1D0748A66149L;
        BooleanSetting6 booleanSetting6 = this;
        boolean bl2 = booleanSetting6.packetLogger.hashMap_1.values().stream().anyMatch(booleanSetting -> {
            long l = longValue ^ 0x20A3B1CA768AL;
            int n = AutoEat.getInt_73();
            boolean bl = (Boolean)booleanSetting.getValue();
            if (n == 0) {
                if (!bl) {
                    return (3 & 5) != 0;
                }
                bl = false;
            }
            return bl;
        });
        Object object = this = booleanSetting6.packetLogger.hashMap_1.values().iterator();
        while (object.hasNext()) {
            ((BooleanSetting)this.next()).setValue(bl2);
            object = this;
        }
    }

    static {
        BooleanSetting6.doVoid_636();
    }

    private static IdentifierException calcclass_151_290(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_753(long l, long l2) {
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
            case 0 -> 48;
            case 1 -> 24;
            case 2 -> 62;
            case 3 -> 16;
            case 4 -> 59;
            case 5 -> 45;
            case 6 -> 14;
            case 7 -> 1;
            case 8 -> 43;
            case 9 -> 39;
            case 10 -> 9;
            case 11 -> 3;
            case 12 -> 13;
            case 13 -> 60;
            case 14 -> 35;
            case 15 -> 51;
            case 16 -> 8;
            case 17 -> 7;
            case 18 -> 63;
            case 19 -> 0;
            case 20 -> 55;
            case 21 -> 46;
            case 22 -> 5;
            case 23 -> 42;
            case 24 -> 49;
            case 25 -> 40;
            case 26 -> 20;
            case 27 -> 26;
            case 28 -> 28;
            case 29 -> 30;
            case 30 -> 27;
            case 31 -> 61;
            case 32 -> 54;
            case 33 -> 37;
            case 34 -> 21;
            case 35 -> 52;
            case 36 -> 53;
            case 37 -> 56;
            case 38 -> 6;
            case 39 -> 47;
            case 40 -> 4;
            case 41 -> 12;
            case 42 -> 10;
            case 43 -> 15;
            case 44 -> 41;
            case 45 -> 29;
            case 46 -> 32;
            case 47 -> 2;
            case 48 -> 36;
            case 49 -> 11;
            case 50 -> 25;
            case 51 -> 58;
            case 52 -> 22;
            case 53 -> 33;
            case 54 -> 18;
            case 55 -> 38;
            case 56 -> 23;
            case 57 -> 34;
            case 58 -> 44;
            case 59 -> 17;
            case 60 -> 50;
            case 61 -> 31;
            case 62 -> 19;
            default -> 57;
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
        BooleanSetting6.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_636() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "75\u0013Sqz+/\u0011\u000fkn;,Z\u001el}=i\u0007\u0018w{1)\u0013SPj,3\u001d\u0013d";
        objectArray[1] = "UJI\u0002\u00160^EXMw>UN\\\u0017";
        objectArray[2] = Void.TYPE;
        BooleanSetting6.listOfString[2] = "java/lang/Void";
        objectArray[3] = ",sBP[t2{X\u001f\u0006u4wU\\[R2`QP\u0018";
        objectArray[4] = "w[A%G=iS[j\u000f=sYC-\u0006&3jE!\r!~[C!";
        objectArray[5] = Boolean.TYPE;
        BooleanSetting6.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "\u00078p+!/\f7adM,\u00025c+a";
        objectArray[7] = "L\"\u0011r9\u0004P8\u0013.#\u0010@;X?'\u0018F>\u0002r\"\u001cS<X\u04fe";
        objectArray[8] = "V\u001e5\u0002_\u007fH\u0016/M9kO\u0017\u000e\u0002\u0001";
        objectArray[9] = "Tb\f\u0006(\u0006Jj\u0016IO\u0007[q\u001b\u0013i\u0001";
        objectArray[10] = "g\u0015{~/c{\u000fy\"5wk\f231\u007fm\th~4{x\u000b2\u0267";
        objectArray[11] = "K\f>2[.U\u0004$}64M\u0001-0\u00012N\u0003";
        objectArray[12] = "oAzDG0oAm\u0018K?u\nm\u0006K*r{?_\u001b";
        objectArray[13] = "7\f\u001b{B)+\u0016\u0019'X=;\u0015R6\\5=\u0010\b{Y1(\u0012R\u024d";
        objectArray[14] = Integer.TYPE;
        BooleanSetting6.listOfString[14] = "java/lang/Integer";
        objectArray[15] = "gK@Yn%#_\u000e\"r, yVFt,\\\u001eS_k9&CB\u0019eAf\u001fR\u0019m\"'AT\u001e\t";
        objectArray[16] = "i%Y\u0012\u0007X?eY\u0007j\t5.f\u0003\u0016\u000b3_\u0018\u0000RX/oL\r\u0006YSc\u001b\u0017T\u001236X\u0000\u0017`";
        objectArray[17] = "\u0018AuHpi\\U;3x`_scWj`#\u0014fNuuYIw\b{\r";
        objectArray[18] = "\u000b\u0004{h\u000f~K\u0012ebor^\u0007ct(b7_&dQ~W\nes\u0012\f\u000b\u0004{h\u000f~K\u0012ebo";
        objectArray[19] = "\u001d0u\u001cp\u000bC!}M\u001e\u02ed!rvAxT_uf\u0015n";
        objectArray[20] = "\u0018TKU{}DQ\u000e\u0007GbK\\\fm~h[N\b\u0017#y\u001d@p";
        objectArray[21] = "nia[z{3s0R\u0004\u015b_c3\u0006gt?fl\u0012n\u001f";
        objectArray[22] = "0ta-C~f7v0(\u024f\u000frc4E-h,r<\u0014";
        objectArray[23] = "w\u0014&U`i!W1H\u000b\u0392H\u0012<Pz4:R*NpTr\u00166\u000eo73H0\t\u000b";
        objectArray[24] = "\tzGOViIlYE6qRzFS_}ktFC[\u001b\t%_\u0000D{\\fHC6";
        objectArray[25] = " vy\u0018\u001d\u001fh49I Dl'>\u001c\\BjJz\r\u001b\u001d,3&\b^O\u0010";
        objectArray[26] = "|vCt1\u001444\u0003%\fU00\u0013pi.v0\u0004aa\u0016 p\u0004t\f";
        objectArray[27] = "P2\u0010.\u0005#\f7U|9:\u00071m{I&nv\u0013k\u0007(\u000e#P|DZ";
        objectArray[28] = "k\nl V:l\u001a86n:?\u0014!+\u0015DfLa+S~.\u000e!zn";
        Object[] objectArray2 = objectArray;
        objectArray[29] = ")[}\nx\u0017\u007f\u0018j\u0017\u0013A\u0016Q{\u000bl\u0015}\u0002{\u0016#*&\u001aa\u0015,Au\u001a|Z\u0013";
    }

    private static Class calcClass_562(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanSetting6.calcInt_753(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanSetting6.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1686(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1687(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1688(long l, long l2) {
        int n = BooleanSetting6.calcInt_753(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting6.calcClass_562(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting6.calcClass_562(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting6.calcField_1686(clazz3, string2, clazz2)) != null) {
                    BooleanSetting6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting6.calcField_1687(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting6.calcClass_562(140628227275417L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1686(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1687(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1688(long l, long l2) {
        int n = BooleanSetting6.calcInt_753(l, l2);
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
                clazz3 = BooleanSetting6.calcClass_562(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting6.calcClass_562(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting6.calcMethod_1686(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting6.calcClass_562(140628227275417L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting6.calcMethod_1687(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting6.calcClass_562(140628227275417L, 0L);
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

    private static MethodHandle calcMethodHandle_562(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00c4' || c == '\u00ee' || c == 'D') {
                field = BooleanSetting6.calcField_1688(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanSetting6.calcMethod_1688(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'n' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_751(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSetting6.calcMethodHandle_562(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_844(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting6.class, "calcObject_751", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

