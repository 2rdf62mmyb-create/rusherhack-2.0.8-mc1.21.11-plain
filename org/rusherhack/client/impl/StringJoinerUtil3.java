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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.CipherUtil4;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.ListHudElementUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class StringJoinerUtil3
extends ListHudElementUtil {
    private final Entity Entity;
    public final /* synthetic */ EntitylistHudElement entitylistHudElement;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public StringJoinerUtil3(EntitylistHudElement entitylistHudElement, Entity object) {
        StringJoinerUtil3 stringJoinerUtil3 = stringJoinerUtil32;
        StringJoinerUtil3 stringJoinerUtil32 = object;
        object = stringJoinerUtil3;
        object.entitylistHudElement = entitylistHudElement;
        super(object.entitylistHudElement);
        object.Entity = stringJoinerUtil32;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public int getColor(int n) {
        int n2;
        StringJoinerUtil3 stringJoinerUtil3;
        long l = longValue ^ 0x486E9C56B34CL;
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        int n3 = n;
        StringJoinerUtil3 stringJoinerUtil32 = stringJoinerUtil3 = this;
        if (stringArray == null) {
            if (EntitylistHudElement.calcEnumSetting_2(stringJoinerUtil32.entitylistHudElement).getValue() == ListHudElement$ColorMode.DYNAMIC) {
                n2 = EntitylistHudElement.calcColorSetting_1(stringJoinerUtil3.entitylistHudElement).isRainbow() ? 1 : 0;
                if (stringArray != null) return n2;
                if (n2 == 0) {
                    StringJoinerUtil3 stringJoinerUtil33 = stringJoinerUtil3;
                    Colors$ColorMode colors$ColorMode = Colors$ColorMode.STATIC;
                    Entity class_12972 = stringJoinerUtil33.Entity;
                    Colors colors = RusherHackAPI.colors();
                    return colors.getEntityColor(class_12972, colors$ColorMode).getRGB();
                }
            }
            stringJoinerUtil32 = stringJoinerUtil3;
        }
        n2 = super.getColor(n3);
        return n2;
    }

    @Override
    public boolean shouldRemove() {
        long l = longValue ^ 0x46869EE4395EL;
        String[] stringArray = EntitylistHudElement.getStringArray_21();
        StringJoinerUtil3 stringJoinerUtil3 = this;
        boolean bl = this.entitylistHudElement.hashSet.contains(stringJoinerUtil3.Entity);
        if (stringArray == null) {
            if (!bl) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public double getDouble_29() {
        long l = longValue ^ 0x949BA1F3E4L;
        Minecraft class_3102 = Globals.Minecraft;
        StringJoinerUtil3 stringJoinerUtil3 = this;
        Entity class_12972 = stringJoinerUtil3.Entity;
        LocalPlayer class_7462 = class_3102.player;
        return ((Entity)class_7462).method_5739(class_12972);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public Component getText() {
        block16: {
            block22: {
                block23: {
                    block24: {
                        block25: {
                            block21: {
                                block19: {
                                    block20: {
                                        block17: {
                                            block18: {
                                                var1_3 = StringJoinerUtil3.longValue ^ 47692523085496L;
                                                var3_4 = EntitylistHudElement.getStringArray_21();
                                                var9_6 = var4_5 = this;
                                                var12_7 = var9_6.Entity;
                                                var7_8 = Component.method_43470((String)var12_7.method_5477().getString());
                                                if (!((Boolean)var9_6.entitylistHudElement.booleanSetting_6.getValue()).booleanValue()) break block16;
                                                4121687183890881163L ^ var1_3;
                                                var5_9 = new StringJoiner(", ");
                                                v0 = (Boolean)var4_5.entitylistHudElement.booleanSetting_9.getValue();
                                                if (var3_4 != null) break block17;
                                                if (!v0) break block18;
                                                var15_10 = var4_5;
                                                this = var15_10.Entity;
                                                v0 = this instanceof ItemEntity;
                                                if (var3_4 != null) break block17;
                                                if (v0) {
                                                    var18_12 = var6_11 = (ItemEntity)this;
                                                    var21_13 = var18_12.method_6983();
                                                    var5_9.add("x" + var21_13.method_7947());
                                                }
                                            }
                                            v0 = (Boolean)var4_5.entitylistHudElement.booleanSetting_7.getValue();
                                        }
                                        if (var3_4 != null) break block19;
                                        if (!v0) break block20;
                                        var24_14 = var4_5;
                                        this = var24_14.Entity;
                                        v0 = this instanceof LivingEntity;
                                        if (var3_4 != null) break block19;
                                        if (v0) {
                                            var27_15 = var6_11 = (LivingEntity)this;
                                            7191149422504792077L ^ var1_3;
                                            var5_9.add(MathUtils.round((double)((LivingEntity)var27_15).method_6032(), 3 & 4) + "HP");
                                        }
                                    }
                                    v1 = var4_5;
                                    if (var3_4 != null) break block21;
                                    v0 = (Boolean)v1.entitylistHudElement.booleanSetting_3.getValue();
                                }
                                if (v0) {
                                    var30_16 = var4_5;
                                    var33_17 = Globals.Minecraft;
                                    var37_18 = var33_17.player;
                                    var36_19 = var30_16.Entity;
                                    var5_9.add(MathUtils.round((double)var36_19.method_5739((Entity)var37_18), 5 >> 2) + "m");
                                }
                                v1 = var4_5;
                            }
                            var40_20 = v1;
                            this = var40_20.Entity;
                            v2 = this instanceof Player;
                            if (var3_4 != null) break block22;
                            if (v2 == 0) break block23;
                            var6_11 = (Player)this;
                            v2 = (int)((Boolean)var4_5.entitylistHudElement.booleanSetting_8.getValue()).booleanValue();
                            if (var3_4 != null) break block24;
                            if (v2 == 0) break block25;
                            var43_21 = Globals.Minecraft;
                            var46_22 = var43_21.player;
                            var49_23 = var4_5;
                            var52_24 = var49_23.Entity;
                            var56_25 = var52_24.method_5667();
                            var55_26 = var46_22.connection;
                            this = var55_26.method_2871(var56_25);
                            v3 /* !! */  = this;
                            if (var3_4 != null) ** GOTO lbl77
                            if (v3 /* !! */  != null) {
                                v3 /* !! */  = this;
lbl77:
                                // 2 sources

                                v4 = v3 /* !! */ .method_2959();
                            } else {
                                v4 = -1;
                            }
                            var8_27 = v4;
                            2350322648475967717L ^ var1_3;
                            var5_9.add(var8_27 + "ms");
                        }
                        v2 = (int)((Boolean)var4_5.entitylistHudElement.booleanSetting_2.getValue()).booleanValue();
                    }
                    if (var3_4 != null) break block22;
                    if (v2 == 0) break block23;
                    var60_29 = var6_11;
                    var59_30 = CipherUtil4.CONST_4152;
                    v2 = var0_1 = var59_30.calcInt_1392((Entity)var60_29);
                    if (var3_4 != null) break block22;
                    if (v2 > 0) {
                        2399526581062692112L ^ var1_3;
                        var5_9.add(var0_1 + "pops");
                    }
                }
                v2 = var5_9.length();
            }
            if (v2 > 0) {
                var6_11 = Style.EMPTY.method_10977(ChatFormatting.GRAY);
                var0_2 = Style.EMPTY.method_36139(var4_5.entitylistHudElement.colorSetting.getValueRGB());
                var8_28 = Component.method_43470((String)" ");
                var8_28.method_10852((Component)Component.method_43470((String)"[").method_27696((Style)var6_11));
                var8_28.method_10852((Component)Component.method_43470((String)String.valueOf(var5_9)).method_27696(var0_2));
                var8_28.method_10852((Component)Component.method_43470((String)"]").method_27696((Style)var6_11));
                var7_8.method_10852((Component)var8_28);
            }
        }
        return var7_8;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                StringJoinerUtil3.longValue = VectorUtil.calcUtil3_2(-8587264553774752294L, 3264822434448796037L, MethodHandles.lookup().lookupClass()).calcLong_10(11136387743183L);
                StringJoinerUtil3.listOfObject = new Object[93];
                StringJoinerUtil3.listOfString_2 = new String[93];
                StringJoinerUtil3.doVoid_703();
                StringJoinerUtil3.map = new HashMap<K, V>(13);
                var0 = StringJoinerUtil3.longValue ^ 125477737308487L;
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
                var6_5 = "\u00c8%\b\u00b1\u0092\u00bd\u00faa\r\u00f9\u0011\r\u00bf\u0089\"\u00a5\u0010Vd\u0081\u00d3\u00bb\u0098\u00a1\u001b\u0081i,4B\u00dc\\\u001c";
                var8_6 = "\u00c8%\b\u00b1\u0092\u00bd\u00faa\r\u00f9\u0011\r\u00bf\u0089\"\u00a5\u0010Vd\u0081\u00d3\u00bb\u0098\u00a1\u001b\u0081i,4B\u00dc\\\u001c".length();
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
                    var9_3[var7_4++] = StringJoinerUtil3.calcString_635(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00f1^gvz0}\u00a8KZ\u00b8\u0010\u00efl\u00cdl\u0010zo\u00d4|\t8X\u008d\u00b1\u00e6Q\u00c9\u00e7\\\u00e8\u0084";
                    var8_6 = "\u00f1^gvz0}\u00a8KZ\u00b8\u0010\u00efl\u00cdl\u0010zo\u00d4|\t8X\u008d\u00b1\u00e6Q\u00c9\u00e7\\\u00e8\u0084".length();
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
                    var9_3[var7_4++] = StringJoinerUtil3.calcString_635(var10_9).intern();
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
        StringJoinerUtil3.listOfString = var9_3;
        StringJoinerUtil3.listOfString_1 = new String[4];
        StringJoinerUtil3.listOfString[1] = "\u00bchIXxz\u00f7\u00d9";
        StringJoinerUtil3.listOfString[3] = "\u00d1,\u00fb\u00f0\u00d6\u00c0\u00ad\u00f5";
        StringJoinerUtil3.listOfString_2[7] = "java/lang/Float";
        StringJoinerUtil3.listOfString_2[14] = "java/lang/Integer";
        StringJoinerUtil3.listOfString_2[19] = "java/lang/Boolean";
        StringJoinerUtil3.listOfString_2[23] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_324(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_635(byte[] byArray) {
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

    private static String calcString_636(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1719;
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
            StringJoinerUtil3.listOfString_1[n2] = StringJoinerUtil3.calcString_635(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_842(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringJoinerUtil3.calcString_636(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_951(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_843(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 29;
            case 2 -> 26;
            case 3 -> 59;
            case 4 -> 2;
            case 5 -> 57;
            case 6 -> 39;
            case 7 -> 13;
            case 8 -> 56;
            case 9 -> 42;
            case 10 -> 53;
            case 11 -> 47;
            case 12 -> 16;
            case 13 -> 24;
            case 14 -> 33;
            case 15 -> 22;
            case 16 -> 50;
            case 17 -> 58;
            case 18 -> 46;
            case 19 -> 45;
            case 20 -> 20;
            case 21 -> 55;
            case 22 -> 49;
            case 23 -> 3;
            case 24 -> 18;
            case 25 -> 14;
            case 26 -> 35;
            case 27 -> 43;
            case 28 -> 27;
            case 29 -> 9;
            case 30 -> 17;
            case 31 -> 38;
            case 32 -> 63;
            case 33 -> 8;
            case 34 -> 1;
            case 35 -> 10;
            case 36 -> 41;
            case 37 -> 21;
            case 38 -> 11;
            case 39 -> 48;
            case 40 -> 51;
            case 41 -> 44;
            case 42 -> 61;
            case 43 -> 34;
            case 44 -> 28;
            case 45 -> 32;
            case 46 -> 31;
            case 47 -> 15;
            case 48 -> 12;
            case 49 -> 60;
            case 50 -> 52;
            case 51 -> 40;
            case 52 -> 5;
            case 53 -> 7;
            case 54 -> 23;
            case 55 -> 30;
            case 56 -> 4;
            case 57 -> 36;
            case 58 -> 54;
            case 59 -> 6;
            case 60 -> 62;
            case 61 -> 25;
            case 62 -> 19;
            default -> 37;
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
        StringJoinerUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_703() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~Io\u0016\u0007r~IxJ\u000b}d\u0002xT\u000bhcs)\rR(";
        objectArray[1] = "a\u0002\n\u0014V)a\u0002\u001dHZ&{I\u001dVZ3|8O\b\u000f";
        objectArray[2] = "c\u0007\u0006Yy3h\b\u0017\u0016\u0004+{\u000f\u001e_";
        objectArray[3] = "6\u0003$\u0015\u001bu=\f5Zz{6\u00071\u0000";
        objectArray[4] = "z\u000bhq\u001bKz\u000b\u007f-\u0017D`@\u007f3\u0017Qg1-mO\u0015";
        objectArray[5] = "\n!2]G?\n!%\u0001K0\u0010j%\u001fK%\u0017\u001btF\u001cg";
        objectArray[6] = "?\u00127uj\u0010?\u0012 )f\u001f%Y 7f\n\"(rh7@";
        objectArray[7] = Float.TYPE;
        StringJoinerUtil3.listOfString_2[7] = "java/lang/Float";
        objectArray[8] = "Of\u0014ib3Of\u00035n<U-\u0003+n)R\\Sv?";
        objectArray[9] = ")4D\u001c\fp)4S@\u0000\u007f3\u007fS^\u0000j4\u000e\u0007\u0006W";
        objectArray[10] = "!\b-}6C=\u0012/!,W-\u0011d0+D+T960B'\u0014-}\u0017S:\u000e#=#";
        objectArray[11] = "\u0006G>\u0004u\u0001\u001a]<Xo\u0015\n^wIk\u001d\f[-\u0004n\u0019\u0019Yw\u04f4";
        objectArray[12] = "-\u001dJ\u0017\u0006J1\u0007HK\u001c^!\u0004\u0003Z\u0018V'\u0001Y\u0017\u0015O+A^\\\u0000K+\u0001J\u00177P.\u0000_j\u0011K6\u0006C^";
        objectArray[13] = "E\u001dc7|FY\u0007akfRI\u0004*zbZO\u0001p7oCCAqp DC\u0001`vy\u001d}\u0006j}aD|\u0006anFRD\u000bh||qK\u001ca";
        objectArray[14] = Integer.TYPE;
        StringJoinerUtil3.listOfString_2[14] = "java/lang/Integer";
        objectArray[15] = "_\u000bu]\b{_\u000bb\u0001\u0004tE@b\u001f\u0004aB14AP\"";
        objectArray[16] = "\n#$@Fe\u00169&\u001c\\q\u0006:m\r[b\u0000\u007f0\u000b@d\f?$@v\u007f\n=&\u000fZC\u0000%7\u0007Zw";
        objectArray[17] = ":\u0005Ajx\b&\u001fC6b\u001c6\u001c\b'f\u00140\u0019Rj\u0218";
        objectArray[18] = "e\\c6'znSryKy`Qp6g";
        objectArray[19] = Boolean.TYPE;
        StringJoinerUtil3.listOfString_2[19] = "java/lang/Boolean";
        objectArray[20] = "N!\u001d6dSR;\u001fj~GB8T{zOD=\u000e6\u007fKQ?T\u0292";
        objectArray[21] = "\u0013W\u0005_\u001a\u007f\u0013W\u0012\u0003\u0016p\t\u001c\u0012\u001d\u0016e\u000em@DF";
        objectArray[22] = "\u0004\u001eQBS4\u0018\u0004S\u001eI \b\u0007\u0018\u000fN3\u000eBC\u0018H-\u0018B{\rU)>\u0018_\u0000R";
        objectArray[23] = Double.TYPE;
        StringJoinerUtil3.listOfString_2[23] = "java/lang/Double";
        objectArray[24] = ")kG\u0012\t~7c]]r^\nN";
        objectArray[25] = ",'PP>2,'G\f2=6lG\u00122(1\u001d\u0015Ijb";
        objectArray[26] = "5mU\u007fK\u001c5mB#G\u0013/&B=G\u0006(W\u0010d\u0012G";
        objectArray[27] = "*\u001aA\u007f _*\u001aV#,P0QV=,E7 \u0003by";
        objectArray[28] = "o{@t2Co{W(>Lu0W6>YrA\u0002no";
        objectArray[29] = "5i\u0017(N,+a\rg3--a\u000f.*66f\u0004;";
        objectArray[30] = "`Vn.D:\u0015ve!Uuhnv&\\<\u0000";
        objectArray[31] = "-@\u0012\u000e\u0013R1Z\u0010R\tF!Y[C\rN'\\\u0001\u000e\u0000W+\u001c2L\u000eE#^\u0006";
        objectArray[32] = "J\u001b\u0010~\u00141V\u0001\u0012\"\u000e%F\u0002Y3\n-@\u0007\u0003~\u03a2";
        objectArray[33] = "\"Lz=\u001eX)Ckrs\\)__9AA-Co9";
        objectArray[34] = "\u0010\u0004\ttl\\\f\u001e\u000b(vH\u001c\u001d@9q[\u001aX\u001d?j]\u0016\u0018\tt[G\n\u001b=?j]\u0016\u0018\t";
        objectArray[35] = "[2?\u0004UgF'g&\u0014j^!";
        objectArray[36] = ",E0i;<0_25!( \\y$% &Y#i(9*\u0019\u00052:!&E\u001f&*\"\u0002g\u001e";
        objectArray[37] = "\u0003_BSvR\u001fE@\u000flF\u000fF\u000b\u001ehN\tCQSeW\u0005\u0003V\u0004wS\t@\u000b>kK\u0003_V";
        objectArray[38] = "F2\u0017\u000eU\nZ(\u0015RO\u001eJ+^CK\u0016L.\u0004\u000eF\u000f@n\u0016EF\u000b\\2\u0015\u000eO\nMn<IT\u000ba5\u0014eK\u001aD%\u001eT\u0003<F,\u001fRj\u0010M%";
        objectArray[39] = "`^K:\u007fn|DIfezlG\u0002warjBX:lkf\u0002_m~ojA\u0002Wbw`^_0NtcC^Yb\u007fj";
        objectArray[40] = "\u0012\\#H\r\u001d\fT9\u0007k\t\u000bU\u0006LW";
        objectArray[41] = "~\n&?\u0000/ Wz|=u/\u0012y&QG|V\"{=-r\u0002`1Tr.\r{A";
        objectArray[42] = "3y}\u0006tdn)x\u0006\u0013pa:]\u000fwbaF9\u0002n`b7m\u001d)q\f";
        objectArray[43] = " A\u0005$7Nj\u0019\u001e/V\u01ad\u0010L\u0005'=\u000e!\u0006\u0018xn";
        objectArray[44] = "yAfA}G9\u001f\"\u001d\u0001[H\u001e#\u001dy\u000bxChGxwr\u001dy\u0006}G/V#\u0007\u0001";
        objectArray[45] = "S?r\u0010\r\u0002\u0019gi\u001bl\u03a5c2,\u0015\n\u001d\u001dxt\u000e\u0001|Sat\u001dRM\u0019|+Nl";
        objectArray[46] = "w\u0014\u0016sgu=\tI Y+*\u000b-q=9*-<RY-v\u001d\u001a%b' HN\u0018";
        objectArray[47] = "\u0011(*\u001726\u0019tjl56\u000ev;;boS*W\u001ea*\u0018{6\u0016=j";
        objectArray[48] = "sT\u000f\u000e\\M9\f\u0014\u0005=\u03f9C\u0003\\UOZ#S\u0014\u0011_";
        objectArray[49] = "%b6/M\u0005o:-$,!\u00155et^\u0012ue-0N";
        objectArray[50] = "\u001dU?` \u001aLT#i\u001e\u0016\u0011C\"kw\u001a(M\"{s|\u001a\u001a)cr\r\u000b\u0018<6\u001e";
        objectArray[51] = "-_mV0].U,F^\f@\tl\u0005`]/\u0003x\u000ece-\u001f&\nf\n'\u000b-\t^";
        objectArray[52] = "0\n\u0011Ta;aRZ\u000fY&9\u0011M^Y3:S\u001aU?g`\u0000N20m4\u0005\u0016\t:;aQ+]=co\u000bM\tg0;l";
        objectArray[53] = "\u0004FcIbEN\u001exB\u0003\u00c64\u00110\u0012qRTAxVa";
        objectArray[54] = "O5aoAO_26d,\u050e$04&^\u0018\u001e 3qU";
        objectArray[55] = "I8;\u001a\u0019[\u0003` \u0011x\u01b5yohA\nL\u0019? \u0005\u001a";
        objectArray[56] = "^W>\u0000:eMQ0G\u000bgQF0\u001egU\u0006\u000bmH\u000bk\rP9D0a[\u0005my";
        objectArray[57] = "/xX\u001a(f,r\u0019\nF\u0513BxOH93.&IC ";
        objectArray[58] = "P,yn$\u0002Xj+:Z_T) 26m\u0000mph`:\u0005o*4;G_00/ZS@l{+b[\u0006>/U";
        objectArray[59] = "&ouwq0l7n|\u0010\u03b1\u00166/+b#o \u007fn\u007fN";
        objectArray[60] = "\u007f\u001a{b] :Y|l\"\"j\u001f]z^,{\u0012[{F*}c+q\u00122j\u000fuw\u0019+\u0007\u0019+u\u0012\"=[o!PM`\u001amfO+gZ~c\"";
        objectArray[61] = "1\u001aF9\u0012?s^\u0012{}^\u0017hsH6\u00051\u001aF9\u0012?s^\u0012{";
        objectArray[62] = "#6$[\u0003!&k?:\u0004>u77mPc#mc:Q:g22DTg|";
        objectArray[63] = "\u0018a^.fxG @\"\u0004\u02a5}k\u0004p|5M6O*}IGh^kxy\u001a#\u0004j\u0004";
        objectArray[64] = "sV\u0001\u0010E\u0011)\t\u001b\u000b$\u0003\"\u00100\r^\r)\u0003kK\u001d\u000f7\u0010[\u0016VU6l";
        objectArray[65] = "g\n\u0004F#7bW\u001f'/$ \u000f\u001cK\u001dpd^D\u0018J;f\u0012\u0000N+3:R{\u001c/6=\u0006\u0005\u0019r-\\";
        objectArray[66] = "A\u0011\u0011D=.\u001cZKEA`\u0012L\u000fQ\u0006p{\u0012\u0016A>p\nF\t\u0006/\u001eA\u0011\u0011D=.\u001cZKEA";
        objectArray[67] = "}gx\u0017q\u0004#as\u000e\u001c\r+v(\u000fp?{6wW\u001cT|`)\ta\u000e#z2h";
        objectArray[68] = "q`|@o9!&9Z\r*-t'IZ}s#\u007f%3-vrr^`\" w";
        objectArray[69] = "_e+h\u001at\u0015=0c{\u03fcohum\u001dk\u0011\"-v\u0016\n\t$+3FrU(4a{";
        objectArray[70] = "P\tq]v(\u001a\u0014.\u000eHx\u001b0}W.s\u0007\u0015\u0014Zvv\u0005\u0006eKtcPj";
        objectArray[71] = "nw\u0002i`bqt_h^rq|\u0004u%\u0019na\bq!t+\"\u000f\u007f^";
        objectArray[72] = ",\tkxE&$O9,;{(\f2$WI\u007fOlr\u0005\u001e~\u0015-\"R`{H6CRg|K,{Z!.\u001fR";
        objectArray[73] = "\u0012\u0011\u0001[\u001cN\u0002\u0016VPq\u015fyDW\u0019\u000e\u0019\u0015\u001aQ\u0012\u0017t\u0010NP@LO\u001a\u0018\u0005\u0014q";
        objectArray[74] = "\u0015As\r7DO\u001ei\u0016V\\D\u0007y\u000b:n\u0015@%Sn9\u0013Bz\u0014*\tN\t \u0015VPPB\"\u0012nX\u0016\u0010vl";
        objectArray[75] = "4)\u001abv8j/\u0011{\u001b1b8Jzw\u00032z\u0014\"\u001b4><\u0012`{2r<\u001a\u001d";
        objectArray[76] = "\u001ehZ~!b\u0001g^yS;\u0013qQe?\tA<\r=S7OgX?h=\u00192\f\u0002";
        objectArray[77] = "\u001be\u000fHVq\u0014b\b\u00170*\u0017uQL\\\u0018D8\u0001\u00100/\u001fbMY\f0\u0010fJ+";
        objectArray[78] = "a\u0017|K.d}Y\u007fXBj|\u0000=I#g`f{D?~u\u0017/[xo\u001b\n\u007fO'mj\u001b}Zr\u0001";
        objectArray[79] = "\u000ec_`\u00079\ri\u001epi\u0296ch\u0018a\u000f`\u001d\"@z\u0004";
        objectArray[80] = "wht\r\u0018?=0o\u0006y\u0149G?'V\u000b('oo\u0012\u001b";
        objectArray[81] = "\u001f\u0002\u0018\u0007`?\u001a_\u0003fl,X\u0007\u0000\n^z\u001a^\\W\t(\u0015\r\u000e[2\"CXZf2$[\u0006\u000e\u00187y@g";
        objectArray[82] = "\u0016(He\u001aIEyK`sV\u0019kJ;\u001fdN'\u0015esSEo\u0012!\u0013U\to\u001a\\\u0011^\u001an\u001b;\u0002X\u0014)*";
        objectArray[83] = "+p\u001b9\u001btvb\u0012#k(%|\u001a \u000bL!+\u001f5Vw+}Jak";
        objectArray[84] = "gV\u0003w\"\t`\u0016\u0010rO\u0000mS$B\u0005oi\u001e\u0014drTcHA0O";
        objectArray[85] = "P\u0005q1\u001aI\u000e\u0003z(w@\u0006\u0014!)\u001brVWz\u007fw\u001e\u0006X>#\u001b@\u0000S'NJ\u0015\u0007\u00111'\u0015I\b\nA";
        objectArray[86] = "/P3F=z|_eC\fopTmA[: \u00055-n>s\u0000`W=op\u0005";
        objectArray[87] = "vc\u00002KR%lV7zL%vZ>\u0016~u5\u0001hz\u0012%:E4\u0016L#1\\YG\u0019$sJ0\u0018E+h:";
        objectArray[88] = "&R|\u0007G\u0003c[=\r#1\u000efE!b6_Y~\u0014@\u0019!\u001cwUJ";
        objectArray[89] = "^Mv\u0012?\u001d\u0004]r\u000bN\bQ<!\u0002q\bXAqD4\u0012";
        objectArray[90] = "`0\u000f\t_y=\"\u0006\u0013/(o6a\nM?n?\u000f\u0001U=fZ\u0002\u0006A$sb_\u0014H>\u0003";
        objectArray[91] = "/>lB49efwIU\u03ba\u001fi?\u0019'.\u007f9w]7";
        Object[] objectArray2 = objectArray;
        objectArray[92] = "/\u0010.bCReH5i\"\u0400\u001fW<9I@zKr:Z";
    }

    private static Class calcClass_621(long l, long l2) {
        Class<?> clazz = null;
        int n = StringJoinerUtil3.calcInt_843(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringJoinerUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1863(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1864(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1865(long l, long l2) {
        int n = StringJoinerUtil3.calcInt_843(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringJoinerUtil3.calcClass_621(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringJoinerUtil3.calcClass_621(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringJoinerUtil3.calcField_1863(clazz3, string2, clazz2)) != null) {
                    StringJoinerUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringJoinerUtil3.calcField_1864(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringJoinerUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringJoinerUtil3.calcClass_621(264784768186839L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1863(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1864(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1865(long l, long l2) {
        int n = StringJoinerUtil3.calcInt_843(l, l2);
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
                clazz3 = StringJoinerUtil3.calcClass_621(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringJoinerUtil3.calcClass_621(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringJoinerUtil3.calcMethod_1863(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringJoinerUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringJoinerUtil3.calcClass_621(264784768186839L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringJoinerUtil3.calcMethod_1864(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringJoinerUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringJoinerUtil3.calcClass_621(264784768186839L, 0L);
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

    private static MethodHandle calcMethodHandle_621(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == 'e' || c == '\u00cc' || c == '\u00b5') {
                field = StringJoinerUtil3.calcField_1865(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00cc' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringJoinerUtil3.calcMethod_1865(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_843(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringJoinerUtil3.calcMethodHandle_621(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_952(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringJoinerUtil3.class, "calcObject_842", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringJoinerUtil3.class, "calcObject_843", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

