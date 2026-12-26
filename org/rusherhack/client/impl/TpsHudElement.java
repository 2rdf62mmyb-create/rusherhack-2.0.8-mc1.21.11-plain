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
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.LinkedListUtil;
import org.rusherhack.client.impl.Mode26_2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TpsHudElement
extends TextHudElement {
    private final EnumSetting<Mode26_2> enumSetting;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getLabel() {
        long l = longValue ^ 0x57DBE23733D5L;
        if (((Mode26_2)((Object)this.enumSetting.getValue())).equals((Object)Mode26_2.TICKS)) {
            long cfr_ignored_0 = 0x353D527C84947F6AL ^ l;
            return "TPS";
        }
        long cfr_ignored_1 = 0x3E71563672463B81L ^ l;
        return "Tick-Length";
    }

    @Override
    public String getText() {
        long l = longValue ^ 0x1521E8871C40L;
        TpsHudElement tpsHudElement = this;
        float f = LinkedListUtil.CONST_2329.getTPS((Boolean)tpsHudElement.booleanSetting.getValue());
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        int n = ((Mode26_2)((Object)tpsHudElement.enumSetting.getValue())).equals((Object)Mode26_2.TICKS);
        if (stringArray == null) {
            if (n != 0) {
                long cfr_ignored_1 = 0x587B6A90B443CC1L ^ l;
                Object[] objectArray = new Object[5 >> 2];
                objectArray[3 >> 2] = Float.valueOf(f);
                return String.format("%.2f", objectArray);
            }
            float f2 = f - 0.0f;
            n = f2 == 0.0f ? 0 : (f2 > 0.0f ? 1 : -1);
        }
        if (n > 0) {
            long cfr_ignored_2 = 0x3599812685C938BCL ^ l;
            Object[] objectArray = new Object[2 ^ 3];
            objectArray[3 >> 2] = Float.valueOf(1000.0f / f);
            return String.format("%.2fms", objectArray);
        }
        long cfr_ignored_3 = 0x5232C92607B45AC6L ^ l;
        return "null";
    }

    public TpsHudElement() {
        long l = longValue ^ 0x1597E499673EL;
        TpsHudElement tpsHudElement = this;
        long cfr_ignored_0 = 0x75C849F3DFD991FL ^ l;
        long cfr_ignored_1 = 0x7DD533035D70598CL ^ l;
        super("TPS");
        TpsHudElement tpsHudElement2 = this;
        long cfr_ignored_2 = 0x64A8792F8FBAD6C4L ^ l;
        this.enumSetting = new EnumSetting<Mode26_2>("Mode", Mode26_2.TICKS);
        TpsHudElement tpsHudElement3 = this;
        long cfr_ignored_3 = 0x7121DE0013FF6C85L ^ l;
        tpsHudElement2.booleanSetting = new BooleanSetting("Clamped", (2 & 5) != 0);
        tpsHudElement.setDescription(PlayerMessage.calcString_112("\u0015\u0000$H/\u001d,\n$\u001aa\u0007'H5\u0001\"\u00032H5\u0000$H2\r3\u001e$\u001aa\u00012H1\u001a.\u000b$\u001b2\u0001/\u000fa\u0018$\u001aa\u001b$\u000b.\u0006%"));
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.enumSetting;
        settingArray[5 >> 2] = this.booleanSetting;
        tpsHudElement.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                TpsHudElement.longValue = VectorUtil.calcUtil3_2(-817329665762546073L, 8264400005647062552L, MethodHandles.lookup().lookupClass()).calcLong_10(100152296521747L);
                TpsHudElement.listOfObject = new Object[39];
                TpsHudElement.listOfString_2 = new String[39];
                TpsHudElement.doVoid_955();
                TpsHudElement.map = new HashMap<K, V>(13);
                var0 = TpsHudElement.longValue ^ 47077289135241L;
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
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "N\u00bf\u0094f\u00ca\u001f\u00ee\u000e\u0012\u0003\u00a5w\u0000\u001a\u00fc\u00d6\u0010\u00abjZ\u0004\u00c2dv\u0004\u00b3\u00c3T\"\u00b8Cq\u00d1\u0010C\u001d\u00d0\u001a\u00ea\u0087\u00d9\u00b9\u00dc\u00e8\u00b3\"\n'\u00dc\u007f \u00ac\u00eb\u0005\u001eBC\u0006\u00ac\u00aa=\bdr\u00a4\u008d@\u0081.\u00e2(-\u0005\u007f\u00a7\u0086+\u00a2|\u0099\u001fq\u00ca\u0010\u00a1{\u00f5c\u00fe\u00c9\u00d7\u0099\u00a4\u00fa\u001b^Z\u0098Q\u001d\u0010.sJ\u00ba\u00110@eB\u00a7CEL\u00ac>\u00d2\u0010%\u00a7\u00ec\u00dczT\u0089+&\u0006\u0014\u00eb\tw%\u008c";
                var8_6 = "N\u00bf\u0094f\u00ca\u001f\u00ee\u000e\u0012\u0003\u00a5w\u0000\u001a\u00fc\u00d6\u0010\u00abjZ\u0004\u00c2dv\u0004\u00b3\u00c3T\"\u00b8Cq\u00d1\u0010C\u001d\u00d0\u001a\u00ea\u0087\u00d9\u00b9\u00dc\u00e8\u00b3\"\n'\u00dc\u007f \u00ac\u00eb\u0005\u001eBC\u0006\u00ac\u00aa=\bdr\u00a4\u008d@\u0081.\u00e2(-\u0005\u007f\u00a7\u0086+\u00a2|\u0099\u001fq\u00ca\u0010\u00a1{\u00f5c\u00fe\u00c9\u00d7\u0099\u00a4\u00fa\u001b^Z\u0098Q\u001d\u0010.sJ\u00ba\u00110@eB\u00a7CEL\u00ac>\u00d2\u0010%\u00a7\u00ec\u00dczT\u0089+&\u0006\u0014\u00eb\tw%\u008c".length();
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
                    var9_3[var7_4++] = TpsHudElement.calcString_960(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "+\u00f9\u00ed\u00d4\u00a6\u009c\u0018\u00fcZ\u0013\u00887L\u00f1\u0099\u00cc\u00fcL}\u00b3Tq\u00bd[\u00f40\u0004\u00f7\u00e3\u008a\u00feN\u001b*\u00ac\u00e4e\u00c07\u00db\u00aai \u00ec.\u00d4G\u0007\u008e\u00f9}\u00e1\u00d5;6\u000f-\u00a4\u00a3\u000eY\u0093\u00aem}n\u0015\u0081\u009an\u00bb\u00e2\"\u0092/\u0085\u00c9\u00deu*\u008f\u00a7\u0013\u00d4\u0003h\u008f\u00aaf\u00b2\u00a9r\u00fa\u0086\u0015\u00cbRD\u001a\u00f2N^\u00e3\u00a2\u0010Y\u0002:a`\u0002\u00e1e\u0019ce\u00c68\u008fq%";
                    var8_6 = "+\u00f9\u00ed\u00d4\u00a6\u009c\u0018\u00fcZ\u0013\u00887L\u00f1\u0099\u00cc\u00fcL}\u00b3Tq\u00bd[\u00f40\u0004\u00f7\u00e3\u008a\u00feN\u001b*\u00ac\u00e4e\u00c07\u00db\u00aai \u00ec.\u00d4G\u0007\u008e\u00f9}\u00e1\u00d5;6\u000f-\u00a4\u00a3\u000eY\u0093\u00aem}n\u0015\u0081\u009an\u00bb\u00e2\"\u0092/\u0085\u00c9\u00deu*\u008f\u00a7\u0013\u00d4\u0003h\u008f\u00aaf\u00b2\u00a9r\u00fa\u0086\u0015\u00cbRD\u001a\u00f2N^\u00e3\u00a2\u0010Y\u0002:a`\u0002\u00e1e\u0019ce\u00c68\u008fq%".length();
                    var5_7 = 104;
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
                    var9_3[var7_4++] = TpsHudElement.calcString_960(var10_9).intern();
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
        TpsHudElement.listOfString = var9_3;
        TpsHudElement.listOfString_1 = new String[9];
        TpsHudElement.listOfString[0] = "=\u0082\u00fb\u00a7Dm-\u00af";
        TpsHudElement.listOfString[1] = "\u009c\u00da8\u00b7\u00da\u0081\u0080@";
        TpsHudElement.listOfString[2] = "pJ\u00a8\u00e1\u00c5\u00d8\u0091\u0089";
        TpsHudElement.listOfString[5] = "\u0086\u0088\u00a5\n\u0080\u0090db";
        TpsHudElement.listOfString_2[8] = "java/lang/Boolean";
        TpsHudElement.listOfString_2[12] = "java/lang/Void";
        TpsHudElement.listOfString_2[17] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_454(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_960(byte[] byArray) {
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

    private static String calcString_961(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7D0D;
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
            TpsHudElement.listOfString_1[n2] = TpsHudElement.calcString_960(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1192(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TpsHudElement.calcString_961(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1358(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1183(long l, long l2) {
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
            case 1 -> 42;
            case 2 -> 49;
            case 3 -> 34;
            case 4 -> 52;
            case 5 -> 46;
            case 6 -> 60;
            case 7 -> 53;
            case 8 -> 25;
            case 9 -> 12;
            case 10 -> 13;
            case 11 -> 48;
            case 12 -> 3;
            case 13 -> 16;
            case 14 -> 19;
            case 15 -> 33;
            case 16 -> 31;
            case 17 -> 36;
            case 18 -> 54;
            case 19 -> 20;
            case 20 -> 7;
            case 21 -> 27;
            case 22 -> 30;
            case 23 -> 15;
            case 24 -> 9;
            case 25 -> 56;
            case 26 -> 23;
            case 27 -> 29;
            case 28 -> 2;
            case 29 -> 37;
            case 30 -> 14;
            case 31 -> 47;
            case 32 -> 43;
            case 33 -> 63;
            case 34 -> 21;
            case 35 -> 8;
            case 36 -> 51;
            case 37 -> 57;
            case 38 -> 59;
            case 39 -> 45;
            case 40 -> 11;
            case 41 -> 55;
            case 42 -> 10;
            case 43 -> 62;
            case 44 -> 18;
            case 45 -> 0;
            case 46 -> 50;
            case 47 -> 44;
            case 48 -> 6;
            case 49 -> 22;
            case 50 -> 38;
            case 51 -> 40;
            case 52 -> 28;
            case 53 -> 39;
            case 54 -> 61;
            case 55 -> 1;
            case 56 -> 41;
            case 57 -> 58;
            case 58 -> 26;
            case 59 -> 24;
            case 60 -> 4;
            case 61 -> 5;
            case 62 -> 35;
            default -> 32;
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
        TpsHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_955() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O\u0018\u0006\u0014VRS\u0002\u0004HLFC\u0001OYHNE\u0004\u0015\u0014MJP\u0006O\u03a5";
        objectArray[1] = "dn\ry3Sxt\u000f%)GhwD4-Onr\u001ey(K{pD\u04e6";
        objectArray[2] = "jZ\u0012,:EjZ\u0005p6Jp\u0011\u0005n6_w`W7f";
        objectArray[3] = "]ftp\f\u0014A|v,\u0016\u0000Q\u007f==\u0011\u0013W:`;\n\u0015[ztp-\u0004F`z0\u0019";
        objectArray[4] = "9H\u0019\\z\u000f2G\b\u0013\u001b\u00019L\fI";
        objectArray[5] = "<\u0006Y/u\u0017 \u001c[so\u00030\u001f\u0010bk\u000b6\u001aJ/f\u0012:ZKun\u000e ZQcm\u00070\u0000M/W\u000e2\r[sN\f#\u0001J";
        objectArray[6] = "]>\u0016\fpcV1\u0007C\r{E6\u000e\n";
        objectArray[7] = "\u0019S\u0013;0\u0007\u0005I\u0011g*\u0013\u0015JZv.\u001b\u0013O\u0000;#\u0002\u001f\u000f\u0001a+\u001e\u0005\u000f\u001bw(\u0017\u0015U\u0007;\u0012\u001e\u0017X\u0011g\u000f\u0017\u0005R\u0015r'";
        objectArray[8] = Boolean.TYPE;
        TpsHudElement.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "ku8T{\rwo:\ba\u0019glq\u0019f\na),\u001f}\fmi8TL\u0016qj\f\u001f}\fmi8";
        objectArray[10] = "\u007fX2w_vtW#83uzU!w\u001f";
        objectArray[11] = "@\\f\u0016lf\\FdJvrLE/[rzJ@u\u0016\u007fcF\u0000g]\u007fgZ\\d\u0016vfK\u0000IMzVCKl]pg";
        objectArray[12] = Void.TYPE;
        TpsHudElement.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "\u0016\u0005x?<Z\n\u001fzc&N\u001a\u001c1r!]\u001cYyt/[\f\u0005z?\u0007i\u001c\u0016kd<J:\u0018qw'H\f\u0005~s\"J";
        objectArray[14] = "2;]m\u001e\u0010\u001b\u0002Aw\u001cL\u0001\u0016QtW]\u0006\u0005W1\n[\u001d\u0003[q\u001e\u0010:\u0012Fk\u0010P\u000eL";
        objectArray[15] = "<\bxCUt \u0012z\u001fO`0\u00111\u000eHs6Tl\bSu:\u0014xCen<\u0016z\fIR6\u000ek\u0004If";
        objectArray[16] = "\u000f\u0014(.\u001eZ\u0004\u001b9avZ\n\u0014*";
        objectArray[17] = Float.TYPE;
        TpsHudElement.listOfString_2[17] = "java/lang/Float";
        objectArray[18] = "JX=JVxVB?\u0016LlFAt\u0007Hd@D.JM`UFt\u025b";
        objectArray[19] = "yzb?B\u0014e``cX\u0000uc+r\\\bsfq?Y\ffd+\u04cf";
        objectArray[20] = "O\rfYG-:-mVVbG5~Q_+/";
        objectArray[21] = ",\u001dqjMfY=ze\\)83qnXsL";
        objectArray[22] = "R\u000f\u0005\u001aC\u000e\u0005\u001a\u0017_>\u001fQ\u0000\u0005\by\u000f8\u000f\u0014\u0017A\u001aY\u001eE\u0017TaR\u000f\u0005\u001aC\u000e\u0005\u001a\u0017_>";
        objectArray[23] = "\t~}m}wR\u007f|\u001f\u001c\nxRC\u001fz$Vc%#!%W";
        objectArray[24] = "Wc=k!\u0018\u0007h%\u007f]\fna&x3\u0018\u0003??s%fW8,|#\u000b\t!'j]";
        objectArray[25] = "\u0016:`\u0002\u0019\u0006B=aP%\u0016\u0017\u007fD5~yD;)\u0010\u001c\u0006\u0004xz]%\u0012\u0016qg\u0016D\u0003Gqrm";
        objectArray[26] = "\u001d1\u0010Dp\u0001\u001cx\r\u0004\u0010_J56\u0016tMJISAaLW$Q\u0019iV'";
        objectArray[27] = "d\u001cx\u0016`*f\u001dlK\u0005y_B1@~55\u0000pJ|UcNg]e?!\u000fm_\u0005";
        objectArray[28] = "\u0006@J\u0017l\u0012R\u001a\u000fRV\u0007P\u0015\n\u0004\u0011\u00179OOX+@F\u000f\f\u000bfy\u0006@J\u0017l\u0012R\u001a\u000fRV";
        objectArray[29] = ")m5l8\u001d|,)pW\u001e{h\u001ba,\u000elu/p6\u0002p\u0014k<1\u001ev~)};\u001c\u0016$,e%\u0006{-<s<e";
        objectArray[30] = "p'%mW\bs7$8(BLd)bS\u000e&&hhQnph\u007f\u007fH\u00042)u}(";
        objectArray[31] = "4^\u001c'?_o_\u001dUo\u001asX\u001d.\u0002X0@\u0005%oZhH\u001fU<[?L@*|\u0018l\u0001y";
        objectArray[32] = "KM*'8n\u001f\u0017ob\u0002o\u0013\u001bs4kc*\u0015s$o\u0005JD&$;z\n\u0007ui\u0002";
        objectArray[33] = ">_?D|NjX>\u0016@\u045aR\n~S/\r-^yR}";
        objectArray[34] = "We0T$-\u0007n(@X\u000bn`$Jb>\u0000$0R:";
        objectArray[35] = "$k\u0001cb-+-Aw\u001f\u03b0H8[dm\u007fu+\u0000rtO";
        objectArray[36] = "\f\u0010-\u00059TE\u0002%\u0019KGP\u001f+\u00197PG+'\u001e7\\[\u001f1bzACL,\fr\u0002\\\nJR0TO\u0013'[ BVp";
        objectArray[37] = "c:{\"b331c6\u001e\u03f6Zh~ax5!ai\"|";
        Object[] objectArray2 = objectArray;
        objectArray[38] = "eL\\\\NJ'\rV^.N>\u0006_NR eL\\\\NJ'\rV^.Nf\u001aEHL\u0019c\u0010\u0000'\u0012\u0010?\u0007ZMPQ5\u0005:";
    }

    private static Class calcClass_855(long l, long l2) {
        Class<?> clazz = null;
        int n = TpsHudElement.calcInt_1183(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            TpsHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2565(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2566(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2567(long l, long l2) {
        int n = TpsHudElement.calcInt_1183(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = TpsHudElement.calcClass_855(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TpsHudElement.calcClass_855(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TpsHudElement.calcField_2565(clazz3, string2, clazz2)) != null) {
                    TpsHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TpsHudElement.calcField_2566(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TpsHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TpsHudElement.calcClass_855(324336056692847L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2565(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2566(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2567(long l, long l2) {
        int n = TpsHudElement.calcInt_1183(l, l2);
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
                clazz3 = TpsHudElement.calcClass_855(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TpsHudElement.calcClass_855(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TpsHudElement.calcMethod_2565(clazz, string, clazz2, n2, classArray2)) != null) {
                        TpsHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TpsHudElement.calcClass_855(324336056692847L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TpsHudElement.calcMethod_2566(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TpsHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TpsHudElement.calcClass_855(324336056692847L, 0L);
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

    private static MethodHandle calcMethodHandle_855(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e6' || c == 'q' || c == '\u00c0' || c == '\u00cf') {
                field = TpsHudElement.calcField_2567(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e6' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = TpsHudElement.calcMethod_2567(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'e' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1193(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TpsHudElement.calcMethodHandle_855(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1359(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(TpsHudElement.class, "calcObject_1192", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TpsHudElement.class, "calcObject_1193", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

