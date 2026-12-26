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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.entity.monster.warden.Warden;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.impl.AutoTotem;
import org.rusherhack.client.impl.NullSetting;
import org.rusherhack.client.impl.ServerboundSetCarriedItemPacketUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class MinecartTNTUtil
extends NullSetting {
    public final /* synthetic */ ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil;
    private static final long longValue = VectorUtil.calcUtil3_2(-540732429412055673L, -5205403370898446383L, MethodHandles.lookup().lookupClass()).calcLong_10(39443371511002L);
    private static final Object[] listOfObject = new Object[35];
    private static final String[] listOfString = new String[35];

    public MinecartTNTUtil(ServerboundSetCarriedItemPacketUtil serverboundSetCarriedItemPacketUtil, String string, String object) {
        MinecartTNTUtil minecartTNTUtil = object2;
        Object object2 = object;
        object = minecartTNTUtil;
        ((MinecartTNTUtil)object).serverboundSetCarriedItemPacketUtil = serverboundSetCarriedItemPacketUtil;
        ((NullSetting)object)(string, (String)object2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean calcBool_43(Entity var1_1) {
        block19: {
            block20: {
                var2_2 = MinecartTNTUtil.longValue ^ 82779209382227L;
                var4_3 = AutoTotem.getIntArray_18();
                v0 = this;
                this = var1_1;
                var1_1 = v0;
                v1 = this instanceof MinecartTNT;
                if (var4_3 == null) {
                    if (v1) {
                        v1 = (Boolean)var1_1.serverboundSetCarriedItemPacketUtil.booleanSetting_4.getValue();
                        if (var4_3 == null) {
                            if (v1) {
                                return 5 >> 2;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v1 = this instanceof Warden;
                    }
                }
                if (var4_3 == null) {
                    if (v1) {
                        v1 = (Boolean)var1_1.serverboundSetCarriedItemPacketUtil.booleanSetting_14.getValue();
                        if (var4_3 == null) {
                            if (v1) {
                                return (boolean)(3 & 5);
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        v1 = this instanceof Player;
                    }
                }
                if (var4_3 != null) break block19;
                if (!v1) break block20;
                var5_4 = (Player)this;
                var6_6 = Globals.Minecraft;
                var10_7 = var5_4;
                var9_8 = var6_6.player;
                v1 = ((Entity)var9_8).equals((Object)var10_7);
                if (var4_3 != null) break block19;
                if (v1) break block20;
                v1 = (Boolean)var1_1.serverboundSetCarriedItemPacketUtil.booleanSetting_7.getValue();
                if (var4_3 == null) {
                    if (v1) {
                        var13_9 = var5_4;
                        v1 = RusherHackAPI.getRelationManager().isEnemy(var13_9.method_5477().getString());
                        if (var4_3 == null) {
                            if (v1) {
                                return (boolean)(2 ^ 3);
                            } else {
                                ** GOTO lbl49
                            }
                        } else {
                            ** GOTO lbl48
                        }
                    } else {
                        ** GOTO lbl47
                    }
                }
                break block19;
lbl47:
                // 2 sources

                break block20;
lbl48:
                // 2 sources

                break block19;
            }
            v1 = super.calcBool_43((Entity)this);
        }
        v2 = var5_5 = v1;
        if (var4_3 == null) {
            if (v2) {
                v2 = this instanceof Player;
                if (var4_3 == null) {
                    if (!v2 && ((Entity)(var16_10 = this)).method_5854() != null) {
                        return 5 >> 3;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v2 = var5_5;
            }
        }
        return v2;
    }

    static {
        MinecartTNTUtil.doVoid_1079();
    }

    private static IdentifierException calcclass_151_514(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_1348(long l, long l2) {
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
            case 1 -> 36;
            case 2 -> 14;
            case 3 -> 49;
            case 4 -> 18;
            case 5 -> 17;
            case 6 -> 2;
            case 7 -> 39;
            case 8 -> 61;
            case 9 -> 23;
            case 10 -> 29;
            case 11 -> 63;
            case 12 -> 24;
            case 13 -> 62;
            case 14 -> 27;
            case 15 -> 1;
            case 16 -> 46;
            case 17 -> 31;
            case 18 -> 12;
            case 19 -> 41;
            case 20 -> 3;
            case 21 -> 55;
            case 22 -> 43;
            case 23 -> 13;
            case 24 -> 21;
            case 25 -> 42;
            case 26 -> 10;
            case 27 -> 35;
            case 28 -> 47;
            case 29 -> 38;
            case 30 -> 51;
            case 31 -> 8;
            case 32 -> 54;
            case 33 -> 22;
            case 34 -> 59;
            case 35 -> 48;
            case 36 -> 20;
            case 37 -> 0;
            case 38 -> 60;
            case 39 -> 40;
            case 40 -> 58;
            case 41 -> 34;
            case 42 -> 4;
            case 43 -> 28;
            case 44 -> 16;
            case 45 -> 15;
            case 46 -> 11;
            case 47 -> 19;
            case 48 -> 53;
            case 49 -> 32;
            case 50 -> 5;
            case 51 -> 7;
            case 52 -> 9;
            case 53 -> 37;
            case 54 -> 30;
            case 55 -> 6;
            case 56 -> 44;
            case 57 -> 50;
            case 58 -> 45;
            case 59 -> 52;
            case 60 -> 33;
            case 61 -> 57;
            case 62 -> 26;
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
        MinecartTNTUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1079() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "J[%iW\u0002VA'5M\u0016FBl$I\u001e@G6iL\u001aUEl\u023e";
        objectArray[1] = "Y.R3*&E4Po02U7\u001b~7!SrFx,'_2R3\u001a<Y0P|6\u0000S(At64";
        objectArray[2] = "t\u0001\u0004[:0t\u0001\u0013\u00076?nJ\u0013\u00196*i;CDg";
        objectArray[3] = ".N,/F\u0013.N;sJ\u001c4\u0005;mJ\t3to5\u001d";
        objectArray[4] = "3ax4{\u000e/{zha\u001a?x1yf\t9=l\u007f}\u000f5}x4Z\u001e(gvtn";
        objectArray[5] = "ELU\u0006B5NCDI#;EH@\u0013";
        objectArray[6] = "uQL\u001dX\u0013iKNAB\u0007yH\u0005PF\u000f\u007fM_\u001dK\u0016s\ryFY\u000e\u007fQcRI\r[sb";
        objectArray[7] = "ZaL\u0000~_F{N\\dKVx\u0005M`CP}_\u0000mZ\\=XW\u007f^P~\u0005g^OYr_GcDxrEOkOG";
        objectArray[8] = "\u0006?\u001bD!n\r0\n\u000b\\v\u001e7\u0003B";
        objectArray[9] = Boolean.TYPE;
        MinecartTNTUtil.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = "\u001dgG\u000f<B\u0001}ES&V\u0011~\u000eB\"^\u0017{T\u000f'Z\u0002y\u000e\u0552";
        objectArray[11] = "`B<m\u0019HkM-\"uKeO/mY";
        objectArray[12] = "@Zgd/5@Zp8#:Z\u0011p&#/]`\"\u007fs";
        objectArray[13] = "7&N4D07&YhH?-mYvH**\u001c\u000b,\u001cn";
        objectArray[14] = "\u0014}\u001f-%3\u0014}\bq)<\u000e6\bo))\tGY6~k";
        objectArray[15] = "6\u0001tA\u0007\t*\u001bv\u001d\u001d\u001d:\u0018=\f\u0019\u0015<\u001dgA\u001c\u0011)\u001f=\u01c2";
        objectArray[16] = "?4";
        objectArray[17] = "^2\u0013+*z^2\u0004w&uDy\u0004i&`C\bV7~$";
        objectArray[18] = "\u0012hiz$M\u000erk&>Y\u001eq 7:Q\u0018tzz7H\u00144I89Z\u001cv}";
        objectArray[19] = "1R\r+\u0005>4\u0011\\M\u045cZ%Q\u0019sBjk\u0015\u000f";
        objectArray[20] = "(Uw4t$)[s,NqpW*:\u0019&.\u0000rVtru_?,'\u007f/]";
        objectArray[21] = "\u0001Uu vfPQ4+\u0018qW\u0013Rx|cWo7jt.\u0001\u00010|us:";
        objectArray[22] = "dd?4\u0015<?7!2ei5'\u0019g\u0001o$:$l o>2,g\u001f\u0006d*-i_i)1=xe";
        objectArray[23] = "lA=N\u0019Q!Z-_#_+}5@FOP\r(S@F9PlS\u001c>nW*\u0012\\\u0003)R!W#";
        objectArray[24] = "`\u0007+LS\u0005c\u0004:O<\u00ac_\r.]ZF;\bm\f";
        objectArray[25] = "\u0017]L<]\u001cGZS<lGO]G>\u0005KvSG.\u0001-\u0016]Zl\u0013\u0010QXQ)l";
        objectArray[26] = "d9Fa\u0014+74\u001cce<')K`\u001eQe/N4^?b9Oieo9-\u001d{X(<&X\u0004";
        objectArray[27] = "D\u0016<fL-G\u0015-e#:{F*&L#\u001f\t=aRSK\u0018zwS7\u0004\u000f=i#";
        objectArray[28] = "HZ;)}@\tXy~GN\u0014D`v+|D\u0004?.GBGS>,\u007fGBTy\u0011";
        objectArray[29] = "n\u001bdZk$`GrMZ\u01c1\u0007\u00150\fk\"}\u0012nKe[";
        objectArray[30] = ";eN\u001f\b\u00115~\u000b\u0006m\u0015<e\u0010\u0001\u0001'l)MZm\u001a-'\t\u0003\f\u00146b\u0010f";
        objectArray[31] = "q\u001a~\u001cxIx\u0004z^\u0011\u001cqk)\u0001(\u001b P(\u000f,\u0003";
        objectArray[32] = "%Q\u0003?B4 \u0012RY\u04ebP1R\u0017g\u0005`\u007f\u0016\u0001";
        objectArray[33] = "jD\u0003\t\u001dqoA\u0004N &n\u00063KZ(e\u0015h\n[7`\u0002\u0001W\u001f7<z";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "6Y\u0002BO93\u001aS$\u0480]\"Z\u0016\u001a\bml\u001e\u0000";
    }

    private static Class calcClass_966(long l, long l2) {
        Class<?> clazz = null;
        int n = MinecartTNTUtil.calcInt_1348(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MinecartTNTUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2898(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2899(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2900(long l, long l2) {
        int n = MinecartTNTUtil.calcInt_1348(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = MinecartTNTUtil.calcClass_966(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MinecartTNTUtil.calcClass_966(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MinecartTNTUtil.calcField_2898(clazz3, string2, clazz2)) != null) {
                    MinecartTNTUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MinecartTNTUtil.calcField_2899(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MinecartTNTUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MinecartTNTUtil.calcClass_966(384707302604006L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2898(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2899(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2900(long l, long l2) {
        int n = MinecartTNTUtil.calcInt_1348(l, l2);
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
                clazz3 = MinecartTNTUtil.calcClass_966(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MinecartTNTUtil.calcClass_966(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MinecartTNTUtil.calcMethod_2898(clazz, string, clazz2, n2, classArray2)) != null) {
                        MinecartTNTUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MinecartTNTUtil.calcClass_966(384707302604006L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MinecartTNTUtil.calcMethod_2899(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MinecartTNTUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MinecartTNTUtil.calcClass_966(384707302604006L, 0L);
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

    private static MethodHandle calcMethodHandle_966(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == 'P' || c == 'N' || c == '\u00d3') {
                field = MinecartTNTUtil.calcField_2900(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'N' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MinecartTNTUtil.calcMethod_2900(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1359(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MinecartTNTUtil.calcMethodHandle_966(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1553(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MinecartTNTUtil.class, "calcObject_1359", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

