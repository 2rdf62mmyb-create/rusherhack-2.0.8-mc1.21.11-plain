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
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class ObjectArgParser
implements IArg<PlayerReference> {
    private static final long longValue = VectorUtil.calcUtil3_2(-2634747180465606649L, 21868309448328797L, MethodHandles.lookup().lookupClass()).calcLong_10(168945782492325L);
    private static final Object[] listOfObject = new Object[34];
    private static final String[] listOfString = new String[34];

    public PlayerReference calcPlayerReference(CommandProcessingSink commandProcessingSink, String string) {
        long l = longValue ^ 0x68471A8BEA92L;
        ObjectArgParser objectArgParser = this;
        commandProcessingSink = null;
        boolean bl = ListArgParser6.isEnabled_1988();
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.player != null) {
            block0: for (net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider : LinkedListUtil.CONST_2329.getOnlinePlayers()) {
                while (ServerMetricsSamplersProvider.method_2966().name().equalsIgnoreCase(string)) {
                    net.minecraft.client.multiplayer.PlayerInfo class_6403;
                    ServerMetricsSamplersProvider = class_6403;
                    if (bl) continue;
                    commandProcessingSink = ServerMetricsSamplersProvider;
                    break block0;
                }
            }
        }
        return new PlayerReference(string, (net.minecraft.client.multiplayer.PlayerInfo)commandProcessingSink);
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        long l = longValue ^ 0x54470243592L;
        ObjectArgParser objectArgParser = iterator;
        Iterator<net.minecraft.client.multiplayer.PlayerInfo> iterator = object2;
        object2 = objectArgParser;
        object = new ArrayList();
        boolean bl = ListArgParser6.isEnabled_1988();
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.player != null) {
            for (net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider : LinkedListUtil.CONST_2329.getOnlinePlayers()) {
                boolean bl2 = ServerMetricsSamplersProvider.method_2966().name().toLowerCase().contains(string.toLowerCase());
                if (!bl) {
                    if (!bl2) continue;
                    bl2 = object.add(ServerMetricsSamplersProvider.method_2966().name());
                }
                if (!bl) continue;
            }
        }
        return object;
    }

    static {
        ObjectArgParser.doVoid_424();
    }

    private static IdentifierException calcclass_151_197(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_462(long l, long l2) {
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
            case 0 -> 28;
            case 1 -> 32;
            case 2 -> 25;
            case 3 -> 4;
            case 4 -> 3;
            case 5 -> 8;
            case 6 -> 21;
            case 7 -> 11;
            case 8 -> 45;
            case 9 -> 30;
            case 10 -> 29;
            case 11 -> 16;
            case 12 -> 6;
            case 13 -> 53;
            case 14 -> 48;
            case 15 -> 61;
            case 16 -> 14;
            case 17 -> 41;
            case 18 -> 24;
            case 19 -> 57;
            case 20 -> 10;
            case 21 -> 27;
            case 22 -> 34;
            case 23 -> 59;
            case 24 -> 26;
            case 25 -> 49;
            case 26 -> 12;
            case 27 -> 22;
            case 28 -> 56;
            case 29 -> 19;
            case 30 -> 15;
            case 31 -> 55;
            case 32 -> 40;
            case 33 -> 38;
            case 34 -> 5;
            case 35 -> 33;
            case 36 -> 9;
            case 37 -> 47;
            case 38 -> 7;
            case 39 -> 46;
            case 40 -> 31;
            case 41 -> 36;
            case 42 -> 51;
            case 43 -> 50;
            case 44 -> 17;
            case 45 -> 62;
            case 46 -> 2;
            case 47 -> 1;
            case 48 -> 20;
            case 49 -> 44;
            case 50 -> 54;
            case 51 -> 58;
            case 52 -> 42;
            case 53 -> 60;
            case 54 -> 37;
            case 55 -> 0;
            case 56 -> 39;
            case 57 -> 35;
            case 58 -> 13;
            case 59 -> 43;
            case 60 -> 63;
            case 61 -> 23;
            case 62 -> 18;
            default -> 52;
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
        ObjectArgParser.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_424() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "9J=Q;\u0004%P?\r!\u00105St\u001c%\u00183V.Q \u001c&Tt\u0169";
        objectArray[1] = "s'<\u007fC\u000fs'+#O\u0000il+=O\u0015n\u001dyd\u001f";
        objectArray[2] = "~E3w\u000f3b_1+\u0015'r\\z:\u0011/tY w\u0014+a[z\u0266";
        objectArray[3] = "5l;\u00137\u0018+d!\\Z\u00023a(\u0011m\u00040c";
        objectArray[4] = "]B\u001d:j\u007fCJ\u0007u\bcDW";
        objectArray[5] = "~\b^5\u0016>u\u0007Ozw0~\fK ";
        objectArray[6] = Boolean.TYPE;
        ObjectArgParser.listOfString[6] = "java/lang/Boolean";
        objectArray[7] = "\u0000GAn'=\u0000GV2+2\u001a\fV,+'\u001d}\u0006qz";
        objectArray[8] = "_D\u000eMM\u001c_D\u0019\u0011A\u0013E\u000f\u0019\u000fA\u0006B~MW\u0016";
        objectArray[9] = "$uI{h\t:}S4\u000f\b+f^n)\u000e";
        objectArray[10] = "o\u001b\u0019\u001a4Of\u0015\u001aSwAy\u0000\u001cX0B\"3\u0015Y<p~\u001b\u0012]5E";
        objectArray[11] = "sg\"wA~xh38<fko:q";
        objectArray[12] = " $i#k\u0010++xl\u0006\u0014+7L'4\t/+|'";
        objectArray[13] = "\u0001 \u00034U&\u001d:\u0001hO2\r9JyK:\u000b<\u00104F#\u0007|#vH1\u000f>\u0017";
        objectArray[14] = "?&7\u000e9B?& R5M%m L5X\"\u001cu\u0014d";
        objectArray[15] = "J9\u001f\u0012V_V#\u001dNLKF V_HC@%\f\u0012MGU'V\u0498";
        objectArray[16] = "l9*\"C\u000fp#(~Y\u001b` co^\bfe.c\\\u0017b%)\"A\bl((\u007fB\u0013m,cO^\u0017n*#ha\bl((\u007fB\u0013m,\u001ee_\u0011";
        objectArray[17] = "[\u000b\u001eSG\bG\u0011\u001c\u000f]\u001cW\u0012W\u001eY\u0014Q\u0017\rST\r]W\u001f\u0018T\tA\u000b\u001cSV\u0012Y\u0014\u0018\u0013QSU\u000b\u001eSe\u0011U\u0000\u001c\u000fg\u0018R\u001c\u000b\u0018[\u001eQ";
        objectArray[18] = "e\u001cCq*\u001bi\u0003\u0006\u0001{r(\n\u0015~uH$\t\u0010\u0001o\u0015:\u0012\u001d;c\u0016?m";
        objectArray[19] = "_H\u0006(d\\WV\n%\u001dM\u000bO\"*yC\u0000^=(tS\u000bI\u001eL'[_Z\u0007ucBV]e";
        objectArray[20] = "aV\"z\u001d-<X03`57KZ6Y3)K:z\tdf'fq\u0019!%K=v_e[";
        objectArray[21] = "\rW\u0000E@x[P\u0012_$)Q[\tTs~\u000f\fQ8\u0019\"\u000bS\n\u0004Jv\rV";
        objectArray[22] = "R\u0016XuTn^\t\u001d\u0005\u0274\u0007\b\u001f\u0002<\u000b>\u001e\u0000_dl8\u001b\b\u001b\u007f\nz\u000e\u0007\u0002\u0005\u0007nY\f\u0011{\u000bvYXa";
        objectArray[23] = "9;\t\u0000}y{.\u0006\u0019\u0007r\u007f?\u000f\u001e|^i$\u0001\u0000jTo9\u000bz8fi8\u001c\u001czsf!fF|f{<\n\u001d{ ?B";
        objectArray[24] = "q@l\u007fJ8+C*5q;\"InDMd K~$\u00014w\u0004\u0012";
        objectArray[25] = "D&7fXf\u0001'7o8>\u0012\">\u0016\u0007!\u0014=)pE4\u001b$S";
        objectArray[26] = "lSuz2\u0003.FzcH\u00194n}\u007f%\u001f\u0018CamHZ*E`z.\u0018?Jy\u0000";
        objectArray[27] = "mRQ31~eL]>H\u046bT\u0010I4,y*\u0018W8!";
        objectArray[28] = "Q5d\u001a\u0016\u0010\u0015,m\u001dtH\u0017!'\u001a\bN\u0011Lc\n\n\u0012P)9\tLXk";
        objectArray[29] = "wn1o\u001cC5{>vfN/q\"|\u0007C3\u0017ns\u000f\u001fsq&hXKH+%l\u001b[$p\"*_%";
        objectArray[30] = "acuO\u0016\u001f;`3\u0005-\u001a6aM\u0019]\u0006_&p\rP\u00043}wK\u0014z";
        objectArray[31] = "f*./1 %!*6\u000f\"<Jx)b:3u..p ";
        objectArray[32] = "\u0004@\bd#\fK\u0004\b\u007f\u001dRXC\n\u007fq`\u000f\u000eT&\u001d\bT[\u001ax#MU[\u0013\u0018";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "\u000b+!Yl\u0019\u0004n5B\u0000\u015aa-?^}\u0000\rv8\u00189~";
    }

    private static Class calcClass_375(long l, long l2) {
        Class<?> clazz = null;
        int n = ObjectArgParser.calcInt_462(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ObjectArgParser.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1125(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1126(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1127(long l, long l2) {
        int n = ObjectArgParser.calcInt_462(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ObjectArgParser.calcClass_375(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ObjectArgParser.calcClass_375(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ObjectArgParser.calcField_1125(clazz3, string2, clazz2)) != null) {
                    ObjectArgParser.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ObjectArgParser.calcField_1126(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ObjectArgParser.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ObjectArgParser.calcClass_375(410391766754789L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1125(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1126(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1127(long l, long l2) {
        int n = ObjectArgParser.calcInt_462(l, l2);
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
                clazz3 = ObjectArgParser.calcClass_375(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ObjectArgParser.calcClass_375(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ObjectArgParser.calcMethod_1125(clazz, string, clazz2, n2, classArray2)) != null) {
                        ObjectArgParser.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ObjectArgParser.calcClass_375(410391766754789L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ObjectArgParser.calcMethod_1126(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ObjectArgParser.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ObjectArgParser.calcClass_375(410391766754789L, 0L);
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

    private static MethodHandle calcMethodHandle_375(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dc' || c == '\u00c3' || c == '\u00da' || c == 't') {
                field = ObjectArgParser.calcField_1127(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dc' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00da' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ObjectArgParser.calcMethod_1127(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ed' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_475(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ObjectArgParser.calcMethodHandle_375(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_518(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ObjectArgParser.class, "calcObject_475", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

