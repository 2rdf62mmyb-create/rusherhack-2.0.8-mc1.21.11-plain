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
import java.security.Key;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.impl.THREEMode2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FastBreakQueueHudElement
extends ShortListHudElement {
    private static final long longValue = VectorUtil.calcUtil3_2(5014382123364640738L, -607632419193836070L, MethodHandles.lookup().lookupClass()).calcLong_10(6805832164140L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public FastBreakQueueHudElement() {
        long l = longValue ^ 0x3DE3A5BF1CF4L;
        long cfr_ignored_0 = 0x5FE3EA31E2240E93L ^ l;
        super("FastBreakQueue");
    }

    @Override
    public Component[] getComponents() {
        long l = longValue ^ 0x704381530D4EL;
        FastBreakQueueHudElement fastBreakQueueHudElement = iterator;
        long cfr_ignored_0 = 0x6B6BEE2EB7901272L ^ l;
        Iterator iterator = RusherHackAPI.getModuleManager().getFeature("FastBreak").get();
        boolean bl = THREEMode2.isEnabled_2250();
        long cfr_ignored_1 = 0x77C45B8B015B5CE0L ^ l;
        iterator = (LinkedList)RusherHackAPI.getFieldRegistry().accessField(iterator, "packetMineQueue");
        if (iterator == null) {
            return new Component[5 >> 3];
        }
        ArrayList<MutableComponent> arrayList = new ArrayList<MutableComponent>();
        Iterator iterator2 = iterator = ((AbstractSequentialList)((Object)iterator)).iterator();
        while (iterator2.hasNext()) {
            BlockPos class_23382 = (BlockPos)iterator.next();
            iterator2 = iterator;
            arrayList.add(Component.method_43470((String)class_23382.method_23854()));
        }
        if (Setting.isEnabled_2549()) {
            THREEMode2.setBool_41(!bl);
        }
        return arrayList.toArray(new Component[2 & 5]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[40];
        listOfString_2 = new String[40];
        FastBreakQueueHudElement.doVoid_478();
        map = new HashMap(13);
        long l = longValue ^ 0x5A3FBB60967L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "LF\u00974\u00bf\u0014\u00be\u00ceU\u00d35\u00cc\u00c3^\u00b44\u00a3\u0090\u00c6\u0090\u00c3\u00008\u00c2 \u00fc\u00eb.\u00ac\u0094\u0084iy\u0083\u009bt\u00d6cT\u00f8\u00d1A\u00fc\u00e8\u0084_\u00c2\u00e3\u00b9\u00f41\"\u00b3\u0003\u00f7R\u00d2 f\u00e4_\u00e6Z|TP\u00af]/\u000e\u00f7\u0083\\\u0080=\u00ab\u00a2V\u00faI\u008e\u00b7\u00cb\u00faKN$)\u00ef1";
        int n2 = "LF\u00974\u00bf\u0014\u00be\u00ceU\u00d35\u00cc\u00c3^\u00b44\u00a3\u0090\u00c6\u0090\u00c3\u00008\u00c2 \u00fc\u00eb.\u00ac\u0094\u0084iy\u0083\u009bt\u00d6cT\u00f8\u00d1A\u00fc\u00e8\u0084_\u00c2\u00e3\u00b9\u00f41\"\u00b3\u0003\u00f7R\u00d2 f\u00e4_\u00e6Z|TP\u00af]/\u000e\u00f7\u0083\\\u0080=\u00ab\u00a2V\u00faI\u008e\u00b7\u00cb\u00faKN$)\u00ef1".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = FastBreakQueueHudElement.calcString_351(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                FastBreakQueueHudElement.listOfString[2] = "\u00de\u00dd\u008c\u00ee\u00be\u00e9\u00b8M\u00cc\u00a0~\u009aN\u00cd\u0090\u00cf";
                FastBreakQueueHudElement.listOfString_2[1] = "java/lang/Boolean";
                FastBreakQueueHudElement.listOfString_2[15] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_226(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_351(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static String calcString_352(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3771;
        if (listOfString_1[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = listOfString[n2].getBytes("ISO-8859-1");
            FastBreakQueueHudElement.listOfString_1[n2] = FastBreakQueueHudElement.calcString_351(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_545(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FastBreakQueueHudElement.calcString_352(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_603(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_539(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_2[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 26;
            case 1 -> 39;
            case 2 -> 62;
            case 3 -> 50;
            case 4 -> 16;
            case 5 -> 28;
            case 6 -> 33;
            case 7 -> 14;
            case 8 -> 21;
            case 9 -> 3;
            case 10 -> 63;
            case 11 -> 34;
            case 12 -> 25;
            case 13 -> 38;
            case 14 -> 30;
            case 15 -> 49;
            case 16 -> 45;
            case 17 -> 31;
            case 18 -> 55;
            case 19 -> 42;
            case 20 -> 53;
            case 21 -> 32;
            case 22 -> 5;
            case 23 -> 58;
            case 24 -> 52;
            case 25 -> 1;
            case 26 -> 17;
            case 27 -> 56;
            case 28 -> 36;
            case 29 -> 59;
            case 30 -> 57;
            case 31 -> 40;
            case 32 -> 24;
            case 33 -> 22;
            case 34 -> 51;
            case 35 -> 29;
            case 36 -> 47;
            case 37 -> 13;
            case 38 -> 8;
            case 39 -> 27;
            case 40 -> 11;
            case 41 -> 35;
            case 42 -> 4;
            case 43 -> 15;
            case 44 -> 43;
            case 45 -> 46;
            case 46 -> 54;
            case 47 -> 9;
            case 48 -> 19;
            case 49 -> 60;
            case 50 -> 6;
            case 51 -> 41;
            case 52 -> 48;
            case 53 -> 44;
            case 54 -> 10;
            case 55 -> 61;
            case 56 -> 37;
            case 57 -> 18;
            case 58 -> 23;
            case 59 -> 0;
            case 60 -> 7;
            case 61 -> 2;
            case 62 -> 20;
            default -> 12;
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
        FastBreakQueueHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_478() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "<\u001f?&\u001e\u0014 \u0005=z\u0004\u00000\u0006vk\u0003\u00136C+m\u0018\u0015:\u0003?&?\u0004'\u00191f\u000b";
        objectArray[1] = Boolean.TYPE;
        FastBreakQueueHudElement.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "R\nJcsnN\u0010H?iz^\u0013\u0003.niXVK(`oH\nHcH]X\u0019Y8s~p\u0019C,f~O";
        objectArray[3] = "S\u0004n\u001fIKX\u000b\u007fP4SK\fv\u0019";
        objectArray[4] = "\u0003\u0002\u001d#yW\u001d\n\u0007l\u0018R\u001d\n\u0004,6N";
        objectArray[5] = "\u007f\bu6\f@c\u0012wj\u0016Ts\u0011<{\u0012\\u\u0014f6\u0017X`\u0016<\u0179";
        objectArray[6] = "f\u0019-\u001cJxf\u0019:@Fw|R:^Fb{#h\u0007\u0016";
        objectArray[7] = "*<+h*S441'HO3)";
        objectArray[8] = "G\\l$4MLS}kUCGXy1";
        objectArray[9] = "\u001cjS#uR\u0000pQ\u007foF\u0010s\u001ankN\u0016v@#fW\u001a6Ad)P\u001avPbp\t\u0010wZyb_\u00076wbiS\u0016`@LdS\u001awZ";
        objectArray[10] = ".-{9mA0%av\n@!>l,,F";
        objectArray[11] = "7[K^k\u0000+AI\u0002q\u0014;B\u0002\u0013v\u0007=\u0007O\u001ft\u00189GH^Z\u001a5DM\u001e} ,@@\u0003";
        objectArray[12] = "W`\"rLJKz .V^[yk?RV]|1r_OQ<\u0017)MW]`\r=]TyB\f";
        objectArray[13] = "\u000bdy#)J\u0017~{\u007f3^\u0007}0n7V\u0001xj#:O\r8mt(K\u0001{0D\u001dV\u0001zz_>X\rej\u007f\"";
        objectArray[14] = ";[\u0002FN\u0001'A\u0000\u001aT\u00157BK\u000bP\u001d1G\u0011FU\u0019$EK\u052f";
        objectArray[15] = Void.TYPE;
        FastBreakQueueHudElement.listOfString_2[15] = "java/lang/Void";
        objectArray[16] = "_f\\\u0004\u001f._fKX\u0013!E-KF\u00134B\\\u001a\u001fDv";
        objectArray[17] = "Gw>C\f\u0000Gw)\u001f\u0000\u000f]<)\u0001\u0000\u001aZM\u007f_TY";
        objectArray[18] = "\r?[ `#\u00137Ao\u0002?\t5H%\u0002?\u0014*";
        objectArray[19] = "a;\u000f\u0017\u0001\u001fa;\u0018K\r\u0010{p\u0018U\r\u0005|\u0001I\n_N";
        objectArray[20] = "kNw%l\u001f\u001en|*}P\u007f`w!y\n\u000b";
        objectArray[21] = "\t50,cK|\u0015;#r\u0004\u001d\u001b0(v^i";
        objectArray[22] = "y\u0000\nHB(l\u0002\u00078\u0578\u0012.\u0015C\u0005\t{/A\u0001\u0005y";
        objectArray[23] = "M\u001f\tL?3NJ\u000bU\u000e2\u0019\f(@g!\t\n\u000b-4c\rM\u000b\u0014qdH\u001cf\u0017p1\u001f\u001d\rT6#Hp";
        objectArray[24] = "1W\u0013xyr`HUa\u0014x\n\u0014\u000fq~rzC\u0006~%\u00116L\u0006vwaaE\t-\u0014";
        objectArray[25] = "c/L\u0000\u001da.}\t\u0016$c2.rG\\g`r\u000f\b\u0019w4BK\u0013\\7.+JG\u001e7^";
        objectArray[26] = "L\u0013WzGQ\u001e\u0018\u0004+zBrM\u00068G\u0003K\b\u0001}\u0016nHIA|\u0017W\rN\u0004-z";
        objectArray[27] = "\u001ffdH<nG6m\u0015\u00022M)ar?,Mg-\u000fpi]3\u001d";
        objectArray[28] = "\u0010kQ,#\u001c\u001ev[o@B/*\u0017'}\u0003\u0016o\u0010b,n\u0015.Pc-WP)\u00152@";
        objectArray[29] = "`$*\n]\u001c9y\u007f\u0004,\b=9\u0001\u0011@\u001a4(\u0001\u001fJ\u000e?(>v\u0015\b?$u\u0018\u0016]==D";
        objectArray[30] = "\fbe\u0014(_LogRGSVjxT<t\\lqCG\u0007El+\u001f:H\u0000|\u007f/}\u0004D<x\u00168\u0003\u0001m\u0015\u0012?W\u00031h]zGW\u0001";
        objectArray[31] = "\u007faO\t\u0002fq~D\u0013h\u0154N&F\tUf''\u0012KU\u0016$'\u001fH\u0018j5%U\u000eh";
        objectArray[32] = "t\"\u000e3d\u000ez=\u0005)\u000e\u03cdEe\u000733\u000e,dSq3~";
        objectArray[33] = "G\u001d\u0017B:&HMPH@8@\u0001\rJ,\n\u0011FQ\u0012x]\u0017C\u0014\u0010-dRDQA@6G\u001a\u001dH84AM\u0011-";
        objectArray[34] = "\\\u0017X\f%B\u001fQJ[HF\u000b\u00154Z0DXYI\u0015uT\fi";
        objectArray[35] = "\u00006W_p?\rtS\u0012L`\u0017&PJ0f\u0011K\u0015\u001c5;UqML<fk";
        objectArray[36] = "q?s\u001aE+(b&\u00144?,\"S\u0007Y4-\u0004p\tU+=$lf\u000531er\u0003E>3#\u001d";
        objectArray[37] = "s\u0016Z5`W+FSh^\r%Reb.\u0011L\u0010Jwc\u001d%\u0011\u001e5cm";
        objectArray[38] = "Y\u0005F2\fEQ\u0011O43\u0019X\u0017B4_+\u000fP\u0012n\u000f|\u000fU[n^EJR\u001e?3";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "-Dr|I>`\u00167jp)w`6|\u0019$\u0010D)|Me.Q,kIU}L6;@khI!?p";
    }

    private static Class calcClass_423(long l, long l2) {
        Class<?> clazz = null;
        int n = FastBreakQueueHudElement.calcInt_539(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FastBreakQueueHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1269(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1270(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1271(long l, long l2) {
        int n = FastBreakQueueHudElement.calcInt_539(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = FastBreakQueueHudElement.calcClass_423(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FastBreakQueueHudElement.calcClass_423(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FastBreakQueueHudElement.calcField_1269(clazz3, string2, clazz2)) != null) {
                    FastBreakQueueHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FastBreakQueueHudElement.calcField_1270(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FastBreakQueueHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FastBreakQueueHudElement.calcClass_423(579438225778259L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1269(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1270(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1271(long l, long l2) {
        int n = FastBreakQueueHudElement.calcInt_539(l, l2);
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
                String string2 = listOfString_2[n];
                int n3 = string2.indexOf(8);
                clazz3 = FastBreakQueueHudElement.calcClass_423(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FastBreakQueueHudElement.calcClass_423(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FastBreakQueueHudElement.calcMethod_1269(clazz, string, clazz2, n2, classArray2)) != null) {
                        FastBreakQueueHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FastBreakQueueHudElement.calcClass_423(579438225778259L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FastBreakQueueHudElement.calcMethod_1270(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FastBreakQueueHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FastBreakQueueHudElement.calcClass_423(579438225778259L, 0L);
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

    private static MethodHandle calcMethodHandle_423(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == '\u00e6' || c == 'E' || c == 'O') {
                field = FastBreakQueueHudElement.calcField_1271(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e6' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FastBreakQueueHudElement.calcMethod_1271(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_546(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FastBreakQueueHudElement.calcMethodHandle_423(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_604(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FastBreakQueueHudElement.class, "calcObject_545", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_1() {
        try {
            return MethodHandles.lookup().findStatic(FastBreakQueueHudElement.class, "calcObject_546", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

