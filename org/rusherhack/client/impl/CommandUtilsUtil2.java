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
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.OwnableEntity;
import org.rusherhack.client.JsonObjectUtil2;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinProjectile;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.FastBreak;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandUtilsUtil2
extends ToggleableModule {
    public static CommandUtilsUtil2 commandUtilsUtil2;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public CommandUtilsUtil2() {
        long l = longValue ^ 0x507F81FD804L;
        CommandUtilsUtil2 commandUtilsUtil2 = this;
        long cfr_ignored_0 = 0x31DB1C4D32FA0F27L ^ l;
        long cfr_ignored_1 = 0x37979ED301E852A4L ^ l;
        super("MobOwner", "Tells you the identity of who tamed a mob", ModuleCategory.WORLD);
        CommandUtilsUtil2 commandUtilsUtil22 = this;
        long cfr_ignored_2 = 0x4ABD8CFE8E0931E3L ^ l;
        commandUtilsUtil2.booleanSetting = new BooleanSetting("Pearls", 3 >> 1);
        CommandUtilsUtil2.commandUtilsUtil2 = commandUtilsUtil2;
        Setting[] settingArray = new Setting[4 ^ 5];
        settingArray[2 & 5] = this.booleanSetting;
        commandUtilsUtil2.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventRenderEntityNametagCheck(EventRenderEntity$Nametag$Check var1_1) {
        block11: {
            block10: {
                block9: {
                    var2_2 = CommandUtilsUtil2.longValue ^ 24598008337441L;
                    var4_3 = FastBreak.getStringArray_12();
                    var6_4 = this;
                    var7_5 = var1_1;
                    this = var7_5.getEntity();
                    v0 = this instanceof OwnableEntity;
                    if (var4_3 == null) break block9;
                    if (v0) {
                        v1 = this;
                        if (var4_3 != null) {
                            if (((OwnableEntity)v1).method_66287() != null) {
                                var1_1.setShouldShowName((boolean)(4 ^ 5));
                                return;
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        var10_6 = var1_1;
                        v1 = this = var10_6.getEntity();
                    }
                    if (var4_3 == null) break block10;
                    v0 = v1 instanceof ThrownEnderpearl;
                }
                if (!v0) break block11;
                v1 = this;
            }
            var5_7 = (ThrownEnderpearl)v1;
            if (((Boolean)var6_4.booleanSetting.getValue()).booleanValue()) {
                this = (IMixinProjectile)var5_7;
                var1_1.setShouldShowName(3 >> 1);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventRenderEntityNametag(EventRenderEntity$Nametag var1_1) {
        block10: {
            block11: {
                block9: {
                    block8: {
                        var2_2 = CommandUtilsUtil2.longValue ^ 105462780550142L;
                        var4_3 = FastBreak.getStringArray_12();
                        var6_4 = this;
                        var7_5 = var1_1;
                        this = var7_5.getEntity();
                        v0 = this instanceof OwnableEntity;
                        if (var4_3 == null) break block8;
                        if (v0) {
                            v1 = this;
                            if (var4_3 != null) {
                                var5_6 = (OwnableEntity)v1;
                                if (var5_6.method_66287() != null) {
                                    4898823070790837319L ^ var2_2;
                                    var1_1.setDisplayName((Component)Component.method_43470((String)("Owned by " + JsonObjectUtil2.calcString_1165(var5_6.method_66287().method_66263().toString()))));
                                    return;
                                } else {
                                    ** GOTO lbl-1000
                                }
                            }
                        } else lbl-1000:
                        // 3 sources

                        {
                            var10_7 = var1_1;
                            v1 = this = var10_7.getEntity();
                        }
                        if (var4_3 == null) break block9;
                        v0 = v1 instanceof ThrownEnderpearl;
                    }
                    if (!v0) break block10;
                    v1 = this;
                }
                var5_6 = (ThrownEnderpearl)v1;
                if (!((Boolean)var6_4.booleanSetting.getValue()).booleanValue()) break block10;
                this = (IMixinProjectile)var5_6;
                v2 = this.getOwner();
                if (var4_3 == null) break block11;
                if (v2 == null) break block10;
                v2 = this.getOwner();
            }
            var5_6 = v2.method_66263();
            6021562139535072843L ^ var2_2;
            var1_1.setDisplayName((Component)Component.method_43470((String)("Thrown by " + JsonObjectUtil2.calcString_1165(var5_6.toString()))));
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CommandUtilsUtil2.longValue = VectorUtil.calcUtil3_2(1100086204234824851L, 5938445046615066083L, MethodHandles.lookup().lookupClass()).calcLong_10(6729127979949L);
                CommandUtilsUtil2.listOfObject = new Object[45];
                CommandUtilsUtil2.listOfString_2 = new String[45];
                CommandUtilsUtil2.doVoid_929();
                CommandUtilsUtil2.map = new HashMap<K, V>(13);
                var0 = CommandUtilsUtil2.longValue ^ 37564943274795L;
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
                var6_5 = "\u0003\u0083\u001f,ux\u00e1_\u00fem<'\u00cb\u00c2Z\u00bc\u00ce\u00a6\u009d\u00f0!\u00f7Ww;\u00cc\u00c1\u007f$\u00c2\u001b\u00c6G\u00b0\u0083\u0016\u008334\u0087\u00b6\u00fb>\u00ad\u0001`\u00bb\u00a9\u00edSr9\u00d6\u00a6ni\u00b8\u0095\u00b9\u0011am\u0011}\u00a8r\u00d4\u00dcI\u000f\u00c4\u00b5\u0089\u0088\u00a3\u00b5(\u00b2fM \u0019ZT6\r\u001c\u00f3~@\u00da\u00a8 \f\u0086\u00c4\"\u00ee->\u00b7\u00a6\u00a7.\u00ecm\u00bf\u00c4vko\u00faW F= \u00e0\u00b6\u00d2\u00cd\u00b5\u0086\u00e9\u00a9\u00b5\u00b9Q\u00f3\u001d\u001d\u00d8\u008d=\u00cb\u000b\u00aa\u008fsAL\u0082ZF\u0094}";
                var8_6 = "\u0003\u0083\u001f,ux\u00e1_\u00fem<'\u00cb\u00c2Z\u00bc\u00ce\u00a6\u009d\u00f0!\u00f7Ww;\u00cc\u00c1\u007f$\u00c2\u001b\u00c6G\u00b0\u0083\u0016\u008334\u0087\u00b6\u00fb>\u00ad\u0001`\u00bb\u00a9\u00edSr9\u00d6\u00a6ni\u00b8\u0095\u00b9\u0011am\u0011}\u00a8r\u00d4\u00dcI\u000f\u00c4\u00b5\u0089\u0088\u00a3\u00b5(\u00b2fM \u0019ZT6\r\u001c\u00f3~@\u00da\u00a8 \f\u0086\u00c4\"\u00ee->\u00b7\u00a6\u00a7.\u00ecm\u00bf\u00c4vko\u00faW F= \u00e0\u00b6\u00d2\u00cd\u00b5\u0086\u00e9\u00a9\u00b5\u00b9Q\u00f3\u001d\u001d\u00d8\u008d=\u00cb\u000b\u00aa\u008fsAL\u0082ZF\u0094}".length();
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
                    var9_3[var7_4++] = CommandUtilsUtil2.calcString_929(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00c5\u0015\u0016L\u0098e\u00e8 ^o\u00ae\\\u00da\u00fdJ\\\u0018\u00b4\u008a\u00bcG\u00c5S\u00cf\u0099\u001b\u00fe\u009c\u00ceC2o\u0093\u001e?~\u00e1\u00c2(2B";
                    var8_6 = "\u00c5\u0015\u0016L\u0098e\u00e8 ^o\u00ae\\\u00da\u00fdJ\\\u0018\u00b4\u008a\u00bcG\u00c5S\u00cf\u0099\u001b\u00fe\u009c\u00ceC2o\u0093\u001e?~\u00e1\u00c2(2B".length();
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
                    var9_3[var7_4++] = CommandUtilsUtil2.calcString_929(var10_9).intern();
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
        CommandUtilsUtil2.listOfString = var9_3;
        CommandUtilsUtil2.listOfString_1 = new String[5];
        CommandUtilsUtil2.listOfString[2] = ">\u00fe\u00ce\u0091\u0089\u008a\u00db\u00cd\u00d9E\u0089\u00efQ\u009ew\u00a3";
        CommandUtilsUtil2.listOfString_2[1] = "java/lang/Boolean";
        CommandUtilsUtil2.listOfString_2[7] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_439(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_929(byte[] byArray) {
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

    private static String calcString_930(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1E5;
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
            CommandUtilsUtil2.listOfString_1[n2] = CommandUtilsUtil2.calcString_929(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1157(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandUtilsUtil2.calcString_930(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1318(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1149(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 39;
            case 2 -> 8;
            case 3 -> 61;
            case 4 -> 18;
            case 5 -> 53;
            case 6 -> 55;
            case 7 -> 29;
            case 8 -> 24;
            case 9 -> 13;
            case 10 -> 11;
            case 11 -> 34;
            case 12 -> 40;
            case 13 -> 2;
            case 14 -> 45;
            case 15 -> 33;
            case 16 -> 16;
            case 17 -> 42;
            case 18 -> 36;
            case 19 -> 60;
            case 20 -> 3;
            case 21 -> 25;
            case 22 -> 10;
            case 23 -> 57;
            case 24 -> 47;
            case 25 -> 20;
            case 26 -> 27;
            case 27 -> 37;
            case 28 -> 14;
            case 29 -> 4;
            case 30 -> 21;
            case 31 -> 0;
            case 32 -> 52;
            case 33 -> 63;
            case 34 -> 58;
            case 35 -> 7;
            case 36 -> 43;
            case 37 -> 19;
            case 38 -> 23;
            case 39 -> 48;
            case 40 -> 54;
            case 41 -> 22;
            case 42 -> 44;
            case 43 -> 26;
            case 44 -> 9;
            case 45 -> 28;
            case 46 -> 1;
            case 47 -> 49;
            case 48 -> 6;
            case 49 -> 5;
            case 50 -> 41;
            case 51 -> 32;
            case 52 -> 15;
            case 53 -> 59;
            case 54 -> 38;
            case 55 -> 62;
            case 56 -> 46;
            case 57 -> 31;
            case 58 -> 12;
            case 59 -> 17;
            case 60 -> 56;
            case 61 -> 51;
            case 62 -> 30;
            default -> 35;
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
        CommandUtilsUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_929() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "TP\f.\u001d\n__\u001daq\tQ]\u001f.]";
        objectArray[1] = Boolean.TYPE;
        CommandUtilsUtil2.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "s8\u001an^\u007fo\"\u00182Dk\u007f!S#Cxyd\u001e/Ag}$\u0019noeq'\u001c.H_h#\u00113";
        objectArray[3] = "f\r\u0002\u0006\u0002Ym\u0002\u0013I\u007fA~\u0005\u001a\u0000";
        objectArray[4] = "P+*-uDL1(qoP\\2c`kXZ79-fAVw+ffEJ+(-j^[,!f)|P=8obr^-(dhCF";
        objectArray[5] = "u.dobqi4f3xey7-\"|m\u007f2woqtsre$qpo.fo}k~)o$>Iu8v-u";
        objectArray[6] = "&M\u000b\u0003(\b\u000ft\u0017\u0019*T\u0015`\u0007\u001aaE\u0012s\u0001_<C\tu\r\u001f(\b.d\u0010\u0005&H\u001a:";
        objectArray[7] = Void.TYPE;
        CommandUtilsUtil2.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "t}4#\u0000Dhg6\u007f\u001aPxd}n\u001eX~a'#\u001b\\kc}\u0473";
        objectArray[9] = "P\u0007\u00173!xL\u001d\u0015o;l\\\u001e^~<\u007fZ[\u0003x'yV\u001b\u00173\u0011bP\u0019\u0015|=^Z\u0001\u0004t=j";
        objectArray[10] = "Wu&o\u00172Wu13\u001b=M>1-\u001b(JOcqOc\n";
        objectArray[11] = "-t.\u0018k\"3|4W\u0010\u0002\u000eQ";
        objectArray[12] = "Ys\u0004\u0005\"gEi\u0006Y8sUjMH<{So\u0017\u0005\u032b";
        objectArray[13] = "\u001a2P\u001fA=\u0006(RC[)\u0016+\u0019R_!\u0010.C\u001fZ%\u0005,\u0019\u01a1";
        objectArray[14] = "by\u0007/\\\t\u0017Y\f MFjA\u001f'D\u000f\u0002";
        objectArray[15] = "0\t!\u0012\u0003d0\t6N\u000fk*B6P\u000f~-3c\f\\8";
        objectArray[16] = "ax\u001e<a}}b\u001c`{imaWq\u007fakd\r<rxg$\u001cdvfzyW`vfjo\u000b<V~kd\r@vfjo\u000bW}|g~\u00006]ico\rst";
        objectArray[17] = "OB)6!TOB>j-[U\t>t-NRxl*u\n";
        objectArray[18] = "*:8,U46 :pO &#qaH3 f,gS5,&8,t$1<6l@";
        objectArray[19] = "JOl^\u001a\u001fA@}\u0011{\u0011JKyK";
        objectArray[20] = "]*Z\u0007e.A0X[\u007f:Q3\u0013J{2W6I\u0007v+[v\\Jt>A+R[duW6I@c\"\u001c\u0011p@o2\\\bOF}>Q,TEr";
        objectArray[21] = "ZZ!\u0002\\:ZZ6^P5@\u00116@P G`g\u0019\u0007b";
        objectArray[22] = "\\\u007f\u001e\u007fp\t\\\u007f\t#|\u0006F4\t=|\u0013AE[d,";
        objectArray[23] = "\u0014EZ\u0011w-\u0014EMM{\"\u000e\u000eMS{7\t\u007f\u001b\r/t";
        objectArray[24] = "N`<z_\u000fRz>&E\u001bByu7A\u0013D|/zL\nH<>\"H\u0014Uau&H\u0014Ew)zh\fD|/\u0006H\u0014Ew)\u0011C\u000eHf\"pc\u001bLw/5J^bz>7F";
        objectArray[25] = "\u0015\u0004_KZ#HSR\u001b\"4G\u0017N\u0013N\u0006\u0014U\u0014J\u0019Q\u001aUHO\\6L\u0001KK\"";
        objectArray[26] = "Uf/E}-_l*M\u0013\u0528e.>Dv [s6\u0007iQ_\u007f.Zbo\u0002wmE\u0013";
        objectArray[27] = "k nbc}*\u007f+.\u0006\u02f9Z&k0cy'296cA";
        objectArray[28] = "$9A\u0006!\t?;G\u0016\u0010W 5\u001d\u001d|eswGJ/2r&\fEh@/q\u0001\u0015\u0010";
        objectArray[29] = "Y\u0006\"V\u0015\u001cNLdTe\u0015^A\u0011K\u0019\u001bOL\\F\fCOWm\u001c\b\nN=";
        objectArray[30] = "\rk.\ft%\u000bk'\u0005\u001a1\u000bv\u001f\u0014~#\u000b\n-\u001fq/Vkp\u001bz2f";
        objectArray[31] = "\tyJBM=\u001fjO}\f3\nf\\:\u001cZ\u0017c\u000bBI&VpC}\u00158\u0015$\u000e\u001a\u0003+\u0010\u001b";
        objectArray[32] = "\rSm>R.\u000b\u000e96ni7Q<#\u000b4\t\f4`\u0014E\r\u0000,=\u001f{P\bo\"n";
        objectArray[33] = "_it\u001d\u007f\u0000\u000b0oF\u0014P_,BYrRHP:Ie\u0000J\"g\u001ehP2";
        objectArray[34] = "\u0004_xy\u001e4\u0013\u0015>{n)\u0003\u0018Jc\u0015*\n\rwD\u00077\u0003dka\b2^\u001ail\u0002,nXvc\u00000\n\u0014g`\u0010R";
        objectArray[35] = "\u0011WYa%\u000eW\u001cG\"K\u001c/\u0000_` \u0012V\u000f\u000b(4uA\u0007\u000e3,\fNSF'K";
        objectArray[36] = "\\kET\u0016{\u0005&HE+\u0018!Ap`+}\u0016jL\u0011\u0017$[g]";
        objectArray[37] = "}\u0011\u000e,XUwVC7;WpSs8GYa^>5R\u0001aE\u000foVH`/";
        objectArray[38] = "\u000bm}M7X\t`wS\u0007C\u000br{JkqZ5'\u0012?&\\e`Hv\u0018\u0001m#W\u0007I\u0002a'N~]\nr -";
        objectArray[39] = "*R#\u000e\u001c&<A&1I&*T5XE\u001f$T%\\#85\ng\n_y&BX";
        objectArray[40] = "\b9\u0013Z)S\b8\\EDU^)\u0003X8BI\u001d\u000f_8NU)\u0019#xA\u0002(Y]:VP*b\u001f4N]$\u0006S%MMF";
        objectArray[41] = "k\u0015WN>\f=ATJ@\u0017<pM\u000f!\r4+\u000b\u001e;\u000e*\u0015V\u0016x\u0011[";
        objectArray[42] = "\u001bUk7\u0002M]\u001eutl\u028b%Rbl]OY\u0002\u007fk]";
        objectArray[43] = "{rv%ru=9hf\u001c\u01b4Eu s%`>3kmf";
        Object[] objectArray2 = objectArray;
        objectArray[44] = "\\RfQG]V\u0015+J$KQ\u0010\rCCMX\u0000\rCCOz\u00053N$IDVi\u0018X\bW\u001eV\u001fTQR\u000e2SERBl";
    }

    private static Class calcClass_831(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandUtilsUtil2.calcInt_1149(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandUtilsUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2493(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2494(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2495(long l, long l2) {
        int n = CommandUtilsUtil2.calcInt_1149(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandUtilsUtil2.calcClass_831(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandUtilsUtil2.calcClass_831(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandUtilsUtil2.calcField_2493(clazz3, string2, clazz2)) != null) {
                    CommandUtilsUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandUtilsUtil2.calcField_2494(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandUtilsUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandUtilsUtil2.calcClass_831(1374895419912481L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2493(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2494(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2495(long l, long l2) {
        int n = CommandUtilsUtil2.calcInt_1149(l, l2);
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
                clazz3 = CommandUtilsUtil2.calcClass_831(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandUtilsUtil2.calcClass_831(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandUtilsUtil2.calcMethod_2493(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandUtilsUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandUtilsUtil2.calcClass_831(1374895419912481L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandUtilsUtil2.calcMethod_2494(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandUtilsUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandUtilsUtil2.calcClass_831(1374895419912481L, 0L);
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

    private static MethodHandle calcMethodHandle_831(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == '\u00aa' || c == '\u00a5' || c == 'w') {
                field = CommandUtilsUtil2.calcField_2495(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00aa' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandUtilsUtil2.calcMethod_2495(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'v' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1158(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandUtilsUtil2.calcMethodHandle_831(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1319(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandUtilsUtil2.class, "calcObject_1157", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandUtilsUtil2.class, "calcObject_1158", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

