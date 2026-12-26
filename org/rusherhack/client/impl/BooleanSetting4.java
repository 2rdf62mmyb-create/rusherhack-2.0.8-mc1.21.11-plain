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

public final class BooleanSetting4
extends BooleanSetting {
    public final /* synthetic */ PacketLogger packetLogger;
    private static final long longValue = VectorUtil.calcUtil3_2(-6551427770849424894L, 5657960359517695171L, MethodHandles.lookup().lookupClass()).calcLong_10(95675671005815L);
    private static final Object[] listOfObject = new Object[30];
    private static final String[] listOfString = new String[30];

    public void setBoolean(Boolean bl) {
        long l = longValue ^ 0x6F00394BF866L;
        BooleanSetting4 booleanSetting4 = this;
        boolean bl2 = booleanSetting4.packetLogger.hashMap.values().stream().anyMatch(booleanSetting -> {
            long l = longValue ^ 0x378B97EA31B9L;
            int n = AutoEat.getInt_73();
            boolean bl = (Boolean)booleanSetting.getValue();
            if (n == 0) {
                if (!bl) {
                    return (2 ^ 3) != 0;
                }
                bl = false;
            }
            return bl;
        });
        Object object = this = booleanSetting4.packetLogger.hashMap.values().iterator();
        while (object.hasNext()) {
            ((BooleanSetting)this.next()).setValue(bl2);
            object = this;
        }
    }

    public BooleanSetting4(PacketLogger packetLogger, String string, Boolean object) {
        BooleanSetting4 booleanSetting4 = object2;
        Object object2 = object;
        object = booleanSetting4;
        ((BooleanSetting4)object).packetLogger = packetLogger;
        ((BooleanSetting)object)(string, (Boolean)object2);
    }

    static {
        BooleanSetting4.doVoid_557();
    }

    private static IdentifierException calcclass_151_257(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_652(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 28;
            case 2 -> 45;
            case 3 -> 36;
            case 4 -> 37;
            case 5 -> 56;
            case 6 -> 42;
            case 7 -> 49;
            case 8 -> 48;
            case 9 -> 44;
            case 10 -> 58;
            case 11 -> 46;
            case 12 -> 14;
            case 13 -> 7;
            case 14 -> 5;
            case 15 -> 16;
            case 16 -> 4;
            case 17 -> 61;
            case 18 -> 40;
            case 19 -> 55;
            case 20 -> 53;
            case 21 -> 32;
            case 22 -> 52;
            case 23 -> 17;
            case 24 -> 8;
            case 25 -> 63;
            case 26 -> 3;
            case 27 -> 27;
            case 28 -> 19;
            case 29 -> 6;
            case 30 -> 26;
            case 31 -> 41;
            case 32 -> 60;
            case 33 -> 21;
            case 34 -> 1;
            case 35 -> 47;
            case 36 -> 35;
            case 37 -> 10;
            case 38 -> 15;
            case 39 -> 22;
            case 40 -> 20;
            case 41 -> 57;
            case 42 -> 38;
            case 43 -> 43;
            case 44 -> 50;
            case 45 -> 24;
            case 46 -> 59;
            case 47 -> 30;
            case 48 -> 18;
            case 49 -> 0;
            case 50 -> 33;
            case 51 -> 2;
            case 52 -> 13;
            case 53 -> 51;
            case 54 -> 39;
            case 55 -> 54;
            case 56 -> 23;
            case 57 -> 9;
            case 58 -> 34;
            case 59 -> 62;
            case 60 -> 12;
            case 61 -> 29;
            case 62 -> 25;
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
        BooleanSetting4.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_557() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";Ifc\t4'Sd?\u0013 7P/.\u0017(1Uuc\u0012,$W/\u0189";
        objectArray[1] = "<sl,1\f7|}c]\u000f9~\u007f,q";
        objectArray[2] = Void.TYPE;
        BooleanSetting4.listOfString[2] = "java/lang/Void";
        objectArray[3] = "0Q%\\,K,K'\u00006_<Hl\u00111L:\r1\u0017*J6M%\\\r[+W+\u001c9";
        objectArray[4] = "zK\u000bMs\u001eqD\u001a\u0002\u0012\u0010zO\u001eX";
        objectArray[5] = "Yuu\u001c KEow@:_Ul<Q>WSif\u001c;SFk<\u0490";
        objectArray[6] = "\u000ex\tUF\f\u0010p\u0013\u001a\u001b\r\u0016|\u001eYF*\u0010k\u001aU\u0005";
        objectArray[7] = "\u0005oSc2C\u001bgI,zC\u0001mQksXA^Wgx_\foQg";
        objectArray[8] = Boolean.TYPE;
        BooleanSetting4.listOfString[8] = "java/lang/Boolean";
        objectArray[9] = "7\u0005\u0002\no\u00077\u0005\u0015Vc\b-N\u0015Hc\u001d*?G\u00113";
        objectArray[10] = ".!k+-\u00120)qdJ\u0013!2|>l\u0015";
        objectArray[11] = "\u0014\b^w\u0006L\n\u0000D8kV\u0012\u0005Mu\\P\u0011\u0007";
        objectArray[12] = "3?uT\"\u001a-7o\u001bD\u000e*6NT|";
        objectArray[13] = "y\f\u001c`gDe\u0016\u001e<}Pu\u0015U-yXs\u0010\u000f`|\\f\u0012U\u0256";
        objectArray[14] = Integer.TYPE;
        BooleanSetting4.listOfString[14] = "java/lang/Integer";
        objectArray[15] = "\t2e}\u0013\u0010\n3ebl\u0013^~\\d\b\u0015^\u000294\u0011\u0003X:i4\u0014X3;`r\b\u0011Bp`m\bh";
        objectArray[16] = "\">(v\u001cBq:l\u0015\u0237'!{gtY\u0017{9o.";
        objectArray[17] = "\u0006]\u0012V\u0000u\u000bD\u0011Gjw\\MmT\u0016uZ<\u0015\u0002W|ZYI\\\u0016f:\u0002\u0012P\u0012}QF\u0014[\u0014\u001e";
        objectArray[18] = "|\u001c\u000bW8T\u007f\u001d\u000bHGC+P2N#Q+,W\u001e:G-\u0014\u0007\u001e?\u001cF";
        objectArray[19] = "m}\u000f\"R\fq}\u0013\u001eC\u000epy\u001aYSg*>\u001af^\fn8\u0011`=\u001em|KqV\u0002m`w";
        objectArray[20] = "v!I{\u0005\n%%\r\u0018Lo0 O$S\u0004, S\u0018\u0005\r6=NiN\r)=7";
        objectArray[21] = "R\u0015@\f__\u0001\u0011\u0004o\r:S\u0013G\u0006\u0014\u0003\n\u0000B\ff\u0004\u0013\u0014W\u001d_]\u0000\u0011]o";
        objectArray[22] = "d)\u0000-;56!\u001afC764\u0016Wxh&/\u0001o(h#tj";
        objectArray[23] = ">v$\r12s$%\u001fX\u0113\u000f.4\u0016b-t%{E=W";
        objectArray[24] = "\u0007\u0003;E\u000b\u0001\u001b\u0003'y\u000e\r\u0019\u001e.\u0010\u00024\u0017\u001e>\u0014dTD\u0017;\u001a\u000f\u0010B\u001c=y";
        objectArray[25] = "\u001fI\u001czuDT\b\u0018:LFS\u0019Yb0@Ut\u001cf&]W\u0010Nn<\u0016/";
        objectArray[26] = "\u0018s\f6l\u000eS2\bvU\u0016T4^.0m\u0014/\t,?\u0006\u00196\n=U";
        objectArray[27] = "\u0002PT,-EX\u0012\\vQ\u021a>]\u0007v<\u001aOS^!>";
        objectArray[28] = "\\\u0013!#[H\u000e\u001b;h#L\n\u0005\r4SPc@q4[O\b\u0004w?],";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "\u00005\bD5X\u000el_FZWY3ND!)\u0000j\fXcJK+\b\u0018Z";
    }

    private static Class calcClass_492(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanSetting4.calcInt_652(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanSetting4.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1476(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1477(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1478(long l, long l2) {
        int n = BooleanSetting4.calcInt_652(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting4.calcClass_492(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting4.calcClass_492(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting4.calcField_1476(clazz3, string2, clazz2)) != null) {
                    BooleanSetting4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting4.calcField_1477(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting4.calcClass_492(309878752379804L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1476(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1477(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1478(long l, long l2) {
        int n = BooleanSetting4.calcInt_652(l, l2);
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
                clazz3 = BooleanSetting4.calcClass_492(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting4.calcClass_492(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting4.calcMethod_1476(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting4.calcClass_492(309878752379804L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting4.calcMethod_1477(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting4.calcClass_492(309878752379804L, 0L);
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

    private static MethodHandle calcMethodHandle_492(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == 'k' || c == '\u00e8' || c == '\u00cf') {
                field = BooleanSetting4.calcField_1478(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanSetting4.calcMethod_1478(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_647(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSetting4.calcMethodHandle_492(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_726(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting4.class, "calcObject_647", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

