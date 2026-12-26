/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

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
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.IdentifierException;
import net.minecraft.resources.Identifier;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public class CipherUtil6
implements AutoCloseable {
    public static int intValue;
    public Identifier Identifier;
    public int intValue_1;
    public int intValue_2;
    public DynamicTexture DynamicTexture;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-3449030424338293107L, -5444460262370219826L, MethodHandles.lookup().lookupClass()).calcLong_10(142949446975304L);
        long l = longValue ^ 0x3853E19A93BCL;
        listOfObject = new Object[32];
        listOfString_2 = new String[32];
        CipherUtil6.doVoid_1114();
        map = new HashMap(13);
        CipherUtil6.setIntArray_26(new int[3]);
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
        String[] stringArray = new String[2];
        int n = 0;
        String string = "~\u00ceoG3:F\u008a\u00af\u00dd\u0011\u0099\u00ca\u0002\u00e3\u00dfN%\u00b6M\u0087\u0086o\u00d1\u0080\u00caa\u00b8>\u0006\u00c3\u00a50YC\u00c1=\u00a6\u001a\u0099f\u0096\u0000\u00c0i\u000f\u009cP\u00c4\u00ed\u007f\u00a4\u00ceQp\f$FK\u00cb\u0016\u00c0\u001f\u0086D\u00fep\u008el\u0007\u00d1!\u0010\u00bc\u00c5\u0012},S\u00f7\u00e6";
        int n2 = "~\u00ceoG3:F\u008a\u00af\u00dd\u0011\u0099\u00ca\u0002\u00e3\u00dfN%\u00b6M\u0087\u0086o\u00d1\u0080\u00caa\u00b8>\u0006\u00c3\u00a50YC\u00c1=\u00a6\u001a\u0099f\u0096\u0000\u00c0i\u000f\u009cP\u00c4\u00ed\u007f\u00a4\u00ceQp\f$FK\u00cb\u0016\u00c0\u001f\u0086D\u00fep\u008el\u0007\u00d1!\u0010\u00bc\u00c5\u0012},S\u00f7\u00e6".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil6.calcString_1154(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[2];
                intValue = 3 >> 2;
                CipherUtil6.listOfString_2[1] = "java/lang/Integer";
                CipherUtil6.listOfString_2[3] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public DynamicTexture getclass_1043() {
        long l = longValue ^ 0x6BD63DF96EF1L;
        return this.DynamicTexture;
    }

    public CipherUtil6() {
        long l = longValue ^ 0x66D45E49FEEBL;
        CipherUtil6 cipherUtil6 = this;
        CipherUtil6 cipherUtil62 = this;
        cipherUtil62.DynamicTexture = null;
        cipherUtil62.Identifier = null;
        cipherUtil6.intValue_2 = 3 >> 2;
        cipherUtil6.intValue_1 = 3 & 4;
    }

    public int getInt_96() {
        long l = longValue ^ 0x3E3B1A991868L;
        return this.intValue_1;
    }

    public Identifier getclass_2960() {
        long l = longValue ^ 0x5B46CF52B231L;
        return this.Identifier;
    }

    public void setClass_1011(NativeImage LootData) {
        CipherUtil6 cipherUtil6;
        long l = longValue ^ 0x7B7B114B2FBCL;
        int[] nArray = CipherUtil6.getIntArray_27();
        CipherUtil6 cipherUtil62 = cipherUtil6 = string;
        if (nArray != null) {
            if (cipherUtil62.DynamicTexture != null) {
                cipherUtil6.DynamicTexture.close();
            }
            cipherUtil62 = cipherUtil6;
        }
        CipherUtil6 cipherUtil63 = cipherUtil6;
        cipherUtil6.Identifier = null;
        cipherUtil63.DynamicTexture = null;
        cipherUtil62.intValue_2 = cipherUtil63.intValue_1 = 3 >> 2;
        if (nArray != null) {
            if (LootData == null) {
                return;
            }
            CipherUtil6 cipherUtil64 = cipherUtil6;
            NativeImage class_10113 = LootData;
            cipherUtil64.intValue_2 = class_10113.method_4307();
            cipherUtil64.intValue_1 = class_10113.method_4323();
        }
        int n = intValue;
        intValue = n + (3 >> 1);
        long cfr_ignored_0 = 0x52A1B306220DE8ECL ^ l;
        String string = "rusherhack-dynamic-texture/" + n;
        long cfr_ignored_1 = 0x24DEB9BD21D449EL ^ l;
        CipherUtil6 cipherUtil65 = cipherUtil6;
        CipherUtil6 cipherUtil66 = cipherUtil6;
        cipherUtil6.DynamicTexture = new DynamicTexture(string, cipherUtil66.intValue_2, cipherUtil66.intValue_1, (3 & 5) != 0);
        cipherUtil6.Identifier = net.minecraft.resources.Identifier.method_60655((String)"rusherhack", (String)string);
        CipherUtil6 cipherUtil67 = cipherUtil6;
        Globals.Minecraft.method_1531().method_4616(cipherUtil67.Identifier, (AbstractTexture)cipherUtil6.DynamicTexture);
        cipherUtil6.DynamicTexture.method_4526(LootData);
        cipherUtil67.DynamicTexture.method_4524();
    }

    @Override
    public void close() {
        long l = longValue ^ 0x385D35562484L;
        int[] nArray = CipherUtil6.getIntArray_27();
        CipherUtil6 cipherUtil6 = this;
        if (nArray != null) {
            if (cipherUtil6.DynamicTexture != null) {
                this.DynamicTexture.close();
            }
            cipherUtil6 = this;
        }
        cipherUtil6.intValue_2 = cipherUtil6.intValue_1 = 3 & 4;
    }

    public int getInt_97() {
        long l = longValue ^ 0x75DE662E211EL;
        return this.intValue_2;
    }

    public static void setIntArray_26(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_27() {
        return listOfInt;
    }

    private static IdentifierException calcclass_151_533(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1154(byte[] byArray) {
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

    private static String calcString_1155(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x356;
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
            CipherUtil6.listOfString_1[n2] = CipherUtil6.calcString_1154(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1406(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil6.calcString_1155(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1605(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1395(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 8;
            case 2 -> 57;
            case 3 -> 6;
            case 4 -> 59;
            case 5 -> 24;
            case 6 -> 63;
            case 7 -> 37;
            case 8 -> 17;
            case 9 -> 31;
            case 10 -> 55;
            case 11 -> 38;
            case 12 -> 23;
            case 13 -> 36;
            case 14 -> 54;
            case 15 -> 26;
            case 16 -> 14;
            case 17 -> 41;
            case 18 -> 62;
            case 19 -> 9;
            case 20 -> 42;
            case 21 -> 47;
            case 22 -> 32;
            case 23 -> 60;
            case 24 -> 34;
            case 25 -> 49;
            case 26 -> 28;
            case 27 -> 61;
            case 28 -> 22;
            case 29 -> 48;
            case 30 -> 46;
            case 31 -> 52;
            case 32 -> 45;
            case 33 -> 29;
            case 34 -> 58;
            case 35 -> 19;
            case 36 -> 39;
            case 37 -> 35;
            case 38 -> 15;
            case 39 -> 43;
            case 40 -> 30;
            case 41 -> 53;
            case 42 -> 12;
            case 43 -> 3;
            case 44 -> 20;
            case 45 -> 18;
            case 46 -> 10;
            case 47 -> 56;
            case 48 -> 51;
            case 49 -> 2;
            case 50 -> 1;
            case 51 -> 16;
            case 52 -> 11;
            case 53 -> 21;
            case 54 -> 50;
            case 55 -> 0;
            case 56 -> 27;
            case 57 -> 4;
            case 58 -> 44;
            case 59 -> 40;
            case 60 -> 13;
            case 61 -> 7;
            case 62 -> 33;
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
        CipherUtil6.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1114() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0007W@\u0003\u001b5\u0007WW_\u0017:\u001d\u001cWA\u0017/\u001am\u0005\u001dGm";
        objectArray[1] = Integer.TYPE;
        CipherUtil6.listOfString_2[1] = "java/lang/Integer";
        objectArray[2] = ")/7\u001e\u0006{)/ B\nt3d \\\na4\u0015r\u0000_!";
        objectArray[3] = Void.TYPE;
        CipherUtil6.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "\u001eT\u0018\u0013\u00109\u0002N\u001aO\n-\u0012MQ^\u000e%\u0014H\u000b\u0013\u0279";
        objectArray[5] = "02\u0011e\u0003w02\u00069\u000fx*y\u0006'\u000fm-\bWrX.";
        objectArray[6] = "|oZo'1w`K Z)dgBi";
        objectArray[7] = "aUA9;\u001daUVe7\u0012{\u001eV{7\u0007|o\u0006&f";
        objectArray[8] = "0~\fT6\u001c0~\u001b\b:\u0013*5\u001b\u0016:\u0006-DIJmE";
        objectArray[9] = "P\u0012";
        objectArray[10] = "*\b\u0016$1\u000f*\b\u0001x=\u00000C\u0001f=\u001572S?m";
        objectArray[11] = "\u001cM\u0001q_O\u0000W\u0003-E[\u0010TH<AS\u0016Q\u0012qLJ\u001a\u0011!3BX\u0012S\u0015";
        objectArray[12] = "Pr\\~+TPrK\"'[J9K<'NMH\u0019`r\t";
        objectArray[13] = "KC";
        objectArray[14] = "I\u0006Q\u0018*AB\t@WKOI\u0002D\r";
        objectArray[15] = "\u0012%PLsTX$\buyS_8P\u0019K\u0002\u0018b\fu%\u000eH2IN'R\u0013;7";
        objectArray[16] = "T\u001a\n\u0003\u001a'\u0007N\u0003@~;\u0000\t\rU\u0012\tQHW\u000e~d\u000eL\u001dLC&\u000b\u0005\r2";
        objectArray[17] = "Jb\"=\u0007\u0016\u00196+~c\n\u001eq%k\u000f8O0\u007f2c^\u000ej|c\t\u0014\u000f2E6\u0000V\u0003sxt\u0005\u001f\u0013\r";
        objectArray[18] = "j.\u0018\u0011\u0017\u001cl`\u000e\u000bz\u041fPk\u0014\u0003C\u001b*;D\u0013\b";
        objectArray[19] = "yJ\u0014(\u0000\n\u007f\u0004\u00022m\u0256C\rI=\u0007\u000bx\u000f\u0015f\u000e";
        objectArray[20] = "='x\t\u0015~nsqJql`/dUq=gqoFL\u007fb8\u007f8";
        objectArray[21] = "A2>7.1G|(-C\u04d9{}k,><\u0005qc;)NA/j9=s\u0003*#)C";
        objectArray[22] = "h!i}q8no\u007fg\u001c\u041aRfkd-#+5?mn";
        objectArray[23] = "H\u0012\u000fZB\u0018\u0018B\u001f\u0011:\u0007\u001e\u000f\u0003\u0004V5MK]^\u0007bO\u0010\u0006ZG\f\u000fK\u0000Y:^\u0010\u0016Z\u001eT\u001eK\u0010Yc\u0001\u0003\u001fJ\u001b\u0019QS\u000f\u0001c";
        objectArray[24] = "&\tFP#\u0004&_\fYCQvI\\[/c\"\b\u0007\u0005C\tiX\\Y(\f'\u000b_<";
        objectArray[25] = "7\u000e$\u0012G\u0015}\u000f|+M\u0012z\u0013$G\u007fC=K|+\u0011Om\u0019=\u0010\u0013\u00136\u0010C";
        objectArray[26] = "DO\u0011I\u0002'B\u0001\u0007So\u0208~\bL\\\u0005&E\n\u0010\u0007\f";
        objectArray[27] = "\\S\r&MTZ\u001d\u001b< \u022af\u001cX=]Y\u0018\u0010P*J+";
        objectArray[28] = "\u001f/8Zx\u000f\u0019a.@\u0015\u0019%n?\u001fmAW5<\u001d-p\u001a;n\\$\u0002A8l\u001c\u0015";
        objectArray[29] = "\u0019c8m>~J=qy\u0001rB^>?{{In>i1r";
        objectArray[30] = "\u0003gQ4G|\u0006)\u00027\"rSi\\3N@\u0002+\u0005j\",_y\u0005,X|\u000fiNT\u0012|\u0003)]$I,_|<nA.Nk\u0001,Dg^\u0015";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "\u000e+\u007ft_4\bein2\u03e84l\"aX5\u000fn~:Q";
    }

    private static Class calcClass_998(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil6.calcInt_1395(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil6.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2994(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2995(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2996(long l, long l2) {
        int n = CipherUtil6.calcInt_1395(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil6.calcClass_998(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil6.calcClass_998(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil6.calcField_2994(clazz3, string2, clazz2)) != null) {
                    CipherUtil6.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil6.calcField_2995(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil6.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil6.calcClass_998(1048311693887287L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2994(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2995(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2996(long l, long l2) {
        int n = CipherUtil6.calcInt_1395(l, l2);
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
                clazz3 = CipherUtil6.calcClass_998(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil6.calcClass_998(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil6.calcMethod_2994(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil6.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil6.calcClass_998(1048311693887287L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil6.calcMethod_2995(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil6.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil6.calcClass_998(1048311693887287L, 0L);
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

    private static MethodHandle calcMethodHandle_998(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'M' || c == '\u00fe' || c == '\u00a2' || c == '\u00de') {
                field = CipherUtil6.calcField_2996(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil6.calcMethod_2996(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1407(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil6.calcMethodHandle_998(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1606(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil6.class, "calcObject_1406", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil6.class, "calcObject_1407", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

