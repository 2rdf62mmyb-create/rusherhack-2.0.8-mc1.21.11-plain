/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.IPinnable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class PinnableWindow
extends Window
implements IPinnable {
    private boolean boolValue;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PinnableWindow(String object, double d, double d2) {
        long l = longValue ^ 0x640A89684AA6L;
        PinnableWindow pinnableWindow = object2;
        Object object2 = object;
        object = pinnableWindow;
        ((Window)object)((String)object2, d, d2);
        ((PinnableWindow)object).boolValue = 3 ^ 3;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        long l = longValue ^ 0xD063CAA56DL;
        Setting[] settingArray = Window.getSettingArray_3();
        PinnableWindow pinnableWindow = pinnableWindow2;
        PinnableWindow pinnableWindow2 = object;
        object = pinnableWindow;
        boolean bl = super.deserialize((JsonElement)pinnableWindow2);
        if (settingArray == null) {
            if (bl) {
                pinnableWindow2 = pinnableWindow2.getAsJsonObject();
                long cfr_ignored_0 = 0x72A3E2C7900A6BF4L ^ l;
                boolean bl2 = pinnableWindow2.has("pinned");
                if (settingArray == null) {
                    if (bl2) {
                        long cfr_ignored_1 = 0x5A2C317A7320CB76L ^ l;
                        ((PinnableWindow)object).boolValue = pinnableWindow2.get("pinned").getAsBoolean();
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public void setPinned(boolean bl) {
        long l = longValue ^ 0x55886F4E5A04L;
        boolean bl2 = bl;
        PinnableWindow pinnableWindow = this;
        pinnableWindow.boolValue = bl2;
    }

    @Override
    public boolean isPinned() {
        long l = longValue ^ 0xFBAFB6F6EB1L;
        return this.boolValue;
    }

    public PinnableWindow(String object, double d, double d2, double d3, double d4) {
        long l = longValue ^ 0x3BD29BFF2ECBL;
        PinnableWindow pinnableWindow = object2;
        Object object2 = object;
        object = pinnableWindow;
        ((Window)object)((String)object2, d, d2, d3, d4);
        ((PinnableWindow)object).boolValue = 5 >> 3;
    }

    @Override
    public JsonElement serialize() {
        long l = longValue ^ 0x609BDC116E02L;
        JsonObject jsonObject = super.serialize().getAsJsonObject();
        long cfr_ignored_0 = 0x1A50A7B23AA0361DL ^ l;
        jsonObject.addProperty("pinned", Boolean.valueOf(this.boolValue));
        return jsonObject;
    }

    public static void setString(String string) {
        PinnableWindow.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(4477554595414959579L, 4004419572456621117L, MethodHandles.lookup().lookupClass()).calcLong_10(38420086279477L);
        long l = longValue ^ 0x5AF1077BF7A1L;
        listOfObject = new Object[27];
        listOfString_2 = new String[27];
        PinnableWindow.doVoid_91();
        map = new HashMap(13);
        PinnableWindow.setString("kAI5cb");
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
        String string = "\u00f9j\u00ee\u001c4j_\u00b2x\u009b\"2\u00a3\u0095O\u0003\u0010\u00b9n|\u0098\u00d8\u00ab,p\u00a7\u00c7\u00cf\u0014\u0007\u00a67\u0084\u0010E\u00a7\u00fbe\u0092\u00014\u00dca\u000b \r\u00f9\u000fp8";
        int n2 = "\u00f9j\u00ee\u001c4j_\u00b2x\u009b\"2\u00a3\u0095O\u0003\u0010\u00b9n|\u0098\u00d8\u00ab,p\u00a7\u00c7\u00cf\u0014\u0007\u00a67\u0084\u0010E\u00a7\u00fbe\u0092\u00014\u00dca\u000b \r\u00f9\u000fp8".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = PinnableWindow.calcString_44(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                PinnableWindow.listOfString[0] = "\u00fc\u00f9\u0089\u0085cLK.";
                PinnableWindow.listOfString[1] = "\u0083D\u00e4cx\u00a7\u00a27";
                PinnableWindow.listOfString[2] = "\u0092\u00a7\u00d9\u00c1LVT\u00d1";
                PinnableWindow.listOfString_2[1] = "java/lang/Boolean";
                PinnableWindow.listOfString_2[6] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_39(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_44(byte[] byArray) {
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

    private static String calcString_45(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5CD3;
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
            PinnableWindow.listOfString_1[n2] = PinnableWindow.calcString_44(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_106(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PinnableWindow.calcString_45(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_109(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_97(long l, long l2) {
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
            case 0 -> 17;
            case 1 -> 0;
            case 2 -> 38;
            case 3 -> 27;
            case 4 -> 24;
            case 5 -> 7;
            case 6 -> 53;
            case 7 -> 56;
            case 8 -> 1;
            case 9 -> 42;
            case 10 -> 26;
            case 11 -> 11;
            case 12 -> 63;
            case 13 -> 44;
            case 14 -> 20;
            case 15 -> 32;
            case 16 -> 58;
            case 17 -> 50;
            case 18 -> 2;
            case 19 -> 61;
            case 20 -> 43;
            case 21 -> 49;
            case 22 -> 33;
            case 23 -> 46;
            case 24 -> 57;
            case 25 -> 59;
            case 26 -> 62;
            case 27 -> 8;
            case 28 -> 22;
            case 29 -> 19;
            case 30 -> 5;
            case 31 -> 55;
            case 32 -> 28;
            case 33 -> 51;
            case 34 -> 30;
            case 35 -> 3;
            case 36 -> 12;
            case 37 -> 13;
            case 38 -> 6;
            case 39 -> 4;
            case 40 -> 31;
            case 41 -> 40;
            case 42 -> 23;
            case 43 -> 54;
            case 44 -> 9;
            case 45 -> 29;
            case 46 -> 52;
            case 47 -> 36;
            case 48 -> 48;
            case 49 -> 16;
            case 50 -> 21;
            case 51 -> 45;
            case 52 -> 60;
            case 53 -> 15;
            case 54 -> 39;
            case 55 -> 10;
            case 56 -> 34;
            case 57 -> 37;
            case 58 -> 47;
            case 59 -> 18;
            case 60 -> 41;
            case 61 -> 35;
            case 62 -> 14;
            default -> 25;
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
        PinnableWindow.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_91() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "EtB[fAN{S\u0014\nB@yQ[&";
        objectArray[1] = Boolean.TYPE;
        PinnableWindow.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "JO\r\u000b\u001b\u0006VU\u000fW\u0001\u0012FVDF\u0005\u001a@S\u001e\u000b\u0000\u001eUQDW\f\u001dAX\u0018\u000b\u0548";
        objectArray[3] = "\u001ei\u0019\u001e\u001c|\u0015f\bQad\u0006a\u0001\u0018";
        objectArray[4] = ".\u001fHJ/x\"\u0017I\u0001fp>\u001fKJ\u0002d\"\u001e`\b-z(\u001eQ";
        objectArray[5] = "$CG\u000f\u0001D(KFDHL4CD\u000f,X(BeC\fN$X";
        objectArray[6] = Void.TYPE;
        PinnableWindow.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "X<\u001a|\f\u0010D&\u0018 \u0016\u0004T%S1\u0012\fR \t|\u001f\u0015^`\u001b7\u001f\u0011B<\u0018|\t\fY*\u0012%P5^ \u00133\u001c\tR\u0019\u0014<\u001a\n@";
        objectArray[8] = "Q\"\u007f\u0019\u00182M8}E\u0002&];6T\u0006.[>l\u0019\u000b7W~~R\u000b3K\"}\u0019\u001d.P4w@D\u0010W>|X\u001d";
        objectArray[9] = "\u0003{\f\u0019_\u0016*B\u0010\u0003]J0V\u0000\u0000\u0016[7E\u0006EK],C\n\u0005_\u0016\u000bR\u0017\u001fQV?\f";
        objectArray[10] = "T^>4e\u0007T^)hi\bN\u0015)vi\u001dId{/9";
        objectArray[11] = " \u0003?X\u000fM<\u0019=\u0004\u0015Y,\u001av\u0015\u0011Q*\u001f,X\u001cH&_-\u001fS}#\u00145\u0013\u0013L\r\u0010+\u0013";
        objectArray[12] = ".@\u000eX)`%O\u001f\u0017Hn.D\u001bM";
        objectArray[13] = "qr@zk\u001e\"nVuZ\u02deL=Dy7\u0012*iBe!q";
        objectArray[14] = "5y_{8@g(J\u001f:\u0019?8YX*p):Kt\"L\"tQ\u001f*L0!H/x\u001d%E";
        objectArray[15] = "\u0017uZ\u0019].Os\\\f9\u007fG0]\fXzN*B\u001b9)Q;\u000b\f\u0003iC-[vKlU VJ@\"OK";
        objectArray[16] = "\u000emd9\u000eEFp2\"v\u01917*`r\tDOjf-\u0015}\r+j<O\u0005M-5 v";
        objectArray[17] = ">\u0011lOd&f\u0017jZ\u0000`nUgIdzqB\u0006\u001a{k8U<Zi}h/";
        objectArray[18] = "r>sv\u000f@2,e&u\u0015%9J67\u0001/#D'\u0017\u0017#9\u0003v\u0004\u0007q}?#\u0007\u0007\"E";
        objectArray[19] = "\u0014#\u0002!&+A \u0002r\u001exB.\u007f\"%&Pk\u0007b#yLREcn,Uh\u0005qx|/";
        objectArray[20] = "t\nf*_!!\tfyg}&\u0000\u001b)\\,0BciZs,{il\u0018v)Gb\"\u0002\u001d";
        objectArray[21] = "CftbUj\u0003tb2/?\u0014aM\"e7\u001eyi0IP\u000bb{2Il\u0000,aY";
        objectArray[22] = "X8?^t\b\u0000>9K\u0010\\e9d\nb\u000f\u0017~-\rq5Z7nC*G\u001d~iP\u0010";
        objectArray[23] = "Xm.ETE\u0000k(P0\u03bdei\u007f\u001bOA\u001d)yDSxY/tW\u000f\u0003X1*A0";
        objectArray[24] = "$\u000ete%Oq\rt6\u001d\u001as\u0013Q&z\u000br\u0005u-\u001dI$Nvee\t\"\u0011j\\sOt\u001bul!\u001ea\u007f5 -\u000e \u00044>s\u0018\u001f";
        objectArray[25] = "dCV\u0002\u0000':\u0002E\u0013|1[\u0002\u000eR\u0003$#B\b\r\u001f\u001da\u0003\u0004\u001cEe!\u0005[\u0000|";
        Object[] objectArray2 = objectArray;
        objectArray[26] = "-\u0015>kAcu\u00138~%\u04db\u0010Y+{N8,Rea";
    }

    private static Class calcClass_91(long l, long l2) {
        Class<?> clazz = null;
        int n = PinnableWindow.calcInt_97(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PinnableWindow.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_273(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_274(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_275(long l, long l2) {
        int n = PinnableWindow.calcInt_97(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PinnableWindow.calcClass_91(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PinnableWindow.calcClass_91(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PinnableWindow.calcField_273(clazz3, string2, clazz2)) != null) {
                    PinnableWindow.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PinnableWindow.calcField_274(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PinnableWindow.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PinnableWindow.calcClass_91(874993919172161L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_273(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_274(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_275(long l, long l2) {
        int n = PinnableWindow.calcInt_97(l, l2);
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
                clazz3 = PinnableWindow.calcClass_91(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PinnableWindow.calcClass_91(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PinnableWindow.calcMethod_273(clazz, string, clazz2, n2, classArray2)) != null) {
                        PinnableWindow.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PinnableWindow.calcClass_91(874993919172161L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PinnableWindow.calcMethod_274(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PinnableWindow.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PinnableWindow.calcClass_91(874993919172161L, 0L);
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

    private static MethodHandle calcMethodHandle_91(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f2' || c == '\u00e2' || c == '\u00c1' || c == '\u00fc') {
                field = PinnableWindow.calcField_275(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00e2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PinnableWindow.calcMethod_275(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_107(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PinnableWindow.calcMethodHandle_91(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_110(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PinnableWindow.class, "calcObject_106", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PinnableWindow.class, "calcObject_107", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

