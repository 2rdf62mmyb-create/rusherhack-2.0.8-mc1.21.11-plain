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
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.local.LocalAccess;

public final class oAqICommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    @CommandExecutor
    private String getString() {
        long l = longValue ^ 0x3DBA5A765A3CL;
        oAqICommand oAqICommand2 = iFeature2;
        Iterator<IModule> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList_2().iterator();
        String string = MobEffectInstanceUtil.getString();
        while (iterator.hasNext()) {
            IFeature iFeature;
            block4: {
                boolean bl;
                block3: {
                    IFeature iFeature2 = iterator.next();
                    bl = iFeature2.getCategory().equals(ModuleCategory.CLIENT);
                    if (string == null) break block3;
                    if (bl) continue;
                    iFeature = iFeature2;
                    if (string == null) break block4;
                    bl = iFeature instanceof IToggleable;
                }
                if (!bl) continue;
                iFeature = iFeature2;
            }
            ((IToggleable)((Object)iFeature)).setToggled(5 >> 3);
            if (string != null) continue;
        }
        long cfr_ignored_0 = 0x6812FF756CC6921AL ^ l;
        return "Toggled off all modules";
    }

    public oAqICommand() {
        long l = longValue ^ 0x64152CC00B4CL;
        oAqICommand oAqICommand2 = this;
        long cfr_ignored_0 = 0x21BB96608E63B146L ^ l;
        long cfr_ignored_1 = 0x7AA81E58BF2B715EL ^ l;
        super("panic", "Turn off all modules");
        String[] stringArray = new String[2];
        long cfr_ignored_2 = 0x3CD45DC1542520CL ^ l;
        stringArray[5 >> 3] = "alloff";
        long cfr_ignored_3 = 0x7FD0852BE40BF614L ^ l;
        stringArray[2 ^ 3] = "disable";
        oAqICommand2.addAliases(stringArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                oAqICommand.longValue = VectorUtil.calcUtil3_2(-6893327625793075666L, 3927070568029738214L, MethodHandles.lookup().lookupClass()).calcLong_10(271604745901865L);
                oAqICommand.listOfObject = new Object[32];
                oAqICommand.listOfString_2 = new String[32];
                oAqICommand.doVoid_834();
                oAqICommand.map = new HashMap<K, V>(13);
                var0 = oAqICommand.longValue ^ 83054401828628L;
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
                var6_5 = "\u00a8Z\u00d9g\u009f\u00a0\u0098\\\u00ab\u00baU\u0015\u0000\u00d2\u00ba*0&\u00cc\u009bK\u008b\u001f\u0090\u0000\u0088n\r\u00ecu\u007f/\u00d4\u009f\u0093r5\u00f7\u00d2@\u00af\u008b\u00ffe\u00d9\u0080\u00da\u00ccK\u00f7x\u00a4\u00d9\u0002\u00f4o\u009eq\u0083\u007f\u00a9\u00f7\u00c2\fQ\u0010\u00f3\u00edg\u00f6\u0089P\u0000\u0083b\u008d\u007fO*\u0012SK";
                var8_6 = "\u00a8Z\u00d9g\u009f\u00a0\u0098\\\u00ab\u00baU\u0015\u0000\u00d2\u00ba*0&\u00cc\u009bK\u008b\u001f\u0090\u0000\u0088n\r\u00ecu\u007f/\u00d4\u009f\u0093r5\u00f7\u00d2@\u00af\u008b\u00ffe\u00d9\u0080\u00da\u00ccK\u00f7x\u00a4\u00d9\u0002\u00f4o\u009eq\u0083\u007f\u00a9\u00f7\u00c2\fQ\u0010\u00f3\u00edg\u00f6\u0089P\u0000\u0083b\u008d\u007fO*\u0012SK".length();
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
                    var9_3[var7_4++] = oAqICommand.calcString_806(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00ff\u00e0aE\u00d4\u00c6\u00caO\u00c0F\u0001\u00e7\u00db\u0090K:0\u007f9[Z\u00ccxF|G\u008fQ,Jll\u00b9 \u0097\u00a7b\u00eaK\u009e\u0015H{=\u00cfn\u00e6\u0082\u00c6\u0093\u00c77w\u00dfd\u00fb\u00d5S\u00a6\u00e8Q\u0093!\u008b[";
                    var8_6 = "\u00ff\u00e0aE\u00d4\u00c6\u00caO\u00c0F\u0001\u00e7\u00db\u0090K:0\u007f9[Z\u00ccxF|G\u008fQ,Jll\u00b9 \u0097\u00a7b\u00eaK\u009e\u0015H{=\u00cfn\u00e6\u0082\u00c6\u0093\u00c77w\u00dfd\u00fb\u00d5S\u00a6\u00e8Q\u0093!\u008b[".length();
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
                    var9_3[var7_4++] = oAqICommand.calcString_806(var10_9).intern();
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
        oAqICommand.listOfString = var9_3;
        oAqICommand.listOfString_1 = new String[5];
        oAqICommand.listOfString[0] = "\u00fd\u00fd\u00fe\u0084\u00bb\u00e5\rD";
        oAqICommand.listOfString[3] = "\u00e8/t\u0082\u008a\u00aa\u00c4\u00f9";
        oAqICommand.listOfString_2[2] = "java/lang/Boolean";
        oAqICommand.listOfString_2[3] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_392(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_806(byte[] byArray) {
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

    private static String calcString_807(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4079;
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
            oAqICommand.listOfString_1[n2] = oAqICommand.calcString_806(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1024(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = oAqICommand.calcString_807(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1162(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1017(long l, long l2) {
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
            case 0 -> 7;
            case 1 -> 55;
            case 2 -> 13;
            case 3 -> 17;
            case 4 -> 12;
            case 5 -> 59;
            case 6 -> 44;
            case 7 -> 49;
            case 8 -> 23;
            case 9 -> 37;
            case 10 -> 56;
            case 11 -> 3;
            case 12 -> 29;
            case 13 -> 45;
            case 14 -> 32;
            case 15 -> 62;
            case 16 -> 2;
            case 17 -> 38;
            case 18 -> 19;
            case 19 -> 9;
            case 20 -> 40;
            case 21 -> 34;
            case 22 -> 47;
            case 23 -> 15;
            case 24 -> 8;
            case 25 -> 18;
            case 26 -> 63;
            case 27 -> 0;
            case 28 -> 6;
            case 29 -> 31;
            case 30 -> 50;
            case 31 -> 36;
            case 32 -> 21;
            case 33 -> 27;
            case 34 -> 41;
            case 35 -> 48;
            case 36 -> 42;
            case 37 -> 54;
            case 38 -> 14;
            case 39 -> 5;
            case 40 -> 60;
            case 41 -> 10;
            case 42 -> 43;
            case 43 -> 61;
            case 44 -> 30;
            case 45 -> 28;
            case 46 -> 11;
            case 47 -> 33;
            case 48 -> 53;
            case 49 -> 20;
            case 50 -> 1;
            case 51 -> 51;
            case 52 -> 25;
            case 53 -> 52;
            case 54 -> 24;
            case 55 -> 22;
            case 56 -> 26;
            case 57 -> 16;
            case 58 -> 46;
            case 59 -> 57;
            case 60 -> 58;
            case 61 -> 35;
            case 62 -> 4;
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
        oAqICommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_834() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\rZ\u001b++\u0010\u0011@\u0019w1\u0004\u0001CRf5\f\u0007F\b+8\u0015\u000b\u0006\u001a`8\u0011\u0017Z\u0019+4\n\u0006]\u0010`w(\rL\ti<&\u0003\\\u0019b6\u0017\u001b";
        objectArray[1] = "\u0013\u00000\u000bzn\u000f\u001a2W`z\u001f\u0019yFgi\u0019\\>K|~\u000e\u00146FmhR;\u0003Jo|\u0010\u00176Gd~";
        objectArray[2] = Boolean.TYPE;
        oAqICommand.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = Void.TYPE;
        oAqICommand.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "\u001e\u001a\u0001\f\u001ev\u0002\u0000\u0003P\u0004b\u0012\u0003HA\u0000j\u0014\u0006\u0012\f\u0005n\u0001\u0004H\u0098";
        objectArray[5] = "+X(\u0013g\u0013 W9\\\u001a\u000b3P0\u0015";
        objectArray[6] = "cj1r$\u001d\u007fp3.>\tosx?:\u0001iv\"r?\u0005|tx\u02dd";
        objectArray[7] = "l.1|#Pr&+3ALu;";
        objectArray[8] = "3yS.[\u000e-qIa<\u000f<jD;\u001a\t";
        objectArray[9] = "m\u0007b\u001f0xf\bsPQvm\u0003w\n";
        objectArray[10] = "9\u001f'\u0010_*%\u0005%LE>5\u0006n]A63\u00034\u0010D2&\u0001n\u0142";
        objectArray[11] = ".:\u0005\u001bV\u00072 \u0007GL\u0013\"#LVH\u001b$&\u0016\u001bE\u0002(f\u0004PE\u00064:\u0007\u001bI\u001d%=\u000eP\n;\f'\u0006@H\u0017";
        objectArray[12] = "IUF\"C}UOD~YiEL\u000fo]aCIU\"\u046e";
        objectArray[13] = "a\u001b\u0004~\u0006{}\u0001\u0006\"\u001com\u0002M3\u0018gk\u0007\u0017~\u001dc~\u0005M\u03ab";
        objectArray[14] = "fpk\u007fcVfp|#oY|;|=oL{J.d?";
        objectArray[15] = "\u0018Ti)[L\u0004NkuAX\u0014M dEP\u0012Hz)HI\u001e\b{s@U\u0004\bGsLT\"RgkZ";
        objectArray[16] = "\u0019\u0013+Q5i\u0005\t)\r/}\u0015\nb\u001c(n\u0013O/\u0010*q\u0017\u000f(Q\u0006~\u0005\u0015>\u001e$h5\u000e!\u0012&r\u0012";
        objectArray[17] = "km1W\u001c[\u001eM:X\r\u0014cU)_\u0004]\u000b";
        objectArray[18] = "\u001cbX\n,X\u0007/Hg\u000bx>\u001es;@_N>X\u000b$D\u0003.";
        objectArray[19] = "\f>\u0003m%w\u00045\u0004\u0010;v\u0002\u0010\u0002\u007f/\u007f\u0013 e); \f \u001bt+}\u001dL_ .tD7\u0018/?t~";
        objectArray[20] = " HuV\rP~F6\ti\u0270\u001bJrZ\u0003\u0016zM4M\u0007.";
        objectArray[21] = "\r\u001a(g\u001fO\u0003\u0003!|`]dVzq\nI\u0005Q<f\u000eqXW,pX\u0010_\u0011;t`";
        objectArray[22] = "\u001cdJ~\u001fz\u001be\\g!\u04b3 ;\u000by_`F~Z{]\u0006";
        objectArray[23] = "\u0006pXK(c]t\\DUh\u0000rhJ4h\u0017sZ.?z\n|_D5c\u001d\"!\u0014eo\u0003$ZSj~\u0003\u001e";
        objectArray[24] = "\u0011\u0000E-\u0011yF\u0006Uzu$BKF\u001dK>\u001f\u0003C \u001as\u0017I:";
        objectArray[25] = "\u0007\u0000\b`6\fBQ\nbP\u000bF]\rw,\r@0I%/Z^\u000b\u001e#?\r:";
        objectArray[26] = "\u001bgxTML\\v5\u0016'\u011d$2yFM\fE5?QI4\u00183/G\u001fU\u001fu8C'";
        objectArray[27] = "w/9)%e'zq8Ol*9K!3n(\"z9O`v(m$+{;8\u0000";
        objectArray[28] = "3{\n'-(d}\u001apIsd;3z9o\ry\u000e,;\u007fs$\u001eq*\u0013";
        objectArray[29] = "\"q{9\u0000Twlvlx\u014d\u0012)~-\u0000\u0011n.\u007f;\u0019/";
        objectArray[30] = "H%\u0002]\u001d\u0015\u0002/\u0007\u0007cDy%S\r\u000eU@|Q\u0003\u0006-\u0010q\u0000\u000e\u001b\u0014Is\u000e\u0006c";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "u\u0018zV\r\u0014 \u0005w\u0003u\u03a7ELyT\u0010\u0017>\u0019dYE";
    }

    private static Class calcClass_741(long l, long l2) {
        Class<?> clazz = null;
        int n = oAqICommand.calcInt_1017(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            oAqICommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2223(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2224(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2225(long l, long l2) {
        int n = oAqICommand.calcInt_1017(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = oAqICommand.calcClass_741(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = oAqICommand.calcClass_741(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = oAqICommand.calcField_2223(clazz3, string2, clazz2)) != null) {
                    oAqICommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = oAqICommand.calcField_2224(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        oAqICommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = oAqICommand.calcClass_741(691800421916339L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2223(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2224(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2225(long l, long l2) {
        int n = oAqICommand.calcInt_1017(l, l2);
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
                clazz3 = oAqICommand.calcClass_741(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = oAqICommand.calcClass_741(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = oAqICommand.calcMethod_2223(clazz, string, clazz2, n2, classArray2)) != null) {
                        oAqICommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = oAqICommand.calcClass_741(691800421916339L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = oAqICommand.calcMethod_2224(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        oAqICommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = oAqICommand.calcClass_741(691800421916339L, 0L);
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

    private static MethodHandle calcMethodHandle_741(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00da' || c == 'g' || c == '\u00ff' || c == 'b') {
                field = oAqICommand.calcField_2225(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = oAqICommand.calcMethod_2225(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1025(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = oAqICommand.calcMethodHandle_741(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1163(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(oAqICommand.class, "calcObject_1024", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(oAqICommand.class, "calcObject_1025", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

