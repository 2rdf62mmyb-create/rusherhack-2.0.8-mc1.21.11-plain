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
import java.util.ArrayList;
import java.util.Arrays;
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
import org.rusherhack.client.impl.CharacterUtil;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil37
implements TextSerializable {
    public List<String> list;
    private static final long longValue = VectorUtil.calcUtil3_2(6149468069552302458L, -8805703506305398459L, MethodHandles.lookup().lookupClass()).calcLong_10(57886948553370L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public boolean calcBool_154(String object) {
        long l = longValue ^ 0x4F342AD3269L;
        CipherUtil37 cipherUtil37 = stringArray;
        String[] stringArray = object;
        Object object2 = object = cipherUtil37;
        ((CipherUtil37)object2).list.clear();
        stringArray = stringArray.replace(CharacterUtil.calcString_379("\n"), "").split("\n");
        ((CipherUtil37)object2).list.addAll(Arrays.asList(stringArray));
        ((CipherUtil37)object2).list.removeIf(String::isBlank);
        return 3 >> 1;
    }

    public CipherUtil37() {
        long l = longValue ^ 0x1876E3C1380FL;
        this.list = new ArrayList<String>();
        long cfr_ignored_0 = 0x43C06AF62FD13A03L ^ l;
        this.list.add("Hello World!");
        long cfr_ignored_1 = 0x6AD83F25576FD661L ^ l;
        this.list.add("I am using rusherhack!");
        long cfr_ignored_2 = 0x3FC26B4666975A93L ^ l;
        this.list.add("https://rusherhack.org/");
    }

    public String getString() {
        String string;
        block2: {
            long l = longValue ^ 0x708C61B82A17L;
            CipherUtil37 cipherUtil37 = this;
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = PlayerInfoUtil.getString_4();
            Object object = this = cipherUtil37.list.iterator();
            while (object.hasNext()) {
                string = (String)this.next();
                if (string2 == null) {
                    String string3 = string;
                    object = this;
                    stringBuilder.append(string3).append("\n");
                    continue;
                }
                break block2;
            }
            string = stringBuilder.toString();
        }
        return string;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        long l = longValue ^ 0x3525EB1641B5L;
        String string = PlayerInfoUtil.getString_4();
        boolean bl2 = bl;
        CipherUtil37 cipherUtil37 = this;
        boolean bl3 = bl2;
        if (string == null) {
            if (!bl3) {
                return (2 ^ 3) != 0;
            }
            bl3 = false;
        }
        return bl3;
    }

    public List<String> getList() {
        long l = longValue ^ 0x19D61215A8A1L;
        return this.list;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[37];
        listOfString_2 = new String[37];
        CipherUtil37.doVoid_1060();
        map = new HashMap(13);
        long l = longValue ^ 0xB226A46C788L;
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
        String string = "\u0006U`\u009f\u0090\u00b2h^\u0010r\u009eN\u00ddO\u00c9\u0084\u000f\u008f\u00e3\u007fMc\u0004\u00b9#\u0085\u0019\u00d2D<\u00da\u00f3(\u00df\u00db\u001c\u009c\u00fa\u001c\u00cd\u00c8\u008a\u009bk|\u00b6[QH\u00fc\u0000Y\u00f1G\u00ec\u00cfM\u0095\u009a\u00f5\u00b3\u00e7\u00e7!Tfn\u001b6\u0011\u00ba\u001ea(#6c\u0098[\u009f\u00e3\u00d3\u00ba4\u00d7\u00f9\u007f\u00d9\u001d\u00c0\n\u00b1L\u00c2Qc\u0096\u008f\u00a5D\u0006F\u009c\u00dc\u0017\u00a1l\u00af\u0098\u0019\u00ffsfm";
        int n2 = "\u0006U`\u009f\u0090\u00b2h^\u0010r\u009eN\u00ddO\u00c9\u0084\u000f\u008f\u00e3\u007fMc\u0004\u00b9#\u0085\u0019\u00d2D<\u00da\u00f3(\u00df\u00db\u001c\u009c\u00fa\u001c\u00cd\u00c8\u008a\u009bk|\u00b6[QH\u00fc\u0000Y\u00f1G\u00ec\u00cfM\u0095\u009a\u00f5\u00b3\u00e7\u00e7!Tfn\u001b6\u0011\u00ba\u001ea(#6c\u0098[\u009f\u00e3\u00d3\u00ba4\u00d7\u00f9\u007f\u00d9\u001d\u00c0\n\u00b1L\u00c2Qc\u0096\u008f\u00a5D\u0006F\u009c\u00dc\u0017\u00a1l\u00af\u0098\u0019\u00ffsfm".length();
        int n3 = 32;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = CipherUtil37.calcString_1088(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                CipherUtil37.listOfString_2[4] = "java/lang/Boolean";
                CipherUtil37.listOfString_2[12] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_504(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1088(byte[] byArray) {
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

    private static String calcString_1089(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x61B4;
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
            CipherUtil37.listOfString_1[n2] = CipherUtil37.calcString_1088(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1329(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil37.calcString_1089(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1519(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1324(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 24;
            case 2 -> 3;
            case 3 -> 17;
            case 4 -> 20;
            case 5 -> 42;
            case 6 -> 37;
            case 7 -> 62;
            case 8 -> 49;
            case 9 -> 28;
            case 10 -> 16;
            case 11 -> 5;
            case 12 -> 57;
            case 13 -> 23;
            case 14 -> 7;
            case 15 -> 38;
            case 16 -> 55;
            case 17 -> 15;
            case 18 -> 2;
            case 19 -> 4;
            case 20 -> 39;
            case 21 -> 51;
            case 22 -> 32;
            case 23 -> 50;
            case 24 -> 14;
            case 25 -> 1;
            case 26 -> 21;
            case 27 -> 44;
            case 28 -> 25;
            case 29 -> 35;
            case 30 -> 26;
            case 31 -> 13;
            case 32 -> 60;
            case 33 -> 54;
            case 34 -> 27;
            case 35 -> 12;
            case 36 -> 33;
            case 37 -> 22;
            case 38 -> 31;
            case 39 -> 34;
            case 40 -> 8;
            case 41 -> 30;
            case 42 -> 11;
            case 43 -> 46;
            case 44 -> 36;
            case 45 -> 61;
            case 46 -> 52;
            case 47 -> 9;
            case 48 -> 45;
            case 49 -> 10;
            case 50 -> 58;
            case 51 -> 40;
            case 52 -> 18;
            case 53 -> 29;
            case 54 -> 43;
            case 55 -> 6;
            case 56 -> 56;
            case 57 -> 48;
            case 58 -> 59;
            case 59 -> 53;
            case 60 -> 41;
            case 61 -> 0;
            case 62 -> 63;
            default -> 19;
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
        CipherUtil37.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1060() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "q\u001a]m{mz\u0015L\"\u0006ui\u0012Ek";
        objectArray[1] = "mKR;>8\u0018kY4/wesJ3&>\r";
        objectArray[2] = "5l;\\!d+d!\u0013Cx,y";
        objectArray[3] = "\u0005cPdz`\u001bkJ+2`\u0001aRl;{ART`0|\fcR`";
        objectArray[4] = Boolean.TYPE;
        CipherUtil37.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "}]K]wGaGI\u0001mSqD\u0002\u0010i[wAX]l_bC\u0002\u0535";
        objectArray[6] = "^,u6\u001c\"B6wj\u00066R5<{\u0001%Tpgl\u0007;BpD}\u001c$X1|";
        objectArray[7] = "%Z]\u000b<\\;RGDS[=ZR\u0019";
        objectArray[8] = " Q_z8}UqTu)24\u007f_~-h@";
        objectArray[9] = "\f*\u001ct\u0004@\u0007%\r;iD\u000799p[Y\u0003%\tp";
        objectArray[10] = "G\u0000P\u0011\u0010\u0006Y\bJ^}\u001cA\rC\u0013J\u001aB\u000f";
        objectArray[11] = "/\u0006\u000bMf/3\u001c\t\u0011|;#\u001fB\u0000x3%\u001a\u0018M}70\u0018B\u011f";
        objectArray[12] = Void.TYPE;
        CipherUtil37.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "GVi\u0003}bLYxL\u001clGR|\u0016";
        objectArray[14] = "P@\u0019\u0019\\&[O\bV!>HH\u0001\u001f0?SM\u000b\u001d\u0000";
        objectArray[15] = "\u001bpkKPk\u0007ji\u0017J\u007f\u0017i\"\u0006Nw\u0011lxKKs\u0004n\"\u024c";
        objectArray[16] = "q\u0015DRjXo\u001d^\u001d\rY~\u0006SG+_";
        objectArray[17] = "\u001c\u0016\u001e\u007f\u001c\u0013\u001c\u0016\t#\u0010\u001c\u0006]\t=\u0010\t\u0001,[d@";
        objectArray[18] = "<\u0005Btt\u000b\"\u0001W\u0004w\u00158\u0006R\u0004l\u000f0\u0017Vbr\u000b%g\\on\u001d%\u0015\u0013d1m";
        objectArray[19] = "\u007fCoN\u001a\t?\u0000kJu\u0226C\u00186\u001e\u0005\u001b%\u00062\u000bu";
        objectArray[20] = "ogJV\u0015vfi\u0017R|f;|\u0012\u0017\u0011]8\u0019O\b\ff-'J\nAgV\"I\u0017\u000ec/r\u0011YD\u001c";
        objectArray[21] = "fRJ_4b4O\\X[d0pPC:~8+L[7h/MR_\"\u0018";
        objectArray[22] = "t0TBh\u0007}>\tF\u0001\u0004!\"kLf\u0001q0\u0000\u001ch\u001f#NPA\u007f\u001f27\u0000\u00191UM";
        objectArray[23] = "^2)\u000ekr]2{V\tr7(u[ykQ6qN\t";
        objectArray[24] = "K\\\u001a7P2\u000b\u001f\u001e3?\u00bew^_4\u00001\u001dWQi\u0004";
        objectArray[25] = "\t\u0016~\u001b\u001eZ\u0001\u0011a\u0003s\u0001\u000e\u0006ygB\u0000\u000fJ{\f\u0012\u000e\u0011\u0018\u0005";
        objectArray[26] = "?\u0014R\u0007\f[f\u001bZ\u0016}\u001a\u0003\u0019Z\u001a\rNe\u0007^\u000f}Va\u0015H\u000e\u001bHe\u00008";
        objectArray[27] = "RO\u0011x\u0018\u001b\u0012QQicJ\u0014iN}\u001f#Q\u0011\u0016h\u001cH\u001eA\u0015|c\u001a\u0011\u0012\u0010o\t\u0013\u001fO\u0014\u0006";
        objectArray[28] = "\u0005[%%#\\WF3\"LOLZ.% &T@/34@JD:C}_RD,9/BDCC";
        objectArray[29] = "3-7\u0007UZsn3\u0003:Y\u000f}5^\u0005ZbvnG_0d/i\u0004P]otp^:";
        objectArray[30] = "\\MV)csBICYaxDKS2v\u0015\u0002W^ivhYM\u00029\u001b+DK\n4fp^\u0017ZY{wP_B?esE/";
        objectArray[31] = "kcWc\u00022+ Sgm\u0532W8\u000e3\u001d 1&\n&mck&\u001e \u001433hT_";
        objectArray[32] = "\u001frJ\u007f-i\u0016|\u0017{DbZa\u000f)8d\\\f\u001f ?\u007fK1\u0017' g&";
        objectArray[33] = "q-<o.tx#akGw$?J4#\u001ewk<:##4ih(G%t-q/>u,c;P";
        objectArray[34] = "rhEI.}ry\u001d\u0013A\u016cMtB\u00181=+jF\rA%/xP\f';+m ";
        objectArray[35] = "6\u0012c\u001eu}>\u0015|\u0006\u0018 5\t^\u000fh<\\I$\u001cj?%\u0019|R @";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "$'ATo.-)\u001cP\u0006/y4\u0017\u0011\u0006tv0C\ti'v7\u0015k";
    }

    private static Class calcClass_948(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil37.calcInt_1324(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil37.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2844(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2845(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2846(long l, long l2) {
        int n = CipherUtil37.calcInt_1324(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil37.calcClass_948(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil37.calcClass_948(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil37.calcField_2844(clazz3, string2, clazz2)) != null) {
                    CipherUtil37.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil37.calcField_2845(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil37.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil37.calcClass_948(982775584518171L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2844(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2845(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2846(long l, long l2) {
        int n = CipherUtil37.calcInt_1324(l, l2);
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
                clazz3 = CipherUtil37.calcClass_948(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil37.calcClass_948(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil37.calcMethod_2844(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil37.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil37.calcClass_948(982775584518171L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil37.calcMethod_2845(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil37.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil37.calcClass_948(982775584518171L, 0L);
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

    private static MethodHandle calcMethodHandle_948(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cf' || c == 't' || c == '\u00f8' || c == 'R') {
                field = CipherUtil37.calcField_2846(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 't' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil37.calcMethod_2846(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1330(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil37.calcMethodHandle_948(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1520(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil37.class, "calcObject_1329", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil37.class, "calcObject_1330", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

