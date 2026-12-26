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
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinLivingEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandProcessingSinkUtil2
extends ToggleableModule {
    private final NumberSetting<Integer> numberSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(8024039319972093684L, 4788491089840012562L, MethodHandles.lookup().lookupClass()).calcLong_10(240660264554784L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CommandProcessingSinkUtil2() {
        long l = longValue ^ 0x449CC48B91ECL;
        CommandProcessingSinkUtil2 commandProcessingSinkUtil2 = this;
        long cfr_ignored_0 = 0x1D9554C9003417CCL ^ l;
        long cfr_ignored_1 = 0x7A739CA02A5CBD98L ^ l;
        super("NoJumpDelay", "Removes the vanilla jump delay when holding jump button", ModuleCategory.MOVEMENT);
        CommandProcessingSinkUtil2 commandProcessingSinkUtil22 = this;
        long cfr_ignored_2 = 0x41B6DE12BB68991CL ^ l;
        commandProcessingSinkUtil2.numberSetting = new NumberSetting<Integer>("Delay", 3 >> 2, 3 ^ 3, (int)longValue_1);
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[2 & 5] = this.numberSetting;
        commandProcessingSinkUtil2.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x162761637768L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                CommandProcessingSinkUtil2 commandProcessingSinkUtil2 = object3;
                Object object3 = object;
                object = commandProcessingSinkUtil2;
                Minecraft class_3102 = Globals.Minecraft;
                object2 = object3 = (IMixinLivingEntity)class_3102.player;
                if (settingArray == null) break block2;
                if (object2.getNoJumpDelay() <= (Integer)((CommandProcessingSinkUtil2)object).numberSetting.getValue()) break block3;
                object2 = object3;
            }
            object2.setNoJumpDelay((Integer)((CommandProcessingSinkUtil2)object).numberSetting.getValue());
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[32];
        listOfString_2 = new String[32];
        CommandProcessingSinkUtil2.doVoid_743();
        map = new HashMap(13);
        long l = longValue ^ 0x268FC943EB02L;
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
        String string = "\u0089\u0096\u0015#\u00dbw\u00c0/\u00bd\u00a4F\u009fu\u00be\u00acJz\u0010\u00d3d\u0012\u0005\u00eb\u00acP\u009f\u009e|\u00f4\u008b\u00abXy`\u001b\u0091\u001f\u00cc\bb&\u00ac~ll\n\u00e7\u0095K\u0013\u00ca\u00fcz\u009dd\u009b\u00fd\u00c8U\u00ed%B\u00d4#\u00e5\u0091\u00ad\u00c5\u00db\u000bzE\u00d3\u00b84\u00d7+\u00dbM\u00ec\f\u00e0wlF\u00db\"\u00ba2\u00f7\u00f9\u00a2\u00fc\u00e8\u009cN\u00d2q\u00eca3\u00d54\u00ab\u00c8\u0010d\u009f\u00ae\u00d1\u00d9\u009a7\u0085\u008aFS\u00ca\u00fd\u00e9\u00dbo";
        int n2 = "\u0089\u0096\u0015#\u00dbw\u00c0/\u00bd\u00a4F\u009fu\u00be\u00acJz\u0010\u00d3d\u0012\u0005\u00eb\u00acP\u009f\u009e|\u00f4\u008b\u00abXy`\u001b\u0091\u001f\u00cc\bb&\u00ac~ll\n\u00e7\u0095K\u0013\u00ca\u00fcz\u009dd\u009b\u00fd\u00c8U\u00ed%B\u00d4#\u00e5\u0091\u00ad\u00c5\u00db\u000bzE\u00d3\u00b84\u00d7+\u00dbM\u00ec\f\u00e0wlF\u00db\"\u00ba2\u00f7\u00f9\u00a2\u00fc\u00e8\u009cN\u00d2q\u00eca3\u00d54\u00ab\u00c8\u0010d\u009f\u00ae\u00d1\u00d9\u009a7\u0085\u008aFS\u00ca\u00fd\u00e9\u00dbo".length();
        int n3 = 24;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CommandProcessingSinkUtil2.calcString_684(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        listOfString = stringArray;
        listOfString_1 = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -2053133294158865046L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                longValue_1 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                CommandProcessingSinkUtil2.listOfString[2] = "\u00f9PN\u009eN@Z\u0080";
                CommandProcessingSinkUtil2.listOfString_2[1] = "java/lang/Integer";
                CommandProcessingSinkUtil2.listOfString_2[12] = "java/lang/Void";
                return;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
    }

    private static IdentifierException calcclass_151_348(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_684(byte[] byArray) {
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

    private static String calcString_685(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x59E4;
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
            CommandProcessingSinkUtil2.listOfString_1[n2] = CommandProcessingSinkUtil2.calcString_684(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_898(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandProcessingSinkUtil2.calcString_685(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1015(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_896(long l, long l2) {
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
            case 0 -> 11;
            case 1 -> 52;
            case 2 -> 38;
            case 3 -> 58;
            case 4 -> 57;
            case 5 -> 51;
            case 6 -> 19;
            case 7 -> 53;
            case 8 -> 36;
            case 9 -> 55;
            case 10 -> 7;
            case 11 -> 50;
            case 12 -> 33;
            case 13 -> 6;
            case 14 -> 46;
            case 15 -> 4;
            case 16 -> 5;
            case 17 -> 32;
            case 18 -> 27;
            case 19 -> 20;
            case 20 -> 62;
            case 21 -> 17;
            case 22 -> 21;
            case 23 -> 12;
            case 24 -> 24;
            case 25 -> 41;
            case 26 -> 15;
            case 27 -> 8;
            case 28 -> 40;
            case 29 -> 54;
            case 30 -> 48;
            case 31 -> 16;
            case 32 -> 26;
            case 33 -> 29;
            case 34 -> 9;
            case 35 -> 25;
            case 36 -> 28;
            case 37 -> 44;
            case 38 -> 31;
            case 39 -> 61;
            case 40 -> 39;
            case 41 -> 14;
            case 42 -> 22;
            case 43 -> 3;
            case 44 -> 0;
            case 45 -> 10;
            case 46 -> 43;
            case 47 -> 34;
            case 48 -> 56;
            case 49 -> 42;
            case 50 -> 18;
            case 51 -> 45;
            case 52 -> 13;
            case 53 -> 35;
            case 54 -> 49;
            case 55 -> 37;
            case 56 -> 23;
            case 57 -> 1;
            case 58 -> 30;
            case 59 -> 60;
            case 60 -> 2;
            case 61 -> 63;
            case 62 -> 59;
            default -> 47;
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
        CommandProcessingSinkUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_743() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\\7%s1.@-'/+:P.l>/2V+6s\"+Zk#> >@6-/0uV+647\"\u001d\f\u000f4;2]\t++*5T\u0000,)*/J";
        objectArray[1] = Integer.TYPE;
        CommandProcessingSinkUtil2.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = "\u007f\u0019\u0006\"=/c\u0003\u0004~';s\u0000Oo#3u\u0005\u0015\"&7`\u0007O\u02ed";
        objectArray[3] = "\u0012{MR\u0000|\u0012{Z\u000e\fs\b0Z\u0010\ff\u000fA\bI\\";
        objectArray[4] = "\u001fab'RI\u001fau{^F\u0005*ue^S\u0002[%8\u000f";
        objectArray[5] = "\r\u0012DZ\b$\r\u0012S\u0006\u0004+\u0017YS\u0018\u0004>\u0010(\u0007@S";
        objectArray[6] = "NZqtl\u0003R@s(v\u0017BC89q\u0004D\u0006e?j\u0002HFqtM\u0013U\\\u007f4y";
        objectArray[7] = "fo\u0011qI{m`\u0000>(ufk\u0004d";
        objectArray[8] = "R-\u007fvt\u0018N7}*n\f^46;i\u001fXqk=r\u0019T1\u007fvH\u0018P=}*U\bI+q6a";
        objectArray[9] = "]iRs5IVfC<RKCmCwi";
        objectArray[10] = "\tG\u0014P\u0007P\u0015]\u0016\f\u001dD\u0005^]\u001d\u0019L\u0003[\u0007P\u001cH\u0016Y]\u010e";
        objectArray[11] = "v\u0005j+u\u001e_<v1wBE(f2<SB;`waUY=l7u\u001e~,q-{^Jr";
        objectArray[12] = Void.TYPE;
        CommandProcessingSinkUtil2.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "HF\u007f\u000fCrT\\}SYfD_6B]nBZl\u000fPwN\u001a_M^eFXk";
        objectArray[14] = "\\{(\u0018i2@a*Ds&PbaUw.Vg;\u0018z7Z')Sz3F{*\u0018v(W|#S5\n\\m:Z~\u0004R}*Qt5J";
        objectArray[15] = "a;=\u0019\tj}!?E\u0013~m\"tT\u0017vk'.\u0019\u001aogg<R\u001ak{;?\u0019\u0016pj<6RURa-/[\u001e";
        objectArray[16] = "\u000e\n&'Ch'3:=A4='*>\n%:4,{W#!2 ;Ch\u0006#=!M(2}";
        objectArray[17] = "\u0006=U\u0013 \u000b\u001a'WO:\u001f\n$\u001c^=\f\faQR?\u0013\b!V\u0013\"\f\u0006,WN!\u0017\u0007(\u001c~=\u0013\u0004.\\Y\u0002\f\u0006,WN!\u0017\u0007(aT<\u0015";
        objectArray[18] = "0I)o*\u000f;F8 W\u0017(A1i";
        objectArray[19] = ")<!Nns$h>r0!dC<0\")`I6\u00166=\u0018z!L>tjk8\f_";
        objectArray[20] = ">3\t\u001f!,>2\u0010[\u001c#\u0007j\u000e\u001cfqilQ\u0003zJ=1\u0016\u001f'$;n\t\u0003\u001c";
        objectArray[21] = "=\u0006sF`\u000fe\u0003(Z\u001f5\u0013eYsR6\b;}\u000bx\u0000+D%\u000e#\u001c";
        objectArray[22] = ",`8\t^hku>O\"d{{<\u001fet\u0012`;LC\"`q\"\f\"$mf:\u000ePcx`|r";
        objectArray[23] = "\u0015lx%x\rT\u007fx2\u001cXN~n#K\u000f\u0010)6O'V]mr?g\rA-";
        objectArray[24] = "\"W\u0015\u0006\tt\"EHQsxs@-\u0006\u0017js<N\u000e\u000bn']C\u0003\u001az\u001e";
        objectArray[25] = "\\N\u0006d\u0019f\\O\u001f $\u0111e\u0010\u001c`V<TI\u0011bO";
        objectArray[26] = "E\n_\u0005\u0007f\u0002\u001fYC{u\u001d\tx\u0017\u001fi\u0016uY\u0004EuC\u0007H\u001d\u0005\u0014";
        objectArray[27] = "\u0004~F\u000e<9\\8\u0016\bA\u00ce;)\u0018\r%cD(O\u0014+\u0005";
        objectArray[28] = "M!O\u001dYTF4LI5TI+M_IC^\u001fAXIOB+W$_\u001fE J[^H\\.,\u0014THOx\u0012NREBD";
        objectArray[29] = "f3\u001d\u001c\u0007[kg\u0002 M\t+L\u0000bK\u0001/F\nD_\u0015Wu\u001d\u001eW\\%d\u0004^6T6l\f\u001c\b\u000e0a\u0001 ";
        objectArray[30] = "\u0007E\u001c\u0016\f\u0010P[\u0004Iu\u0012])G\t\u0007\u001dR\u0012\u0006\u001a\u0007\n";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "eA`\u0002iFm\fv\r\u0002\u001b\u000e\u0016~Ax\\2\u0006=\u0016{7e\u000f=\ni\u000buLj\t\u0002";
    }

    private static Class calcClass_659(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandProcessingSinkUtil2.calcInt_896(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandProcessingSinkUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1977(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1978(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1979(long l, long l2) {
        int n = CommandProcessingSinkUtil2.calcInt_896(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandProcessingSinkUtil2.calcClass_659(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandProcessingSinkUtil2.calcClass_659(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandProcessingSinkUtil2.calcField_1977(clazz3, string2, clazz2)) != null) {
                    CommandProcessingSinkUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandProcessingSinkUtil2.calcField_1978(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandProcessingSinkUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandProcessingSinkUtil2.calcClass_659(560595553209158L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1977(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1978(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1979(long l, long l2) {
        int n = CommandProcessingSinkUtil2.calcInt_896(l, l2);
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
                clazz3 = CommandProcessingSinkUtil2.calcClass_659(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandProcessingSinkUtil2.calcClass_659(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandProcessingSinkUtil2.calcMethod_1977(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandProcessingSinkUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandProcessingSinkUtil2.calcClass_659(560595553209158L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandProcessingSinkUtil2.calcMethod_1978(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandProcessingSinkUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandProcessingSinkUtil2.calcClass_659(560595553209158L, 0L);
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

    private static MethodHandle calcMethodHandle_659(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00dd' || c == 'O' || c == 'W' || c == '\u00d9') {
                field = CommandProcessingSinkUtil2.calcField_1979(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00dd' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandProcessingSinkUtil2.calcMethod_1979(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ef' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_899(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandProcessingSinkUtil2.calcMethodHandle_659(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1016(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandProcessingSinkUtil2.class, "calcObject_898", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandProcessingSinkUtil2.class, "calcObject_899", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

