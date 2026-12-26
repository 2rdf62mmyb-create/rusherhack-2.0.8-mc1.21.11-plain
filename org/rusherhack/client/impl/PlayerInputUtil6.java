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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.render.StringBufferUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerInputUtil6
extends ToggleableModule {
    public final NumberSetting<Double> numberSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(2599711835394030774L, -5976859957944321139L, MethodHandles.lookup().lookupClass()).calcLong_10(72098934039288L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PlayerInputUtil6() {
        long l = longValue ^ 0x270F32C1EDB3L;
        PlayerInputUtil6 playerInputUtil6 = this;
        long cfr_ignored_0 = 0x2AAE7D86E114B577L ^ l;
        long cfr_ignored_1 = 0x5963D0FC8CAF9EBL ^ l;
        super("ViewClip", "Ignores block collision for the camera in third person", ModuleCategory.RENDER);
        PlayerInputUtil6 playerInputUtil62 = this;
        long cfr_ignored_2 = 0x5C40C99977F681D7L ^ l;
        playerInputUtil6.numberSetting = new NumberSetting<Double>("Distance", 4.0, 1.0, 20.0).incremental(0.1);
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[3 ^ 3] = this.numberSetting;
        playerInputUtil6.registerSettings(settingArray);
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x184A473FE2BL;
        return String.valueOf(this.numberSetting.getValue());
    }

    @Subscribe(priority=999)
    private void setStringBufferUtil(StringBufferUtil object) {
        long l = longValue ^ 0x6F307B9252AL;
        PlayerInputUtil6 playerInputUtil6 = object2;
        Object object2 = object;
        object = playerInputUtil6;
        double d = (Double)((PlayerInputUtil6)object).numberSetting.getValue();
        ((StringBufferUtil)object2).setFloat_12((float)d);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[24];
        listOfString_2 = new String[24];
        PlayerInputUtil6.doVoid_1011();
        map = new HashMap(13);
        long l = longValue ^ 0x5663587E4E71L;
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
        String string = "\u00c5\u008c\u00daN\u00ef\u008ck\u008fx\u00ba\u0086\u00e8\u0095\u00b9\u0084l\u00e1\u00da\u0080\u00d8\u0089c0\u00a9\u00f4\u009a\u0001eE\u00dan@ j\u0087-@\u0017\u00fb\u00b0\u0091p\u0096\u00c6D\u00b6\u00adu6\r'\u00fc\u00d9\u00d17q\u000f\u0092|SW`^\u00d6uX\u0090\u00d1s}s\u0089\u00ea\u00d6\u00aa!\u0096\u00edX\u00c9D\u00dc\u00d0v\u00aa\u00b1\u00e0\u007f\u009d\u00ac\u00fa6?\u00c0\u00e2\u0087`J\u00ba\u00e9\u00da=\u00a8\u00fck\u00af\u00f1\u008d\u00ad\u0082{1\u00e2\u00bea\u0084\u0089\u00f4\u00d4\u009f\u00d0Ta\u00e0\u00b3z\u00e0\u00ae\u00f2Q\u0005\u00fc\u0000\u00b8c-\u00ce\u0005py\u009f{7\u00d12u\u00a1\u00cf#\u001aV \u00a1M";
        int n2 = "\u00c5\u008c\u00daN\u00ef\u008ck\u008fx\u00ba\u0086\u00e8\u0095\u00b9\u0084l\u00e1\u00da\u0080\u00d8\u0089c0\u00a9\u00f4\u009a\u0001eE\u00dan@ j\u0087-@\u0017\u00fb\u00b0\u0091p\u0096\u00c6D\u00b6\u00adu6\r'\u00fc\u00d9\u00d17q\u000f\u0092|SW`^\u00d6uX\u0090\u00d1s}s\u0089\u00ea\u00d6\u00aa!\u0096\u00edX\u00c9D\u00dc\u00d0v\u00aa\u00b1\u00e0\u007f\u009d\u00ac\u00fa6?\u00c0\u00e2\u0087`J\u00ba\u00e9\u00da=\u00a8\u00fck\u00af\u00f1\u008d\u00ad\u0082{1\u00e2\u00bea\u0084\u0089\u00f4\u00d4\u009f\u00d0Ta\u00e0\u00b3z\u00e0\u00ae\u00f2Q\u0005\u00fc\u0000\u00b8c-\u00ce\u0005py\u009f{7\u00d12u\u00a1\u00cf#\u001aV \u00a1M".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PlayerInputUtil6.calcString_1027(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                PlayerInputUtil6.listOfString_2[1] = "java/lang/Float";
                PlayerInputUtil6.listOfString_2[2] = "java/lang/Void";
                PlayerInputUtil6.listOfString_2[8] = "java/lang/Double";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static String calcString_1027(byte[] byArray) {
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

    private static String calcString_1028(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xFA0;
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
            PlayerInputUtil6.listOfString_1[n2] = PlayerInputUtil6.calcString_1027(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1268(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PlayerInputUtil6.calcString_1028(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1448(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1261(long l, long l2) {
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
            case 0 -> 37;
            case 1 -> 18;
            case 2 -> 50;
            case 3 -> 17;
            case 4 -> 49;
            case 5 -> 27;
            case 6 -> 59;
            case 7 -> 54;
            case 8 -> 29;
            case 9 -> 23;
            case 10 -> 58;
            case 11 -> 2;
            case 12 -> 40;
            case 13 -> 28;
            case 14 -> 45;
            case 15 -> 6;
            case 16 -> 61;
            case 17 -> 31;
            case 18 -> 5;
            case 19 -> 9;
            case 20 -> 35;
            case 21 -> 39;
            case 22 -> 7;
            case 23 -> 60;
            case 24 -> 46;
            case 25 -> 19;
            case 26 -> 20;
            case 27 -> 16;
            case 28 -> 41;
            case 29 -> 15;
            case 30 -> 1;
            case 31 -> 24;
            case 32 -> 57;
            case 33 -> 51;
            case 34 -> 53;
            case 35 -> 42;
            case 36 -> 26;
            case 37 -> 34;
            case 38 -> 11;
            case 39 -> 21;
            case 40 -> 14;
            case 41 -> 56;
            case 42 -> 4;
            case 43 -> 30;
            case 44 -> 43;
            case 45 -> 12;
            case 46 -> 55;
            case 47 -> 3;
            case 48 -> 13;
            case 49 -> 62;
            case 50 -> 32;
            case 51 -> 33;
            case 52 -> 52;
            case 53 -> 38;
            case 54 -> 25;
            case 55 -> 63;
            case 56 -> 0;
            case 57 -> 36;
            case 58 -> 10;
            case 59 -> 48;
            case 60 -> 47;
            case 61 -> 44;
            case 62 -> 22;
            default -> 8;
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
        PlayerInputUtil6.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1011() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "2D\u0003i}\u0014.^\u00015g\u0000>]J$c\b8X\u0010if\f-ZJ\"y\u00043B\u0017ih\u00000SJ5j\u000f9S\u0016i\u00c6";
        objectArray[1] = Float.TYPE;
        PlayerInputUtil6.listOfString_2[1] = "java/lang/Float";
        objectArray[2] = Void.TYPE;
        PlayerInputUtil6.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\u0019p\u0006oib\u0005j\u00043sv\u0015iO\"w~\u0013l\u0015orz\u0006nO\u0543";
        objectArray[4] = "NhU>CmRrWbYyBq\u001cs^jD4AuElHtU>\u007fmLxWbb}Un[~V";
        objectArray[5] = "R\u0013uQ=\u0010N\tw\r'\u0004^\n<\u001c \u0017XOa\u001a;\u0011T\u000fuQ\u001c\u0000I\u0015{\u0011(";
        objectArray[6] = "?~azR:4qp534?zto";
        objectArray[7] = "n;*HgQe4;\u0007\rRq80L";
        objectArray[8] = Double.TYPE;
        PlayerInputUtil6.listOfString_2[8] = "java/lang/Double";
        objectArray[9] = "VL2V<cJV0\n&wZU{\u001b\"\u007f\\P!V/fP\u00103\u001d/bLL0V#y]K9\u001d`[VZ \u0014+UXJ0\u001f!d@";
        objectArray[10] = "b\u0003j{MR~\u0019h'WFn\u001a#6SNh\u001fy{VJ}\u001d#'ZIi\u0014\u007f{\u051e";
        objectArray[11] = "\u001fC:=&*\u0014L+r[2\u0007K\";";
        objectArray[12] = "ff_N\u0017\u000bz|]\u0012\r\u001fj\u007f\u0016\u0003\t\u0017lzLN\u0004\u000e`:^\u0005\u0004\n|f]N\b\u0011maT\u0005K3fpM\f\u0000";
        objectArray[13] = "\u001d\u001eUWOJ4'IMM\u0016.3YN\u0006\u0007) _\u000b[\u00012&SKOJ\u00157NQA\n!i";
        objectArray[14] = "\u00113\u001b#^~\u0011(\n;<\u001cb\u000e:\ffF\u00113\u001b#^~\u0011(\n;";
        objectArray[15] = "?LP\u000b\u001ejzH\nLe;b\u0019J\u001e\u00007b\u000eY\u0017eg}\u0002Y\u0012\u0017:fLSs^dd\nKC\u001b`>M0";
        objectArray[16] = "cgC?\u0011\u000473Ym.\n:3U<i\u001aSkM:\u0011Ej-Z8\u0014tcgC?\u0011\u000473Ym.";
        objectArray[17] = "y@>3qm+Glg\nn-E~nM~D\u001czscq6Aa=i\u0010y@>3qm+Glg\n";
        objectArray[18] = "k\u000e<\b\u0006:i\u0011\u007f8\u03feV\u007fO!T\u0002ocJ>8Q7n\u0014=T\u0002'lMD";
        objectArray[19] = ";EKjp0aAS{\u0015pfWOmigqcCjikmWU\u0016$chVN+~v4F./taoAB|dc68";
        objectArray[20] = "$\u0001\u0012@?T%\u0002GHA\u0445\u001eZ\u0012B9F.\u001f\u0016\u0018~";
        objectArray[21] = "3vzp}\u0016aq($\u0006\u0007ij-$k5gs:-\u0006Vwg.!t\u000bl)$@";
        objectArray[22] = "\u0000\u00162)=%F\u0016k;\u0001 V\u0017\f<e2Vkn0jp\nR('hu;";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "\u0014\u001bnEh^Y\u001a<\u0017\u001a\u01d0+HeBt\u0003[\u001c1X&<\u001bH>G%LO\u001c$\u0015\u001a";
    }

    private static Class calcClass_906(long l, long l2) {
        Class<?> clazz = null;
        int n = PlayerInputUtil6.calcInt_1261(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PlayerInputUtil6.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2718(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2719(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2720(long l, long l2) {
        int n = PlayerInputUtil6.calcInt_1261(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInputUtil6.calcClass_906(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInputUtil6.calcClass_906(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInputUtil6.calcField_2718(clazz3, string2, clazz2)) != null) {
                    PlayerInputUtil6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInputUtil6.calcField_2719(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInputUtil6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInputUtil6.calcClass_906(469260399263834L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2718(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2719(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2720(long l, long l2) {
        int n = PlayerInputUtil6.calcInt_1261(l, l2);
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
                clazz3 = PlayerInputUtil6.calcClass_906(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInputUtil6.calcClass_906(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInputUtil6.calcMethod_2718(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInputUtil6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInputUtil6.calcClass_906(469260399263834L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInputUtil6.calcMethod_2719(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInputUtil6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInputUtil6.calcClass_906(469260399263834L, 0L);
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

    private static MethodHandle calcMethodHandle_906(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e9' || c == '\u00e8' || c == 'O' || c == '\u00f5') {
                field = PlayerInputUtil6.calcField_2720(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PlayerInputUtil6.calcMethod_2720(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1269(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PlayerInputUtil6.calcMethodHandle_906(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1449(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInputUtil6.class, "calcObject_1268", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PlayerInputUtil6.class, "calcObject_1269", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

