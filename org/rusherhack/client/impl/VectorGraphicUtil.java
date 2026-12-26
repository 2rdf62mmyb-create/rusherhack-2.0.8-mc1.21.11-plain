/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.IOException;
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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.impl.ElementBaseUtil;
import org.rusherhack.client.impl.ElementBaseUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil10;
import org.rusherhack.local.LocalAccess;

public final class VectorGraphicUtil
extends ElementBaseUtil {
    public final /* synthetic */ ElementBaseUtil2 elementBaseUtil2;
    private final IGraphic iGraphic;
    private static final long longValue = VectorUtil.calcUtil3_2(-5512389546473095722L, 6397367188421739655L, MethodHandles.lookup().lookupClass()).calcLong_10(177584014726949L);
    private static final String string;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public VectorGraphicUtil(ElementBaseUtil2 elementBase, ElementBaseUtil2 elementBaseUtil2) {
        ElementBase elementBase2;
        long l = longValue ^ 0x40BACA30B896L;
        VectorGraphicUtil vectorGraphicUtil = object;
        Object object = elementBase;
        elementBase = vectorGraphicUtil;
        ((VectorGraphicUtil)elementBase).elementBaseUtil2 = object;
        super(elementBaseUtil2);
        try {
            long cfr_ignored_0 = 0x6568A5593C1A5149L ^ l;
            long cfr_ignored_1 = 0x7A77902A2D1551F5L ^ l;
            object = new VectorGraphic(BlockReference.calcString_20(string), 64, 64);
            elementBase2 = elementBase;
        }
        catch (IOException iOException) {
            object = null;
            elementBase2 = elementBase;
        }
        ((VectorGraphicUtil)elementBase2).iGraphic = object;
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block3: {
            double d3;
            Object object2;
            block2: {
                long l = longValue ^ 0x4C1C0FE9AAC6L;
                int[] nArray = VoidUtil10.getIntArray_24();
                VectorGraphicUtil vectorGraphicUtil = object3;
                Object object3 = object;
                object2 = object = vectorGraphicUtil;
                if (nArray == null) break block2;
                if (((VectorGraphicUtil)object2).iGraphic == null) break block3;
                object2 = object;
            }
            double d4 = d3 = ((VectorGraphicUtil)object2).getHeight() - 3.0;
            ((ElementBaseUtil)object2).getRenderer().drawGraphicRectangle(((VectorGraphicUtil)object).iGraphic, 1.5, 1.5, d4, d4);
        }
    }

    @Override
    public void method() {
        long l = longValue ^ 0x2C5B8B6E331AL;
        ElementBaseUtil2 elementBaseUtil2 = this.elementBaseUtil2;
        elementBaseUtil2.doVoid_705();
    }

    @Override
    public double getWidth() {
        long l = longValue ^ 0x723959E3772AL;
        return this.getHeight();
    }

    @Override
    public double getHeight() {
        long l = longValue ^ 0x6C7725BFC2C0L;
        return this.getFontRenderer().getFontHeight() + 2.0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[25];
        listOfString = new String[25];
        VectorGraphicUtil.doVoid_1015();
        long l = longValue ^ 0x37529EE50588L;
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
        byte[] byArray3 = cipher.doFinal("\u00fdI\b\u00b1!\u00c8\u00f6\u0081\u00f7=\u00dd\u00e5\u00d6S\u008a\u001f\u00fdc7\u00b0\u00ff\u007f?\u00f5\u00d5\u00f5b\u0092c.\u00e0\u0092".getBytes("ISO-8859-1"));
        string = VectorGraphicUtil.calcString_1031(byArray3).intern();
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
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00021I02^Q\u0083.\u009a\u00d6B\u00af\u00c1\u00c8\u00b4";
        int n2 = "\u00021I02^Q\u0083.\u009a\u00d6B\u00af\u00c1\u00c8\u00b4".length();
        int n3 = 0;
        do {
            byte[] byArray6 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
            byte[] byArray7 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray7[0] & 0xFFL) << 56 | ((long)byArray7[1] & 0xFFL) << 48 | ((long)byArray7[2] & 0xFFL) << 40 | ((long)byArray7[3] & 0xFFL) << 32 | ((long)byArray7[4] & 0xFFL) << 24 | ((long)byArray7[5] & 0xFFL) << 16 | ((long)byArray7[6] & 0xFFL) << 8 | (long)byArray7[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[2];
        VectorGraphicUtil.listOfString[1] = "java/lang/Double";
        VectorGraphicUtil.listOfString[3] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_484(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1031(byte[] byArray) {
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

    private static int calcInt_1267(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x65ED;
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
            VectorGraphicUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_1268(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = VectorGraphicUtil.calcInt_1267(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_1454(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1269(long l, long l2) {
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
            case 0 -> 52;
            case 1 -> 30;
            case 2 -> 63;
            case 3 -> 5;
            case 4 -> 9;
            case 5 -> 22;
            case 6 -> 45;
            case 7 -> 3;
            case 8 -> 35;
            case 9 -> 8;
            case 10 -> 34;
            case 11 -> 26;
            case 12 -> 41;
            case 13 -> 55;
            case 14 -> 57;
            case 15 -> 54;
            case 16 -> 7;
            case 17 -> 60;
            case 18 -> 36;
            case 19 -> 18;
            case 20 -> 20;
            case 21 -> 62;
            case 22 -> 4;
            case 23 -> 39;
            case 24 -> 53;
            case 25 -> 21;
            case 26 -> 38;
            case 27 -> 33;
            case 28 -> 58;
            case 29 -> 11;
            case 30 -> 44;
            case 31 -> 15;
            case 32 -> 48;
            case 33 -> 16;
            case 34 -> 25;
            case 35 -> 43;
            case 36 -> 17;
            case 37 -> 1;
            case 38 -> 13;
            case 39 -> 61;
            case 40 -> 46;
            case 41 -> 59;
            case 42 -> 56;
            case 43 -> 37;
            case 44 -> 40;
            case 45 -> 23;
            case 46 -> 2;
            case 47 -> 47;
            case 48 -> 42;
            case 49 -> 24;
            case 50 -> 32;
            case 51 -> 27;
            case 52 -> 0;
            case 53 -> 10;
            case 54 -> 29;
            case 55 -> 14;
            case 56 -> 6;
            case 57 -> 19;
            case 58 -> 12;
            case 59 -> 50;
            case 60 -> 28;
            case 61 -> 31;
            case 62 -> 51;
            default -> 49;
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
        VectorGraphicUtil.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1015() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\nYo\u0019VX\u0016CmELL\u0006@&THD\u0000E|\u0019M@\u0015G&\u0531";
        objectArray[1] = Double.TYPE;
        VectorGraphicUtil.listOfString[1] = "java/lang/Double";
        objectArray[2] = "`CB`}p|Y@<gdlZ\u000b-clj_Q`fh\u007f]\u000b\u02c0";
        objectArray[3] = Void.TYPE;
        VectorGraphicUtil.listOfString[3] = "java/lang/Void";
        objectArray[4] = "\\\u001b!\t;]@\u0001#U!IP\u0002hD%AV\u00072\t EC\u0005h\u00d4";
        objectArray[5] = "YB^n\u001d6EX\\2\u0007\"U[\u0017#\u0003*S^Mn\u000e3_\u001eK%\u0001'SB\u0017&\u0000-B\u001ep\u0006\u0000-Bb\\.\u000b&DUK";
        objectArray[6] = "\u0012`V3cV\u000ezToyB\u001ey\u001f~}J\u0018|E3pS\u0014<Cx\u007fG\u0018`\u001fzcB\rzX~?j:`PmyJ\u001e";
        objectArray[7] = "\u001c+\u0004q\u0005=\u00001\u0006-\u001f)\u00102M<\u001b!\u00167\u0017q\u00168\u001aw\u0011:\u0019,\u0016+M\u0016%-\u001d=\u0006-\u0012:A\u001d";
        objectArray[8] = "\fR\u0010<G>\fR\u0007`K1\u0016\u0019\u0007~K$\u0011hU'\u001b";
        objectArray[9] = "Kw~\u001c\u0011JWm|@\u000b^Gn7Q\u000fVAkm\u001c\nRTi7\u045a";
        objectArray[10] = "n0";
        objectArray[11] = ".%/6nA2?-jtU\"<f{p]$9<6}D(y.}}@4%-6\u007f[,:)vx\u001a %/6^X.4#JyR$%-v\u007fQ";
        objectArray[12] = "\nqxB'h\u0001~i\rZp\u0012y`D";
        objectArray[13] = "``3\f*6ko\"CK8`d&\u0019";
        objectArray[14] = "S69\u0013N9\u0010lwv_5\u001e\u0015$\u0017_8\u001eUpFMd\u000f*\"\u001b^9b";
        objectArray[15] = "\"+,G{7\"-?\u001d\n>t:\u0012\u001al-C+:\u0011g+t<\\Fl/ \u007f6\u0006x0gF";
        objectArray[16] = "mOIXuL.\u0015\u0007=\u0445-`\u0012\u0006F:Wd\u0012^_";
        objectArray[17] = "=Cepq@=Ev*\u0000IkRO'fJkTx0\u0000\u001bg@z2j\\6S,J";
        objectArray[18] = "\u00107\r\u001d~.SmCxiO\u001c0AFcuH(ME\u0000rEhC\u001b:&]d@x";
        objectArray[19] = "o\u0002\u0016\u001b{$9\f\u0019\b\u0017\u03ecVU@\u0005g7&^\u0002\u001c}T";
        objectArray[20] = "d%r\u0014\u001cz$1mS%\u007f2?BJCl\u001f.mBEl_z<P\u0019} (aCD\u0010";
        objectArray[21] = "]V\u0001\u0004\u0000l^T\u0007M<pc\u0014\u001b[\u0000dXHQCW\u0014";
        objectArray[22] = "\u001c\u001c\u0014(k][M\u0007~\u0013[[\u0014\u0005\bi^Y\u001d\u001b,IZJ\u0001\u0013!|SL}Fy,L\u0010\u0007BytU!DJ:/Z^\u0016\u0017)r7\u0018M\u0007{~HJ\u0010\u0014&\u0013\u000e\u0011\u0000F*l\\L\u0013\u001bG*\u0007\\A\u00178xZO\u001cz}#VQ\u001e\nvaOK}";
        objectArray[23] = "\u000b9'}j>B>b&\tk;cfnoy^6#mxG\u000b/ky7\"^jhn\t";
        Object[] objectArray2 = objectArray;
        objectArray[24] = "ua9ki'6;w\u000e\u0389F}o/q{6+a b";
    }

    private static Class calcClass_910(long l, long l2) {
        Class<?> clazz = null;
        int n = VectorGraphicUtil.calcInt_1269(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            VectorGraphicUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2730(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2731(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2732(long l, long l2) {
        int n = VectorGraphicUtil.calcInt_1269(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = VectorGraphicUtil.calcClass_910(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = VectorGraphicUtil.calcClass_910(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = VectorGraphicUtil.calcField_2730(clazz3, string2, clazz2)) != null) {
                    VectorGraphicUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = VectorGraphicUtil.calcField_2731(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        VectorGraphicUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = VectorGraphicUtil.calcClass_910(981627838597609L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2730(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2731(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2732(long l, long l2) {
        int n = VectorGraphicUtil.calcInt_1269(l, l2);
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
                clazz3 = VectorGraphicUtil.calcClass_910(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = VectorGraphicUtil.calcClass_910(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = VectorGraphicUtil.calcMethod_2730(clazz, string, clazz2, n2, classArray2)) != null) {
                        VectorGraphicUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = VectorGraphicUtil.calcClass_910(981627838597609L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = VectorGraphicUtil.calcMethod_2731(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        VectorGraphicUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = VectorGraphicUtil.calcClass_910(981627838597609L, 0L);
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

    private static MethodHandle calcMethodHandle_910(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c4' || c == 'z' || c == 'k' || c == 'J') {
                field = VectorGraphicUtil.calcField_2732(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = VectorGraphicUtil.calcMethod_2732(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'I' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1273(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = VectorGraphicUtil.calcMethodHandle_910(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1455(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(VectorGraphicUtil.class, "calcInt_1268", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(VectorGraphicUtil.class, "calcObject_1273", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

