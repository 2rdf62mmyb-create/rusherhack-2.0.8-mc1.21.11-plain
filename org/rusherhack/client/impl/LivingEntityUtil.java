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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.Pose;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.PlayerUtil;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.Util12;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class LivingEntityUtil
implements Util12 {
    public final /* synthetic */ ESP eSP;
    private final Entity Entity;
    private static final long longValue = VectorUtil.calcUtil3_2(6626197981263345226L, 1837461890835467586L, MethodHandles.lookup().lookupClass()).calcLong_10(128629031058819L);
    private static final Object[] listOfObject = new Object[48];
    private static final String[] listOfString = new String[48];

    @Override
    public Vec3 getClass_243() {
        long l = longValue ^ 0x7DCFE7D3DBDEL;
        LivingEntityUtil livingEntityUtil = this;
        float f = Globals.Minecraft.method_61966().method_60637((3 ^ 3) != 0);
        Entity class_12972 = livingEntityUtil.Entity;
        return EntityUtils.interpolateEntityVec(class_12972, f);
    }

    @Override
    public AABB getclass_238() {
        Object object;
        Object object2;
        AABB InfestedBlock;
        block4: {
            LivingEntityUtil livingEntityUtil;
            block5: {
                Entity class_12972;
                long l = longValue ^ 0x5AE8CF4EC7A3L;
                String string = Search.getString();
                LivingEntityUtil livingEntityUtil2 = livingEntityUtil = object;
                Entity class_12973 = livingEntityUtil2.Entity;
                LivingEntityUtil livingEntityUtil3 = livingEntityUtil;
                Entity class_12974 = livingEntityUtil3.Entity;
                LivingEntityUtil livingEntityUtil4 = livingEntityUtil;
                Entity class_12975 = livingEntityUtil4.Entity;
                LivingEntityUtil livingEntityUtil5 = livingEntityUtil;
                Entity class_12976 = livingEntityUtil5.Entity;
                InfestedBlock = class_12973.method_5829().method_989(-class_12974.method_23317(), -class_12975.method_23318(), -class_12976.method_23321());
                LivingEntityUtil livingEntityUtil6 = livingEntityUtil3;
                object2 = class_12972 = livingEntityUtil6.Entity;
                if (string == null) break block4;
                if (!(object2 instanceof LivingEntity)) break block5;
                object = (LivingEntity)class_12972;
                object2 = object;
                if (string == null) break block4;
                Entity class_12977 = object2;
                if (((LivingEntity)class_12977).method_6113()) {
                    Pose class_40502 = Pose.STANDING;
                    LivingEntityUtil livingEntityUtil7 = object;
                    InfestedBlock = ((LivingEntity)livingEntityUtil7).method_24833(class_40502);
                }
            }
            LivingEntityUtil livingEntityUtil8 = livingEntityUtil;
            object2 = livingEntityUtil8.Entity;
        }
        float f = Globals.Minecraft.method_61966().method_60637(5 >> 3);
        Entity class_12978 = object2;
        object = EntityUtils.interpolateEntityPosition(class_12978, f);
        return InfestedBlock.method_989((double)object[3 ^ 3], (double)object[5 >> 2], (double)object[2]);
    }

    public LivingEntityUtil(ESP eSP, Entity object) {
        LivingEntityUtil livingEntityUtil = livingEntityUtil2;
        LivingEntityUtil livingEntityUtil2 = object;
        object = livingEntityUtil;
        object.eSP = eSP;
        object.Entity = livingEntityUtil2;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x5C64249F6B12L;
        LivingEntityUtil livingEntityUtil = this;
        Entity class_12972 = livingEntityUtil.Entity;
        return EntityUtils.getNameForEntity(class_12972);
    }

    @Override
    public int method() {
        long l = longValue ^ 0x41AA614EFDF1L;
        LivingEntityUtil livingEntityUtil = this;
        Colors$ColorMode colors$ColorMode = (Colors$ColorMode)((Object)livingEntityUtil.eSP.enumSetting_1.getValue());
        Entity class_12972 = livingEntityUtil.Entity;
        PlayerUtil playerUtil = PlayerUtil.playerUtil;
        return playerUtil.getEntityColor(class_12972, colors$ColorMode).getRGB();
    }

    public Entity getclass_1297() {
        long l = longValue ^ 0x5151CF8D68FFL;
        LivingEntityUtil livingEntityUtil = this;
        return livingEntityUtil.Entity;
    }

    static {
        LivingEntityUtil.doVoid_542();
    }

    private static IdentifierException calcclass_151_252(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_633(long l, long l2) {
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
            case 0 -> 39;
            case 1 -> 18;
            case 2 -> 23;
            case 3 -> 36;
            case 4 -> 13;
            case 5 -> 10;
            case 6 -> 29;
            case 7 -> 20;
            case 8 -> 2;
            case 9 -> 35;
            case 10 -> 58;
            case 11 -> 52;
            case 12 -> 61;
            case 13 -> 32;
            case 14 -> 9;
            case 15 -> 51;
            case 16 -> 37;
            case 17 -> 46;
            case 18 -> 7;
            case 19 -> 44;
            case 20 -> 41;
            case 21 -> 33;
            case 22 -> 34;
            case 23 -> 26;
            case 24 -> 22;
            case 25 -> 5;
            case 26 -> 19;
            case 27 -> 40;
            case 28 -> 49;
            case 29 -> 14;
            case 30 -> 17;
            case 31 -> 24;
            case 32 -> 1;
            case 33 -> 12;
            case 34 -> 11;
            case 35 -> 0;
            case 36 -> 25;
            case 37 -> 15;
            case 38 -> 48;
            case 39 -> 57;
            case 40 -> 31;
            case 41 -> 62;
            case 42 -> 16;
            case 43 -> 4;
            case 44 -> 30;
            case 45 -> 63;
            case 46 -> 28;
            case 47 -> 54;
            case 48 -> 42;
            case 49 -> 43;
            case 50 -> 27;
            case 51 -> 6;
            case 52 -> 53;
            case 53 -> 59;
            case 54 -> 60;
            case 55 -> 47;
            case 56 -> 8;
            case 57 -> 56;
            case 58 -> 38;
            case 59 -> 45;
            case 60 -> 3;
            case 61 -> 50;
            case 62 -> 21;
            default -> 55;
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
        LivingEntityUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_542() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "FPdX\u0010\u001aFPs\u0004\u001c\u0015\\\u001bs\u001a\u001c\u0000[j#GM";
        objectArray[1] = "c\u0004n3U[c\u0004yoYTyOyqYA~>#*\u000f\u000b";
        objectArray[2] = Boolean.TYPE;
        LivingEntityUtil.listOfString[2] = "java/lang/Boolean";
        objectArray[3] = Float.TYPE;
        LivingEntityUtil.listOfString[3] = "java/lang/Float";
        objectArray[4] = "h{BM$\u000bta@\u0011>\u001fdb\u000b\u0000:\u0017bgQM7\u000en'P\u0017?\u0012t'`\r\"\u0017spp\u0017?\u0012t";
        objectArray[5] = "W\u0015QnU\u001eW\u0015F2Y\u0011M^F,Y\u0004J/\u0014r\u0001@";
        objectArray[6] = "ZAA\u0019q\\ZAVE}S@\nV[}FG{\u0007\u0003/";
        objectArray[7] = "6&R fO*<P||[:?\u001bmxS<:A uJ0zrb{X88F";
        objectArray[8] = "\u000b\u001f\u0013\u0004#e\u0017\u0005\u0011X9q\u0007\u0006ZI=y\u0001\u0003\u0000\u00048}\u0014\u0001Z\u019a";
        objectArray[9] = "\rX>.\u0019|\u0006W/add\u0015P&(";
        objectArray[10] = "B'q4L_^=shVKN>8yRCH;b4WG]98\u01cb";
        objectArray[11] = "\u007fN\u0004@bycT\u0006\u001cxmsWM\r\u007f~u\u0012\u0010\u000bdxyR\u0004@UbeQ0\u000bdxyR\u0004";
        objectArray[12] = "^|w\u001dqwBfuAkcRe>PokT`d\u001djoAb>\u0155";
        objectArray[13] = "m@\\{cgqZ^'ysaY\u00156~`g\u001cH0efk\\\\{BwvFR;v";
        objectArray[14] = "Pr\u0010q$2[}\u0001>E<Pv\u0005d";
        objectArray[15] = "^=I$\b\u000bC(\u0011\u0006I\u0006[.";
        objectArray[16] = Integer.TYPE;
        LivingEntityUtil.listOfString[16] = "java/lang/Integer";
        objectArray[17] = "xjY)\u0010kdp[u\n\u007fts\u0010d\u000ewrvJ)\u0003n~6M~\u0011jru\u0010D\rrxjM#!q{wLJ\rzr";
        objectArray[18] = Double.TYPE;
        LivingEntityUtil.listOfString[18] = "java/lang/Double";
        objectArray[19] = "\\.";
        objectArray[20] = "{8\u0018c\u001bT{8\u000f?\u0017[as\u000f!\u0017Nf\u0002^~N";
        objectArray[21] = "\u0003l{$o%\u001fvyxu1\u000fu2iq9\tph$t=\u001cr2\u037a";
        objectArray[22] = "E?1\u0003_\u001fE?&_S\u0010_t&AS\u0005X\u0005q\u001d\u0007F";
        objectArray[23] = "\u000eks$\u00157\u000ekdx\u00198\u0014 df\u0019-\u0013Q69Hg";
        objectArray[24] = "`\u0006\u001e{\u0010U`\u0006\t'\u001cZzM\t9\u001cO}<[`L";
        objectArray[25] = "\u0015d'gIpN%i9ssCbyc\u001fA\u0014%\"=L\u0016E\u007f'd\nd\u0011|r|s";
        objectArray[26] = "A]\u0000\f9Y_El\u00176EPK\u0000%e\u0000\u0001\u0012Rrb\t]TPJ:UQFl";
        objectArray[27] = "p\u001d\u0010u0]$XT\u007fWS-ZEh/U/OT\u007f\u001aT7GTc\u000fU0GTs0TK\u001dR,4\b-F\u0013bj2q\u001dMy0^q\u001dXyW^\"\\Wq+N2AU\u0012";
        objectArray[28] = "M'@\nE\u0003RpC\\?\rM5[\nS?\u0011y\nmT\t\u001e)B\u001f\u0000\nK1;\u0006^V@0IR]\u0003XIP\f\u0001\bY;\u0004\u000fT\u0010 $U\u0016X\u0012K;\u0002\u0015\u000eh";
        objectArray[29] = "><o\nF6hgf\u0017&\u020a\u0001a0\u0014\u001e\":noN\u001d";
        objectArray[30] = "$^.<K\tuB97.\u00c1\u0014\n/ WP([37\\";
        objectArray[31] = "7LLh\ryo\u0010@z1$c\u0000Aw]\u00160D\u001f+\u000eA7\u0007N(Z0~\u0002^|1{5\u0019Jw]{5\fJ\u0010";
        objectArray[32] = "\u00158=8Y\u0018_>t(:\bI'\u001a>^\u001aI[-<\u0001Y]2%f]\u000e$";
        objectArray[33] = "T4\u0005$/\u0004T,\u000f3R\u0000P:9\u001b\u0018oWy\u000f,#\u0003\u0004>\u0000&R";
        objectArray[34] = "D\"+`>tOa`9L\u0507)n{,5,\u0014 r>vH";
        objectArray[35] = "W*o\u001230R-\"\u0006\u0002eX.y\u000fU2\t{\"]\u0002eP1lR9`W|x";
        objectArray[36] = ">x }\u0000\u0000j=dwg\u0000h?^s\u0002\u0002K$bW\u0001\u0013d?i\u001a\\\u0015; \"|\u0007Tu~\u0018$\u0007\u001e|'%j\u000e\f?C";
        objectArray[37] = "\u001b%\u0012\u001eoa@d\\@UbM#L\u001a9P\u001do\u0016LUjN$K\u0007>u\u0019'\u001d}";
        objectArray[38] = "\u0002!?^1;Y`q\u0000\u000b8T'aZg\n\u0003`:\u0004;]R:?]r/\u00069jE\u000b";
        objectArray[39] = "\u0014DWc\u000f\n\t\u001bQz4\u0000\u0016\\[eX2A\u001c\u000b9\u000fe\u0015IIs\u0005^\u0010N\u0004g4\b\u0015[\\x_\u0017BX\n\u0002";
        objectArray[40] = ")\u0000\u0007K&W}ECAAYtGRV9_vRCA\f^nZC]\u001fUy;\u0004V\u007f[(]_\u00171\u0005\u0012\u0001\u0004I*_~\u0001\u0004\\*8.\u000b\u0007\u0012-\u0002t\\MHA";
        objectArray[41] = "r,~\u0018 \u000f&hyP\u001b\u04ddOi\"\u0010bQ*?y\u0019\u007f";
        objectArray[42] = "\u007f]Q\u0018L;b\u0002W\u0001w1}E]\u001e\u001b\u0003.\u0000\u0004BwmkV\u0005\u0012\u0006$nFQy";
        objectArray[43] = "=1?\u0016)\fiu8^\u0012[\u0000$sLtS0/o\u001dc2o9k@s\u0002d%:W\u0012";
        objectArray[44] = "\u001f\u0016\u0001MM6]M@Q,+I&\rQ@0@F\u0013I";
        objectArray[45] = ")=n\u000b_\u0012r| Ue\u0011\u007f;0\u000f\t#(|kR\\ty&n\b\u001c\u0006-%;\u0010e";
        objectArray[46] = "?E{tm4k\u0001|<V\u02b1\u0002\u0004?z50d_~4k";
        Object[] objectArray2 = objectArray;
        objectArray[47] = "\u0018&;f$_I:,mA\fE>\u0013y=\u0002T3\u0015x%\u0004RBee\u007f\u0000\u0012$>$1^()e|y\u0011\u00109`n.cA08o<\bA(2xA";
    }

    private static Class calcClass_477(long l, long l2) {
        Class<?> clazz = null;
        int n = LivingEntityUtil.calcInt_633(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LivingEntityUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1431(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1432(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1433(long l, long l2) {
        int n = LivingEntityUtil.calcInt_633(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = LivingEntityUtil.calcClass_477(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LivingEntityUtil.calcClass_477(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LivingEntityUtil.calcField_1431(clazz3, string2, clazz2)) != null) {
                    LivingEntityUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LivingEntityUtil.calcField_1432(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LivingEntityUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LivingEntityUtil.calcClass_477(1049702628529018L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1431(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1432(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1433(long l, long l2) {
        int n = LivingEntityUtil.calcInt_633(l, l2);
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
                clazz3 = LivingEntityUtil.calcClass_477(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LivingEntityUtil.calcClass_477(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LivingEntityUtil.calcMethod_1431(clazz, string, clazz2, n2, classArray2)) != null) {
                        LivingEntityUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LivingEntityUtil.calcClass_477(1049702628529018L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LivingEntityUtil.calcMethod_1432(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LivingEntityUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LivingEntityUtil.calcClass_477(1049702628529018L, 0L);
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

    private static MethodHandle calcMethodHandle_477(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d3' || c == '\u00a3' || c == '\u00e5' || c == 'i') {
                field = LivingEntityUtil.calcField_1433(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LivingEntityUtil.calcMethod_1433(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'D' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_627(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LivingEntityUtil.calcMethodHandle_477(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_703(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LivingEntityUtil.class, "calcObject_627", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

