/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RotationUtils
implements Globals {
    private static final long longValue = VectorUtil.calcUtil3_2(7240511661335403895L, -7892499943350106104L, MethodHandles.lookup().lookupClass()).calcLong_10(64979659417630L);
    private static final Object[] listOfObject = new Object[34];
    private static final String[] listOfString = new String[34];

    public static float[] getRotations(Vec3 VanillaChestLoot, Vec3 PlayerWallHeadBlock) {
        long l = longValue ^ 0x38149EC5B5FBL;
        Vec3 VanillaEntityLoot = VanillaChestLoot;
        VanillaChestLoot = PlayerWallHeadBlock;
        PlayerWallHeadBlock = VanillaEntityLoot;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        float f = ((Entity)class_7462).method_36454();
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
        float f2 = ((Entity)ChatTypeDecoration).method_36455();
        String string = ItemUtils.getString();
        Vec3 PlayerHeadBlock = VanillaChestLoot;
        float f3 = (float)(PlayerHeadBlock.x - PlayerWallHeadBlock.x);
        float f4 = (float)(PlayerHeadBlock.y - PlayerWallHeadBlock.y);
        float f5 = (float)(PlayerHeadBlock.z - PlayerWallHeadBlock.z);
        float f6 = f3;
        float f7 = f5;
        float f8 = Mth.method_15355((float)(f6 * f6 + f7 * f7));
        f3 = (float)Math.toDegrees(Mth.method_15349((double)f5, (double)f3)) - 90.0f;
        f4 = (float)(-Math.toDegrees(Mth.method_15349((double)f4, (double)f8)));
        float[] fArray = new float[2];
        float f9 = f;
        fArray[5 >> 3] = f9 + Mth.method_15393((float)(f3 - f9));
        float f10 = f2;
        fArray[2 ^ 3] = f10 + Mth.method_15393((float)(f4 - f10));
        if (string != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return fArray;
    }

    public static float[] getRotations(Vec3 VanillaChestLoot) {
        long l = longValue ^ 0xFCD10E6FCE6L;
        Minecraft class_3102 = Globals.Minecraft;
        LocalPlayer class_7462 = class_3102.player;
        return RotationUtils.getRotations(((Entity)class_7462).method_33571(), VanillaChestLoot);
    }

    static {
        RotationUtils.doVoid_180();
    }

    private static IdentifierException calcclass_151_100(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_192(long l, long l2) {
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
            case 0 -> 45;
            case 1 -> 42;
            case 2 -> 9;
            case 3 -> 19;
            case 4 -> 3;
            case 5 -> 30;
            case 6 -> 39;
            case 7 -> 11;
            case 8 -> 12;
            case 9 -> 18;
            case 10 -> 35;
            case 11 -> 26;
            case 12 -> 22;
            case 13 -> 56;
            case 14 -> 33;
            case 15 -> 50;
            case 16 -> 15;
            case 17 -> 16;
            case 18 -> 24;
            case 19 -> 8;
            case 20 -> 34;
            case 21 -> 37;
            case 22 -> 43;
            case 23 -> 46;
            case 24 -> 57;
            case 25 -> 10;
            case 26 -> 41;
            case 27 -> 28;
            case 28 -> 36;
            case 29 -> 61;
            case 30 -> 6;
            case 31 -> 4;
            case 32 -> 13;
            case 33 -> 48;
            case 34 -> 40;
            case 35 -> 55;
            case 36 -> 60;
            case 37 -> 7;
            case 38 -> 52;
            case 39 -> 0;
            case 40 -> 53;
            case 41 -> 32;
            case 42 -> 62;
            case 43 -> 51;
            case 44 -> 1;
            case 45 -> 54;
            case 46 -> 14;
            case 47 -> 49;
            case 48 -> 63;
            case 49 -> 20;
            case 50 -> 59;
            case 51 -> 31;
            case 52 -> 2;
            case 53 -> 29;
            case 54 -> 25;
            case 55 -> 44;
            case 56 -> 38;
            case 57 -> 47;
            case 58 -> 27;
            case 59 -> 17;
            case 60 -> 5;
            case 61 -> 58;
            case 62 -> 23;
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
        RotationUtils.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_180() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "|-h0!\"|-\u007fl--ff\u007fr-8a\u0017/+\u007fy";
        objectArray[1] = Float.TYPE;
        RotationUtils.listOfString[1] = "java/lang/Float";
        objectArray[2] = "KfqXA,Kff\u0004M#Q-f\u001aM6V\\7B\u001f";
        objectArray[3] = Double.TYPE;
        RotationUtils.listOfString[3] = "java/lang/Double";
        objectArray[4] = "1kWR]q1k@\u000eQ~+ @\u0010Qk,Q\u0010M\u0000";
        objectArray[5] = "\r\u0010\u0005v!v\r\u0010\u0012*-y\u0017[\u00124-l\u0010*Flz";
        objectArray[6] = "\u0018t\u0010BL\u0010\u0004n\u0012\u001eV\u0004\u0014mY\u000fQ\u0017\u0012(\u0004\tJ\u0011\u001eh\u0010Bm\u0000\u0003r\u001e\u0002Y";
        objectArray[7] = Boolean.TYPE;
        RotationUtils.listOfString[7] = "java/lang/Boolean";
        objectArray[8] = "/\u0018\n\t)T3\u0002\bU3@#\u0001CD7H%\u0004\u0019\t:Q)D\u0018S2M3D$S>L\u0015\u001e\u0004K(";
        objectArray[9] = "\u001b:S0\u007f9\u00105B\u007f\u0002!\u00032K6";
        objectArray[10] = Void.TYPE;
        RotationUtils.listOfString[10] = "java/lang/Void";
        objectArray[11] = "I+r6ntU1pjt`E2;{phC7a6}qOwRtscG5f";
        objectArray[12] = "&\u0002I>p\u0000:\u0018Kbj\u0014*\u001b\u0000sn\u001c,\u001eZ>c\u0005 ^[dk\u0019:^|\u007fv\u0014=\u0019A~W\u0001 \u001c]";
        objectArray[13] = "\u0003\rhCKX\u0003\r\u007f\u001fGW\u0019F\u007f\u0001GB\u001e7-X\u0017";
        objectArray[14] = "<o3*M/7`\"e.\"\"f";
        objectArray[15] = "\n\u0013";
        objectArray[16] = "R|$\u000e>\u0001Ys5A_\u000fRx1\u001b";
        objectArray[17] = "%t\frB\b<6[\tA\u001e=*ResJ|q\b4$Jp-\u000b5\u001fI;0\u000f\t\u001dB&t\t2\u001e\t;p5";
        objectArray[18] = "rr\u0012B\u001em%kL\u0003qi*`J\u0014&>p0\u0014xK:*=T\u001b\u000f<vk";
        objectArray[19] = "]\u0013b\u0004h\u0002\u000f\u00171\u0010\u0011\u0015\u0007G9\u0006FBY\u0010aj*\u0007\u0004\u001b-\f{\u0003\u0019\u001a";
        objectArray[20] = "Ts)n\u0004\u0014\u0011|<rc\u03beh'8m\u0002\u0004\u0012\"+nYe";
        objectArray[21] = "\u0007E\u000e\u0019*rG\u0005S\u0003\u0014\u04b4:\u0006Q\u001b$.TR\n\u0002+\u0013";
        objectArray[22] = "E\u0014`\u0010S-\u0014\u0010}\u0011#.\u0013\u0014bFO\u001cES?\u001e\u001aKG\u0017>\u001bL!\u0010\u000e`Z#";
        objectArray[23] = ">1\u000ekH{o5\u0013j8xh1\f=TJ>sPg\u0005\u001d<|\u000bd\u0004&?7\u0016`8";
        objectArray[24] = "kh>\u0019$\u001er*ib'\bs6`\u000e\u0015\\2m6YB\\>19^y_u,=b{Thh;Yx\u001ful\u0007";
        objectArray[25] = "M\\BLCY\u001cX_M3Z\u001b\\@\u001a_hM\u001e\u001c@\u000f?O\u0011GC\u000f\u0004LZZG3";
        objectArray[26] = "w}v\u0006jM.p)C\u0014P*pB\u001ehV;m\u007f\u001fo?~s$C{U)jz\u0002\u0014\u000680\"\u0016~Q!ncy~\u0005<m!\u0014hM*k\u0018";
        objectArray[27] = "s/ue\u000b\r6 `yl\u0198O{df\r\u001d5~weV|p%:v\u000f\u001b1<{ml";
        objectArray[28] = "o\u0003*On\u00018\u001at\u000e\u0001\u00057\u0011r\u0019VRmA/u;V7Ll\u0016\u007fPk\u001a";
        objectArray[29] = "\".yz\u0007\ru7';h\tz<!,?^ l}@RZza?#\u0016\\&7";
        objectArray[30] = "Jgpq\u000eODj.c4S\u0011Z.#\u000bX\u0003#|'XL";
        objectArray[31] = "GWg,X\u000b\u001eZ8i&\u0010w\u00178,WH\u0017D37\u0016yF\u0017v\"\u0017\u0019\u0015\u001cmc&";
        objectArray[32] = "UU\u000fJR9PL\f\\c%[r\u0005\\\u00194QEh\t^8\fD\u000bMXdZ>R\u000e\u0002iF]\u0016\b^?<";
        Object[] objectArray2 = objectArray;
        objectArray[33] = "[Jn\u0014\u0003:B\b9o\u0000,C\u00140\u00032x\u0002Ok^e{\u0002\u0015g\u0015\u0006?\u0004I1o_|^D-\f\u001bz\u0002\u0012WUX \u000f\u000e4\u0011^|Yt";
    }

    private static Class calcClass_180(long l, long l2) {
        Class<?> clazz = null;
        int n = RotationUtils.calcInt_192(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            RotationUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_540(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_541(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_542(long l, long l2) {
        int n = RotationUtils.calcInt_192(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = RotationUtils.calcClass_180(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RotationUtils.calcClass_180(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RotationUtils.calcField_540(clazz3, string2, clazz2)) != null) {
                    RotationUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RotationUtils.calcField_541(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RotationUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RotationUtils.calcClass_180(1145528087513584L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_540(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_541(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_542(long l, long l2) {
        int n = RotationUtils.calcInt_192(l, l2);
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
                clazz3 = RotationUtils.calcClass_180(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RotationUtils.calcClass_180(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RotationUtils.calcMethod_540(clazz, string, clazz2, n2, classArray2)) != null) {
                        RotationUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RotationUtils.calcClass_180(1145528087513584L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RotationUtils.calcMethod_541(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RotationUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RotationUtils.calcClass_180(1145528087513584L, 0L);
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

    private static MethodHandle calcMethodHandle_180(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fe' || c == '\u00f4' || c == 'J' || c == '\u00ff') {
                field = RotationUtils.calcField_542(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fe' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = RotationUtils.calcMethod_542(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00da' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_214(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RotationUtils.calcMethodHandle_180(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_221(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(RotationUtils.class, "calcObject_214", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

