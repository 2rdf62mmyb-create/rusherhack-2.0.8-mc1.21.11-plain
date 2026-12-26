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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IceBlock;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventBlock2;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IceBlockUtil
extends ToggleableModule {
    private final NumberSetting<Float> numberSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(1410697164838948058L, -2297215741099583323L, MethodHandles.lookup().lookupClass()).calcLong_10(167507035543410L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Subscribe
    private void setEventBlock2(EventBlock2 object) {
        boolean bl;
        block1: {
            block2: {
                long l = longValue ^ 0x616B68684C45L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                IceBlockUtil iceBlockUtil = object2;
                Object object2 = object;
                object = iceBlockUtil;
                bl = ((EventBlock2)object2).getclass_2248() instanceof IceBlock;
                if (settingArray == null) break block1;
                if (bl) break block2;
                bl = ((EventBlock2)object2).getclass_2248().equals(net.minecraft.world.level.block.Blocks.PACKED_ICE);
                if (settingArray == null) break block1;
                if (bl) break block2;
                bl = ((EventBlock2)object2).getclass_2248().equals(net.minecraft.world.level.block.Blocks.BLUE_ICE);
                if (settingArray == null) break block1;
                if (!bl) return;
            }
            bl = true;
        }
        boolean bl2 = bl;
        if (!bl2) return;
        ((EventBlock2)object2).setFloat_14(((Float)((IceBlockUtil)object).numberSetting.getValue()).floatValue());
    }

    public IceBlockUtil() {
        long l = longValue ^ 0x1B7F9AEF2358L;
        IceBlockUtil iceBlockUtil = this;
        long cfr_ignored_0 = 0x18B96BFB4CE17ED0L ^ l;
        long cfr_ignored_1 = 0x54B3B619EAFDD146L ^ l;
        super("IceSpeed", "Go fast on ice", ModuleCategory.MOVEMENT);
        IceBlockUtil iceBlockUtil2 = this;
        long cfr_ignored_2 = 0x2AE9D7DE7019A403L ^ l;
        iceBlockUtil.numberSetting = new NumberSetting<Float>("Speed", Float.valueOf(1.5f), Float.valueOf(1.0f), Float.valueOf(2.0f));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 & 4] = this.numberSetting;
        iceBlockUtil.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[31];
        listOfString_2 = new String[31];
        IceBlockUtil.doVoid_723();
        map = new HashMap(13);
        long l = longValue ^ 0x52E4AE183EFAL;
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
        String string = "q\u0088\u00e2^\u0084\u00b0H%\u00c0\u00c6B\u00ff@\u0094\u00f9- 0\u001d\u00a0\u009e\u00ed\u00ca\u00af\u00de:\u00a0o\u00fe\u00e9\u00df\u00bcL\u0095\u00ff\u00f7\u009ey\u00b45\u0085\u00ca\u00den\u009dR\u00e9\u00c2\u0092 \u00e4~8\u00ea}\u00ccy\u00db\u0002\u00ac\u00ba\r\u0087\u0089R\u00dc\u00c8\u0090\u0016\u00c7E\u0091,/\u00a0%\u00cf\u00fc\u0087\u0088O\u00a2";
        int n2 = "q\u0088\u00e2^\u0084\u00b0H%\u00c0\u00c6B\u00ff@\u0094\u00f9- 0\u001d\u00a0\u009e\u00ed\u00ca\u00af\u00de:\u00a0o\u00fe\u00e9\u00df\u00bcL\u0095\u00ff\u00f7\u009ey\u00b45\u0085\u00ca\u00den\u009dR\u00e9\u00c2\u0092 \u00e4~8\u00ea}\u00ccy\u00db\u0002\u00ac\u00ba\r\u0087\u0089R\u00dc\u00c8\u0090\u0016\u00c7E\u0091,/\u00a0%\u00cf\u00fc\u0087\u0088O\u00a2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = IceBlockUtil.calcString_657(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                IceBlockUtil.listOfString[0] = "\u00faqi\t\u00a6\u0088z^";
                IceBlockUtil.listOfString_2[1] = "java/lang/Float";
                IceBlockUtil.listOfString_2[7] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_335(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_657(byte[] byArray) {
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

    private static String calcString_658(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3052;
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
            IceBlockUtil.listOfString_1[n2] = IceBlockUtil.calcString_657(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_868(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IceBlockUtil.calcString_658(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_982(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_870(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 29;
            case 2 -> 4;
            case 3 -> 19;
            case 4 -> 23;
            case 5 -> 1;
            case 6 -> 36;
            case 7 -> 32;
            case 8 -> 35;
            case 9 -> 37;
            case 10 -> 34;
            case 11 -> 45;
            case 12 -> 33;
            case 13 -> 41;
            case 14 -> 52;
            case 15 -> 24;
            case 16 -> 25;
            case 17 -> 60;
            case 18 -> 3;
            case 19 -> 17;
            case 20 -> 15;
            case 21 -> 55;
            case 22 -> 61;
            case 23 -> 7;
            case 24 -> 26;
            case 25 -> 28;
            case 26 -> 27;
            case 27 -> 10;
            case 28 -> 9;
            case 29 -> 14;
            case 30 -> 13;
            case 31 -> 43;
            case 32 -> 39;
            case 33 -> 22;
            case 34 -> 48;
            case 35 -> 21;
            case 36 -> 54;
            case 37 -> 58;
            case 38 -> 42;
            case 39 -> 18;
            case 40 -> 46;
            case 41 -> 8;
            case 42 -> 47;
            case 43 -> 38;
            case 44 -> 40;
            case 45 -> 5;
            case 46 -> 53;
            case 47 -> 20;
            case 48 -> 56;
            case 49 -> 51;
            case 50 -> 50;
            case 51 -> 59;
            case 52 -> 44;
            case 53 -> 11;
            case 54 -> 12;
            case 55 -> 0;
            case 56 -> 30;
            case 57 -> 63;
            case 58 -> 31;
            case 59 -> 16;
            case 60 -> 62;
            case 61 -> 6;
            case 62 -> 49;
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
        IceBlockUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_723() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = " \u0015$\u000b\u0019\u001a+\u001a5Dq\u001a%\u0015&";
        objectArray[1] = Float.TYPE;
        IceBlockUtil.listOfString_2[1] = "java/lang/Float";
        objectArray[2] = "2\u0007b\t:9.\u001d`U ->\u001e+D$%8\u001bq\t)<4[cB)8(\u0007`\t%#9\u0000iBf\u00012\u0011pK-\u000f<\u0001`@'>$";
        objectArray[3] = "\f_|\u0012v\u0019\u0010E~Nl\r\u0000F5_h\u0005\u0006Co\u0012m\u0001\u0013A5\u029f";
        objectArray[4] = "\u0012@?\u0001.\\\u000eZ=]4H\u001eYvL3[\u0018\u001c+J(]\u0014\\?\u0001\u0012\\\u0010P=]\u000fL\tF1A;";
        objectArray[5] = "5\u0004\u0010Uu\r)\u001e\u0012\to\u00199\u001dY\u0018k\u0011?\u0018\u0003Uf\b3X\u0011\u001ef\f/\u0004\u0012Uj\u0017>\u0003\u001b\u001e)55\u0012\u0002\u0017b";
        objectArray[6] = "n:\f7,mG\u0003\u0010-.1]\u0017\u0000.e Z\u0004\u0006k8&A\u0002\n+,mf\u0013\u00171\"-RM";
        objectArray[7] = Void.TYPE;
        IceBlockUtil.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "\u007fkuVd{cqw\n~osr<\u001by|u7g\f\u007fbc7F\u0011{kb";
        objectArray[9] = "\u00015(E5S\n:9\nHK\u0019=0C";
        objectArray[10] = "=tI\u0011r\n=t^M~\u0005'?^S~\u0010 N\u000f\r+U";
        objectArray[11] = "\u0013\u001dy\u0017)7\u0013\u001dnK%8\tVnU%-\u000e'?\u000bpf";
        objectArray[12] = "(>[|>\u000f4$Y $\u001b$'\u00121#\b\"bO78\u000e.\"[|\u001f\u001f38U<+";
        objectArray[13] = "Z t\u0004qwQ/eK\u0010yZ$a\u0011";
        objectArray[14] = "s\f-Ys\u000es\f:\u0005\u007f\u0001iG:\u001b\u007f\u0014n6hB/";
        objectArray[15] = "\u000e~>\\\u000e\u0014\u0012d<\u0000\u0014\u0000\u0002gw\u0011\u0010\b\u0004b-\\\u0015\f\u0011`w\u0017\n\u0004\u000fx*\\\u001b\u0000\fiw\u0249";
        objectArray[16] = "./\u0003O,\u000325\u0001\u00136\u0017\"6J\u00022\u001f$3\u0010O7\u001b11J\u0111";
        objectArray[17] = "_8\u0007\u0004V*v\u0001\u001b\u001eTvl\u0015\u000b\u001d\u001fgk\u0006\rXBap\u0000\u0001\u0018V*W\u0011\u001c\u0002XjcO";
        objectArray[18] = "\u001dMz\bJ^SB+\n,QCBrZ{\u0006\u001a\u0015,\u000b,\u0000^\u0013'IJ]A]k";
        objectArray[19] = "?;i\u0016Wx;6?|\u0010nd(>;\u0000\u0007r?j\u0013\u000ebk')|Qi:?j\u0003UdlU";
        objectArray[20] = "RTd\u001f[\u0013Q\u000f2\u0007%0,lC'h3727\u0004O\b\u0015T4_\u0019\u0010";
        objectArray[21] = "D,`oQ*\u001b ihl8\u0019!Xl\b*\u0019]7:\u0005o\u001b&ic\u000e:t";
        objectArray[22] = "?^7\u0004 \u0005;K)\u0015\u0018\u01cf\u0005\u001coPa\u001ahUd\u001bd";
        objectArray[23] = "s\r~hlcw\u0018`yThIEa43x7L%=2\u0001x\b,b-\u007fqL%cT";
        objectArray[24] = "\u000fR\\\u0005\u0019PA]\r\u0007\u007f_Q]TW(\b\b\u000b\u0000\u0007\u007f\u000eL\f\u0001D\u0019SSBM";
        objectArray[25] = "\u0003m%BNz\u0013rz\u0002p\u04e1j1;\u000fA;\fl$A\rD";
        objectArray[26] = "\rO\\`FN]\u0014A7#\u00ecgAE1^ZZU\u0007\"L'";
        objectArray[27] = "O#\u0007apw\t,\u0019~Af\u00191\u0002`=q\u000e\u0005\u000eg=}\u00121\u0018\u001b+a\u0018#\u001e&?#\u000b1c&-a\u001a`[}q{\u000b^";
        objectArray[28] = "nlQJ`'~s\u000e\n^\u01de\u0007}Y\u00021ybdAA^$kr]\u0005f\u007f7hL;";
        objectArray[29] = "\u0004\u00060~\n\n\u0000\u000bf\u0014]\u0011\\\u0001vJZ\u0011F\u0005\nfYLT\bo\u007fA\u000f;";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "4,\b[%cc W\u001fKq\tlZT*9f9\u000fI&]79@D/2bl]HK";
    }

    private static Class calcClass_640(long l, long l2) {
        Class<?> clazz = null;
        int n = IceBlockUtil.calcInt_870(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IceBlockUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1920(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1921(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1922(long l, long l2) {
        int n = IceBlockUtil.calcInt_870(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IceBlockUtil.calcClass_640(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IceBlockUtil.calcClass_640(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IceBlockUtil.calcField_1920(clazz3, string2, clazz2)) != null) {
                    IceBlockUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IceBlockUtil.calcField_1921(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IceBlockUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IceBlockUtil.calcClass_640(934572036273962L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1920(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1921(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1922(long l, long l2) {
        int n = IceBlockUtil.calcInt_870(l, l2);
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
                clazz3 = IceBlockUtil.calcClass_640(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IceBlockUtil.calcClass_640(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IceBlockUtil.calcMethod_1920(clazz, string, clazz2, n2, classArray2)) != null) {
                        IceBlockUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IceBlockUtil.calcClass_640(934572036273962L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IceBlockUtil.calcMethod_1921(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IceBlockUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IceBlockUtil.calcClass_640(934572036273962L, 0L);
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

    private static MethodHandle calcMethodHandle_640(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == '\u00e8' || c == '\u00ca' || c == '\u00fa') {
                field = IceBlockUtil.calcField_1922(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ca' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IceBlockUtil.calcMethod_1922(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'W' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'R' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_869(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IceBlockUtil.calcMethodHandle_640(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_983(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IceBlockUtil.class, "calcObject_868", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IceBlockUtil.class, "calcObject_869", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

