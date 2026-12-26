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
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class yawCommand
extends Command {
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor
    @CommandExecutor.Argument(value={"value"})
    public String calcString_314(double d) {
        LocalPlayer class_7462;
        long l;
        block4: {
            block5: {
                block3: {
                    Minecraft class_3102;
                    String string;
                    block2: {
                        l = longValue ^ 0x3E89B9E294F6L;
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
                long cfr_ignored_0 = 0x551675DCB9F75768L ^ l;
                throw new ValidationException("You must be in-game to use this command.");
            }
            Minecraft class_3105 = Globals.Minecraft;
            class_7462 = class_3105.player;
        }
        float f = (float)d;
        LocalPlayer ChatTypeDecoration = class_7462;
        ((Entity)ChatTypeDecoration).method_36456(f);
        long cfr_ignored_1 = 0x6728A2758ACF658EL ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 >> 2] = d;
        return String.format("Set your yaw to %s", objectArray);
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"waypoint"})
    public String calcString_315(Waypoint iNamed) {
        long l = longValue ^ 0x18B2808CC292L;
        yawCommand yawCommand2 = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = yawCommand2;
        return ((yawCommand)iNamed).calcString_314(RotationUtils.getRotations(((Waypoint)iNamed2).getPos())[3 >> 2]);
    }

    public yawCommand() {
        long l = longValue ^ 0x5BEED6C64FB0L;
        long cfr_ignored_0 = 0x4753E7AE0FEB810L ^ l;
        long cfr_ignored_1 = 0x6D4C8DE9913358C7L ^ l;
        super("yaw", "Change your yaw");
    }

    public static void setString(String string) {
        yawCommand.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                yawCommand.longValue = VectorUtil.calcUtil3_2(-5124882858913165722L, -5639616912200830877L, MethodHandles.lookup().lookupClass()).calcLong_10(162058076074874L);
                var9 = yawCommand.longValue ^ 138973510177988L;
                yawCommand.listOfObject = new Object[33];
                yawCommand.listOfString_2 = new String[33];
                yawCommand.doVoid_447();
                yawCommand.map = new HashMap<K, V>(13);
                yawCommand.setString("x0phEc");
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "\"\u00c8\u0014eG\u00f5*\u0096\u0014SM\u0087wW\u0005\u00b4`\u00d0\u00b7\u00f5\u00a3\u00e3V\u0017)\u00e77\u00a3\u00daN\u0092\u009a\u0018\u0087>\\T\u00ab\u0005S\u00c3\u0000\u008aL\u00b0\u00c1k\u0018\u00fa\u0099p\u001f\u00a6r{\u00bf\u00eb";
                var6_6 = "\"\u00c8\u0014eG\u00f5*\u0096\u0014SM\u0087wW\u0005\u00b4`\u00d0\u00b7\u00f5\u00a3\u00e3V\u0017)\u00e77\u00a3\u00daN\u0092\u009a\u0018\u0087>\\T\u00ab\u0005S\u00c3\u0000\u008aL\u00b0\u00c1k\u0018\u00fa\u0099p\u001f\u00a6r{\u00bf\u00eb".length();
                var3_7 = 32;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = yawCommand.calcString_316(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u008e\u00c7\u001a\u00d2\u0002\u00ba\u00bfs\u0018W=1Z\u00da\u0096\u00e7o\u00e3*?\u001b\u00a6j\u001bi\u00ac\u00ca\u0015\u00e6F\u00db^\u00c7\u0002Z*\u0001\fZ7\u0093\u00bdg\r^sY\u00c8\u00d8\u00f2;\u0001XM_\u0090\u00a0\u00bd\t\u00e6\u001c6\u00e9\u0086\u00a7\u0018\u0015\u00c1}MT\u00af(\u00c9\u00b3\u00c4\u0096\u0099\n\u00fdn\u00bb\u00dc\u00e1\u00b1Z\u00fb-6\u00ea\u009dY\u0099\u0096\u00fb\u00e3\u001c?\u0019W\u00fe\u00f8'\u0082Q\u00e2 \u00b1q\u008c\u0092\u0086\u00db";
                    var6_6 = "\u008e\u00c7\u001a\u00d2\u0002\u00ba\u00bfs\u0018W=1Z\u00da\u0096\u00e7o\u00e3*?\u001b\u00a6j\u001bi\u00ac\u00ca\u0015\u00e6F\u00db^\u00c7\u0002Z*\u0001\fZ7\u0093\u00bdg\r^sY\u00c8\u00d8\u00f2;\u0001XM_\u0090\u00a0\u00bd\t\u00e6\u001c6\u00e9\u0086\u00a7\u0018\u0015\u00c1}MT\u00af(\u00c9\u00b3\u00c4\u0096\u0099\n\u00fdn\u00bb\u00dc\u00e1\u00b1Z\u00fb-6\u00ea\u009dY\u0099\u0096\u00fb\u00e3\u001c?\u0019W\u00fe\u00f8'\u0082Q\u00e2 \u00b1q\u008c\u0092\u0086\u00db".length();
                    var3_7 = 72;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = yawCommand.calcString_316(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        yawCommand.listOfString = var7_3;
        yawCommand.listOfString_1 = new String[4];
        yawCommand.listOfString[1] = "\u00b8\u00df\u00db\u00bf\u00bf\u00f0\u00fd\u00a8";
        yawCommand.listOfString_2[2] = "java/lang/Void";
        yawCommand.listOfString_2[4] = "java/lang/Double";
        yawCommand.listOfString_2[11] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_209(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_316(byte[] byArray) {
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

    private static String calcString_317(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x42C1;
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
            yawCommand.listOfString_1[n2] = yawCommand.calcString_316(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_503(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = yawCommand.calcString_317(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_552(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_492(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 58;
            case 2 -> 55;
            case 3 -> 12;
            case 4 -> 45;
            case 5 -> 22;
            case 6 -> 35;
            case 7 -> 30;
            case 8 -> 23;
            case 9 -> 63;
            case 10 -> 5;
            case 11 -> 28;
            case 12 -> 54;
            case 13 -> 1;
            case 14 -> 57;
            case 15 -> 17;
            case 16 -> 56;
            case 17 -> 8;
            case 18 -> 40;
            case 19 -> 41;
            case 20 -> 9;
            case 21 -> 38;
            case 22 -> 52;
            case 23 -> 59;
            case 24 -> 32;
            case 25 -> 25;
            case 26 -> 34;
            case 27 -> 4;
            case 28 -> 27;
            case 29 -> 44;
            case 30 -> 49;
            case 31 -> 3;
            case 32 -> 21;
            case 33 -> 11;
            case 34 -> 37;
            case 35 -> 15;
            case 36 -> 60;
            case 37 -> 33;
            case 38 -> 18;
            case 39 -> 6;
            case 40 -> 39;
            case 41 -> 7;
            case 42 -> 48;
            case 43 -> 26;
            case 44 -> 29;
            case 45 -> 10;
            case 46 -> 43;
            case 47 -> 16;
            case 48 -> 42;
            case 49 -> 13;
            case 50 -> 51;
            case 51 -> 24;
            case 52 -> 61;
            case 53 -> 47;
            case 54 -> 14;
            case 55 -> 20;
            case 56 -> 62;
            case 57 -> 2;
            case 58 -> 36;
            case 59 -> 46;
            case 60 -> 0;
            case 61 -> 50;
            case 62 -> 53;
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
        yawCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_447() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Q3LKFdM)N\u0017\\p]*\u0005\u0006Xx[/_K]|N-\u0005\u015d";
        objectArray[1] = "swZ\u007f\u0015dxxK0h|k\u007fBy";
        objectArray[2] = Void.TYPE;
        yawCommand.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "\r>^k%n\u00061O$Om\u0012=Do";
        objectArray[4] = Double.TYPE;
        yawCommand.listOfString_2[4] = "java/lang/Double";
        objectArray[5] = "B\u001c08\"0B\u001c'd.?XW'z.*_&u#~";
        objectArray[6] = "\u0018y;${\u0014\u0018y,xw\u001b\u00022,fw\u000e\u0005C|;&";
        objectArray[7] = ".b\u0011\u001dv\r.b\u0006Az\u00024)\u0006_z\u00173XR\u0007-";
        objectArray[8] = "\u0018Sq\u001af5\u0004IsF|!\u0014J8W{2\u0012\u000fu[y-\u0016Or\u001aW/\u001aLwZp\u0015\u0003HzG";
        objectArray[9] = "g7{DaJg7l\u0018mE}|l\u0006mPz\r9Y4";
        objectArray[10] = "\u0015S<\n\u0005|\tI>V\u001fh\u0019JuG\u0018{\u001f\u000f9M\u0019mTc2J\u0013D\u001bO:C\u0012{8@(A";
        objectArray[11] = Float.TYPE;
        yawCommand.listOfString_2[11] = "java/lang/Float";
        objectArray[12] = "@tT\u001b#r5T_\u00142=TZT\u001f6g ";
        objectArray[13] = "\f\u001c{w:\u001f\u0010\u0006y+ \u000b\u0000\u00052:$\u0003\u0006\u0000hw)\u001a\n@[5'\b\u0002\u0002o";
        objectArray[14] = "\u00145\u007fG9\u0007\b/}\u001b#\u0013\u0018,6\n'\u001b\u001e)lG*\u0002\u0012im\u001d\"\u001e\biJ\u0006?\u0013\u000f.w\u0007\u001e\u0006\u0012+k";
        objectArray[15] = "}s(2;\u0018}s?n7\u0017g8?p7\u0002`In(e";
        objectArray[16] = "1E";
        objectArray[17] = "\u0003\u0013^\u0017|n\u001f\t\\Kfz\u000f\n\u0017Zbr\t\u000fM\u0017ok\u0005OJ@}o\t\f\u0017Nob\u001c\u000ePWz5;\u0000@Iar\u0002\u0015";
        objectArray[18] = "M?3\u001b9}F0\"TXsM;&\u000e";
        objectArray[19] = "*& Xpa~$&YKmy+\"\u0005\f}\u0010u-\nsxpt$\u000f \u0013*& Xpa~$&YK";
        objectArray[20] = "NRxnK<\u001bIvR\u052fB\u001dB\u007fjA\"\u001cKz9*{\u001fNm T)NQgR";
        objectArray[21] = "xMB})\u001c-VLA!b-\u0013@8*\\(\u0011E.H^-H^#v[/MHA";
        objectArray[22] = "\n)}e\u0006\u001dZk1`;\u001cW<ijlK\tk1\u0006\u0006BS`ngZ\u0011G(";
        objectArray[23] = "j/vw6n8.36\u000f>Wiq2\u007f`); -u\u0012nh7<}l<9(6\u000f";
        objectArray[24] = "%(YeNQuj\u0015`sPx=Mj$\u0007'`\u0016\u0006MFek\u00168\u001c[{*";
        objectArray[25] = "\u0018tr\u0016aKFurZ[Y'.;T+\u0007Y|jK!u\u001e/}Z)\u000bL~bP[";
        objectArray[26] = "1@!\u001365m\u00135[U1a\f$E9\u00037Nx\u001fkT<N/Km:r\u0010y\u001bUmjL'@$90\u000f9\"";
        objectArray[27] = "$!W\u0006#\u00025u\u0016\u0004X\u0015 m2\u0011$\u00131p\u000f\u0010#z$s\u0003\u0007e\u0014w(\b\u0012X\u00105z\u0014F3A'o\tv";
        objectArray[28] = "\\U8B:TJDdCWKZB\u0004B,$^\\7TjJ\r\u0007<AW";
        objectArray[29] = "\b+v=O%]0x\u0001\u01e1[Xqmq\\%\n r{.b\u0007upc_6]6n\u0001";
        objectArray[30] = "y\f\u007f/M\u0004+]`%?\u0014'Nd6Czy\f\u007f/M\u0004+]`%?J,Do%R\u001d0\t0_\u0006B>Ds!T\u0013!N\u0001";
        objectArray[31] = "D\u001bzHsy\u0011\u0000tt\u029d\u0007\u0014Aa\u0004`yF\u0010~\u000e\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "-^oy\u0011`,Vdn-xw41z]~![a8\u0011{";
    }

    private static Class calcClass_394(long l, long l2) {
        Class<?> clazz = null;
        int n = yawCommand.calcInt_492(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            yawCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1182(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1183(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1184(long l, long l2) {
        int n = yawCommand.calcInt_492(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = yawCommand.calcClass_394(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = yawCommand.calcClass_394(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = yawCommand.calcField_1182(clazz3, string2, clazz2)) != null) {
                    yawCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = yawCommand.calcField_1183(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        yawCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = yawCommand.calcClass_394(1317281701632171L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1182(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1183(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1184(long l, long l2) {
        int n = yawCommand.calcInt_492(l, l2);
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
                clazz3 = yawCommand.calcClass_394(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = yawCommand.calcClass_394(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = yawCommand.calcMethod_1182(clazz, string, clazz2, n2, classArray2)) != null) {
                        yawCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = yawCommand.calcClass_394(1317281701632171L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = yawCommand.calcMethod_1183(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        yawCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = yawCommand.calcClass_394(1317281701632171L, 0L);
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

    private static MethodHandle calcMethodHandle_394(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'n' || c == '\u00a5' || c == 'F') {
                field = yawCommand.calcField_1184(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'n' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = yawCommand.calcMethod_1184(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_504(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = yawCommand.calcMethodHandle_394(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_553(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(yawCommand.class, "calcObject_503", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(yawCommand.class, "calcObject_504", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

