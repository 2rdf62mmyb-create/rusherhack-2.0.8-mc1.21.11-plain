/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.event.subscribe;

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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class SubscriberBase {
    private final int intValue;
    private final boolean boolValue;
    private Stage stage;
    private final EventListener eventListener;
    private final Object object;
    private final boolean boolValue_1;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public SubscriberBase(Object object, Subscribe object2) {
        block2: {
            long l = longValue ^ 0x5A17D841C3FFL;
            Setting[] settingArray = SubscriberBase.getSettingArray_30();
            SubscriberBase subscriberBase = object3;
            Object object3 = object2;
            object2 = subscriberBase;
            object2();
            ((SubscriberBase)object2).object = object;
            if (((SubscriberBase)object2).object instanceof EventListener) {
                ((SubscriberBase)object2).eventListener = (EventListener)object;
                v1 = object2;
                ((SubscriberBase)object2).boolValue_1 = 3 & 5;
            } else {
                v1 = object2;
                Object object4 = object2;
                ((SubscriberBase)object4).eventListener = null;
                ((SubscriberBase)object4).boolValue_1 = 3 & 4;
            }
            ((SubscriberBase)v1).intValue = object3.priority();
            Object object5 = object2;
            ((SubscriberBase)object5).boolValue = object3.ignoreCancelled();
            ((SubscriberBase)object5).stage = object3.stage();
            if (Setting.isEnabled_2550()) break block2;
            SubscriberBase.setSettingArray_31(new Setting[4]);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public boolean shouldInvoke(Event var1_1) {
        block16: {
            block17: {
                block18: {
                    block15: {
                        block14: {
                            block13: {
                                var2_2 = SubscriberBase.longValue ^ 32578564396571L;
                                var4_3 = SubscriberBase.getSettingArray_30();
                                var5_4 = this /* !! */ ;
                                if (!var5_4.boolValue) break block13;
                                v0 /* !! */  = var6_5 = var1_1;
                                if (var4_3 != null) break block14;
                                if (v0 /* !! */  instanceof EventCancellable) {
                                    this /* !! */  = (EventCancellable)var6_5;
                                    v0 /* !! */  = this /* !! */ ;
                                    if (var4_3 == null) {
                                        if (v0 /* !! */ .isCancelled()) {
                                            return 3 >> 2;
                                        } else {
                                            ** GOTO lbl17
                                        }
                                    } else {
                                        ** GOTO lbl16
                                    }
                                }
                                break block13;
lbl16:
                                // 2 sources

                                break block14;
                            }
                            v0 /* !! */  = var1_1;
                        }
                        this /* !! */  = v0 /* !! */ .getStage();
                        v1 = var5_4.stage;
                        v2 = Stage.DEFAULT;
                        if (var4_3 != null) break block15;
                        if (v1 == v2) {
                            var5_4.stage = var1_1.getPreferredStage();
                        }
                        v3 = var5_4;
                        if (var4_3 != null) break block16;
                        v1 = v3.stage;
                        v2 = Stage.ALL;
                    }
                    if (v1 == v2) break block17;
                    v4 /* !! */  = this /* !! */ ;
                    v5 = Stage.ALL;
                    if (var4_3 != null) break block18;
                    if (v4 /* !! */  == v5) break block17;
                    v4 /* !! */  = this /* !! */ ;
                    v5 = var5_4.stage;
                }
                if (v4 /* !! */  != v5) {
                    return 3 >> 2;
                }
            }
            v3 = var5_4;
        }
        v6 = v3.boolValue_1;
        if (var4_3 == null) {
            if (v6) {
                return var5_4.eventListener.isListening();
            }
            v6 = true;
        }
        return v6;
    }

    public int getPriority() {
        long l = longValue ^ 0x6BF2D5566139L;
        return this.intValue;
    }

    public Object getClassObject() {
        long l = longValue ^ 0x7D3E0A0E8C0DL;
        return this.object;
    }

    public static String calcString_1213(String string) {
        long l = longValue ^ 0x51F332A18DA9L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 >> 1);
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 4 << (2 ^ 3);
        int cfr_ignored_0 = 5 << 3 ^ 5 >> 2;
        int n4 = n2;
        int n5 = 4 << 4 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(string2.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public abstract void invoke(Event var1);

    public boolean shouldIgnoreCancelledEvents() {
        long l = longValue ^ 0x687EE63D88AFL;
        return this.boolValue;
    }

    public static void setSettingArray_31(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_30() {
        return listOfSetting;
    }

    static {
        longValue = VectorUtil.calcUtil3_2(-8470117396247556737L, -5297654973664979865L, MethodHandles.lookup().lookupClass()).calcLong_10(132536789364671L);
        long l = longValue ^ 0x731B104B5CEAL;
        listOfObject = new Object[37];
        listOfString = new String[37];
        SubscriberBase.doVoid_1174();
        if (SubscriberBase.getSettingArray_30() != null) {
            SubscriberBase.setSettingArray_31(new Setting[2]);
        }
    }

    private static IdentifierException calcclass_151_563(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1465(long l, long l2) {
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
            case 0 -> 38;
            case 1 -> 47;
            case 2 -> 61;
            case 3 -> 12;
            case 4 -> 25;
            case 5 -> 15;
            case 6 -> 62;
            case 7 -> 5;
            case 8 -> 29;
            case 9 -> 46;
            case 10 -> 1;
            case 11 -> 55;
            case 12 -> 49;
            case 13 -> 24;
            case 14 -> 8;
            case 15 -> 53;
            case 16 -> 23;
            case 17 -> 51;
            case 18 -> 41;
            case 19 -> 6;
            case 20 -> 7;
            case 21 -> 37;
            case 22 -> 58;
            case 23 -> 35;
            case 24 -> 59;
            case 25 -> 32;
            case 26 -> 9;
            case 27 -> 4;
            case 28 -> 20;
            case 29 -> 0;
            case 30 -> 60;
            case 31 -> 18;
            case 32 -> 52;
            case 33 -> 21;
            case 34 -> 57;
            case 35 -> 63;
            case 36 -> 10;
            case 37 -> 39;
            case 38 -> 17;
            case 39 -> 16;
            case 40 -> 33;
            case 41 -> 27;
            case 42 -> 22;
            case 43 -> 34;
            case 44 -> 56;
            case 45 -> 36;
            case 46 -> 31;
            case 47 -> 30;
            case 48 -> 13;
            case 49 -> 48;
            case 50 -> 28;
            case 51 -> 45;
            case 52 -> 40;
            case 53 -> 19;
            case 54 -> 44;
            case 55 -> 43;
            case 56 -> 2;
            case 57 -> 3;
            case 58 -> 42;
            case 59 -> 26;
            case 60 -> 54;
            case 61 -> 14;
            case 62 -> 11;
            default -> 50;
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
        SubscriberBase.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1174() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "y%k[^ve?i\u0007Dbu<\"\u0016Cqsyi\u0003Imbyx\f\\f8\u0012z\u0010Bw";
        objectArray[1] = "Z+\u0007y\u0004YF1\u0005%\u001eMV2N4\u0019^Pw\u0005!\u0013BAw\u0013#\u0017KPw3#\u0017KP";
        objectArray[2] = "Yv(~2OEl*\"([Uoa3/HS**&%TB*<%\"IUv&2%\u0014eq-##H_f*\"\u0002[Ea";
        objectArray[3] = Boolean.TYPE;
        SubscriberBase.listOfString[3] = "java/lang/Boolean";
        objectArray[4] = ":{zh|m:{m4pb 0m*pw'A?s ";
        objectArray[5] = "+W\n\u0004Xt\u0002n\u0016\u001eZ(\u0018z\u0006\u001d\u00119\u001fi\u0000XL?\u0004o\f\u0018Xt#~\u0011\u0002V4\u0017 ";
        objectArray[6] = "v/JERJj5H\u0019H^z6\u0003\bOM|sH\u001dEQmsY\u0012PZ7\u0018[\u000eNKZ<C\bESu<O\u0007E";
        objectArray[7] = "Z\u007fjv\u0005\u000eFeh*\u001f\u001aVf#;\u0018\tP#h.\u0012\u0015A#a1\u0004\u000fPch*Y>Chc,;\u0012Fyh6\u0012\t";
        objectArray[8] = "6\u0010\u0005Y\u0003O=\u001f\u0014\u0016~W.\u0018\u001d_";
        objectArray[9] = Integer.TYPE;
        SubscriberBase.listOfString[9] = "java/lang/Integer";
        objectArray[10] = Character.TYPE;
        SubscriberBase.listOfString[10] = "java/lang/Character";
        objectArray[11] = "'!\u00182\u0004\u0006\u000e\u0018\u0004(\u0006Z\u0014\f\u0014+MK\u0013\u001f\u0012n\u0010M\b\u0019\u001e.\u0004\u0006/\b\u00034\nF\u001bV";
        objectArray[12] = Void.TYPE;
        SubscriberBase.listOfString[12] = "java/lang/Void";
        objectArray[13] = "7\u0014\u001dN\u001c[<\u001b\f\u0001}U7\u0010\b[";
        objectArray[14] = "i\u001b)k7]u\u0001+7-Ie\u0002`&*ZcG= 1\\o\u0007)k\u0016Mr\u001d'+\"";
        objectArray[15] = "\u00196R`de\u0005,P<~q\u0015/\u001b-yb\u0013jP8s~\u0002jF;tc\u00156\\,s>%1W=ub\u001f&P";
        objectArray[16] = "*4\u001c_B\u0016{6D-K\u001c7W[@J\u001c1uLA\u007f\r\"`L-XN%r\u001aJ\u0015@r\u000f";
        objectArray[17] = "UoBDu\u0012Tg\u0019EO\u0019\bd[t3rVn]\u0005uJ\u0005|\u001aGOM\f`YA7\u001eR\u007f\u001e=";
        objectArray[18] = "\"TKK7,sV\u00139>&?4\nP>&C\u0013IW,p$^G\u0000Q";
        objectArray[19] = "(\u001bE<,\u0007)\u000bZ0Q\u0491\u0011UV=iV)\u0006Dz+";
        objectArray[20] = "\u00019W\u0006\u0014d\u0004s\u000b[s\u03d9h;\\\u0003Lp\rlW\u0001\t\u0002";
        objectArray[21] = "Nj\u0010M\u0004\u0012Jt\u0016\u001fj\u0015HqJ\b\u0007?NqF\u001f\u000e\u0010J{-H\f\u0010\u0018eH\u001f\u0007\u0012]\u0017";
        objectArray[22] = "z\u0002\u0018%v\u0012{\u0012\u0007)\u000b\u0187CH\u000e<4\u000b&\u001f\u0005>q";
        objectArray[23] = "\"M\u0014cUVoCC\u001e'u\u001ar\u0006!\u0000Le\u0015K/W";
        objectArray[24] = "\u000bPGvxQ\n@Xz\u0005\u03bb2\u0011SlhY_C\nz{";
        objectArray[25] = "PMR{F}Q]Mw;\u0137iA\u001dhF-\u000e\f\u0013?";
        objectArray[26] = "06tn6\u00031&kbK\u0002\t}9nw\u0011c;ax:h2{y/2\u0002t#obK";
        objectArray[27] = "`'Xq/\u0010a7G}R\u01c3YhMmk\u001eb9Cnc{i(Vo=\u0014h8\u0017nR";
        objectArray[28] = "y\u0000n@5xx\b5A\u000f|)\u0004bEo\u0018z\u0001q\u00015 )\u00136C\u000f";
        objectArray[29] = "u5+N[\r8;|3,'GC\u0018w<ju5+N[\r8;|";
        objectArray[30] = "L&D^ltM6[R\u0011\u04bauiQB(zN8_A \u001f";
        objectArray[31] = "*8p,A\n)j+s&\u0019m\u001e)+M\u0015r1-!&Bp1\u007f?C\u0015{3:M";
        objectArray[32] = "J %Ih&N>#\u001b\u00068Y<\u007f\fg<R]&\u0015zx\u0019eu\u0007=:#";
        objectArray[33] = "!@\u0011V2% P\u000eZO\u0153\u0018\n\u0007Op<}]\fM5";
        objectArray[34] = " D;=f5!T$1\u001b\u015a\u0019\t&%u`|\u000f$2&";
        objectArray[35] = "|.\u0007\u000b?\u0002z,\u0010X\u0001\u0006:\u0007\u0003\u001e}\n'\"\u0004\n\u0001]'']\u0017d\n,%\u0018e";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "][I)T5YEO{:(HO\u001b{:/\u000bH\t-]b\u0005\u001ft";
    }

    private static Class calcClass_1055(long l, long l2) {
        Class<?> clazz = null;
        int n = SubscriberBase.calcInt_1465(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            SubscriberBase.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3165(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3166(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3167(long l, long l2) {
        int n = SubscriberBase.calcInt_1465(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = SubscriberBase.calcClass_1055(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = SubscriberBase.calcClass_1055(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = SubscriberBase.calcField_3165(clazz3, string2, clazz2)) != null) {
                    SubscriberBase.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = SubscriberBase.calcField_3166(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        SubscriberBase.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = SubscriberBase.calcClass_1055(975195366742327L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3165(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3166(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3167(long l, long l2) {
        int n = SubscriberBase.calcInt_1465(l, l2);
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
                clazz3 = SubscriberBase.calcClass_1055(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = SubscriberBase.calcClass_1055(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = SubscriberBase.calcMethod_3165(clazz, string, clazz2, n2, classArray2)) != null) {
                        SubscriberBase.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = SubscriberBase.calcClass_1055(975195366742327L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = SubscriberBase.calcMethod_3166(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        SubscriberBase.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = SubscriberBase.calcClass_1055(975195366742327L, 0L);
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

    private static MethodHandle calcMethodHandle_1055(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'z' || c == 'k' || c == 'B' || c == 'Q') {
                field = SubscriberBase.calcField_3167(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'z' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = SubscriberBase.calcMethod_3167(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00eb' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1478(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = SubscriberBase.calcMethodHandle_1055(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1684(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(SubscriberBase.class, "calcObject_1478", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

