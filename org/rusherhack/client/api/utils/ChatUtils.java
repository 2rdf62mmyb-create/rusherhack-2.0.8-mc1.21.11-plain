/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashSet;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public final class ChatUtils
implements Globals {
    public static final HashSet<String> REPLY_COMMANDS;
    public static final String SECTION_SIGN = "\u00a7";
    public static final HashSet<String> MESSAGE_COMMANDS;
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static void print(Component class_25612) {
        int n;
        long l = longValue ^ 0x56F27725FEC6L;
        Component class_25613 = class_25612;
        int n2 = n = RusherHackAPI.colors().primaryColor().getRealValue().getRGB();
        ChatUtils.print(class_25613, n2, Style.EMPTY.method_36139(n2), 3 >> 2);
    }

    public static void print(String string, Style object) {
        long l = longValue ^ 0x4C51C504055EL;
        String string2 = string;
        string = object;
        object = string2;
        ChatUtils.print((Component)Component.method_43470((String)object).method_27696((Style)string));
    }

    public static String stripFormatting(String string) {
        long l = longValue ^ 0x20859F356BE3L;
        return ChatFormatting.method_539((String)string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block12: {
            block11: {
                ChatUtils.longValue = VectorUtil.calcUtil3_2(8924189857911863037L, 3622818255775272142L, MethodHandles.lookup().lookupClass()).calcLong_10(211241308503337L);
                var9 = ChatUtils.longValue ^ 16560453071160L;
                ChatUtils.listOfObject = new Object[38];
                ChatUtils.listOfString = new String[38];
                ChatUtils.doVoid_171();
                if (ChatUtils.isEnabled_143()) {
                    ChatUtils.setBool_6(true);
                }
                var1_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var2_2 = 1; var2_2 < 8; ++var2_2) {
                    v2 = v2;
                    v2[var2_2] = (byte)(var9 << var2_2 * 8 >>> 56);
                }
                var1_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var0_3 = new String[8];
                var6_4 = 0;
                var5_5 = "i\u00f1\u00fd\u0017\u0085X\u00b3'\b?\u00ef\u00c4\b\u0011\u009f\u00f5\u0092\b\u0080>\u0092\u00ef\u0091\rfo\b\u008f0\f0i\u00be\u0091M\b?\u00ef\u00c4\b\u0011\u009f\u00f5\u0092\b\u009a(\u00ae\u00c3\u0084-F\\";
                var7_6 = "i\u00f1\u00fd\u0017\u0085X\u00b3'\b?\u00ef\u00c4\b\u0011\u009f\u00f5\u0092\b\u0080>\u0092\u00ef\u0091\rfo\b\u008f0\f0i\u00be\u0091M\b?\u00ef\u00c4\b\u0011\u009f\u00f5\u0092\b\u009a(\u00ae\u00c3\u0084-F\\".length();
                var4_7 = 8;
                var3_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var3_8;
                    v4 = var5_5.substring(v3, v3 + var4_7);
                    v5 = -1;
                    break block11;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = ChatUtils.calcString_102(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    var5_5 = "\u009f6\u00de\u0019m_\u00c6-\b\u008f0\f0i\u00be\u0091M";
                    var7_6 = "\u009f6\u00de\u0019m_\u00c6-\b\u008f0\f0i\u00be\u0091M".length();
                    var4_7 = 8;
                    var3_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var3_8;
                        v4 = var5_5.substring(v6, v6 + var4_7);
                        v5 = 0;
                        break block11;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var0_3[var6_4++] = ChatUtils.calcString_102(var8_9).intern();
                    if ((var3_8 += var4_7) < var7_6) {
                        var4_7 = var5_5.charAt(var3_8);
                        ** continue;
                    }
                    break block12;
                    break;
                }
            }
            var8_9 = var1_1.doFinal(v4.getBytes("ISO-8859-1"));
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
        ChatUtils.MESSAGE_COMMANDS = new HashSet<String>(List.of("w", CommandException.calcString_1199(var0_3[6]), DispatchException.calcString_1200(var0_3[0]), "t", DispatchException.calcString_1200(var0_3[5]), CommandException.calcString_1199(var0_3[2]), "r", CommandException.calcString_1199(var0_3[1]), "l", CommandException.calcString_1199(var0_3[7])));
        ChatUtils.REPLY_COMMANDS = new HashSet<String>(List.of("r", CommandException.calcString_1199(var0_3[4]), "l", CommandException.calcString_1199(var0_3[3])));
        ChatUtils.listOfString[1] = "java/lang/Integer";
        ChatUtils.listOfString[8] = "java/lang/Void";
        ChatUtils.listOfString[16] = "java/lang/Boolean";
    }

    public static void print(Component class_25612, int n, Style class_25832, int n2) {
        long l = longValue ^ 0x27FEB8A3DE75L;
        int n3 = n2;
        Component class_25613 = class_25612;
        RusherHackAPI.getNotificationManager().chat(class_25613, n, class_25832, n3);
    }

    public static void print(String string) {
        long l = longValue ^ 0x7677903CBA9EL;
        ChatUtils.print(string, Style.EMPTY);
    }

    public static void setBool_6(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_143() {
        return boolValue;
    }

    public static boolean isEnabled_144() {
        boolean bl = ChatUtils.isEnabled_143();
        return !bl;
    }

    private static IdentifierException calcclass_151_93(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_102(byte[] byArray) {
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

    private static int calcInt_179(long l, long l2) {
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
            case 0 -> 41;
            case 1 -> 22;
            case 2 -> 23;
            case 3 -> 10;
            case 4 -> 17;
            case 5 -> 54;
            case 6 -> 57;
            case 7 -> 11;
            case 8 -> 20;
            case 9 -> 9;
            case 10 -> 1;
            case 11 -> 38;
            case 12 -> 36;
            case 13 -> 50;
            case 14 -> 28;
            case 15 -> 48;
            case 16 -> 44;
            case 17 -> 59;
            case 18 -> 53;
            case 19 -> 12;
            case 20 -> 62;
            case 21 -> 18;
            case 22 -> 61;
            case 23 -> 8;
            case 24 -> 15;
            case 25 -> 24;
            case 26 -> 37;
            case 27 -> 0;
            case 28 -> 25;
            case 29 -> 19;
            case 30 -> 34;
            case 31 -> 29;
            case 32 -> 5;
            case 33 -> 47;
            case 34 -> 35;
            case 35 -> 45;
            case 36 -> 32;
            case 37 -> 6;
            case 38 -> 16;
            case 39 -> 52;
            case 40 -> 21;
            case 41 -> 2;
            case 42 -> 13;
            case 43 -> 60;
            case 44 -> 14;
            case 45 -> 30;
            case 46 -> 51;
            case 47 -> 58;
            case 48 -> 40;
            case 49 -> 56;
            case 50 -> 26;
            case 51 -> 49;
            case 52 -> 63;
            case 53 -> 55;
            case 54 -> 3;
            case 55 -> 27;
            case 56 -> 42;
            case 57 -> 4;
            case 58 -> 33;
            case 59 -> 31;
            case 60 -> 43;
            case 61 -> 7;
            case 62 -> 46;
            default -> 39;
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
        ChatUtils.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_171() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "G\b?K&1G\b(\u0017*>]C(\t*+Z2yPsk";
        objectArray[1] = Integer.TYPE;
        ChatUtils.listOfString[1] = "java/lang/Integer";
        objectArray[2] = "d\u001aTuE/y\u000f\fW\u0004\"a\t";
        objectArray[3] = "\u007fRb\u00029pcH`^#dsK+O'luNq\u0002*uy\u000evU8quM+o$i\u007fRv";
        objectArray[4] = "!n5mY`=t71Ct-w| G|+r&mJe'2!&_a'r5mhz\"s \u0010Na:u<$";
        objectArray[5] = "{H\u0003\u000eLhgR\u0001RV|wQJCRtqT\u0010\u000e_m}\u00146UMuqH,A]vUj-";
        objectArray[6] = "#$\u0013u(r?>\u0011)2f/=Z86n)8\u0000u;w%x\u0001/3k?x73;s\u0019\"\u001d7)";
        objectArray[7] = "y@0\u001c9xy@'@5wc\u000b'^5bdzv\u0007b ";
        objectArray[8] = Void.TYPE;
        ChatUtils.listOfString[8] = "java/lang/Void";
        objectArray[9] = "\u0016\u00001\u0010\u0005\u000b\n\u001a3L\u001f\u001f\u001a\u0019x]\u001b\u0017\u001c\u001c\"\u0010\u0016\u000e\u0010\\%G\u0004\n\u001c\u001fxw9\u0011\r\u001b0W\u0014\u001f\r\u001b9P:\u001f\u0017\u00131[\u0005";
        objectArray[10] = "2?,^+?2?;\u0002'0(t;\u001c'%/\u0005mBsf";
        objectArray[11] = " $\u000fe0\u000f++\u001e*M\u00178,\u0017c";
        objectArray[12] = "(A|E'p(Ak\u0019+\u007f2\nk\u0007+j5{9Y~";
        objectArray[13] = "r\u0001\u0019oh@l\t\u0003 \n\\k\u0014";
        objectArray[14] = "c\u0010QPJxh\u001f@\u001f+vc\u0014DE";
        objectArray[15] = "\u0013\u00160H$Z\u000f\f2\u0014>N\u001f\u000fy\u00059]\u0019J4\t;B\u001d\n3H3W\u001f\u0001'\u0012?@\u0012\u0017y\"?\\\f\u0005#\u0005>j\u0004\u00072\u0016\"F\u0013\n";
        objectArray[16] = Boolean.TYPE;
        ChatUtils.listOfString[16] = "java/lang/Boolean";
        objectArray[17] = "c\nZy\\;\u007f\u0010X%F/o\u0013\u00134A<iV^8C#m\u0016YyK6o\u001dM#G!b\u000b\u0013\u0014A#a\u0019S3k6o\u001dM#G!b";
        objectArray[18] = "\u0017\u001dc\u001cn)\u0016C\u007f\u001c\u00049IDn&9;WQj\u0016=\"\u0018P\u0012\u001fo(COtA= F-/L9hUUh\u0018}R\u0010FhLf4N\u0014`I\u0004oWKjFk/ROt&";
        objectArray[19] = "\n\u0016\u0002{\u000b*RNW~a*U*Yr\u001f$AL\tz\u0005\";\u001b\u0019}\b7]K\u0011g\u000eM\n[\u0016j\u001b+ZS\fla|JT\u0001y\u0007,BN\u0007\u0003PqQR\u0002d\b)\u0004Wh";
        objectArray[20] = "W|P+p\u001c\u000f$\u0005.\u001a\u001c\b@\u000b\"d\u0012\u001c&[*~\u0014fqK-s\u0001\u0000!C7u{W1D:`\u001d\u00079^<\u001aJ\u0017>S)|\u001a\u001f$US+\n\u0018)@5{\u0002\u0002/:bk\u0005\u000f:\\2c\u001f\t@\u000b\"d\u0012\u001c&[*~\u0014fqK-s\u0001\u0000!C7u{W1D:`\u001d\u00079^<\u001aJ\u0017>S)|\u001a\u001f$US+G\f8P4s\u001fY=:";
        objectArray[21] = "W )\u0000\t)\u0010tm:\u0010<\u0016*sV\"jTs/\u000buh\u00010~X\u00136S8{:H;WphB\u000fo\u0013J";
        objectArray[22] = "V//o\u0004?\tsi}n?\u0010~1lnwSsgi\u000b8P.l\u0010S-W%+h\u0014y\u0013\u001fjn\b?\np*k\f!j";
        objectArray[23] = "J+Sv\u0005sOg^-e&\u001e+u\u0000/IJ<U%\u0007/\u0014n] e";
        objectArray[24] = "In8:d\u0010\u000fix>\u000fV\tv\"ou_8p#au.IkwosLIk=w\u000f";
        objectArray[25] = "z\u001cXV5\u001a:ONMP\u000e!APP+e|\\H\u0016;[:[\b\u0012P";
        objectArray[26] = "\u001ena*\r@^=w1hPO+H1\u0014^L6e?\u0014^E1K?\u000eVM:tVV\u000fSmd-WQOm\u000e";
        objectArray[27] = "v\u000fe\u0018Aw5M&B8{%\u00019\u0018TIrBgN\u0006\u001eu\u0017dEDf2C \u007f\u0006lt\u001a \u0016E.7@Y";
        objectArray[28] = "\u001ds\u0019\u001c\bh\u00162@\u0016d-t;\u001a\u001bTx\u0011t\u0019F_\u0001D2OG\u001dd\u000b1\u0012Ld";
        objectArray[29] = "\u0005R\u00038$YZ\u000eE*NYC\u0003\u001d;N\u001cP\u001c\u0007?~\u0018IS\u0006Gs__\u001a\u001b(3Z[\u0004{";
        objectArray[30] = "WbSdd)S{\u001ce\u001c|\u0007wM\u007fpNV0\u0011'$\u0019Z2A(e|\u00151\u001c#\u001c'\u00187JaudZt\u0010\u0018";
        objectArray[31] = "\rK\u001b_xX\rKQG\u0004UZKq[m^i^OKi:\u000eKW\u000fd\u0000\u000b\u0007ZT\u0004";
        objectArray[32] = "[%&\"\u007f\r\u0004y`0\u0015\u041bg\u007f;6*\u000f\fz<!uuZk8%u\u001a\u001an<;\u0015";
        objectArray[33] = "V#g\u0015.$A-v\u001aJk=}.\u0014z>X2-IqG\rt{H3\"Bw&CJ";
        objectArray[34] = "'mgYh\u0011`9#cz\bwc64.U!9bc)\u0003'=&\u001bnWc";
        objectArray[35] = "5zx2Luj&> &us+f1&0`4|5\u00164y{}M\u001ffs b+A4{%\u0000pL036x7\u0018t\tsk7Loo-9?I\r44f5Fbt1b+&";
        objectArray[36] = "sr\u00193dC-'R|T\u001c.a\u000be8.~&Z\u0002d@/-\u0012g+Cr&k2m\u0015sd\u000e}nHx\u001d";
        Object[] objectArray2 = objectArray;
        objectArray[37] = "\u0001ET;R\f^\u0019\u0012)8\u01a4=\u001fI/\u0007\u000eV\u001aN8Xt";
    }

    private static Class calcClass_171(long l, long l2) {
        Class<?> clazz = null;
        int n = ChatUtils.calcInt_179(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ChatUtils.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_513(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_514(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_515(long l, long l2) {
        int n = ChatUtils.calcInt_179(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ChatUtils.calcClass_171(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ChatUtils.calcClass_171(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ChatUtils.calcField_513(clazz3, string2, clazz2)) != null) {
                    ChatUtils.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ChatUtils.calcField_514(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ChatUtils.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ChatUtils.calcClass_171(1012410075871780L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_513(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_514(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_515(long l, long l2) {
        int n = ChatUtils.calcInt_179(l, l2);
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
                clazz3 = ChatUtils.calcClass_171(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ChatUtils.calcClass_171(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ChatUtils.calcMethod_513(clazz, string, clazz2, n2, classArray2)) != null) {
                        ChatUtils.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ChatUtils.calcClass_171(1012410075871780L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ChatUtils.calcMethod_514(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ChatUtils.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ChatUtils.calcClass_171(1012410075871780L, 0L);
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

    private static MethodHandle calcMethodHandle_171(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d2' || c == 'E' || c == '\u00df' || c == '\u00fc') {
                field = ChatUtils.calcField_515(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d2' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'E' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ChatUtils.calcMethod_515(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00de' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_205(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ChatUtils.calcMethodHandle_171(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_210(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ChatUtils.class, "calcObject_205", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

