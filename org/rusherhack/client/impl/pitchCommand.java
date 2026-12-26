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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class pitchCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor
    @CommandExecutor.Argument(value={"value"})
    public String calcString_507(double d) {
        LocalPlayer class_7462;
        long l;
        block4: {
            block5: {
                block3: {
                    Minecraft class_3102;
                    String string;
                    block2: {
                        l = longValue ^ 0x5BA6FAAB6177L;
                        string = yawCommand.getString();
                        class_3102 = Globals.Minecraft;
                        if (string == null) break block2;
                        Minecraft MonsterRoomFeature = class_3102;
                        if (MonsterRoomFeature.level == null) break block3;
                        class_3102 = Globals.Minecraft;
                    }
                    Minecraft SaveAllCommand = class_3102;
                    class_7462 = SaveAllCommand.player;
                    if (string == null) break block4;
                    if (class_7462 != null) break block5;
                }
                long cfr_ignored_0 = 0x326C16191A595A24L ^ l;
                throw new ValidationException("You must be in-game to use this command.");
            }
            Minecraft class_3105 = Globals.Minecraft;
            class_7462 = class_3105.player;
        }
        float f = (float)d;
        LocalPlayer ChatTypeDecoration = class_7462;
        ((Entity)ChatTypeDecoration).method_36457(f);
        long cfr_ignored_1 = 0xA013CA2EEAE05C5L ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[2 & 5] = d;
        return String.format("Set your pitch to %s", objectArray);
    }

    public pitchCommand() {
        long l = longValue ^ 0x5A24E2A90E5DL;
        long cfr_ignored_0 = 0x62A3119749ECCDECL ^ l;
        long cfr_ignored_1 = 0x167BED5632FD4E86L ^ l;
        super("pitch", "Change your pitch");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                pitchCommand.longValue = VectorUtil.calcUtil3_2(137940696646918044L, -3683313724604945619L, MethodHandles.lookup().lookupClass()).calcLong_10(142360427809277L);
                pitchCommand.listOfObject = new Object[26];
                pitchCommand.listOfString_2 = new String[26];
                pitchCommand.doVoid_607();
                pitchCommand.map = new HashMap<K, V>(13);
                var0 = pitchCommand.longValue ^ 74713096282637L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u00d7\u00e5\u00f7&\u00a1O0\u0014H\u00bf\u001f\u00e1?\u00ef\u0091,2\u0089Y:\u0080\u0096\u00f5\u00f2*\u00b4\u0088\u00a9\u00c2\u00afc\u00b0 2\u00de\u00fd\u0088|\u00c9\u00f2>.\u00d7\u0087\u0084\"\u00e7SE\u00bcb\u00b0\u00c27\u00c8\f\u00e1\u00aeU\u00cf\u00ad:\u007f\u00eb_X=\u00d2\u00f5rg8\u00fdW\u00a2\u008f)p\u00a6\t\u0010\u00c0G\u0098L0l\u00c1j\u00c0\n[\u00ac\u00d2u\u0089\u009c";
                var8_6 = "\u00d7\u00e5\u00f7&\u00a1O0\u0014H\u00bf\u001f\u00e1?\u00ef\u0091,2\u0089Y:\u0080\u0096\u00f5\u00f2*\u00b4\u0088\u00a9\u00c2\u00afc\u00b0 2\u00de\u00fd\u0088|\u00c9\u00f2>.\u00d7\u0087\u0084\"\u00e7SE\u00bcb\u00b0\u00c27\u00c8\f\u00e1\u00aeU\u00cf\u00ad:\u007f\u00eb_X=\u00d2\u00f5rg8\u00fdW\u00a2\u008f)p\u00a6\t\u0010\u00c0G\u0098L0l\u00c1j\u00c0\n[\u00ac\u00d2u\u0089\u009c".length();
                var5_7 = 80;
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
                    var9_3[var7_4++] = pitchCommand.calcString_508(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00a4\u008e\u00ec\u00ab\u0094f`\u00c3\u00c4\u00f3z)\u00d0\u0097\u009e\u0016T\u008e\u00aa\u00f5\b\u00b1)g\u001c\u0013\u00b6\u0010\u008e\u0007\u00a6\u001cD\u00ad\u00ect\u00c5L\u00812(\u00afPr(j\u0080\u00c5\u00f2XM\u00d5\u00bb\u00c3\u00e5\u008c\u00f1n\u0085\u00e0\u00f2d\u00edi\u0082P\u00bb\u00e8u\u0012p\u00141\u00db\u0016\u00ec\u00bea\u00fa\u0010\u001e";
                    var8_6 = "\u00a4\u008e\u00ec\u00ab\u0094f`\u00c3\u00c4\u00f3z)\u00d0\u0097\u009e\u0016T\u008e\u00aa\u00f5\b\u00b1)g\u001c\u0013\u00b6\u0010\u008e\u0007\u00a6\u001cD\u00ad\u00ect\u00c5L\u00812(\u00afPr(j\u0080\u00c5\u00f2XM\u00d5\u00bb\u00c3\u00e5\u008c\u00f1n\u0085\u00e0\u00f2d\u00edi\u0082P\u00bb\u00e8u\u0012p\u00141\u00db\u0016\u00ec\u00bea\u00fa\u0010\u001e".length();
                    var5_7 = 40;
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
                    var9_3[var7_4++] = pitchCommand.calcString_508(var10_9).intern();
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
        pitchCommand.listOfString = var9_3;
        pitchCommand.listOfString_1 = new String[4];
        pitchCommand.listOfString_2[3] = "java/lang/Double";
        pitchCommand.listOfString_2[7] = "java/lang/Float";
        pitchCommand.listOfString_2[8] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_279(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_508(byte[] byArray) {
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

    private static String calcString_509(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1FA0;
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
            pitchCommand.listOfString_1[n2] = pitchCommand.calcString_508(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_714(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = pitchCommand.calcString_509(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_804(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_720(long l, long l2) {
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
            case 1 -> 5;
            case 2 -> 18;
            case 3 -> 31;
            case 4 -> 21;
            case 5 -> 59;
            case 6 -> 50;
            case 7 -> 32;
            case 8 -> 1;
            case 9 -> 15;
            case 10 -> 62;
            case 11 -> 28;
            case 12 -> 56;
            case 13 -> 51;
            case 14 -> 22;
            case 15 -> 29;
            case 16 -> 4;
            case 17 -> 55;
            case 18 -> 20;
            case 19 -> 27;
            case 20 -> 33;
            case 21 -> 10;
            case 22 -> 23;
            case 23 -> 44;
            case 24 -> 6;
            case 25 -> 14;
            case 26 -> 40;
            case 27 -> 0;
            case 28 -> 19;
            case 29 -> 16;
            case 30 -> 60;
            case 31 -> 30;
            case 32 -> 48;
            case 33 -> 38;
            case 34 -> 52;
            case 35 -> 57;
            case 36 -> 34;
            case 37 -> 25;
            case 38 -> 3;
            case 39 -> 35;
            case 40 -> 7;
            case 41 -> 2;
            case 42 -> 37;
            case 43 -> 8;
            case 44 -> 42;
            case 45 -> 41;
            case 46 -> 13;
            case 47 -> 54;
            case 48 -> 24;
            case 49 -> 43;
            case 50 -> 17;
            case 51 -> 49;
            case 52 -> 47;
            case 53 -> 39;
            case 54 -> 11;
            case 55 -> 63;
            case 56 -> 9;
            case 57 -> 46;
            case 58 -> 45;
            case 59 -> 61;
            case 60 -> 53;
            case 61 -> 36;
            case 62 -> 58;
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
        pitchCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_607() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "-\u001cDg2~1\u0006F;(j!\u0005\r*,b'\u0000Wg)f2\u0002\r;%e&\u000bQg\u0159";
        objectArray[1] = "\u0000A(_\u007fq\u000bN9\u0010\u0002i\u0018I0Y";
        objectArray[2] = "\u001bW*\u0000\f\u001a\u0010X;Of\u0019\u0004T0\u0004";
        objectArray[3] = Double.TYPE;
        pitchCommand.listOfString_2[3] = "java/lang/Double";
        objectArray[4] = "XS\u0015\u0012k\u001fXS\u0002Ng\u0010B\u0018\u0002Pg\u0005EiR\r6";
        objectArray[5] = "R\u001f@\u001a\u0014KR\u001fWF\u0018DHTWX\u0018QO%\u0003\u0000O";
        objectArray[6] = "^k^\u001fgIBq\\C}]Rr\u0017RzNT7Z^xQPw]\u001fVS\\tX_qiEpUB";
        objectArray[7] = Float.TYPE;
        pitchCommand.listOfString_2[7] = "java/lang/Float";
        objectArray[8] = Void.TYPE;
        pitchCommand.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "\u0013\u0013w6`*\u000f\tujz>\u001f\n>{~6\u0019\u000fd6{2\f\r>\u0216";
        objectArray[10] = "!\u0007F\u001d\u0005\u0012!\u0007QA\t\u001d;LQ_\t\b<=\u0003\u0006Y";
        objectArray[11] = "#BN\u001d\u0010g#BYA\u001ch9\tY_\u001c}>x\f\u0000E";
        objectArray[12] = "M0BN,{8\u0010IA=4Y\u001eBJ9n-";
        objectArray[13] = "_]pC&\u000fCGr\u001f<\u001bSD9\u000e8\u0013UAcC=\u0017@C9\u0155";
        objectArray[14] = "q`9T,)mz;\b6=}yp\u001925{|*T?,w<\u0019\u00161>\u007f~-";
        objectArray[15] = "N\u0005{\u0014ZsE\nj[;}N\u0001n\u0001";
        objectArray[16] = "O>GFk4\u001f4\u0004F\u001b\"\u00159_[LuJd\u00047$3\bjV\u000b}u\u00128";
        objectArray[17] = "\u0019V9po\u000eX@4\u001c\u04b7?\u001a\u0002$#iQ[D5#R\u0006\u0019C`'<G_R`\u001c";
        objectArray[18] = "fk^HZ\u0003'7@\f<\u001a6hE\\{\n_6SH[\u0014`c\u0004\bGdfk^HZ\u0003'7@\f<";
        objectArray[19] = "s?\br&v#5KrV`)8\u0010o\u00017woH\u0003mm4eKg&2-(";
        objectArray[20] = "k\u0006r\u0015\u001aj*@c\u0015!j5FlC]\u0004k\u0006r\u0015\u001aj*@c\u0015!4\"[pA@4m\u0001b*\u0018>)\u00032DYx8\u0003\t";
        objectArray[21] = "\fO\u007frl\u000bZ^'r\u000b\u02ee=\u0017}74ZSV;&4a";
        objectArray[22] = "\fQ1\u000eO@\u001c\u0006zP>\u0018\u000eizXB\f\u0015\u0011*R\u0001\f";
        objectArray[23] = "Ad\u0012w\rF\u0006e\u0000s4\u000e}>Ba\u000b\u0019\u0013\u007f\u0004p\u000b\"D=\u0003%\u000fL\u0005{\u0012%4";
        objectArray[24] = "-T.,_\u0000f\u000b7a`\u0001{K2{\f3-\tn!_d+\\hl\u000b]gVks`Z/Ok-\n\u0019|T8\u001c";
        Object[] objectArray2 = objectArray;
        objectArray[25] = "Q_\u0000\u000bq=\u000eD\u0002T\u0001mo\u001b\u001cGne\u0000B\fQg\u0004QT\u001fZ`k\bD\tS\u0001";
    }

    private static Class calcClass_536(long l, long l2) {
        Class<?> clazz = null;
        int n = pitchCommand.calcInt_720(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            pitchCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1608(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1609(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1610(long l, long l2) {
        int n = pitchCommand.calcInt_720(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = pitchCommand.calcClass_536(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = pitchCommand.calcClass_536(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = pitchCommand.calcField_1608(clazz3, string2, clazz2)) != null) {
                    pitchCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = pitchCommand.calcField_1609(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        pitchCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = pitchCommand.calcClass_536(1102299452182732L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1608(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1609(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1610(long l, long l2) {
        int n = pitchCommand.calcInt_720(l, l2);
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
                clazz3 = pitchCommand.calcClass_536(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = pitchCommand.calcClass_536(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = pitchCommand.calcMethod_1608(clazz, string, clazz2, n2, classArray2)) != null) {
                        pitchCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = pitchCommand.calcClass_536(1102299452182732L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = pitchCommand.calcMethod_1609(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        pitchCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = pitchCommand.calcClass_536(1102299452182732L, 0L);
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

    private static MethodHandle calcMethodHandle_536(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00df' || c == 'B' || c == '\u00db') {
                field = pitchCommand.calcField_1610(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'B' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = pitchCommand.calcMethod_1610(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'v' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_715(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = pitchCommand.calcMethodHandle_536(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_805(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(pitchCommand.class, "calcObject_714", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(pitchCommand.class, "calcObject_715", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

