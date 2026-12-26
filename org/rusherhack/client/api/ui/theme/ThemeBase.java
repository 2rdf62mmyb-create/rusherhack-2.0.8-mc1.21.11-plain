/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.theme;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ThemeBase
implements ITheme {
    private final ColorSetting colorSetting;
    private final List<Setting<?>> list;
    private final String string;
    private final String string_1;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final String string_2;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public ThemeBase(String string, String string2, Color object) {
        long l = longValue ^ 0x33A223AA1425L;
        ThemeBase themeBase = object2;
        Object object2 = object;
        object = themeBase;
        Setting[] settingArray = ThemeBase.getSettingArray_7();
        Object object3 = object;
        Object object4 = object;
        object();
        Object object5 = object;
        ((ThemeBase)object4).list = new ArrayList();
        Object object6 = object;
        long cfr_ignored_0 = 0xA75BD146ECDA7B2L ^ l;
        long cfr_ignored_1 = 0x1C1C5425A0D22580L ^ l;
        long cfr_ignored_2 = 0x2952C1E45CFDE786L ^ l;
        ((ThemeBase)object4).colorSetting = new ColorSetting(Notification.calcString_1223(string_2), new Color(5 >> 3, 100, 255, 200)).setThemeSync(5 >> 3).setThemeSyncAllowed((3 & 4) != 0);
        ((ThemeBase)object4).string_1 = string;
        ((ThemeBase)object3).string = string2;
        ((ThemeBase)object3).colorSetting.setValue(object2);
        Setting[] settingArray2 = new Setting[3 & 5];
        settingArray2[3 & 4] = ((ThemeBase)object).colorSetting;
        object3.registerSettings(settingArray2);
        Setting[] settingArray3 = settingArray;
        if (settingArray3 == null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
    }

    @Override
    public Color getPrimaryColor() {
        long l = longValue ^ 0x7838D1CBFF8AL;
        return this.colorSetting.getValue();
    }

    @Override
    public List<Setting<?>> getSettings() {
        long l = longValue ^ 0x161432035873L;
        return this.list;
    }

    @Override
    public String getDescription() {
        long l = longValue ^ 0x5A1BBE18A1EFL;
        return this.string;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x79C85DBDEAD1L;
        return this.string_1;
    }

    @Override
    public ColorSetting getColorSetting() {
        long l = longValue ^ 0x137C97CBE699L;
        return this.colorSetting;
    }

    public static void setSettingArray_7(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_7() {
        return listOfSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(5704882268439284866L, -3659789374174436925L, MethodHandles.lookup().lookupClass()).calcLong_10(59012742390741L);
        long l = longValue ^ 0x86F294B0109L;
        listOfObject = new Object[30];
        listOfString = new String[30];
        ThemeBase.doVoid_141();
        if (ThemeBase.getSettingArray_7() == null) {
            ThemeBase.setSettingArray_7(new Setting[2]);
        }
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
        byte[] byArray3 = cipher.doFinal("\u000eM\u00d6g\f\u00adb*".getBytes("ISO-8859-1"));
        string_2 = ThemeBase.calcString_89(byArray3).intern();
        map = new HashMap(13);
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray5 = byArray5;
            byArray5[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "{\u0014\u00a7x>3\u0082\u00e1\u009b3\u00cd\u0087\u00fe\u001e0\u00d3\u00c3\u0083\u009a\u00c7\u00db*h\u00fa";
        int n2 = "{\u0014\u00a7x>3\u0082\u00e1\u009b3\u00cd\u0087\u00fe\u001e0\u00d3\u00c3\u0083\u009a\u00c7\u00db*h\u00fa".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[3];
        ThemeBase.listOfString[4] = "java/lang/Boolean";
        ThemeBase.listOfString[8] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_72(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_89(byte[] byArray) {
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

    private static int calcInt_147(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x60F8;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ThemeBase.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_148(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ThemeBase.calcInt_147(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_177(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_149(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 39;
            case 2 -> 58;
            case 3 -> 37;
            case 4 -> 60;
            case 5 -> 7;
            case 6 -> 28;
            case 7 -> 49;
            case 8 -> 27;
            case 9 -> 26;
            case 10 -> 25;
            case 11 -> 21;
            case 12 -> 30;
            case 13 -> 63;
            case 14 -> 23;
            case 15 -> 24;
            case 16 -> 6;
            case 17 -> 45;
            case 18 -> 32;
            case 19 -> 51;
            case 20 -> 22;
            case 21 -> 8;
            case 22 -> 14;
            case 23 -> 31;
            case 24 -> 5;
            case 25 -> 54;
            case 26 -> 41;
            case 27 -> 9;
            case 28 -> 50;
            case 29 -> 47;
            case 30 -> 13;
            case 31 -> 16;
            case 32 -> 11;
            case 33 -> 20;
            case 34 -> 15;
            case 35 -> 42;
            case 36 -> 52;
            case 37 -> 34;
            case 38 -> 48;
            case 39 -> 43;
            case 40 -> 1;
            case 41 -> 35;
            case 42 -> 12;
            case 43 -> 59;
            case 44 -> 38;
            case 45 -> 19;
            case 46 -> 10;
            case 47 -> 55;
            case 48 -> 40;
            case 49 -> 46;
            case 50 -> 4;
            case 51 -> 62;
            case 52 -> 3;
            case 53 -> 17;
            case 54 -> 56;
            case 55 -> 0;
            case 56 -> 61;
            case 57 -> 36;
            case 58 -> 57;
            case 59 -> 44;
            case 60 -> 53;
            case 61 -> 33;
            case 62 -> 2;
            default -> 29;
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
        ThemeBase.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_141() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "'(CW\u0017t;2A\u000b\r`+1\n\u001a\th-4PW\u0004q!tQ\u0010Ku ?I\u001cKU ?I\u001c'`;?";
        objectArray[1] = "\u0010El?\u001dY\u001bJ}p`A\bMt9";
        objectArray[2] = "R2\u000b*-rN(\tv7f^+Bg3nX.\u0018*>wTn\u001fa+sT.\u000b*\u001chQ/\u001eW:sI)\u0002c";
        objectArray[3] = "\u001d$\u001eH^\u0010\u00001Fj\u001f\u001d\u00187";
        objectArray[4] = Boolean.TYPE;
        ThemeBase.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "i\u0006DV:5@?XL8iZ+HOsx]8N\n.~F>BJ:5a/_P4uUq";
        objectArray[6] = "Cz\r;bW_`\u000fgxCOcDv\u007fPI&\u0019pdVEf\r;CGX|\u0003{w";
        objectArray[7] = ")\u001aa\u0016\u00120\"\u0015pYs>)\u001et\u0003";
        objectArray[8] = Void.TYPE;
        ThemeBase.listOfString[8] = "java/lang/Void";
        objectArray[9] = "\u0002>\u0006Fs;\u0002>\u0011\u001a\u007f4\u0018u\u0011\u0004\u007f!\u001f\u0004C]/";
        objectArray[10] = "L\u000086!vP\u001a:j;b@\u0019q{<qF\\1w'jE\u001b<y'jL\u001cql*sF\\\u0011w'jE\u001b<y'jL\u001c";
        objectArray[11] = "X\u000e(\u001e}.D\u0014*Bg:T\u0017aS`)RR)Un/B\u000e*\u001eF\u001dR\u001d;E}>t\u0013!Vf<B\u000e.Rc>";
        objectArray[12] = ",hcx\u001fk\u0005Q\u007fb\u001d7\u001fEoaV&\u0018Vi$\u000b \u0003Ped\u001fk$Ax~\u0011+\u0010\u001f";
        objectArray[13] = "8\u00018\u0014\u000f\f&\t\"[m\u0010!\u0014";
        objectArray[14] = "ktZv7\u0010BMFl5LXYVo~]_JP*#[DL\\j7\u0010c]Ap9PW\u0003";
        objectArray[15] = "\u001a\u0015\u001d1pAF\nFo\u001cEN\u0015x8xWNi\u001c:fMX\u000eToxN#";
        objectArray[16] = "\u0017\b\u0017+n:K\u0017Lu\u0002*C\bp+o4C/]-i\u0018J\u0010K4o=.OEq~iJD^vbQ\u0017\b\u0017+n:K\u0017Lu\u0002";
        objectArray[17] = "\u001d^!_T=\u0002\u0010?a\u03be\u0005\u001aS#\r[b\u0019\u00158\u0010k";
        objectArray[18] = "|U91>*c\u001b'\u000f\u011f\u0012m\u001f<2g|-\u000f`";
        objectArray[19] = "!\u0003+'\u0003GsT&djZp\u0012\u00185\u000e\\pn{3QJwV$a\t]\u001dS<9\u0013\u0011xR #P!";
        objectArray[20] = "0qGZ\u0011|/?YdED`$W\u0018D+:;J\u001b.z;1[\u000eA $,Xd";
        objectArray[21] = "XH\u000e\u001a\\p\n\u001f\u0003Y5\u03cdd\u001e\n[I.\u0000\u0015\u0011\\U\u0016";
        objectArray[22] = "|\t\u0004\u0004|A \u0016_Z\u0010Q(\tc\u0004}O(.N\u0002{*~\u001c\u0005\u0018(Nu\u0007\u0002\u0004\u0010\u00139N_\b{O&\u0015\u0001d";
        objectArray[23] = "@N/\u001cXd_\u00001\"\u04da\\GC-NW;D\u00056SgaT\u001b6\u0012\u0002`H\u0001u\"";
        objectArray[24] = "!\u001e$?8jsI)|Q\u01e8\u001dH ~-4yC;y1\f \t,=ai!\u00156~Q";
        objectArray[25] = ">S{&uNx\t`b\u0019\u0004\u0001\u001dh=$No]xa\u0019W{\u0007/>w\u0017k[\u0012";
        objectArray[26] = "f]\u0004\u001c3l5\u0000DYCy;\u0002\u001a\u001b?n,6\u0016\u001c?b0\u0002\u0000`*>4\u0001K\u0007)x/\u001c{]9f/]\u001e\\%|lm";
        objectArray[27] = "\u0017\u001c=ET}\bR#{\u0537EHM?K\u000e\"@H#\u001e";
        objectArray[28] = "\"ZRi=\"=\u0014LW\u00f8\u001au\u0016\t7nq)\tRi";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "M4}\u0007h\rRzc9\u02ca5\\~x\u00041[\u001cn$";
    }

    private static Class calcClass_141(long l, long l2) {
        Class<?> clazz = null;
        int n = ThemeBase.calcInt_149(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ThemeBase.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_423(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_424(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_425(long l, long l2) {
        int n = ThemeBase.calcInt_149(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ThemeBase.calcClass_141(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ThemeBase.calcClass_141(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ThemeBase.calcField_423(clazz3, string2, clazz2)) != null) {
                    ThemeBase.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ThemeBase.calcField_424(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ThemeBase.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ThemeBase.calcClass_141(553199421763325L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_423(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_424(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_425(long l, long l2) {
        int n = ThemeBase.calcInt_149(l, l2);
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
                clazz3 = ThemeBase.calcClass_141(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ThemeBase.calcClass_141(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ThemeBase.calcMethod_423(clazz, string, clazz2, n2, classArray2)) != null) {
                        ThemeBase.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ThemeBase.calcClass_141(553199421763325L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ThemeBase.calcMethod_424(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ThemeBase.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ThemeBase.calcClass_141(553199421763325L, 0L);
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

    private static MethodHandle calcMethodHandle_141(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f2' || c == 'M' || c == 'H' || c == '\u00e8') {
                field = ThemeBase.calcField_425(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'M' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'H' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ThemeBase.calcMethod_425(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'C' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_174(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ThemeBase.calcMethodHandle_141(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_178(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ThemeBase.class, "calcInt_148", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ThemeBase.class, "calcObject_174", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

