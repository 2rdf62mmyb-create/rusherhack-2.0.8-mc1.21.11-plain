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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.Aura;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class ArmorStandUtil
extends NullSetting {
    public final /* synthetic */ Aura aura;
    private static final long longValue = VectorUtil.calcUtil3_2(-232147908511620081L, 1137369963575742851L, MethodHandles.lookup().lookupClass()).calcLong_10(186606747050248L);
    private static final Object[] listOfObject = new Object[18];
    private static final String[] listOfString = new String[18];

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean calcBool_43(Entity var1_1) {
        block8: {
            block9: {
                block6: {
                    block7: {
                        var2_2 = ArmorStandUtil.longValue ^ 3862775933048L;
                        var4_3 = AutoTotem.getIntArray_18();
                        v0 = this;
                        this = var1_1;
                        var1_1 = v0;
                        var6_4 = this;
                        v1 = ((Entity)var6_4).method_5805();
                        if (var4_3 != null) break block6;
                        if (!v1) break block7;
                        v1 = this instanceof ArmorStand;
                        if (var4_3 != null) break block6;
                        if (v1) {
                            v1 = (Boolean)var1_1.aura.booleanSetting_7.getValue();
                            if (var4_3 == null) {
                                if (v1) {
                                    return (boolean)(4 ^ 5);
                                } else {
                                    ** GOTO lbl21
                                }
                            } else {
                                ** GOTO lbl20
                            }
                        }
                        break block7;
lbl20:
                        // 2 sources

                        break block6;
                    }
                    v1 = this instanceof Projectile;
                }
                if (var4_3 != null) break block8;
                if (!v1) break block9;
                var5_5 = (Projectile)this;
                v1 = var5_5 instanceof ShulkerBullet;
                if (var4_3 != null) break block8;
                if (!v1) {
                    v1 = var5_5 instanceof LargeFireball;
                    if (var4_3 == null) {
                        if (!v1) {
                            return (boolean)(3 ^ 3);
                        } else {
                            ** GOTO lbl38
                        }
                    } else {
                        ** GOTO lbl37
                    }
                }
                break block9;
lbl37:
                // 2 sources

                break block8;
            }
            v1 = super.calcBool_43((Entity)this);
        }
        return v1;
    }

    public ArmorStandUtil(Aura globals) {
        ArmorStandUtil armorStandUtil = jsonSerializable;
        JsonSerializable jsonSerializable = globals;
        globals = armorStandUtil;
        ((ArmorStandUtil)globals).aura = jsonSerializable;
    }

    static {
        ArmorStandUtil.doVoid_434();
    }

    private static IdentifierException calcclass_151_202(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_472(long l, long l2) {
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
            case 0 -> 57;
            case 1 -> 19;
            case 2 -> 53;
            case 3 -> 47;
            case 4 -> 48;
            case 5 -> 52;
            case 6 -> 17;
            case 7 -> 56;
            case 8 -> 18;
            case 9 -> 16;
            case 10 -> 20;
            case 11 -> 61;
            case 12 -> 13;
            case 13 -> 4;
            case 14 -> 41;
            case 15 -> 11;
            case 16 -> 30;
            case 17 -> 5;
            case 18 -> 60;
            case 19 -> 22;
            case 20 -> 3;
            case 21 -> 37;
            case 22 -> 9;
            case 23 -> 49;
            case 24 -> 35;
            case 25 -> 34;
            case 26 -> 63;
            case 27 -> 43;
            case 28 -> 55;
            case 29 -> 54;
            case 30 -> 8;
            case 31 -> 15;
            case 32 -> 2;
            case 33 -> 40;
            case 34 -> 7;
            case 35 -> 28;
            case 36 -> 58;
            case 37 -> 59;
            case 38 -> 51;
            case 39 -> 27;
            case 40 -> 36;
            case 41 -> 31;
            case 42 -> 38;
            case 43 -> 46;
            case 44 -> 33;
            case 45 -> 24;
            case 46 -> 0;
            case 47 -> 10;
            case 48 -> 14;
            case 49 -> 62;
            case 50 -> 42;
            case 51 -> 25;
            case 52 -> 39;
            case 53 -> 12;
            case 54 -> 50;
            case 55 -> 6;
            case 56 -> 26;
            case 57 -> 29;
            case 58 -> 1;
            case 59 -> 45;
            case 60 -> 44;
            case 61 -> 23;
            case 62 -> 21;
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
        ArmorStandUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_434() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "M{2^\u007f Qa0\u0002e4Ab{\u0013b'G'&\u0015y!Kg2^^0V}<\u001ej";
        objectArray[1] = "M@{R\u001d6FOj\u001d|8MDnG";
        objectArray[2] = "\b8\u0016\u00124[\u0014\"\u0014N.O\u0004!__*G\u0002$\u0005\u0012/C\u0017&_\u011e";
        objectArray[3] = ":\u001fq_Hv:\u001ff\u0003Dy Tf\u001dDl'%4D\u0014";
        objectArray[4] = "s\u000bpfwbx\u0004a)\u001bav\u0006cf7";
        objectArray[5] = Boolean.TYPE;
        ArmorStandUtil.listOfString[5] = "java/lang/Boolean";
        objectArray[6] = "5O<yWc5O+%[l/\u0004+;[y(uye\u0003=";
        objectArray[7] = "+\u0019<&an7\u0003>z{z'\u0000uk\u007fr!\u0005/&zv4\u0007u\u01f8";
        objectArray[8] = "FQVD\u001e+ZKT\u0018\u0004?JH\u001f\t\u0003,L\rB\u000f\u0018*@MVD.1FOT\u000b\u0002\rLWE\u0003\u00029";
        objectArray[9] = "x\u0017j\u000fd\u0013d\rhS~\u0007t\u000e#Bz\u000fr\u000by\u000f\u007f\u000bg\t#\u018c";
        objectArray[10] = "q{";
        objectArray[11] = "\u0010(TsH\u001eAt\tnu\u0006LwQr\u001c\nuyQb\u0018l\u0010a\t&E\u0016Pu\u0005.u";
        objectArray[12] = "13\t \u0007-}mS%{9`+X=\u0017\u000b0g\u0000g{g|k\u0001j\u0001'hg\tZ";
        objectArray[13] = " agNk+`86\u001a\r\u0577\u001dl(\u000fqzp09\u0004n";
        objectArray[14] = "u\u0019\u0007Wt1!\u001d\u0005\r\r\u019bKL\u0012E3`*\n\bSm\u0001";
        objectArray[15] = "\u0013k#Fg\nA*>=e\u001eS\u000b.Yw\u001e/lwF{\u000e@e:Xrs";
        objectArray[16] = ")\u000b[U\f'/\u0013\b\u0010l5\u0010JS\u0011Qf}\u0015XW\u0017\\*@\u001eQV1uKX\u0017l";
        Object[] objectArray2 = objectArray;
        objectArray[17] = "`\"Pd\f\u0015f:\u0003!l\u03fdYdXmT\b0$\u0001<\u0000";
    }

    private static Class calcClass_383(long l, long l2) {
        Class<?> clazz = null;
        int n = ArmorStandUtil.calcInt_472(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ArmorStandUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1149(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1150(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1151(long l, long l2) {
        int n = ArmorStandUtil.calcInt_472(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ArmorStandUtil.calcClass_383(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ArmorStandUtil.calcClass_383(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ArmorStandUtil.calcField_1149(clazz3, string2, clazz2)) != null) {
                    ArmorStandUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ArmorStandUtil.calcField_1150(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ArmorStandUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ArmorStandUtil.calcClass_383(126398884394257L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1149(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1150(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1151(long l, long l2) {
        int n = ArmorStandUtil.calcInt_472(l, l2);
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
                clazz3 = ArmorStandUtil.calcClass_383(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ArmorStandUtil.calcClass_383(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ArmorStandUtil.calcMethod_1149(clazz, string, clazz2, n2, classArray2)) != null) {
                        ArmorStandUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ArmorStandUtil.calcClass_383(126398884394257L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ArmorStandUtil.calcMethod_1150(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ArmorStandUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ArmorStandUtil.calcClass_383(126398884394257L, 0L);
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

    private static MethodHandle calcMethodHandle_383(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fd' || c == '\u00d3' || c == 'y' || c == '\u00ce') {
                field = ArmorStandUtil.calcField_1151(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ArmorStandUtil.calcMethod_1151(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'K' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_486(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ArmorStandUtil.calcMethodHandle_383(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_530(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ArmorStandUtil.class, "calcObject_486", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

