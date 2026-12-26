/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.CharacterUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.BooleanSetting$1;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class BooleanSetting
extends Setting<Boolean> {
    public static final String[] FALSE_ALIASES;
    public static final String[] TRUE_ALIASES;
    private static boolean boolValue;
    private static final long longValue;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                block15: {
                    block14: {
                        BooleanSetting.longValue = VectorUtil.calcUtil3_2(-8178636206845022681L, 8174520924050452596L, MethodHandles.lookup().lookupClass()).calcLong_10(176581116200520L);
                        var20 = BooleanSetting.longValue ^ 93577299406664L;
                        BooleanSetting.listOfObject = new Object[41];
                        BooleanSetting.listOfString = new String[41];
                        BooleanSetting.doVoid_1188();
                        if (BooleanSetting.isEnabled_2530()) {
                            BooleanSetting.setBool_48(true);
                        }
                        var12_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var13_2 = 1; var13_2 < 8; ++var13_2) {
                            v2 = v2;
                            v2[var13_2] = (byte)(var20 << var13_2 * 8 >>> 56);
                        }
                        var12_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var11_3 = new String[10];
                        var17_4 = 0;
                        var16_5 = "\u00e4\u00fa\u00eb\u00ed\u00bb\u0000Nm\u0010\u0091q\u00ba;\u0097\u001f\u00e8\u009a\u00843\u00b7S\u00d3\u00f2\u00a7B\bE\u00e9_\u00e7\u00d7f\u00b8\u00e8\b\u00aaM\u008b\u00e2\u00a14\u00d3;\b\u0082\u00a9\u001f\u00a5L\r\u0090\u00c7\b]=\u0093\u001d\u00ba\u00c6\u00d7\u00f5\b;\u00dd+d\u00de^{\u00c8\b\u00f5\u000f\u0096+\u0081(\u00c2\u0096";
                        var18_6 = "\u00e4\u00fa\u00eb\u00ed\u00bb\u0000Nm\u0010\u0091q\u00ba;\u0097\u001f\u00e8\u009a\u00843\u00b7S\u00d3\u00f2\u00a7B\bE\u00e9_\u00e7\u00d7f\u00b8\u00e8\b\u00aaM\u008b\u00e2\u00a14\u00d3;\b\u0082\u00a9\u001f\u00a5L\r\u0090\u00c7\b]=\u0093\u001d\u00ba\u00c6\u00d7\u00f5\b;\u00dd+d\u00de^{\u00c8\b\u00f5\u000f\u0096+\u0081(\u00c2\u0096".length();
                        var15_7 = 8;
                        var14_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var14_8;
                            v4 = var16_5.substring(v3, v3 + var15_7);
                            v5 = -1;
                            break block14;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = BooleanSetting.calcString_1224(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            var16_5 = "1\u00f5\u00b4Z\"W<\u0092\b?\u00f2\u00b8\u00d99\u0010 \u00ed";
                            var18_6 = "1\u00f5\u00b4Z\"W<\u0092\b?\u00f2\u00b8\u00d99\u0010 \u00ed".length();
                            var15_7 = 8;
                            var14_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var14_8;
                                v4 = var16_5.substring(v6, v6 + var15_7);
                                v5 = 0;
                                break block14;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var11_3[var17_4++] = BooleanSetting.calcString_1224(var19_9).intern();
                            if ((var14_8 += var15_7) < var18_6) {
                                var15_7 = var16_5.charAt(var14_8);
                                ** continue;
                            }
                            break block15;
                            break;
                        }
                    }
                    var19_9 = var12_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                var5_14 = "[\u0085YpF\u00fe\u001cY\u00cdTM\u00a6\u00a3\u009a\u00f31";
                var6_15 = "[\u0085YpF\u00fe\u001cY\u00cdTM\u00a6\u00a3\u009a\u00f31".length();
                var3_16 = 0;
                while (true) {
                    break block16;
                    break;
                }
lbl74:
                // 1 sources

                while (true) {
                    var0_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var3_16 < var6_15) ** continue;
                    break block17;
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
        v11[3 ^ 3] = EnchantReference.calcString_21(var11_3[6]);
        v11[2 ^ 3] = CharacterUtil.calcString_379(var11_3[9]);
        v11[2] = EnchantReference.calcString_21(var11_3[0]);
        v11[3] = CharacterUtil.calcString_379(var11_3[2]);
        v11[4] = "1";
        v11[5] = CharacterUtil.calcString_379(var11_3[4]);
        BooleanSetting.TRUE_ALIASES = v11;
        v12 = new String[(int)var0_12[0]];
        v12[3 ^ 3] = EnchantReference.calcString_21(var11_3[8]);
        v12[4 ^ 5] = CharacterUtil.calcString_379(var11_3[3]);
        v12[2] = EnchantReference.calcString_21(var11_3[5]);
        v12[3] = CharacterUtil.calcString_379(var11_3[1]);
        v12[4] = "0";
        v12[5] = CharacterUtil.calcString_379(var11_3[7]);
        BooleanSetting.FALSE_ALIASES = v12;
        BooleanSetting.FALSE_ALIASES[0] = "false";
        BooleanSetting.FALSE_ALIASES[1] = "off";
        BooleanSetting.FALSE_ALIASES[2] = "disable";
        BooleanSetting.FALSE_ALIASES[3] = "disabled";
        BooleanSetting.FALSE_ALIASES[4] = "0";
        BooleanSetting.FALSE_ALIASES[5] = "no";
        BooleanSetting.TRUE_ALIASES[0] = "true";
        BooleanSetting.TRUE_ALIASES[1] = "on";
        BooleanSetting.TRUE_ALIASES[2] = "enable";
        BooleanSetting.TRUE_ALIASES[3] = "enabled";
        BooleanSetting.TRUE_ALIASES[4] = "1";
        BooleanSetting.TRUE_ALIASES[5] = "yes";
        BooleanSetting.listOfString[2] = "java/lang/Void";
        BooleanSetting.listOfString[4] = "java/lang/Boolean";
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        int n;
        block4: {
            block5: {
                boolean bl;
                block2: {
                    block3: {
                        long l = longValue ^ 0x542F21403576L;
                        boolean bl2 = BooleanSetting.getBool_12();
                        BooleanSetting booleanSetting = booleanSetting2;
                        BooleanSetting booleanSetting2 = object;
                        object = booleanSetting;
                        bl = booleanSetting2.isJsonPrimitive();
                        if (!bl2) break block2;
                        if (!bl) break block3;
                        n = booleanSetting2.getAsJsonPrimitive().isBoolean();
                        if (!bl2) break block4;
                        if (n != 0) break block5;
                    }
                    bl = false;
                }
                return bl;
            }
            ((Setting)object).setValue(booleanSetting2.getAsBoolean());
            n = 2 ^ 3;
        }
        return n != 0;
    }

    public BooleanSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        BooleanSetting booleanSetting = this;
        return (BooleanSetting)super.setHidden(bl2);
    }

    @Override
    public JsonElement serializeValue() {
        long l = longValue ^ 0x776EDD0A1B09L;
        return new JsonPrimitive((Boolean)this.getValue());
    }

    public BooleanSetting onChange(Runnable object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.onChange((Runnable)object2);
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        BooleanSetting booleanSetting = iFeature;
        IFeature iFeature = iHideable;
        IHideable iHideable2 = iHideable = booleanSetting;
        return new BooleanSetting$1((BooleanSetting)iHideable2, (AbstractCommand)iFeature, (BooleanSetting)iHideable2);
    }

    public BooleanSetting setVisibility(BooleanSupplier object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public BooleanSetting setDescription(String object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.setDescription((String)object2);
    }

    public BooleanSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        BooleanSetting booleanSetting = this;
        return (BooleanSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public String getDisplayValue() {
        long l = longValue ^ 0x579EE64348BCL;
        return ((Boolean)this.getValue()).toString();
    }

    public BooleanSetting onChange(Consumer<Boolean> object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.onChange(object2);
    }

    public BooleanSetting(String string, String string2, Boolean setting) {
        BooleanSetting booleanSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = booleanSetting;
        setting(string, string2, setting2);
    }

    public BooleanSetting(String string, Boolean setting) {
        BooleanSetting booleanSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = booleanSetting;
        setting(string, setting2);
    }

    @Override
    public Boolean parseValue(String string, boolean bl) {
        int n;
        int n2;
        boolean bl2;
        int n3;
        String[] stringArray;
        BooleanSetting booleanSetting;
        block9: {
            long l = longValue ^ 0x4AA179D588B8L;
            booleanSetting = this;
            stringArray = TRUE_ALIASES;
            n3 = TRUE_ALIASES.length;
            bl2 = BooleanSetting.getBool_12();
            n = n2 = 2 & 5;
            while (n < n3) {
                n = stringArray[n2].equalsIgnoreCase(string) ? 1 : 0;
                if (bl2) {
                    if (!bl2) continue;
                    if (n != 0) {
                        boolean bl3 = bl;
                        if (bl2) {
                            if (bl3) {
                                booleanSetting.setValue((2 ^ 3) != 0);
                            }
                            bl3 = true;
                        }
                        return bl3;
                    }
                    n = ++n2;
                    continue;
                }
                break block9;
            }
            stringArray = FALSE_ALIASES;
            n3 = FALSE_ALIASES.length;
            n = 3 >> 2;
        }
        int n4 = n2 = n;
        while (n4 < n3) {
            n4 = stringArray[n2].equalsIgnoreCase(string) ? 1 : 0;
            if (!bl2) continue;
            if (n4 != 0) {
                boolean bl4 = bl;
                if (bl2) {
                    if (bl4) {
                        booleanSetting.setValue(3 >> 2);
                    }
                    bl4 = false;
                }
                return bl4;
            }
            n4 = ++n2;
        }
        return null;
    }

    public static void setBool_48(boolean bl) {
        boolValue = bl;
    }

    public static boolean isEnabled_2530() {
        return boolValue;
    }

    public static boolean getBool_12() {
        boolean bl = BooleanSetting.isEnabled_2530();
        return !bl;
    }

    private static IdentifierException calcclass_151_573(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_1224(byte[] byArray) {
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

    private static int calcInt_1479(long l, long l2) {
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
            case 0 -> 4;
            case 1 -> 9;
            case 2 -> 44;
            case 3 -> 55;
            case 4 -> 37;
            case 5 -> 49;
            case 6 -> 56;
            case 7 -> 17;
            case 8 -> 8;
            case 9 -> 27;
            case 10 -> 12;
            case 11 -> 29;
            case 12 -> 51;
            case 13 -> 63;
            case 14 -> 10;
            case 15 -> 31;
            case 16 -> 54;
            case 17 -> 5;
            case 18 -> 2;
            case 19 -> 41;
            case 20 -> 40;
            case 21 -> 11;
            case 22 -> 61;
            case 23 -> 28;
            case 24 -> 6;
            case 25 -> 46;
            case 26 -> 45;
            case 27 -> 53;
            case 28 -> 43;
            case 29 -> 15;
            case 30 -> 16;
            case 31 -> 7;
            case 32 -> 36;
            case 33 -> 62;
            case 34 -> 24;
            case 35 -> 59;
            case 36 -> 19;
            case 37 -> 0;
            case 38 -> 22;
            case 39 -> 32;
            case 40 -> 35;
            case 41 -> 60;
            case 42 -> 1;
            case 43 -> 20;
            case 44 -> 18;
            case 45 -> 38;
            case 46 -> 50;
            case 47 -> 48;
            case 48 -> 14;
            case 49 -> 34;
            case 50 -> 21;
            case 51 -> 23;
            case 52 -> 26;
            case 53 -> 3;
            case 54 -> 39;
            case 55 -> 33;
            case 56 -> 25;
            case 57 -> 57;
            case 58 -> 58;
            case 59 -> 13;
            case 60 -> 52;
            case 61 -> 47;
            case 62 -> 30;
            default -> 42;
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
        BooleanSetting.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1188() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "$\u007f#\ff.8e!P|:(fjA{).#7G`/\"c#\fG>?y-Ls";
        objectArray[1] = "F]^\u0010]BMRO_<LFYK\u0005";
        objectArray[2] = Void.TYPE;
        BooleanSetting.listOfString[2] = "java/lang/Void";
        objectArray[3] = "{_(m\\bpP9\"0a~R;m\u001c";
        objectArray[4] = Boolean.TYPE;
        BooleanSetting.listOfString[4] = "java/lang/Boolean";
        objectArray[5] = "\u0013C\u0011\u0016YG\u000fY\u0013JCS\u001fZX[D@\u0019\u001f\u0005]_F\u0015_\u0011\u0016i]\u0013]\u0013YEa\u0019E\u0002QEU";
        objectArray[6] = "0\u00149IV\f0\u0014.\u0015Z\u0003*_.\u000bZ\u0016-.|R\n";
        objectArray[7] = "7+:\u0013\u000fP<$+\\rH/#\"\u0015";
        objectArray[8] = "\u0017y\u007f\u0006\u0018JbYt\t\t\u0005\u001fAg\u000e\u0000Lw";
        objectArray[9] = "}+\u0013#\u001e$\b\u000b\u0018,\u000fku\u0013\u000b+\u0006\"\u001d";
        objectArray[10] = "&K$lkm*C%'\"e6K'lFq*J\u00190eo,P 4i";
        objectArray[11] = "\u000b:l{K\u0018\u00072m0\u0002\u0010\u001b:o{f\u0004\u0007;D9I\u001a\r;u";
        objectArray[12] = "u[xM\u007f\u001fkSb\u00027\u001fqYzE>\u00041xaC=\u000f~T]Y!\u001asSk^";
        objectArray[13] = "}A1g);a[3;3/qXx*7'w]\"g2#b_x\u0135";
        objectArray[14] = "\u0016?W#I\u000e\n%U\u007fS\u001a\u001a&\u001enW\u0012\u001c#D#Z\u000b\u0010cVhZ\u000f\f?U#X\u0014\u0014 Qc_U\u0018?W#~\u0015\u001a%QcO)\u001c+U\u007f^\u0015\u001a(";
        objectArray[15] = "E\\\u0003YC'[T\u0019\u0016\u000b'A^\u0001Q\u0002<\u0001~\u001aV\u001e'BX\u0007";
        objectArray[16] = "\u001bdVQl\u001e\u0010kG\u001e\u0010\u0007\u001fkAR.\u0017";
        objectArray[17] = ":\u007f_h7qn6\u001b\u007fOxlz~y(~ej~t5bhbDk\"\u0003:m\u001fp\u007fzl<\u0019eO8x|Ta=l18C\u0019";
        objectArray[18] = "\u0003K\\`\\$VER~&5Ga\u0004fB9UMc:MnU\u001b\u001al\u001ch@+";
        objectArray[19] = "S/\u001c2uO\u0007fX%\r\u0348hm\ryd\r\u0011;\\\u007fq=Q5\n(n\u0002\u0014hY3\r";
        objectArray[20] = "/hdKn{l88{%*b\\2\u001f#*\u001ep?F/8e3!\u0015^~}n0\u0018a; =+{";
        objectArray[21] = "Vn\u0011\u0003G:\u0002'U\u0014?0\u0004m\u0010\u001fa!\tj\u0006r\u0002tUp\u000bNM3\u0017qkITr\u0004'\u0012\u001f\u0005t\u0011\u0017Q\u001fSp\u001f)\t\u001cM*m";
        objectArray[22] = "TB\u0003e\u001c \u0017\u0012_UCq\u0019vU1QqeZXh]c\u001e\u0019F;,";
        objectArray[23] = ">:{q\u0017\u001ef9e+e^m3j$\"N\u0004l|s\f\u0010}:-u\u0019 >:{q\u0017\u001ef9e+e";
        objectArray[24] = "L1\u0012M/i\u0018xVZWrwt\t\u0001=x\u001c&\u001a@k\u001bK)UV4p\u0019:\u0014\u0000W";
        objectArray[25] = "qNo\u001d\u0003Y)MqGq\u001b,x\u007f_\u0010\u0001$#>\u0019I\u0000+\u001fq^\u000b\u0001K";
        objectArray[26] = "\bz)i\u0016\u001cG=khvML;xj\raZ vt\u001bk\\=|\u000eK\u001c\r!q2\u0004[O \u00115\u001d\u001a\\vhcL\u001cIF";
        objectArray[27] = "X+x^<^\u0005z|_\u0007\u000e\u0013Q\u007fSa7\u0012raU{\u000e\u0016~\u0004\u000flU\u0001#}Y=S\u0014\u0013";
        objectArray[28] = "\t\u0017\u0016\u00032HTF\u0012\u0002\t\u0016TS#\u0012K\u0002^I2\u0013h\u001cXS\u000b\u0017dy\u0006OU\bs\tSA[\u0016\t";
        objectArray[29] = ":\n^{G\u001anC\u001al?\t\u0001HO0VXx\u001e\u001e6Ch";
        objectArray[30] = "\u000e6\u001cc \u0000Z\u007fXtX.o\u0012+E\u00116t\u0006=_\u0003r\u000b~\u0003,5\u0013\u0004(\u001fp";
        objectArray[31] = "IZ]v,;\u001d\u0013\u0019aT2\u001f_yf/(\u0018BCf(8r\u0013Uh&/MXUv4IIZ]v,;\u001d\u0013\u0019aT";
        objectArray[32] = "16^9\fbe\u007f\u001a.t^C\u000b\u007f\u0005#YN\u000em\u00139K\nq\u0015-J}k~C1\u0016";
        objectArray[33] = "\u0010^Q\u000bBLD\u0017\u0015\u001c:YMlK\u0013\\QF'A\u001a\u0003[@\u0019I\u0000\u0002W+\u001cR\u0000KFYH\u001bD\\>";
        objectArray[34] = "\u001d\u0014Z+\\\u0002@E^*g\\@Po:-TJHK(\u00013\u0016G\u001c(WJ@\u0016\u001a=g";
        objectArray[35] = "h-/Kt\u000f<dk\\\f\u02c1So>\u0000eM*9o\u0006p}";
        objectArray[36] = "\u0012.G6\u0000F\u001a-\u0011%8\u0151#,Dp_\u0018\u001fc\u00032^x\u001e-@/XDQj\u0002.8";
        objectArray[37] = "iW%\u0003\u0002+=\u001ea\u0014z>4e?\u001b\u001c6?.5H\u001f\"?I;\u001f\u0016iR\u0015&\b\u000b! AoL\u001cY";
        objectArray[38] = "m=\t'Gv9tM0?\u007f;8?;Do,%\u000b*^c0DNj\u0007c6x\u0001-EbV\u007f\n,N|$+ChY\u0004";
        objectArray[39] = "1E:j\u0004\u0007e\f~}|\u000eg@\u0000z\u0010\u0019gZ@ \u0017Oc\f9vFIv<{b\u0006\u0004rN/+B\u0013\n";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "Y\u0017\u001baL\u007f\u0010\u0019F<t-h[G;\u0013aT\u0014\u0000y\u0012\u0001UZCd\u0014=\u001a\u001d\u0001et";
    }

    private static Class calcClass_1069(long l, long l2) {
        Class<?> clazz = null;
        int n = BooleanSetting.calcInt_1479(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BooleanSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3207(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3208(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3209(long l, long l2) {
        int n = BooleanSetting.calcInt_1479(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = BooleanSetting.calcClass_1069(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BooleanSetting.calcClass_1069(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BooleanSetting.calcField_3207(clazz3, string2, clazz2)) != null) {
                    BooleanSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BooleanSetting.calcField_3208(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BooleanSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BooleanSetting.calcClass_1069(100397489035371L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3207(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3208(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3209(long l, long l2) {
        int n = BooleanSetting.calcInt_1479(l, l2);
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
                clazz3 = BooleanSetting.calcClass_1069(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BooleanSetting.calcClass_1069(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BooleanSetting.calcMethod_3207(clazz, string, clazz2, n2, classArray2)) != null) {
                        BooleanSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BooleanSetting.calcClass_1069(100397489035371L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BooleanSetting.calcMethod_3208(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BooleanSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BooleanSetting.calcClass_1069(100397489035371L, 0L);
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

    private static MethodHandle calcMethodHandle_1069(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ec' || c == 'b' || c == 'a' || c == 'Z') {
                field = BooleanSetting.calcField_3209(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ec' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'b' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'a' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BooleanSetting.calcMethod_3209(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1495(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BooleanSetting.calcMethodHandle_1069(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1701(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BooleanSetting.class, "calcObject_1495", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

