/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.argument.parser.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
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
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BooleanArg
implements IArg<Boolean> {
    public static final String[] TRUE_ALIASES;
    public static final String[] FALSE_ALIASES;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public Boolean parse(CommandProcessingSink stringArray, String string) {
        int n;
        int n2;
        int n3;
        int n4;
        long l;
        block5: {
            l = longValue ^ 0x4EFED047E69EL;
            BooleanArg booleanArg = this;
            stringArray = TRUE_ALIASES;
            n4 = TRUE_ALIASES.length;
            n3 = StringCapturerArg.getInt_106();
            n = n2 = 3 >> 2;
            while (n < n4) {
                n = stringArray[n2].equalsIgnoreCase(string) ? 1 : 0;
                if (n3 == 0) {
                    if (n3 != 0) continue;
                    if (n != 0) {
                        return (2 ^ 3) != 0;
                    }
                    n = ++n2;
                    continue;
                }
                break block5;
            }
            stringArray = FALSE_ALIASES;
            n4 = FALSE_ALIASES.length;
            n = 2 & 5;
        }
        int n5 = n2 = n;
        while (n5 < n4) {
            n5 = stringArray[n2].equalsIgnoreCase(string) ? 1 : 0;
            if (n3 != 0) continue;
            if (n5 != 0) {
                return 5 >> 3;
            }
            n5 = ++n2;
        }
        long cfr_ignored_0 = 0x484B399A524CEA61L ^ l;
        throw new ArgumentException("Invalid boolean: " + string);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        BooleanArg.longValue = VectorUtil.calcUtil3_2(-3331737754823190906L, -6256110755119639811L, MethodHandles.lookup().lookupClass()).calcLong_10(194360872914767L);
                        var20 = BooleanArg.longValue ^ 133559866168166L;
                        BooleanArg.listOfObject = new Object[30];
                        BooleanArg.listOfString_2 = new String[30];
                        BooleanArg.doVoid_1153();
                        BooleanArg.map = new HashMap<K, V>(13);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[11];
                        var16_4 = 0;
                        var15_5 = "\u00c1`\u0087:>w&A\u00f7\u00aa\u00e5 \u00106\u000f\u00f0(oN\u000f\u00b5\u00a4k$x\u001a\u0098\u00dbK\u0004\u00c3\u00d2\u00f0z\r\u00a0}\u000e\u00ef\u00a8\u001c\u00ad\u00ad\u0086\u0081=\u00f7n\u001b\u00f4\u00ca\u00ee\u00db\f`y\u0086\u0010\u0086\u00bd\u00ca\u00a8@_\u00a3\u00d7\u00ee\u00f4d\\\u00fb\u001a\u00cdw\u0010Ibr\u00cc \u001c\u00ef\u00d8\u00d1\u008b\u009e7\u00a5\u00ba\u001e\u00a6\u0018\u00acv\u009c\u00ad\u0090\u0002\u00f1\u0006U6\u00f9r9\u00c3\u00ba\u00ed\u009f\u00fch\"\u00a6\u00ea-\b\u0010.\u00c3B\\\u0014\u00ab\u00cc\u00f59\u0005T\u00e8\u00db\\[\u00ba\u0010\u0019_\u0090\\=\u00ea\u0010\u009b\u0012T\u009c\u00ac H\u00fd\u009c\u0010\u00da=\u0018\u0090\u00982\u00f1lv\u0086\u00a0\u00e6Q0J~\u0010\u00d0\u00ae\u00fe~\u00c5>c\u00e8\u00b1\u009b[\u0017\u00e6\u00a6}z";
                        var17_6 = "\u00c1`\u0087:>w&A\u00f7\u00aa\u00e5 \u00106\u000f\u00f0(oN\u000f\u00b5\u00a4k$x\u001a\u0098\u00dbK\u0004\u00c3\u00d2\u00f0z\r\u00a0}\u000e\u00ef\u00a8\u001c\u00ad\u00ad\u0086\u0081=\u00f7n\u001b\u00f4\u00ca\u00ee\u00db\f`y\u0086\u0010\u0086\u00bd\u00ca\u00a8@_\u00a3\u00d7\u00ee\u00f4d\\\u00fb\u001a\u00cdw\u0010Ibr\u00cc \u001c\u00ef\u00d8\u00d1\u008b\u009e7\u00a5\u00ba\u001e\u00a6\u0018\u00acv\u009c\u00ad\u0090\u0002\u00f1\u0006U6\u00f9r9\u00c3\u00ba\u00ed\u009f\u00fch\"\u00a6\u00ea-\b\u0010.\u00c3B\\\u0014\u00ab\u00cc\u00f59\u0005T\u00e8\u00db\\[\u00ba\u0010\u0019_\u0090\\=\u00ea\u0010\u009b\u0012T\u009c\u00ac H\u00fd\u009c\u0010\u00da=\u0018\u0090\u00982\u00f1lv\u0086\u00a0\u00e6Q0J~\u0010\u00d0\u00ae\u00fe~\u00c5>c\u00e8\u00b1\u009b[\u0017\u00e6\u00a6}z".length();
                        var14_7 = 16;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = BooleanArg.calcString_1187(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u0011g\u0007z\u00f1\u00f0\u00e5}\u0080\u00a3-\u0084\u0001\u00a1\u00d7A\u0010f.\u00bd\u0013\u009b\t\u00b2\u008d\u00aa\u00f9F\u00ae\u00c9?\u00ba\u00e2";
                            var17_6 = "\u0011g\u0007z\u00f1\u00f0\u00e5}\u0080\u00a3-\u0084\u0001\u00a1\u00d7A\u0010f.\u00bd\u0013\u009b\t\u00b2\u008d\u00aa\u00f9F\u00ae\u00c9?\u00ba\u00e2".length();
                            var14_7 = 16;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = BooleanArg.calcString_1187(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                BooleanArg.listOfString = var18_3;
                BooleanArg.listOfString_1 = new String[11];
                var1_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var2_11 = 1; var2_11 < 8; ++var2_11) {
                    v9 = v9;
                    v9[var2_11] = (byte)(var20 << var2_11 * 8 >>> 56);
                }
                var1_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var0_12 = new long[2];
                var4_13 = 0;
                var5_14 = "\u00d8X\u000f\u000b\u00e9j\u00eft+'\nG\u00e8\u00b7w\u00fe";
                var6_15 = "\u00d8X\u000f\u000b\u00e9j\u00eft+'\nG\u00e8\u00b7w\u00fe".length();
                var3_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    var0_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var3_16 < var6_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var5_14.substring(var3_16, var3_16 += 8).getBytes("ISO-8859-1");
            v10 = var4_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var1_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        v11 = new String[(int)var0_12[1]];
        4353026695470408910L ^ var20;
        v11[3 & 4] = "true";
        8035720360533116889L ^ var20;
        v11[3 >> 1] = "on";
        4533307896664619073L ^ var20;
        v11[2] = "enable";
        6209605267142668086L ^ var20;
        v11[3] = "enabled";
        v11[4] = "1";
        5767406647642218556L ^ var20;
        v11[5] = "yes";
        BooleanArg.TRUE_ALIASES = v11;
        v12 = new String[(int)var0_12[0]];
        3702631842373011631L ^ var20;
        v12[3 ^ 3] = "false";
        7075587383642588902L ^ var20;
        v12[2 ^ 3] = "off";
        2784729527230973320L ^ var20;
        v12[2] = "disable";
        2274142792608718346L ^ var20;
        v12[3] = "disabled";
        v12[4] = "0";
        7870183695547214547L ^ var20;
        v12[5] = "no";
        BooleanArg.FALSE_ALIASES = v12;
        BooleanArg.TRUE_ALIASES[0] = "true";
        BooleanArg.TRUE_ALIASES[1] = "on";
        BooleanArg.TRUE_ALIASES[2] = "enable";
        BooleanArg.TRUE_ALIASES[3] = "enabled";
        BooleanArg.TRUE_ALIASES[4] = "1";
        BooleanArg.TRUE_ALIASES[5] = "yes";
        BooleanArg.FALSE_ALIASES[0] = "false";
        BooleanArg.FALSE_ALIASES[1] = "off";
        BooleanArg.FALSE_ALIASES[2] = "disable";
        BooleanArg.FALSE_ALIASES[3] = "disabled";
        BooleanArg.FALSE_ALIASES[4] = "0";
        BooleanArg.FALSE_ALIASES[5] = "no";
        BooleanArg.listOfString[8] = "\u00e63#\u00fa>%\u00d7U";
        BooleanArg.listOfString[10] = "\u00dc\u00bd6\u00fa\u00b0j{\u0091";
        BooleanArg.listOfString_2[8] = "java/lang/Boolean";
        BooleanArg.listOfString_2[12] = "java/lang/Integer";
        BooleanArg.listOfString_2[13] = "java/lang/Void";
    }

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData stringArray, String string) {
        block6: {
            int n;
            String string2;
            int n2;
            int n3;
            int n4;
            block5: {
                long l = longValue ^ 0x28D84B0F6F5AL;
                BooleanArg booleanArg = this;
                object = new ArrayList();
                stringArray = TRUE_ALIASES;
                n4 = TRUE_ALIASES.length;
                n3 = StringCapturerArg.getInt_106();
                int n5 = n2 = 2 & 5;
                while (n5 < n4) {
                    string2 = stringArray[n2];
                    n = string2.toLowerCase().startsWith(string.toLowerCase()) ? 1 : 0;
                    if (n3 == 0) {
                        if (n3 != 0) continue;
                        if (n != 0) {
                            object.add(string2);
                            if (n3 == 0) break;
                        }
                        n5 = ++n2;
                        continue;
                    }
                    break block5;
                }
                stringArray = FALSE_ALIASES;
                n4 = FALSE_ALIASES.length;
                n = 3 ^ 3;
            }
            int n6 = n2 = n;
            while (n6 < n4) {
                string2 = stringArray[n2];
                n6 = string2.toLowerCase().startsWith(string.toLowerCase()) ? 1 : 0;
                if (n3 != 0) continue;
                if (n6 != 0) {
                    Object object2 = object;
                    object2.add(string2);
                    return object2;
                }
                n6 = ++n2;
            }
            if (Setting.isEnabled_2550()) break block6;
            StringCapturerArg.setInt_39(++n3);
        }
        return object;
    }

    private static IdentifierException calcclass_151_551(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1187(byte[] byArray) {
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

    private static String calcString_1188(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x48F6;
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
            BooleanArg.listOfString_1[n2] = BooleanArg.calcString_1187(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1449(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BooleanArg.calcString_1188(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1655(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1444(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 63;
            case 2 -> 19;
            case 3 -> 35;
            case 4 -> 32;
            case 5 -> 51;
            case 6 -> 25;
            case 7 -> 52;
            case 8 -> 31;
            case 9 -> 4;
            case 10 -> 49;
            case 11 -> 47;
            case 12 -> 41;
            case 13 -> 3;
            case 14 -> 50;
            case 15 -> 55;
            case 16 -> 26;
            case 17 -> 58;
            case 18 -> 21;
            case 19 -> 5;
            case 20 -> 62;
            case 21 -> 16;
            case 22 -> 1;
            case 23 -> 53;
            case 24 -> 57;
            case 25 -> 28;
            case 26 -> 34;
            case 27 -> 12;
            case 28 -> 61;
            case 29 -> 48;
            case 30 -> 14;
            case 31 -> 8;
            case 32 -> 60;
            case 33 -> 46;
            case 34 -> 7;
            case 35 -> 11;
            case 36 -> 56;
            case 37 -> 22;
            case 38 -> 18;
            case 39 -> 42;
            case 40 -> 54;
            case 41 -> 29;
            case 42 -> 23;
            case 43 -> 20;
            case 44 -> 10;
            case 45 -> 24;
            case 46 -> 45;
            case 47 -> 30;
            case 48 -> 39;
            case 49 -> 40;
            case 50 -> 43;
            case 51 -> 17;
            case 52 -> 6;
            case 53 -> 15;
            case 54 -> 38;
            case 55 -> 36;
            case 56 -> 37;
            case 57 -> 59;
            case 58 -> 33;
            case 59 -> 13;
            case 60 -> 2;
            case 61 -> 27;
            case 62 -> 44;
            default -> 0;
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
        BooleanArg.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1153() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\"\u000f?\u000bZ!>\u0015=W@5.\u0016vFD=(\u0013,\u000bI$$S-QA8>S\u0011QM9\u0018\t1I[";
        objectArray[1] = "'s[6t<,|Jy\t$?{C0";
        objectArray[2] = "\u007f\u001a;D0Wc\u00009\u0018*Cs\u0003r\t.Ku\u0006(D+O`\u0004r\u0116";
        objectArray[3] = "(8C/<z4\"As&n$!\nb!}\"dGn#b&$@//} ?Id {i:Es=j5dMl>ci\bKn\"j&$es)";
        objectArray[4] = "e\u0005\u000fA \ry\u001f\r\u001d:\u0019i\u001cF\f=\noY\u000b\u0000?\u0015k\u0019\fA\"\ne\u0014\r\u001c!\u0011d\u0010F,=\u0015g\u0016\u0006\u000b\u0002\ne\u0014\r\u001c!\u0011d\u0010;\u0006<\u0013";
        objectArray[5] = "Ue\u00194g\t^j\b{\u000b\nPh\n4'";
        objectArray[6] = "U\ra\u0003^\u0018K\u0005{L<\u0004L\u0018";
        objectArray[7] = "\f\u001fqF\u0013E\u0007\u0010`\trK\f\u001bdS";
        objectArray[8] = Boolean.TYPE;
        BooleanArg.listOfString_2[8] = "java/lang/Boolean";
        objectArray[9] = "k4y\u0017\u0018hw.{K\u0002|g-0Z\u0005oahm\\\u001eim(y\u00179xp2wW\r";
        objectArray[10] = "\u001fQe\u0017O'jqn\u0018^h\u0017i}\u001fW!\u007f";
        objectArray[11] = "\u000f\u0002:|k2\u0013\u00188 q&\u0003\u001bs1v5\u0005^>=t*\u0001\u001e9|x5\u0007\u000507w3N\u0000< j\"\u0012^4?i+N#) p)\u00073<\"m2\u0012\u0015/\u0013k ";
        objectArray[12] = Integer.TYPE;
        BooleanArg.listOfString_2[12] = "java/lang/Integer";
        objectArray[13] = Void.TYPE;
        BooleanArg.listOfString_2[13] = "java/lang/Void";
        objectArray[14] = "b~\u0001x!Nb~\u0016$-Ax5\u0016:-T\u007fDDc}";
        objectArray[15] = "\u007fP2J^\u0007\np9EOHwh*BF\u0001\u001f";
        objectArray[16] = "[\u0018\u0015\u0007\\\\QE\u001cxN$\u0002\u0019\u000fA\u001cT\nG\u000bBb\u001d\u0006[I\u0006\u0012\u0015X_Jx";
        objectArray[17] = "ryZ\u00008T<zV\fJY\"v&Tv\u000b>$XV$Uq\u001a\u0018S.\n\"*LR%QN";
        objectArray[18] = "RH\u001c}\u007fQ\nZ]xA\u03ecl\t\u001f%{[\\]\u001e. 7";
        objectArray[19] = "piJ_\u0010\u0003pfBOn7\u0003Apn90\u000eDbx#\"JlE\u0019\t\u001ar>Y[\u0016";
        objectArray[20] = "7,@\u0012^j3-\u001d\u0001;%bs]\u0012|5\u000b)\u001a\u001b\u00017;}\u001b\u0010Z[7,@\u0012^j3-\u001d\u0001;";
        objectArray[21] = "\u0011XSw\u001c\"H\u0004\u001all\u0276!PP6\u000e+@\fQ2VI";
        objectArray[22] = "qX\u00017(A(\u0004H,X\u056aAP\u0002v:H \f\u0003rb*pY\u0014<gS'\u0011\u0004/X";
        objectArray[23] = "\u001ds,oHd\u0015-(l6y]3:2MUK(4,[_M5>V\u000f)[w-&\u0007w_tSh\fp\u001e\"c<\r{EN";
        objectArray[24] = "\u0001K\u0017O*\t\u0001D\u001f_T\u000bR]\r^THQ\u001c\u000b\u000b6\u001fX[\u001a3mND\u001e\bCe\u0010@\u001dv\u000fo\u0013VBG\u000bnNE'";
        objectArray[25] = "m9\u0005GCyeg\u0001D=u3@\u001d\u0001Ps\u001fm\u0001\u0013=0i{C\u0000M87\u007f@~";
        objectArray[26] = "i\u0012\u001a \nLi\u001d\u00120t_S\u0017C'\u0018\\2B\u00127M6:F\u00000\u001eWo\u0017\u0010et";
        objectArray[27] = "O\u0011\u0005B\u0007.O\u001e\rRy\b/ )i0\u001044?s\"T\u001c\u0013^Y\u001alN\u000f\u001cF";
        objectArray[28] = "uQ-\u0011m4p\u0014>\u000b\u0002\u0172OP\u007f\u000e;%?X!\n8[vT=H|+~\n9K\u0002";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "{I\u001a3b\\s\u0017\u001e0\u001cW>\u001d\u001fvgs#\b\u0005\n%\u0011=M\u001bz-O9Ne4&Hx\u0018U`'C#t";
    }

    private static Class calcClass_1034(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanArg.calcInt_1444(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanArg.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3102(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3103(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3104(long l, long l2) {
        int n = BooleanArg.calcInt_1444(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanArg.calcClass_1034(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanArg.calcClass_1034(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanArg.calcField_3102(clazz3, string2, clazz2)) != null) {
                    BooleanArg.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanArg.calcField_3103(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanArg.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanArg.calcClass_1034(519391564493263L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3102(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3103(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3104(long l, long l2) {
        int n = BooleanArg.calcInt_1444(l, l2);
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
                clazz3 = BooleanArg.calcClass_1034(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanArg.calcClass_1034(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanArg.calcMethod_3102(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanArg.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanArg.calcClass_1034(519391564493263L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanArg.calcMethod_3103(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanArg.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanArg.calcClass_1034(519391564493263L, 0L);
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

    private static MethodHandle calcMethodHandle_1034(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ef' || c == '\u00fe' || c == 'L' || c == 'e') {
                field = BooleanArg.calcField_3104(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ef' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanArg.calcMethod_3104(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'c' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1450(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanArg.calcMethodHandle_1034(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1656(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanArg.class, "calcObject_1449", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BooleanArg.class, "calcObject_1450", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

