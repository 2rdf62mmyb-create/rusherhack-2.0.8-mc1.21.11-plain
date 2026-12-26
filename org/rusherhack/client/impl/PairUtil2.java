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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PairUtil2
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PairUtil2() {
        long l = longValue ^ 0x2727C19B4DD3L;
        long cfr_ignored_0 = 0x575E7880C645F77BL ^ l;
        long cfr_ignored_1 = 0x15E30B04288DABAEL ^ l;
        super("notify", "Toggles module toggle notifications");
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"module"})
    public String calcString_645(Module globals) {
        String string;
        block3: {
            String string2;
            Globals globals2;
            long l = longValue ^ 0x4596851DE321L;
            String string3 = MobEffectInstanceUtil.getString();
            PairUtil2 pairUtil2 = globals2;
            globals2 = globals;
            globals = pairUtil2;
            Globals globals3 = globals2;
            int n = ((Module)globals3).shouldNotify();
            if (string3 != null) {
                n = n == 0 ? 4 ^ 5 : 0;
            }
            ((Module)globals3).setNotify(n != 0);
            long cfr_ignored_0 = 0x19E1EAA99551E1DEL ^ l;
            Object[] objectArray = new Object[2];
            if (((Module)globals2).shouldNotify()) {
                long cfr_ignored_1 = 0x7B09814C2C9C7D27L ^ l;
                string2 = "Enabled";
            } else {
                long cfr_ignored_2 = 0x6278BBCAE73147CAL ^ l;
                string2 = "Disabled";
            }
            objectArray[5 >> 3] = string2;
            objectArray[5 >> 2] = ((Module)globals2).getName();
            string = String.format("%s %s's notifications", objectArray);
            if (Setting.isEnabled_2550()) break block3;
            String string4 = "yOyxXb";
            MobEffectInstanceUtil.setString(string4);
        }
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PairUtil2.longValue = VectorUtil.calcUtil3_2(7841883890236350656L, -1566215689387186826L, MethodHandles.lookup().lookupClass()).calcLong_10(230643241775779L);
                PairUtil2.listOfObject = new Object[22];
                PairUtil2.listOfString_2 = new String[22];
                PairUtil2.doVoid_716();
                PairUtil2.map = new HashMap<K, V>(13);
                var0 = PairUtil2.longValue ^ 47551918513858L;
                var2_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var0 >>> 56);
                for (var3_2 = 1; var3_2 < 8; ++var3_2) {
                    v2 = v2;
                    v2[var3_2] = (byte)(var0 << var3_2 * 8 >>> 56);
                }
                var2_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var9_3 = new String[5];
                var7_4 = 0;
                var6_5 = "\u00d6\u00d3\u001b+\u00dd\u00fb\u000e?\u0088\u00a7Q\r+\u00a5\u00d7k  \u00e4*\u00b1\u00ba];\u0082\u00d2RL\u0099\u00ef\u001c\u00b6br\u00aelO\u0005\u00e8F\u0081t\u00df\u0004X\u00b1\u0081;\u00d1(-\u00af\u0087\u00e1\u008ap\u00e0\u00feu\u00ae{b\u00ee-\u00edh\u00e1\u00de\u0083;\u00fe\u0005\u00d0@v\u00de\u00e0\u0080\u00a3;\u00c1\u00131!C\u00b10\u0097\u0089+";
                var8_6 = "\u00d6\u00d3\u001b+\u00dd\u00fb\u000e?\u0088\u00a7Q\r+\u00a5\u00d7k  \u00e4*\u00b1\u00ba];\u0082\u00d2RL\u0099\u00ef\u001c\u00b6br\u00aelO\u0005\u00e8F\u0081t\u00df\u0004X\u00b1\u0081;\u00d1(-\u00af\u0087\u00e1\u008ap\u00e0\u00feu\u00ae{b\u00ee-\u00edh\u00e1\u00de\u0083;\u00fe\u0005\u00d0@v\u00de\u00e0\u0080\u00a3;\u00c1\u00131!C\u00b10\u0097\u0089+".length();
                var5_7 = 16;
                var4_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var4_8;
                    v4 = var6_5.substring(v3, v3 + var5_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = PairUtil2.calcString_646(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00aa\u00ccU\u00ec~*\u00c92?4<\u0000\u00f3\u0099\u00ce}\u00cb\u00c6\u0010\u00fc\u001b\u0015}l5@\u009d,a\u00a4\u0006>#\"`\u0015I\u00eb\u0016f\u00c5w\u008f-\u00bf\u00af\u0010*\u00ed\u00e8\u00d7LV\u007f\u00ee\u0018\u00adD\u00d0\u0005\u0082\u009ebJ\u0010\u0082\u00882|\u00a0\u0005K\u0004\u00968\u00cc\u0014\u0002*\u00b7\u007f";
                    var8_6 = "\u00aa\u00ccU\u00ec~*\u00c92?4<\u0000\u00f3\u0099\u00ce}\u00cb\u00c6\u0010\u00fc\u001b\u0015}l5@\u009d,a\u00a4\u0006>#\"`\u0015I\u00eb\u0016f\u00c5w\u008f-\u00bf\u00af\u0010*\u00ed\u00e8\u00d7LV\u007f\u00ee\u0018\u00adD\u00d0\u0005\u0082\u009ebJ\u0010\u0082\u00882|\u00a0\u0005K\u0004\u00968\u00cc\u0014\u0002*\u00b7\u007f".length();
                    var5_7 = 64;
                    var4_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var4_8;
                        v4 = var6_5.substring(v6, v6 + var5_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var9_3[var7_4++] = PairUtil2.calcString_646(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var10_9 = var2_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl54:
                // 1 sources

                ** continue;
            }
        }
        PairUtil2.listOfString = var9_3;
        PairUtil2.listOfString_1 = new String[5];
        PairUtil2.listOfString[1] = "{\u00a5\u00a5\u0098\u00f1\u00a6\u00e2\u00feR\u00d3\u00fe`sq\u009c\u0080";
        PairUtil2.listOfString_2[4] = "java/lang/Boolean";
        PairUtil2.listOfString_2[5] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_330(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_646(byte[] byArray) {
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

    private static String calcString_647(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6F44;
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
            PairUtil2.listOfString_1[n2] = PairUtil2.calcString_646(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_856(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PairUtil2.calcString_647(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_967(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_859(long l, long l2) {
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
            case 0 -> 18;
            case 1 -> 26;
            case 2 -> 42;
            case 3 -> 5;
            case 4 -> 16;
            case 5 -> 43;
            case 6 -> 10;
            case 7 -> 47;
            case 8 -> 49;
            case 9 -> 7;
            case 10 -> 13;
            case 11 -> 27;
            case 12 -> 19;
            case 13 -> 41;
            case 14 -> 20;
            case 15 -> 40;
            case 16 -> 37;
            case 17 -> 56;
            case 18 -> 12;
            case 19 -> 35;
            case 20 -> 6;
            case 21 -> 1;
            case 22 -> 9;
            case 23 -> 0;
            case 24 -> 62;
            case 25 -> 21;
            case 26 -> 34;
            case 27 -> 54;
            case 28 -> 25;
            case 29 -> 30;
            case 30 -> 51;
            case 31 -> 2;
            case 32 -> 8;
            case 33 -> 11;
            case 34 -> 61;
            case 35 -> 22;
            case 36 -> 15;
            case 37 -> 55;
            case 38 -> 53;
            case 39 -> 46;
            case 40 -> 60;
            case 41 -> 44;
            case 42 -> 17;
            case 43 -> 36;
            case 44 -> 63;
            case 45 -> 58;
            case 46 -> 33;
            case 47 -> 32;
            case 48 -> 14;
            case 49 -> 57;
            case 50 -> 24;
            case 51 -> 52;
            case 52 -> 59;
            case 53 -> 45;
            case 54 -> 23;
            case 55 -> 28;
            case 56 -> 4;
            case 57 -> 31;
            case 58 -> 48;
            case 59 -> 38;
            case 60 -> 50;
            case 61 -> 29;
            case 62 -> 39;
            default -> 3;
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
        PairUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_716() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "z6&o\u0000-f,$3\u001a9v/o\"\u001d*pj45\u001b4fj\u0011 \u001b*";
        objectArray[1] = "\u001dU`0\u0018e\u0016Zq\u007fe}\u0005]x6";
        objectArray[2] = "\u0007\u001d8@T\u001d\u001b\u0007:\u001cN\t\u000b\u0004q\rJ\u0001\r\u0001+@O\u0005\u0018\u0003q\u00d4";
        objectArray[3] = "\u0011\u0012\bGlr\r\b\n\u001bvf\u001d\u000bA\nrn\u001b\u000e\u001bG\u007fw\u0017N\t\f\u007fs\u000b\u0012\nGsh\u001a\u0015\u0003\f0J\u0011\u0004\u001a\u0005{";
        objectArray[4] = Boolean.TYPE;
        PairUtil2.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = Void.TYPE;
        PairUtil2.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "0;S\f-$,!QP70<\"\u001aA0#:gGG+%6'S\f\f4+=]L8";
        objectArray[7] = "$-\u001d5;\u001987\u001fi!\r(4Tx%\u0005.1\u000e5 \u0001;3T\u00da";
        objectArray[8] = "W\u0006,u/jK\u001c.)5~[\u001fe81v]\u001a?u4rH\u0018e\u02c1";
        objectArray[9] = "I-e\rf1I-rQj>SfrOj+T\u0017 \u0016:";
        objectArray[10] = " $=\u0012L\fU\u00046\u001d]C4\n=\u0016Y\u0019@";
        objectArray[11] = "ysFY@ar|W\u0016!oywSL";
        objectArray[12] = "=+H`\u0017/>8O\u0010D\u0013h\u007f\u000fiYw(z\u001fyh*n=\u000b!\fjk-\u001b\u0010";
        objectArray[13] = "t4\u0007tU>!.\n3i&.5\u0014k\u0005\u001b).\ba\u0018]t.Ra\u0007!%*\nei";
        objectArray[14] = "*\nB\u0004zdpZO@\u0000\u04ac\u0017\u000e@\u0006yksNE\u0016iZ.\b\u0002\u00021>n\r\u0012\u0012\u0000";
        objectArray[15] = "K_'\u0016W\u0003O\u0006<\u0014h\u0010v\u0007&A\u0014\u0017\u001bY+DRyHF5Q\u0006\u0014\u0016K0\u0017h";
        objectArray[16] = "QRN\u0014$\u0015\u0001UY\u0007\u0015\u022ah\u000b\u001e\nlE\fK\u001b\u001a|t";
        objectArray[17] = "Eh\nP<?\u0010r\u0007\u0017\u0000'\u0012r\"L|=\u0011\u007fd\u0011|g\u0011`\u0018@x?\u0015\u000eX\u0013=aCn\u0005\u0015n5\u007f";
        objectArray[18] = "1Kw\u0014\u0001\u00042_u\u0005=\u03b3\r\u0014nOS\u0006qEj\u0017Wh";
        objectArray[19] = "5*Ov\u0019q`0B1%}b0gd@\u007f\u000fu\u001ep\\#k5\u001b`L\u0012";
        objectArray[20] = "QJ$\u0011k$\u0001M3\u0002Z\u04ach\u0013t\u000f#t\fSq\u001f3ET\u0012vOf%\t\u0014%\u001bZ";
        Object[] objectArray2 = objectArray;
        objectArray[21] = "\u0017Tv\u0004\u0000\u0004WQf\u00141\u000eI\u0011n\u0014M`\u0017Tv\u0004\u0000\u0004WQf\u00141^\\Qv\fM\u001a\u0017R7}\b_S\u0012:\u0019HZC\u0002\u000b";
    }

    private static Class calcClass_633(long l, long l2) {
        Class<?> clazz = null;
        int n = PairUtil2.calcInt_859(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PairUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1899(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1900(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1901(long l, long l2) {
        int n = PairUtil2.calcInt_859(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PairUtil2.calcClass_633(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PairUtil2.calcClass_633(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PairUtil2.calcField_1899(clazz3, string2, clazz2)) != null) {
                    PairUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PairUtil2.calcField_1900(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PairUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PairUtil2.calcClass_633(784341174321957L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1899(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1900(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1901(long l, long l2) {
        int n = PairUtil2.calcInt_859(l, l2);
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
                clazz3 = PairUtil2.calcClass_633(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PairUtil2.calcClass_633(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PairUtil2.calcMethod_1899(clazz, string, clazz2, n2, classArray2)) != null) {
                        PairUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PairUtil2.calcClass_633(784341174321957L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PairUtil2.calcMethod_1900(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PairUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PairUtil2.calcClass_633(784341174321957L, 0L);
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

    private static MethodHandle calcMethodHandle_633(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00a3' || c == 'n' || c == 'r' || c == '\u00fd') {
                field = PairUtil2.calcField_1901(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'r' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PairUtil2.calcMethod_1901(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'i' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'W' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_857(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PairUtil2.calcMethodHandle_633(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_968(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PairUtil2.class, "calcObject_856", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PairUtil2.class, "calcObject_857", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

