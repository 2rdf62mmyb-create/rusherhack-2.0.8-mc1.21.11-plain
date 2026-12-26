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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class BEDROCKOBSIDIANMode
extends Enum<BEDROCKOBSIDIANMode> {
    private static final /* synthetic */ BEDROCKOBSIDIANMode[] CONST_402;
    public static final /* enum */ BEDROCKOBSIDIANMode BEDROCK;
    public static final /* enum */ BEDROCKOBSIDIANMode OBSIDIAN;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public static BEDROCKOBSIDIANMode calcBEDROCKOBSIDIANMode(BlockPos class_23382) {
        block5: {
            boolean bl;
            block8: {
                String string;
                block7: {
                    Block class_22482;
                    block6: {
                        Block class_22483;
                        block4: {
                            long l = longValue ^ 0x61B881611D39L;
                            BlockPos class_23383 = class_23382;
                            Minecraft class_3102 = Globals.Minecraft;
                            BlockPos class_23384 = class_23383.method_10074();
                            ClientLevel NarrationElementOutput = class_3102.level;
                            BlockState class_26802 = ((Level)NarrationElementOutput).method_8320(class_23384);
                            Block class_22484 = ((BlockBehaviour.class_4971)class_26802).method_26204();
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            BlockPos class_23385 = class_23383.method_10069(5 >> 3, 3 & 4, -1);
                            ClientLevel NarrationSupplier = MonsterRoomFeature.level;
                            BlockState class_26803 = ((Level)NarrationSupplier).method_8320(class_23385);
                            Block class_22485 = ((BlockBehaviour.class_4971)class_26803).method_26204();
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            BlockPos class_23386 = class_23383.method_10069(3 >> 1, 3 ^ 3, 3 ^ 3);
                            ClientLevel NarrationThunk = SaveAllCommand.level;
                            BlockState class_26804 = ((Level)NarrationThunk).method_8320(class_23386);
                            class_22483 = ((BlockBehaviour.class_4971)class_26804).method_26204();
                            Minecraft class_3105 = Globals.Minecraft;
                            BlockPos class_23387 = class_23383.method_10069(3 ^ 3, 2 & 5, 5 >> 2);
                            ClientLevel ScreenNarrationCollector = class_3105.level;
                            BlockState class_26805 = ((Level)ScreenNarrationCollector).method_8320(class_23387);
                            class_22482 = ((BlockBehaviour.class_4971)class_26805).method_26204();
                            string = Search.getString();
                            Minecraft SaveOffCommand = Globals.Minecraft;
                            BlockPos class_23388 = class_23383.method_10069(-1, 3 & 4, 3 & 4);
                            ClientLevel class_6386 = SaveOffCommand.level;
                            BlockState class_26806 = ((Level)class_6386).method_8320(class_23388);
                            class_23382 = ((BlockBehaviour.class_4971)class_26806).method_26204();
                            bl = class_22484.equals(net.minecraft.world.level.block.Blocks.BEDROCK);
                            if (string == null) break block4;
                            if (!bl) break block5;
                            bl = class_22485.equals(net.minecraft.world.level.block.Blocks.BEDROCK);
                        }
                        if (string == null) break block6;
                        if (!bl) break block5;
                        bl = class_22483.equals(net.minecraft.world.level.block.Blocks.BEDROCK);
                    }
                    if (string == null) break block7;
                    if (!bl) break block5;
                    bl = class_22482.equals(net.minecraft.world.level.block.Blocks.BEDROCK);
                }
                if (string == null) break block8;
                if (!bl) break block5;
                bl = class_23382.equals(net.minecraft.world.level.block.Blocks.BEDROCK);
            }
            if (bl) {
                return BEDROCK;
            }
        }
        return OBSIDIAN;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        longValue = VectorUtil.calcUtil3_2(-2037662816712024222L, -3626070762995434694L, MethodHandles.lookup().lookupClass()).calcLong_10(184153305981653L);
        long l = longValue ^ 0x2F73D1F0055EL;
        listOfObject = new Object[35];
        listOfString = new String[35];
        BEDROCKOBSIDIANMode.doVoid_205();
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
        String string = "\u00e8AL\u0017|\u00c1\u0098d\u0010\u008b\u00a3Yr\u008d\u00b8\u00c3\u0080\u00b4\u00a30\u00d3\u00ace\u00d1)";
        int n2 = "\u00e8AL\u0017|\u00c1\u0098d\u0010\u008b\u00a3Yr\u008d\u00b8\u00c3\u0080\u00b4\u00a30\u00d3\u00ace\u00d1)".length();
        int n3 = 8;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = BEDROCKOBSIDIANMode.calcString_140(byArray3).intern();
            if ((n4 += n3) >= n2) {
                BEDROCK = new BEDROCKOBSIDIANMode();
                OBSIDIAN = new BEDROCKOBSIDIANMode();
                CONST_402 = BEDROCKOBSIDIANMode.getBEDROCKOBSIDIANModeArray();
                BEDROCKOBSIDIANMode.listOfString[9] = "java/lang/Integer";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    public static BEDROCKOBSIDIANMode[] values() {
        long l = longValue ^ 0xB96D97EE6E8L;
        return (BEDROCKOBSIDIANMode[])CONST_402.clone();
    }

    private BEDROCKOBSIDIANMode() {
        int n2 = n;
        BEDROCKOBSIDIANMode bEDROCKOBSIDIANMode = this;
    }

    private static /* synthetic */ BEDROCKOBSIDIANMode[] getBEDROCKOBSIDIANModeArray() {
        long l = longValue ^ 0x70A2A088A670L;
        BEDROCKOBSIDIANMode[] bEDROCKOBSIDIANModeArray = new BEDROCKOBSIDIANMode[2];
        bEDROCKOBSIDIANModeArray[3 & 4] = BEDROCK;
        bEDROCKOBSIDIANModeArray[4 ^ 5] = OBSIDIAN;
        return bEDROCKOBSIDIANModeArray;
    }

    public static BEDROCKOBSIDIANMode valueOf(String string) {
        long l = longValue ^ 0x195DB48783EL;
        return Enum.valueOf(BEDROCKOBSIDIANMode.class, string);
    }

    private static IdentifierException calcclass_151_119(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_140(byte[] byArray) {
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

    private static int calcInt_230(long l, long l2) {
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
            case 0 -> 21;
            case 1 -> 41;
            case 2 -> 2;
            case 3 -> 54;
            case 4 -> 36;
            case 5 -> 46;
            case 6 -> 0;
            case 7 -> 39;
            case 8 -> 50;
            case 9 -> 43;
            case 10 -> 9;
            case 11 -> 51;
            case 12 -> 44;
            case 13 -> 11;
            case 14 -> 58;
            case 15 -> 37;
            case 16 -> 57;
            case 17 -> 49;
            case 18 -> 47;
            case 19 -> 4;
            case 20 -> 40;
            case 21 -> 8;
            case 22 -> 59;
            case 23 -> 19;
            case 24 -> 27;
            case 25 -> 62;
            case 26 -> 55;
            case 27 -> 7;
            case 28 -> 52;
            case 29 -> 48;
            case 30 -> 45;
            case 31 -> 1;
            case 32 -> 38;
            case 33 -> 10;
            case 34 -> 42;
            case 35 -> 5;
            case 36 -> 22;
            case 37 -> 24;
            case 38 -> 25;
            case 39 -> 29;
            case 40 -> 35;
            case 41 -> 31;
            case 42 -> 32;
            case 43 -> 26;
            case 44 -> 18;
            case 45 -> 53;
            case 46 -> 60;
            case 47 -> 12;
            case 48 -> 63;
            case 49 -> 15;
            case 50 -> 20;
            case 51 -> 17;
            case 52 -> 13;
            case 53 -> 34;
            case 54 -> 23;
            case 55 -> 33;
            case 56 -> 6;
            case 57 -> 3;
            case 58 -> 16;
            case 59 -> 61;
            case 60 -> 30;
            case 61 -> 14;
            case 62 -> 56;
            default -> 28;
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
        BEDROCKOBSIDIANMode.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_205() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "=ns\u0004>N!tqX$Z1w:I#I72vC\"_|^}D(v3ruM)I\u0010}gO";
        objectArray[1] = "\u007fVH@\\=tYY\u000f!%g^PF";
        objectArray[2] = "\u0016yYhgY\nc[4}M\u001a`\u0010%yE\u001ceJh|A\tg\u0010\u000b";
        objectArray[3] = "h\u0000\u0001CwHA9\u001dYu\u0014[-\rZ>\u0005_%\u000b_dHZ!\u001e]>+\b";
        objectArray[4] = ":f~pI@&||,ST6\u007f7=W\\0zmpRX%x7\u0122";
        objectArray[5] = "$F\u0002dQg\r\u007f\u001e~S;\u0017k\u000e}\u0018*\u0013c\bxBg\u0016g\u001dz\u0018\u0004D";
        objectArray[6] = "c\u0010\u0014@\u00146c\u0010\u0003\u001c\u00189y[\u0003\u0002\u0018,~*V]A";
        objectArray[7] = "M/Wga#M/@;m,Wd@%m9P\u0015\u0011z?r";
        objectArray[8] = "X>o[\u001e\u0005X>x\u0007\u0012\nBux\u0019\u0012\u001fE\u0004)CK\\";
        objectArray[9] = Integer.TYPE;
        BEDROCKOBSIDIANMode.listOfString[9] = "java/lang/Integer";
        objectArray[10] = "yE\u0014\u001fo yE\u0003Cc/c\u000e\u0003]c:d\u007fR\u00036q";
        objectArray[11] = "/6\u001ey-w3,\u001c%7c#/W43k%*\ry6o0(W\u0327";
        objectArray[12] = "\u0007$BJ\b$\u0007$U\u0016\u0004+\u001doU\b\u0004>\u001a\u001e\u0005UU";
        objectArray[13] = "\u007fS\u0004\ral\u007fS\u0013Qmce\u0018\u0013OmvbiB\u001183";
        objectArray[14] = "Z.\u0013>\u0006\u001dZ.\u0004b\n\u0012@e\u0004|\n\u0007G\u0014V%Z";
        objectArray[15] = "G\u0004\u0012T6*[\u001e\u0010\b,>K\u001d[\u0019(6M\u0018\u0001T%/AX2\u0016+=I\u001a\u0006";
        objectArray[16] = "U\u001e7U'J^\u0011&\u001aLHJ\u0012";
        objectArray[17] = "\u000f\u0019\u0003r~1\u0004\u0016\u0012=\u00131\u0004\u000b\u0006";
        objectArray[18] = "Q_(l\u0002\"ZP9#c,Q[=y";
        objectArray[19] = "UpUuKoX)Llqz\u00042\\{\u001dHYu\u0006$q#\u0018#\\w\be\u000e2U\u001cLy\u00020M%Kv\u000b?<";
        objectArray[20] = ">>\u0005<\u0013`x(\u00145x|o3\b;\u0014N;wPbI\u0019<3P`B}x.\u00188x'~wTf\u001ccc?\f\\Fe:sR8\u0002xr+h`\ttb$\u0011&\u001fekO";
        objectArray[21] = "2htl\u001art~eeqnceyk\u001d\\7!!3M\u000b2htl\u001art~eeq";
        objectArray[22] = "~@OmO&,Z[\u007f~\u0005\rguH?\u000b\u0001<\rx\u0005+vX_b\u00119";
        objectArray[23] = "v\u0006K\b\\|q\tB\u0007- &\u001c@\u0011A\u0012q^\u001aN\u0011Et\u000fF\u001d\u0012!vYR\b-";
        objectArray[24] = "Ie7}:\u0016\u001b\u007f#o\u000b8=U\u0016S@1p 0obC\u0014r*{p";
        objectArray[25] = ")S'<i\b{I3.X\u04bf\u0010\u0013gnbRoHd.f";
        objectArray[26] = "9[SGtR`\u001fFU\u0011\u0527\u0006\u001d\u0015Vn\r<HNH~h";
        objectArray[27] = "h6\u0010p\f\u0010%3\u001cq4G90\n#c\u0010fmQO\b\u001714T?\u0005N(-";
        objectArray[28] = "\u0014\u0003vn.U\u001a\fw\u000fa7M\u0001ep(\r\u0018Z{`M\u000eISujw[\u0012Me\u000f";
        objectArray[29] = "\r9'\b2\u0003_#3\u001a\u0003\u041e4ygZ9YK\"d\u001a=g";
        objectArray[30] = "f\u001b>{OxnF:!=y6Jd&j&f\u0017?J\u0002x1L?.\u0000.%Y";
        objectArray[31] = ":%_\u001fr<h?K\rC1\u00030\u0014\rxco=\\\u000f.Xji_Mx4g!]\u001bC";
        objectArray[32] = "n\u001a&|mZkEke\u0004]m\u0019jtCM\u0004\u0016(k:Ot\u0003|!g#=@xfa\u0019h\u001bfv\u0004IcLrp}L<\u0001k\u0019";
        objectArray[33] = "@1\u0002\u000b#\u007f\n6Y\u0007E\u0134{d\u0000\u0003:xA1[\u001d*\u001dB`R\u0013 '\u0017;L\u0003E";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "\u0004^\u0006F]\u0010\u001f\t\u001a\u0007$H\u00060[RZ\u0012U\t\u0016WV\u0013";
    }

    private static Class calcClass_205(long l, long l2) {
        Class<?> clazz = null;
        int n = BEDROCKOBSIDIANMode.calcInt_230(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BEDROCKOBSIDIANMode.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_615(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_616(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_617(long l, long l2) {
        int n = BEDROCKOBSIDIANMode.calcInt_230(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BEDROCKOBSIDIANMode.calcClass_205(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BEDROCKOBSIDIANMode.calcClass_205(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BEDROCKOBSIDIANMode.calcField_615(clazz3, string2, clazz2)) != null) {
                    BEDROCKOBSIDIANMode.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BEDROCKOBSIDIANMode.calcField_616(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BEDROCKOBSIDIANMode.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BEDROCKOBSIDIANMode.calcClass_205(1287035512480100L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_615(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_616(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_617(long l, long l2) {
        int n = BEDROCKOBSIDIANMode.calcInt_230(l, l2);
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
                clazz3 = BEDROCKOBSIDIANMode.calcClass_205(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BEDROCKOBSIDIANMode.calcClass_205(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BEDROCKOBSIDIANMode.calcMethod_615(clazz, string, clazz2, n2, classArray2)) != null) {
                        BEDROCKOBSIDIANMode.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BEDROCKOBSIDIANMode.calcClass_205(1287035512480100L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BEDROCKOBSIDIANMode.calcMethod_616(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BEDROCKOBSIDIANMode.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BEDROCKOBSIDIANMode.calcClass_205(1287035512480100L, 0L);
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

    private static MethodHandle calcMethodHandle_205(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e0' || c == '\u00a3' || c == 'l' || c == '\u00f4') {
                field = BEDROCKOBSIDIANMode.calcField_617(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'l' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BEDROCKOBSIDIANMode.calcMethod_617(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_252(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BEDROCKOBSIDIANMode.calcMethodHandle_205(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_263(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BEDROCKOBSIDIANMode.class, "calcObject_252", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

