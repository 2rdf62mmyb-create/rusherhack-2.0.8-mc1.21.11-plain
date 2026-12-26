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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IpHudElement
extends TextHudElement {
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public String getText() {
        block5: {
            block6: {
                block7: {
                    var1_1 = IpHudElement.longValue ^ 92040578533674L;
                    var3_2 = EntitylistHudElement.getStringArray_21();
                    var4_3 = this;
                    v0 = Globals.Minecraft.method_1558();
                    if (var3_2 != null) ** GOTO lbl8
                    if (v0 != null) {
                        v0 = Globals.Minecraft.method_1558();
lbl8:
                        // 2 sources

                        v1 = v0.ip;
                    } else {
                        2609127203068543966L ^ var1_1;
                        v1 = "Singleplayer";
                    }
                    v2 = this = v1;
                    if (var3_2 != null) break block5;
                    if (!v2.contains(":")) break block6;
                    v3 = ((Boolean)var4_3.booleanSetting.getValue()).booleanValue();
                    if (var3_2 != null) break block7;
                    if (v3 != 0) break block6;
                    v3 = 3 & 4;
                }
                v4 = this;
                this = v4.substring(v3, v4.lastIndexOf(":"));
            }
            v2 = this;
        }
        return v2;
    }

    public IpHudElement() {
        long l = longValue ^ 0x7E553EAEA411L;
        IpHudElement ipHudElement = this;
        long cfr_ignored_0 = 0x6B54DE66DBBFCB04L ^ l;
        long cfr_ignored_1 = 0x7C39BD27CC6FFE3FL ^ l;
        super("IP");
        IpHudElement ipHudElement2 = this;
        long cfr_ignored_2 = 0x3474EF1B4D0DEFAAL ^ l;
        ipHudElement2.booleanSetting = new BooleanSetting("Port", 3 >> 1);
        ipHudElement.setDescription(ItemReference.calcString_22("|\u001eMVa&\b\u0017L\u0012Z\u0013[\u0005\b\u0019NV\\\u001eMV[\u0013Z\u0000M\u0004"));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = this.booleanSetting;
        ipHudElement.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                IpHudElement.longValue = VectorUtil.calcUtil3_2(7735672066618969810L, -2502751313303104558L, MethodHandles.lookup().lookupClass()).calcLong_10(226080590403774L);
                IpHudElement.listOfObject = new Object[37];
                IpHudElement.listOfString_2 = new String[37];
                IpHudElement.doVoid_749();
                IpHudElement.map = new HashMap<K, V>(13);
                var0 = IpHudElement.longValue ^ 15170663258708L;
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
                var6_5 = "\u00a0\u00c0\u00e0M|\u00f0\u0017\u009b}\u00bd5n#|l\u00a18\u0097\\\u00f4?(\u00c2\u00ef\u0095]\u00f7\u00914\u00ac\u00ea\u00deT\u00e3\u00fb@\u009d\u00ae\u00a3\u0002\u0096\u00b8\u00d2\u00f0gYA\u00cb\u00ef&\u00eb\u0011\u00be\u00ee\u00b7?\n\u00dc\u00cc\u00dd8m\u0011^\u00b8\u009f\u00a5\u00bf\u00bc\u00f3)\u00fd\u007f";
                var8_6 = "\u00a0\u00c0\u00e0M|\u00f0\u0017\u009b}\u00bd5n#|l\u00a18\u0097\\\u00f4?(\u00c2\u00ef\u0095]\u00f7\u00914\u00ac\u00ea\u00deT\u00e3\u00fb@\u009d\u00ae\u00a3\u0002\u0096\u00b8\u00d2\u00f0gYA\u00cb\u00ef&\u00eb\u0011\u00be\u00ee\u00b7?\n\u00dc\u00cc\u00dd8m\u0011^\u00b8\u009f\u00a5\u00bf\u00bc\u00f3)\u00fd\u007f".length();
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
                    var9_3[var7_4++] = IpHudElement.calcString_695(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "8/7o*\u001b\u00a2\u0005\u0096\u00d4\u00c6\u0011f\u0018\u0092U\u0018\u00c8`#\u00d48$\u00f8\u008e\u00cfXG\u0095-l5\u00c8\u0004\u00d8\u0015\u00ea\u00b6l\u001f\u00b7";
                    var8_6 = "8/7o*\u001b\u00a2\u0005\u0096\u00d4\u00c6\u0011f\u0018\u0092U\u0018\u00c8`#\u00d48$\u00f8\u008e\u00cfXG\u0095-l5\u00c8\u0004\u00d8\u0015\u00ea\u00b6l\u001f\u00b7".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = IpHudElement.calcString_695(var10_9).intern();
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
        IpHudElement.listOfString = var9_3;
        IpHudElement.listOfString_1 = new String[4];
        IpHudElement.listOfString_2[1] = "java/lang/Boolean";
        IpHudElement.listOfString_2[4] = "java/lang/Void";
        IpHudElement.listOfString_2[15] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_353(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_695(byte[] byArray) {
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

    private static String calcString_696(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7EAE;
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
            IpHudElement.listOfString_1[n2] = IpHudElement.calcString_695(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_908(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IpHudElement.calcString_696(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1028(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_908(long l, long l2) {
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
            case 0 -> 37;
            case 1 -> 10;
            case 2 -> 40;
            case 3 -> 36;
            case 4 -> 49;
            case 5 -> 2;
            case 6 -> 57;
            case 7 -> 14;
            case 8 -> 7;
            case 9 -> 22;
            case 10 -> 32;
            case 11 -> 50;
            case 12 -> 44;
            case 13 -> 51;
            case 14 -> 60;
            case 15 -> 4;
            case 16 -> 46;
            case 17 -> 61;
            case 18 -> 52;
            case 19 -> 42;
            case 20 -> 31;
            case 21 -> 18;
            case 22 -> 8;
            case 23 -> 29;
            case 24 -> 41;
            case 25 -> 26;
            case 26 -> 20;
            case 27 -> 15;
            case 28 -> 9;
            case 29 -> 0;
            case 30 -> 1;
            case 31 -> 56;
            case 32 -> 3;
            case 33 -> 38;
            case 34 -> 47;
            case 35 -> 63;
            case 36 -> 59;
            case 37 -> 48;
            case 38 -> 12;
            case 39 -> 53;
            case 40 -> 43;
            case 41 -> 33;
            case 42 -> 25;
            case 43 -> 6;
            case 44 -> 39;
            case 45 -> 27;
            case 46 -> 13;
            case 47 -> 23;
            case 48 -> 24;
            case 49 -> 16;
            case 50 -> 17;
            case 51 -> 5;
            case 52 -> 35;
            case 53 -> 45;
            case 54 -> 55;
            case 55 -> 34;
            case 56 -> 54;
            case 57 -> 21;
            case 58 -> 19;
            case 59 -> 30;
            case 60 -> 62;
            case 61 -> 11;
            case 62 -> 28;
            default -> 58;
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
        IpHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_749() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "(k\u000fObV#d\u001e\u0000\u000eU-f\u001cO\"";
        objectArray[1] = Boolean.TYPE;
        IpHudElement.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "KN\u0017\u0017\u0005rWT\u0015K\u001ffGW^Z\u001bnAR\u0004\u0017\u0016wM\u0012\u0016\\\u0016sQN\u0015\u0017\u001fr@\u00128L\u0013BHY\u001d\\\u0019s";
        objectArray[3] = "HF\u001a3^hCI\u000b|#pPN\u00025";
        objectArray[4] = Void.TYPE;
        IpHudElement.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "bEw\u0000\u0015\u007f~_u\\\u000fkn\\>M\u000bchYd\u0000\u000eg}[>\u035c";
        objectArray[6] = "\u0016}\u0001l\u0001o\ng\u00030\u001b{\u001adH!\u001ch\u001c!\u0015'\u0007n\u0010a\u0001l1u\u0016c\u0003#\u001dI\u001c{\u0012+\u001d}";
        objectArray[7] = "xNO_\u001aMdTM\u0003\u0000YtW\u0006\u0012\u0004QrR\\_\tH~\u0012N\u0014\tLbNM_\u000bWzQI\u001f\f\u0016vNO_!LrQz\u0014\u000e]eYF\u0012\r";
        objectArray[8] = "7XP\u0019\u0001W+BRE\u001bC;A\u0019T\u001cP=\u0004YX\u0007K>CTV\u0007K7D\u0019C\nR=\u0004yX\u0007K>CTV\u0007K7D";
        objectArray[9] = "_\u00154\u0006'\rC\u000f6Z=\u0019S\f}K:\nUI5M4\fE\u00156\u0006\u001c>U\u0006']'\u001ds\b=N<\u001fE\u00152J9\u001d";
        objectArray[10] = "BKx7v)krd-tuqft.?dvurkbbms~+v)Jbc1xi~<";
        objectArray[11] = "%\u0005\f\"r<%\u0005\u001b~~3?N\u001b`~&8?N8-";
        objectArray[12] = "F\u0011\u001030rZ\u000b\u0012o*fJ\bY~-uLM\u0004x6s@\r\u00103\u0011b]\u0017\u001es%";
        objectArray[13] = "vv>\u00043+}y/KR%vr+\u0011";
        objectArray[14] = "\\y\u0004O<a\\y\u0013\u00130nF2\u0013\r0{ACCPa";
        objectArray[15] = Integer.TYPE;
        IpHudElement.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "`XlE(vkW}\nErkKIAwooWyA";
        objectArray[17] = "\"qR\\8;>kP\u0000\"/.h\u001b\u0011&'(mA\\##=o\u001b\u04ac";
        objectArray[18] = "\u0015nDW\u007f6`NOXny\u001dV\\_g0u";
        objectArray[19] = "\u0014(WEQ4\b2U\u0019K \u00181\u001e\bO(\u001e4DEB1\u0012tw\u0007L#\u001a6C";
        objectArray[20] = "z\u0000JTUDz\u0000]\bYK`K]\u0016Y^g:\u000fO\t";
        objectArray[21] = "|%rzz0v&juJ5-tjw\u001d`s'7\u001bp`.z3qte|b";
        objectArray[22] = "\u000f< \u001e\u0004p^e=N\u007f\u007fR'\u0013N\u001bmR[|NE!\u0001a}A\u0010n?";
        objectArray[23] = "e 3Ptkw#p 4sof%g$\u001a2$:\u001f%w6 s\u001bJt0`8\u001e;f3#H";
        objectArray[24] = "\u0017s\u0015Q\u000boVwWE`\u007fCj!F\u001boTw\u0015W\u0001cH\u0016W\u0010\u0002g\u0013|S\u0015P\u007f.,\u0016\u0015\u001d=\u0016&QN^\u0004";
        objectArray[25] = "4C\fJ@d5]\tM%chC\rHIQ<\u0002P\u001f%69C\f\u001fN<:[\u0003/";
        objectArray[26] = "1-arC{5(3j~ubm\u007fP\u0018}ffD\u007f~+0t`,\u0014/5&x\u0011\u0017hk.znO dj\u0003";
        objectArray[27] = "\u001f!JG\u0015-\u001b$\u0018_(<XpSXR&Cu(MQ'\u001dcW\u0015\u0019(Y\u001aA]H\u007f\\e\u0019\u0015G;% \u0013FKzO$\u0016\u0014SG";
        objectArray[28] = "\f\u000e4 v\u0007\u001e\rwP\"\u0011\u0005Q\"9.(\u000bQ2=HO]Gp?%KY\u000etP";
        objectArray[29] = "\t'tC^\u001d@0%\u000e9\u056a2}sXI\u001aH/yAZ";
        objectArray[30] = "%\u0005g[Wqw\u001auE:8\u0018^.ZY)rZ+\bA\u0014\"_w[\u0007~&Z%C:";
        objectArray[31] = "3$\"\u0013C\n7!p\u000b~\u000bny<\u0019\u001f\u0006r\u001f*L\u0001\u0006q.*\f\u0006\u000f\t&\u007f\u0002A\u000fd\"{KE`";
        objectArray[32] = "<Q>\u0013hxmA\u007fK\n\u03fcVKdPty?QcQw\u0003";
        objectArray[33] = "\u001db\u0000\u0012\u0015X],\u0001@i\b )K\u001a\n\u0019J-NH\u0012$\u001a(\u0012\u001bTN\u001e-@\u0003i";
        objectArray[34] = "Y@\u0010\u001a.5\u001d\u001fD\u001bM+\nOJ\u00191<\u001d{F\u001e10\u0001OPbr8\u001eGNZ(0\r\u001e+X6o\u001a\u0019\u0013Rq4Y ";
        objectArray[35] = "\rj\u0001\f\u0017I\u000e?L\u0003pJ\n[\u000f\u001a\u0011J\u00049\u000e\u0004\u0014M";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "5J5d\u001b0|]d)| \u000eAdz\u0010uh\u0016?,\u001eJc\u001d;xC,4Fmv|";
    }

    private static Class calcClass_664(long l, long l2) {
        Class<?> clazz = null;
        int n = IpHudElement.calcInt_908(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IpHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1992(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1993(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1994(long l, long l2) {
        int n = IpHudElement.calcInt_908(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IpHudElement.calcClass_664(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IpHudElement.calcClass_664(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IpHudElement.calcField_1992(clazz3, string2, clazz2)) != null) {
                    IpHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IpHudElement.calcField_1993(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IpHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IpHudElement.calcClass_664(942427395019471L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1992(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1993(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1994(long l, long l2) {
        int n = IpHudElement.calcInt_908(l, l2);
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
                clazz3 = IpHudElement.calcClass_664(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IpHudElement.calcClass_664(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IpHudElement.calcMethod_1992(clazz, string, clazz2, n2, classArray2)) != null) {
                        IpHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IpHudElement.calcClass_664(942427395019471L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IpHudElement.calcMethod_1993(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IpHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IpHudElement.calcClass_664(942427395019471L, 0L);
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

    private static MethodHandle calcMethodHandle_664(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fb' || c == '\u00f4' || c == '\u00fe' || c == '\u00cf') {
                field = IpHudElement.calcField_1994(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f4' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IpHudElement.calcMethod_1994(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_909(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IpHudElement.calcMethodHandle_664(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1029(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IpHudElement.class, "calcObject_908", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IpHudElement.class, "calcObject_909", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

