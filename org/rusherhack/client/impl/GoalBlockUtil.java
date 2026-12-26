/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.RotationUtils;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class GoalBlockUtil
extends GoalBlock {
    private final IPlayerContext iPlayerContext;
    private static final long longValue = VectorUtil.calcUtil3_2(8916765361478598470L, -7600750537690049234L, MethodHandles.lookup().lookupClass()).calcLong_10(160827911960252L);
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString;
    private static /* synthetic */ CallSite siteCS_1197;

    public double heuristic(int n, int n2, int n3) {
        long l = longValue ^ 0x1CE6944CC16BL;
        int n4 = n3;
        GoalBlockUtil goalBlockUtil = this;
        int cfr_ignored_0 = n - goalBlockUtil.x;
        int cfr_ignored_1 = n2 - goalBlockUtil.y;
        int cfr_ignored_2 = n4 - goalBlockUtil.z;
        return (double)(goalBlockUtil.y * (int)longValue_1) + super.heuristic(n, n2, n4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean isInGoal(int n, int n2, int n3) {
        long l = longValue ^ 0x15AD7BDC1994L;
        int n4 = n2;
        GoalBlockUtil goalBlockUtil = this;
        BlockPos class_23382 = goalBlockUtil.getGoalPos();
        String string = AutoSorter.getString();
        int n5 = RotationUtils.reachable((IPlayerContext)GoalBlockUtil.plainSite_1197(-5404604260071431255L, l).getPrimaryBaritone().getPlayerContext(), (BlockPos)class_23382).isPresent();
        if (string == null) {
            if (n5 != 0) {
                return 3 >> 1;
            }
            n -= goalBlockUtil.x;
            n = Math.abs(n) + Math.abs(n3 -= goalBlockUtil.z);
            n5 = n4 -= goalBlockUtil.y;
        }
        if (string == null) {
            n5 = n5 < 0 ? n4 + (2 ^ 3) : n4;
        }
        n4 = Math.abs(n5);
        int n6 = n;
        int n7 = 3 >> 1;
        if (string != null) return n6 != 0;
        if (n6 > n7) return 0 != 0;
        n6 = n4;
        n7 = 3;
        if (string != null) return n6 != 0;
        if (n6 > n7) return 0 != 0;
        return (4 ^ 5) != 0;
    }

    public GoalBlockUtil(BlockPos class_23382, IPlayerContext object) {
        GoalBlockUtil goalBlockUtil = goalBlockUtil2;
        GoalBlockUtil goalBlockUtil2 = object;
        object = goalBlockUtil;
        super(class_23382);
        object.iPlayerContext = goalBlockUtil2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[27];
        listOfString = new String[27];
        GoalBlockUtil.doVoid_704();
        long l = longValue ^ 0x4354B06940CBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5227971322797068072L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException calcclass_151_325(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_844(long l, long l2) {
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
            case 0 -> 1;
            case 1 -> 12;
            case 2 -> 22;
            case 3 -> 16;
            case 4 -> 51;
            case 5 -> 13;
            case 6 -> 20;
            case 7 -> 6;
            case 8 -> 15;
            case 9 -> 19;
            case 10 -> 61;
            case 11 -> 26;
            case 12 -> 48;
            case 13 -> 39;
            case 14 -> 5;
            case 15 -> 41;
            case 16 -> 46;
            case 17 -> 53;
            case 18 -> 49;
            case 19 -> 55;
            case 20 -> 17;
            case 21 -> 36;
            case 22 -> 58;
            case 23 -> 24;
            case 24 -> 50;
            case 25 -> 4;
            case 26 -> 34;
            case 27 -> 27;
            case 28 -> 0;
            case 29 -> 45;
            case 30 -> 59;
            case 31 -> 47;
            case 32 -> 62;
            case 33 -> 44;
            case 34 -> 25;
            case 35 -> 35;
            case 36 -> 57;
            case 37 -> 2;
            case 38 -> 9;
            case 39 -> 14;
            case 40 -> 43;
            case 41 -> 52;
            case 42 -> 60;
            case 43 -> 32;
            case 44 -> 63;
            case 45 -> 28;
            case 46 -> 31;
            case 47 -> 7;
            case 48 -> 18;
            case 49 -> 10;
            case 50 -> 8;
            case 51 -> 3;
            case 52 -> 37;
            case 53 -> 40;
            case 54 -> 42;
            case 55 -> 29;
            case 56 -> 38;
            case 57 -> 30;
            case 58 -> 23;
            case 59 -> 11;
            case 60 -> 56;
            case 61 -> 54;
            case 62 -> 33;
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
        GoalBlockUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_704() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "H\u0003:\u001b]eT\u00198GGqD\u001asVCyB\u001f)\u001bF}W\u001ds\u02b9";
        objectArray[1] = Integer.TYPE;
        GoalBlockUtil.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "eN\u0018_qHiJDWuN)m\u000bDlShA\u000fwUn";
        objectArray[3] = "Boeg=\u0016Nk9o9\u0010\u000eGUo;\u0010Tayk\u0019\u000bOx~j,\u000b";
        objectArray[4] = "7iBp\u001d\t;m\u001ex\u0019\u000f{Arx\u001b\u000f!g^|";
        objectArray[5] = "+pX+7\u007f't\u0004#3ygd^+/cgCE6\"d ~D\u00177y%b";
        objectArray[6] = "d:5,?Xh>i$;^(.3,'D(\u0012\u0017)*Nc)\u0004*%Cc#3";
        objectArray[7] = "S\u00165Rp S\u0016\"\u000e|/I]\"\u0010|:N,sO.q";
        objectArray[8] = "\n4\\\u0002k)\u0014<FM\n,\u0014<E\r$0";
        objectArray[9] = "^\u0000hy07U\u000fy6S:@\t";
        objectArray[10] = Boolean.TYPE;
        GoalBlockUtil.listOfString[10] = "java/lang/Boolean";
        objectArray[11] = "s\u0017&]\u0019\u001es\u00171\u0001\u0015\u0011i\\1\u001f\u0015\u0004n-cFE";
        objectArray[12] = "dAnFK?x[l\u001aQ+hX'\u000bU#n]}FP'{_'\u0468";
        objectArray[13] = "|G>\t-\u001bwH/FP\u0003dO&\u000f";
        objectArray[14] = "Z\u001fkV\u001b_Q\u0010z\u0019zQZ\u001b~C";
        objectArray[15] = "\\sssz^\u001by#g\u0000I\boFfgX\u0004\u007fsf\u0000\u001c\u001d|wg~I\u001dk \u001c";
        objectArray[16] = ".`3uF\t{`$\"=\u0018yd\u0004f\\\u0012}b-VT\rud;zPw/\"1fVOph,\"=";
        objectArray[17] = "?)OG}=\"h-\u001f\u00113 =K\u001b,ja\"Mv.s;?@Kw2$9-";
        objectArray[18] = "E)\u0017P]_\u001cp\u0001P9D\u0013$\u0016LPT\u001a }\u0010CO@?\u0018ST@\u0007M@MK[\u001bv\u000fCX[~p\r@CZ\u001d$\u0001\u0013G>";
        objectArray[19] = "t\u001d\u0002\u000bY}i\\`J5u+W\u0002Y\b,qU_";
        objectArray[20] = "\u000e\n\\\u001ex\u001aU\u0015\u0011\u0016\u0018\u01b2>\\\\\u001eq\u0016\u0002\n\u0010\u0010ck";
        objectArray[21] = "Va)}\u001c\nK K#\u001dGyv\"((\\M\u0011v-\u0002^S*9#\u0011^6";
        objectArray[22] = "op\u0006\u0003\u0002L!-_\toY;:a@P\n3\"\\\u0019\n\bnAXFUR2|\u0001\u001cW\u000fQ";
        objectArray[23] = "r%lx6\u0000od\u000e8Z\b-ol*gQwm1";
        objectArray[24] = "KQe\u001eAvV\u0010\u0007]-~\u0014\u001beL\u0010'N\u00198";
        objectArray[25] = "dV=si6;\u001c 7\u0002a2\u0010\bmk\u007f2\u0016\u001bndr2\u001c,\t>t.R\"l}c!\u0015P";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "\u001b<\u0018\u001d,sO0K\u0019Hq]\u0014\u000e\n3}@0tY8n\u001c+J\rq!CL";
    }

    private static Class calcClass_622(long l, long l2) {
        Class<?> clazz = null;
        int n = GoalBlockUtil.calcInt_844(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GoalBlockUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1866(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1867(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1868(long l, long l2) {
        int n = GoalBlockUtil.calcInt_844(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = GoalBlockUtil.calcClass_622(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GoalBlockUtil.calcClass_622(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GoalBlockUtil.calcField_1866(clazz3, string2, clazz2)) != null) {
                    GoalBlockUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GoalBlockUtil.calcField_1867(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GoalBlockUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GoalBlockUtil.calcClass_622(1044955463477455L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1866(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1867(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1868(long l, long l2) {
        int n = GoalBlockUtil.calcInt_844(l, l2);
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
                clazz3 = GoalBlockUtil.calcClass_622(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GoalBlockUtil.calcClass_622(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GoalBlockUtil.calcMethod_1866(clazz, string, clazz2, n2, classArray2)) != null) {
                        GoalBlockUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GoalBlockUtil.calcClass_622(1044955463477455L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GoalBlockUtil.calcMethod_1867(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GoalBlockUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GoalBlockUtil.calcClass_622(1044955463477455L, 0L);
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

    private static MethodHandle calcMethodHandle_622(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'q' || c == 'u' || c == 'O' || c == '\u00a4') {
                field = GoalBlockUtil.calcField_1868(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'q' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'u' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GoalBlockUtil.calcMethod_1868(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'y' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_844(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GoalBlockUtil.calcMethodHandle_622(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_953(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1197(long l, long l2) {
        CallSite callSite = siteCS_1197;
        if (callSite == null) {
            callSite = siteCS_1197 = GoalBlockUtil.calcCallSite_953(MethodHandles.lookup(), "y", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GoalBlockUtil.class, "calcObject_844", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

