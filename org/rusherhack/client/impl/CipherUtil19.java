/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritoneProvider;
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
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil19
implements Globals {
    private boolean boolValue;
    public static final CipherUtil19 CONST_2431;
    private float floatValue;
    public boolean boolValue_1;
    private float floatValue_1;
    private static boolean boolValue_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_821;
    private static /* synthetic */ CallSite siteCS_822;
    private static /* synthetic */ CallSite siteCS_823;
    private static /* synthetic */ CallSite siteCS_824;
    private static /* synthetic */ CallSite siteCS_825;
    private static /* synthetic */ CallSite siteCS_826;
    private static /* synthetic */ CallSite siteCS_827;
    private static /* synthetic */ CallSite siteCS_828;
    private static /* synthetic */ CallSite siteCS_829;
    private static /* synthetic */ CallSite siteCS_830;

    @Subscribe
    private void setEventPlayerUpdate(EventPlayerUpdate object) {
        block2: {
            boolean bl;
            block4: {
                block5: {
                    boolean bl2;
                    block3: {
                        block1: {
                            long l = longValue ^ 0x1E6F3439D85BL;
                            bl2 = CipherUtil19.isEnabled_1383();
                            CipherUtil19 cipherUtil19 = object2;
                            Object object2 = object;
                            object = cipherUtil19;
                            bl = ((CipherUtil19)object).boolValue_1;
                            if (!bl2) break block1;
                            if (!bl) break block2;
                            bl = ((CipherUtil19)object).boolValue;
                        }
                        if (!bl2) break block3;
                        if (bl) break block2;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        bl = ((Entity)class_7462).method_24828();
                    }
                    if (!bl2) break block4;
                    if (!bl) break block5;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    bl = ((LivingEntity)ChatTypeDecoration).method_6128();
                    if (!bl2) break block4;
                    if (!bl) break block2;
                }
                bl = ElytraFly.elytraFly.timer_3.passed(500.0);
            }
            if (bl) {
                ((EventPlayerUpdate)object2).setPitch(((Float)ElytraFly.elytraFly.numberSetting_23.getValue()).floatValue());
            }
        }
    }

    @Subscribe
    private void setEventMove(EventMove object) {
        CipherUtil19 cipherUtil19 = object2;
        Object object2 = object;
        object = cipherUtil19;
    }

    @Subscribe
    private void setEventTravel(EventTravel object) {
        block2: {
            boolean bl;
            block4: {
                block5: {
                    boolean bl2;
                    block3: {
                        block1: {
                            long l = longValue ^ 0x27BDE174F930L;
                            bl2 = CipherUtil19.isEnabled_1383();
                            CipherUtil19 cipherUtil19 = object2;
                            Object object2 = object;
                            object = cipherUtil19;
                            bl = ((CipherUtil19)object).boolValue_1;
                            if (!bl2) break block1;
                            if (!bl) break block2;
                            bl = ((CipherUtil19)object).boolValue;
                        }
                        if (!bl2) break block3;
                        if (bl) break block2;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        bl = ((Entity)class_7462).method_24828();
                    }
                    if (!bl2) break block4;
                    if (!bl) break block5;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    bl = ((LivingEntity)ChatTypeDecoration).method_6128();
                    if (!bl2) break block4;
                    if (!bl) break block2;
                }
                bl = ElytraFly.elytraFly.timer_3.passed(500.0);
            }
            if (bl) {
                ((EventTravel)object2).setPitch(((Float)ElytraFly.elytraFly.numberSetting_23.getValue()).floatValue());
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    CipherUtil19.longValue = VectorUtil.calcUtil3_2(-5701145015689352086L, 2238444426432118300L, MethodHandles.lookup().lookupClass()).calcLong_10(33873678571520L);
                    var20 = CipherUtil19.longValue ^ 27842119942676L;
                    CipherUtil19.listOfObject = new Object[169];
                    CipherUtil19.listOfString_2 = new String[169];
                    CipherUtil19.doVoid_672();
                    CipherUtil19.map = new HashMap<K, V>(13);
                    CipherUtil19.setBool_31(true);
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
                    var18_3 = new String[3];
                    var16_4 = 0;
                    var15_5 = "Cx\u008c(w\u0007\u0000\u00f8\u00f8\u00d1\u009a\u0014\u00b3\u00c3%m\u00b5\u0012\u0085\u0015UB,M6\u0012W\u009a\u00cc,\u00f2\u00c8\u00a8\u001fA\u00ba\u00a3\u00b7\u00a4} \u00ee\u0004\u0094\u00b9\u0095\fdX\u00c8R\u00f3+\u0003\u008b\u00cc\u0016\u00b9>\u000b\u0006\u00a4\u0014\u00ad\u00e6^$tS\u00e3\u00ff\u00f4#\u0010\u0001\u00d8\u00e4\u00fdn\u00b57>\u00d9'\u00d1\u00a0Y\u00fe\u00d60";
                    var17_6 = "Cx\u008c(w\u0007\u0000\u00f8\u00f8\u00d1\u009a\u0014\u00b3\u00c3%m\u00b5\u0012\u0085\u0015UB,M6\u0012W\u009a\u00cc,\u00f2\u00c8\u00a8\u001fA\u00ba\u00a3\u00b7\u00a4} \u00ee\u0004\u0094\u00b9\u0095\fdX\u00c8R\u00f3+\u0003\u008b\u00cc\u0016\u00b9>\u000b\u0006\u00a4\u0014\u00ad\u00e6^$tS\u00e3\u00ff\u00f4#\u0010\u0001\u00d8\u00e4\u00fdn\u00b57>\u00d9'\u00d1\u00a0Y\u00fe\u00d60".length();
                    var14_7 = 40;
                    var13_8 = -1;
lbl24:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
lbl26:
                    // 1 sources

                    while (true) {
                        var18_3[var16_4++] = CipherUtil19.calcString_600(var19_9).intern();
                        if ((var13_8 += var14_7) < var17_6) {
                            var14_7 = var15_5.charAt(var13_8);
                            ** continue;
                        }
                        break block12;
                        break;
                    }
                    v3 = ++var13_8;
                    var19_9 = var11_1.doFinal(var15_5.substring(v3, v3 + var14_7).getBytes("ISO-8859-1"));
                    ** while (true)
                }
                CipherUtil19.listOfString = var18_3;
                CipherUtil19.listOfString_1 = new String[3];
                CipherUtil19.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v4 = SecretKeyFactory.getInstance("DES");
                v5 = new byte[8];
                v6 = v5;
                v5[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v6 = v6;
                    v6[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v4.generateSecret(new DESKeySpec(v6)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[5];
                var3_13 = 0;
                var4_14 = "\u00e9I6\u00ae\u0090\u009dI\r<\f\u0089\u0086\u000f\u00bd\u0001\u00ba\u00a9\u000b0\u001abY\u0099\u0014";
                var5_15 = "\u00e9I6\u00ae\u0090\u009dI\r<\f\u0089\u0086\u000f\u00bd\u0001\u00ba\u00a9\u000b0\u001abY\u0099\u0014".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v7 = var6_12;
                    v8 = var3_13++;
                    v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v10 = -1;
                    break block13;
                    break;
                }
lbl62:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00fd\u0088F6\u00cb9\u00ae\u00a5\u0090#\u0085\u00d9\u00c2\u0097J\u001f";
                    var5_15 = "\u00fd\u0088F6\u00cb9\u00ae\u00a5\u0090#\u0085\u00d9\u00c2\u0097J\u001f".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v7 = var6_12;
                        v8 = var3_13++;
                        v9 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v10 = 0;
                        break block13;
                        break;
                    }
                    break;
                }
lbl75:
                // 1 sources

                while (true) {
                    v7[v8] = v11;
                    if (var2_16 < var5_15) ** continue;
                    break block14;
                    break;
                }
            }
            var8_18 = v9;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v11 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v10) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl88:
                // 1 sources

                ** continue;
            }
        }
        CipherUtil19.listOfLong = var6_12;
        CipherUtil19.listOfInteger = new Integer[5];
        CipherUtil19.CONST_2431 = new CipherUtil19();
    }

    public CipherUtil19() {
        long l = longValue ^ 0x66220A464807L;
        CipherUtil19 cipherUtil19 = this;
        cipherUtil19.boolValue_1 = 5 >> 3;
        cipherUtil19.boolValue = 3 ^ 3;
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void setEventUpdate(EventUpdate var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void doVoid_671() {
        long l = longValue ^ 0x1ED012A8177AL;
        boolean bl = CipherUtil19.isEnabled_1383();
        boolean bl2 = ElytraFly.elytraFly.boolValue_1;
        if (bl && bl2) {
            CipherUtil19.plainSite_829(8741392442307142517L, l).getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath(null);
            bl2 = CipherUtil19.plainSite_830(8741392442307142517L, l).getPrimaryBaritone().getPathingBehavior().cancelEverything();
        }
        CipherUtil19.CONST_2431.boolValue_1 = 2 & 5;
        if (!bl) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    public static void setBool_31(boolean bl) {
        boolValue_2 = bl;
    }

    public static boolean isEnabled_1383() {
        return boolValue_2;
    }

    public static boolean isEnabled_1384() {
        boolean bl = CipherUtil19.isEnabled_1383();
        return !bl;
    }

    private static IdentifierException calcclass_151_309(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_600(byte[] byArray) {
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

    private static String calcString_601(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x950;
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
            CipherUtil19.listOfString_1[n2] = CipherUtil19.calcString_600(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_802(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil19.calcString_601(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_903(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_802(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6674;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            CipherUtil19.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_803(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CipherUtil19.calcInt_802(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_904(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_804(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 18;
            case 2 -> 61;
            case 3 -> 54;
            case 4 -> 22;
            case 5 -> 57;
            case 6 -> 43;
            case 7 -> 11;
            case 8 -> 5;
            case 9 -> 13;
            case 10 -> 14;
            case 11 -> 1;
            case 12 -> 36;
            case 13 -> 12;
            case 14 -> 35;
            case 15 -> 25;
            case 16 -> 19;
            case 17 -> 32;
            case 18 -> 17;
            case 19 -> 16;
            case 20 -> 59;
            case 21 -> 9;
            case 22 -> 40;
            case 23 -> 49;
            case 24 -> 4;
            case 25 -> 2;
            case 26 -> 39;
            case 27 -> 46;
            case 28 -> 31;
            case 29 -> 24;
            case 30 -> 6;
            case 31 -> 37;
            case 32 -> 3;
            case 33 -> 44;
            case 34 -> 56;
            case 35 -> 10;
            case 36 -> 48;
            case 37 -> 15;
            case 38 -> 52;
            case 39 -> 30;
            case 40 -> 51;
            case 41 -> 23;
            case 42 -> 21;
            case 43 -> 20;
            case 44 -> 45;
            case 45 -> 63;
            case 46 -> 7;
            case 47 -> 55;
            case 48 -> 62;
            case 49 -> 50;
            case 50 -> 38;
            case 51 -> 29;
            case 52 -> 26;
            case 53 -> 53;
            case 54 -> 60;
            case 55 -> 42;
            case 56 -> 34;
            case 57 -> 27;
            case 58 -> 58;
            case 59 -> 0;
            case 60 -> 33;
            case 61 -> 28;
            case 62 -> 8;
            default -> 41;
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
        CipherUtil19.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_672() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "J\u001fKd\\nV\u0005I8FzF\u0006\u0002)Br@\u0003XdGvU\u0001\u0002\u022e";
        objectArray[1] = Boolean.TYPE;
        CipherUtil19.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        CipherUtil19.listOfString_2[2] = "java/lang/Void";
        objectArray[3] = "$\u0016uc/w$\u0016b?#x>]b!#m9,2tt+";
        objectArray[4] = "\u0003]\u0004\u0002\u001c\u0005\u0003]\u0013^\u0010\n\u0019\u0016\u0013@\u0010\u001f\u001egB\u001fHH\u000eT\u0011_\u00023_\f@";
        objectArray[5] = "PGXuQ#PGO)],J\fO7]9M}\u001bo\n";
        objectArray[6] = "D\"nw\t:Z*t8h?Z*wxF#";
        objectArray[7] = "9\u0002.::,9\u00029f6##I9x66$8h d";
        objectArray[8] = Double.TYPE;
        CipherUtil19.listOfString_2[8] = "java/lang/Double";
        objectArray[9] = "#^?O$G(Q.\u0000HD&S,Od";
        objectArray[10] = "M\u001cTYn~F\u0013E\u0016\u000fpM\u0018AL";
        objectArray[11] = "SqMlA\tOkO0[\u001d_h\u0004!_\u0015Ym^lZ\u0011Lo\u0004\u0132";
        objectArray[12] = "J~ng\u0000'Vdl;\u001a3Fg'*\u001d @\"z,\u0006&Lbng<'Hnl;!7Qx`'\u0015";
        objectArray[13] = "<x\u0002C~9<x\u0015\u001fr6&3\u0015\u0001r#!BG[$e";
        objectArray[14] = "'I\u001f\r[\u000e'I\bQW\u0001=\u0002\bOW\u0014:sZ\u0011\u000fP";
        objectArray[15] = "\b\u001fg\\c,\b\u001fp\u0000o#\u0012Tp\u001eo6\u0015%!A6";
        objectArray[16] = "u,ajY\u001ek${%\u0011\u001eq.cb\u0018\u00051\u001den\u0013\u0002|,cn";
        objectArray[17] = "89\u0000**'89\u0017v&(\"r\u0017h&=%\u0003G=qx";
        objectArray[18] = "%\u007fRU\u00141%\u007fE\t\u0018>?4E\u0017\u0018+8E\u0014CM`oyJ\u001a\n+\u0014(\u001eO@";
        objectArray[19] = "\tZ\u001fy\u0000\"\u0015@\u001d%\u001a6\u0005CV4\u001e>\u0003F\fy\u0013'\u000f\u0006\r>\\ \u000fF\u001c8\u0005y\u0005G\u0016#\u0017/\u0012\u0006;8\u001c#\u0003P\f\u0016\u0011#\u000fG\u0016";
        objectArray[20] = "wwDN\u0013\u0002|xU\u0001n\u001ao\u007f\\H";
        objectArray[21] = "\\y0^%Y@c2\u0002?MP`y\u00138^V%$\u0015#XZe0^\u0015C\\g2\u00119\u007fV\u007f#\u00199K";
        objectArray[22] = "\u001dcV!>P\u0016lGn]]\u0003j";
        objectArray[23] = Integer.TYPE;
        CipherUtil19.listOfString_2[23] = "java/lang/Integer";
        objectArray[24] = "f\u00168\u001f\n/j\u0012d\u0017\u000e)*\u0007+\u0002\u0016)j\u0010d\u0015\u001f,gY\u0003&\u001f4l\u001e$\u0011=/j\u00038\u0019\u0012\re\u0019+\u0011\u001b2";
        objectArray[25] = Float.TYPE;
        CipherUtil19.listOfString_2[25] = "java/lang/Float";
        objectArray[26] = "\u000ezu4!y\u0002~)<%\u007fBkf)=\u007f\u0002|)::w\u0000h)\u001a:w\u0000C]";
        objectArray[27] = "6b\u00050\u0000'*x\u0007l\u001a3:{L}\u001e;<~\u00160\u0013\"0>\u0017j\u001b>*>\r|\u00187:d\u00110\">8i\u0007l;<)e\u0016";
        objectArray[28] = "C#\f\f-[C#\u001bP!TYh\u001bN!A^\u0019K\u001bu\u000b\t%\u0014C3ArtL\u0010";
        objectArray[29] = "@+ LS\u001b\\1\"\u0010I\u000fL2i\u0001M\u0007J73LH\u0003_5i\u01b4";
        objectArray[30] = "\u000f\u0007\u001dL@G\u0003\u0003ADDAC/-DFA\u0019\t\u0001@";
        objectArray[31] = "\\n\u0011t]<PjM|Y:\u0010\u007f\u0011rJ6M|MTj&M{\fpn<_c3oF0[|\u0010";
        objectArray[32] = "0x\u007f\u000e\u0005\"<|#\u0006\u0001$|[l\u0015\u00189=wh&!\u0004";
        objectArray[33] = "W(&e7.[,zm3(\u001b\u0000\u0016m1(A&:i\u00133Z?=h&3";
        objectArray[34] = "d@^T>\u0005xZ\\\b$\u0011hY\u0017\u0019#\u0002n\u001cJ\u001f8\u0004b\\^T\t\u001e~_j\u001f8\u0004b\\^";
        objectArray[35] = "/*\u001d(]y/*\ntQv5a\njQc2\u0010Z?\u0005)e,\u0005gCc\u001e|P0\u0000";
        objectArray[36] = "\u0015]h%Qr\u0015]\u007fy]}\u000f\u0016\u007fg]h\bg->\r";
        objectArray[37] = "x3y\u0002wjt7%\nsl40n\u0003bss=yEJU{&c\u0002mbX7c\nulu ";
        objectArray[38] = "T\u00120%z\u0019H\b2y`\rX\u000byhd\u0005^\u000e#%i\u001cRN1ni\u0018N\u00122%e\u0003_\u0015;n&8T\u00070gm\rY\f2Fg\bN\f2";
        objectArray[39] = "D=@!.)X'B}4=H$\tl05N!S!=,BaR{50Xawc=%N=r{50X";
        objectArray[40] = "m\u0013\tH?Cq\t\u000b\u0014%Wa\n@\u0005\"DgO\u001d\u00039Bk\u000f\tH\u001eSv\u0015\u0007\b*";
        objectArray[41] = "C.>u\u0010~H!/:z}\\-$q";
        objectArray[42] = "[Q\u0005fw\\[Q\u0012:{SA\u001a\u0012${FFkG{.";
        objectArray[43] = "B]\u001ehO\u000bB]\t4C\u0004X\u0016\t*C\u0011_gXs\u001bT";
        objectArray[44] = "\u0011>";
        objectArray[45] = "P}#\u000e\u0006g\\y\u007f\u0006\u0002a\u001c\u007f>\n\u001fi\\x\u007f\n\u0013fS{4\u0015\\Aqs<\n\u0013fVQ0\t\u0013oWn";
        objectArray[46] = "wz*I4Fwz=\u00158Im1=\u000b8\\j@mVi";
        objectArray[47] = "\u0002 \"\bEy\u000e$~\u0000A\u007fN11\u0015Y\u007f\u000e&~\u0006^w\f2~&^w\f";
        objectArray[48] = "tq6]E\u0019xujUA\u001f8`6[R\u0013ecj}s\u0017dy0[_\u0013Fb+WT\u0005e";
        objectArray[49] = "Y>e\b?9R1tGX;G:t\fc";
        objectArray[50] = "\u0005)}~P\u0006\u00193\u007f\"J\u0012\t043N\u001a\u000f5n~\u0464";
        objectArray[51] = "p\u0013yV*Yl\t{\n0M|\n0\u001b7^zOk\f1@lOS\u0019,DJ\u0015w\u0014+";
        objectArray[52] = ";e\u0011\u001b\u0013O0j\u0000T~K0v4\u001fLV4j\u0004\u001f";
        objectArray[53] = "nK!\u000f)\u001erQ#S3\nbRhB7\u0002dW2\u000f:\u001bh\u00173U2\u0007r\u0017\u0005I:\u001fTM/M(";
        objectArray[54] = "9\r6\u0010.=%\u00174L4)5\u0014\u007f]0!3\u0011%\u0010=8?Q\u0016R3*7\u0013\"";
        objectArray[55] = "\u0001^\u00117\u007fT\u001dD\u0013ke@\rGXzbS\u000b\u0002\u0003mdM\u001d\u0002\"p`D\u001c";
        objectArray[56] = "*y^\u0003\u0005&6c\\_\u001f2&`\u0017N\u001b: eM\u0003\u0016#,%\\[\u0012=1x\u0017]\u001b2<nK\u00032% eM}\u001b2<nKx\u00077$\u007f\\";
        objectArray[57] = "8m3,MD3b\"c%D=m1";
        objectArray[58] = "\u001c\u0000\"2-O\u0000\u001a n7[\u0010\u0019k\u007f3S\u0016\u001c12>J\u001a\\ j:T\u0007\u0001kl3[\n\u001772\u001aL\u0016\u001c1H-[\u0005\u0017)";
        objectArray[59] = "X\u001fsMR\u0000\u0005Vu\u0012 \u0000\u000fSiJL2[\u00106\u001d\u001beY\u001fwDN\u0007_D{@ ";
        objectArray[60] = "g\u001bDB\f)%\u0002\u0007\u001a<.1\u001cVBP\u001cf\\\u0006\u001f\fK%YF[M+ XF%";
        objectArray[61] = "B-`r7\u001b\u0005ebwj#\u0003~u5aO{*u4q\u001e\nfn(f#\u0002.~0}C\u0007/~N";
        objectArray[62] = "f(^y_9!tUb1b!\u0010E\u007fJn<4?k\bs$9_n\tsZ";
        objectArray[63] = "Q@3? BTD6)BK\u0001\u0000m*.yUD6tB\u0013\u0017\u0006pp3_\f\u001agM\u007fU\u0016\u00010<3N\n\u0016\rp9T\u0011A|<\"H\u0006|0q|\\\u000e\u00105uyJl";
        objectArray[64] = "}.G,sC(eF>\u0001B$xF*hN\u001dvF:l(:&R9pH?'RG";
        objectArray[65] = "L\u0010\u00038_\"\u000bL\b#1w\u001d\fbl[ \u001a\u0016R3U(\u0014p";
        objectArray[66] = "\u0004Cm\r<{[QtKB\u0107;\u000bv]>+I\\:Sy";
        objectArray[67] = "$a>P.\u00045tlWR\u0565_s?[,\u0015?v>[R";
        objectArray[68] = "\b_\u0000F\u00180WM\u0019\u0000f\u02fb7\u001eS\u0017Zd\u000fY\u001b\u0015_9";
        objectArray[69] = "wo\u001f|\u0010q/o\u001f>k%+w\u0003e\u0007\u0017\u007f;[=V@/7\r:\u0015*-w\rck}z5\u0011`\u0007x~0\u0007\u0002V|xy\u0001nSx}ock\u0004x*1\u001cx\u001a8$\u000b\t?Z/9t\u0003o\u0011 F6\u0018x\u0016}7z\u0003d\u0001@-6\u0006k\u0002|)y\u001csk";
        objectArray[70] = "Fh\u0014-.\u0018\u0010v\b?\u0015LL}\u000e9B\u001b\u0017!Zo\u0015IUn\u0012n/\u001fKr\u0000";
        objectArray[71] = "\u0004\u0004<U\fZ\u0018\u001bu\u0012v\u0012h\u0010a\u0004\u0012\\\u0013\u001at\u0013\u0017>\u0005\u0010`\f\u0014E\u000f\u0005w\tv";
        objectArray[72] = "crr3\b+<`kuv\u01fe\\d m\u0007;2n}s\f";
        objectArray[73] = "\u0015x3\u0011foJj*W\u0018\u039f*naOi\u007fDd<Qb";
        objectArray[74] = "!W\u0017\u0005H?'\f\u001b\u0001&0c\u001a\u0000\b]]%\rQ\u0006@mz\u0003Y\b&$#\u0017\u0017\u001dF!\"\u0017i";
        objectArray[75] = "0\u0004,a=a:\u0011;d_f:-'z2`\u0016\u0000;h_w0\u0005$g$}%\u0012!\u0005";
        objectArray[76] = "\"T(\n\u0000a/I)W>j&V\u0011\u0000^yu\u001c.VT`(-~\u000fD:}\u0012(\u0005]gL";
        objectArray[77] = ">{2c\u0002\u00037o)w8^6p7CUP<m7X^p6m7c__Q7+xSUkpwsH;";
        objectArray[78] = "|zxy5Bod8w\u000fXxi rcj,%p-3=()~gmQ--{q\u000fTz-,/pGdm\"\u0015";
        objectArray[79] = "$\u0014O\u0011cBf\r\fISEr\u0013]\u0011?w$Q\u0001Km \u007f\u0013O\u00111O|UQ\u001dS\u0019f\u0001_\u0019o\u001d{^Mv";
        objectArray[80] = "2*\\?W#*)@c>+>hj_Q$)-\u000b`\u0007.0p:";
        objectArray[81] = "?-V\u000by\b&{D\u0015@\u00034=v\u000f:\u0002/!P\u0014)\u0007\u001c N\u0015<c$\u007fF\u00161\u0003!~Fh";
        objectArray[82] = "\u0015\u001d\u0018\u0012&0\u0006MSDE2\u0017IL\u0015\u0012eM\u0018\u0018y&eFOK\u001555\r\u0019";
        objectArray[83] = "y\u0013%G8D&\u0001<\u0001F\u018cF\u0005w\u00197T(\u000f*\u0007<";
        objectArray[84] = "'\u0012\u0017_s\u00144\fWQI\u000e#\u0001OT%<\u007fL\u00103tWp\u000fM_qSu\u0019/Z&S\"GPI8\u0013,}";
        objectArray[85] = ";2 \u0006[)8a8\u000e*\u000b\u0011\u0013\u001e-vS;2 \u0006[)8a8\u000e";
        objectArray[86] = "G\tt.[V\u0018\u001bmh%\u010cx\b$a[H\u0018\r%a";
        objectArray[87] = "\f0\u00020|\u000f\nvL9\f\u001e\u00021w|w\r\b(sfe\u001577[ja\n\u0014MY80\u001c\u0006w]lpIo";
        objectArray[88] = "xW@a\u001e }SEw|\"$\u0006\u001a\u007f+u~VF\u0013A7?\u0016Cb\r,#\u0001";
        objectArray[89] = "?\u00177y\u0012\u0001`\u0005.?l\u04fd\u0000V'(\u000e\u0001<R:w\u001cn";
        objectArray[90] = "w9S\u0002||)*V^\u001ei\u007f?n@yxs/[@\u001ec`\u007f_Zo`-s\f:";
        objectArray[91] = "ZAC\bNI\b[Up\u05a0.\u0013\bB\u000eXN\u0016\tB";
        objectArray[92] = " @\u0014\u0000\u007ff-]\u0015]A~)DK\tAd2KJ\u0007.gtUFe.d4\u0000\u001cZxn-]-";
        objectArray[93] = "W\u0004KE5Z\b\u0016R\u0003K\u0160h\u001b\u0012\u0013vI\u0012FD\u0011t";
        objectArray[94] = "j'j 's6!{<Gol(q/\u001082x(sGfo:v#5:i+j";
        objectArray[95] = "\b\u00076\fw\u0003Z\u001d tyd@\u0017}\u001fz\u0005BJ~\u001e\u0010\u001cXM,\u001eq\u001e\u0005N-t";
        objectArray[96] = "lz. d\u0014j<`)\u0014\u0005b{Hxh\nna\u007fZs\fs}wuQ\u0003in\u007f|nj`wik.Ricr\u007f\u0014";
        objectArray[97] = "j\u007fOV~Z5mV\u0010\u0000\u042bU7T\u0006|\n'`\u0018\b;";
        objectArray[98] = ">U{v-\n,B6 \u0012\f/M-$v*8F<8n\u0007'M)Ik^6U7)n_6+";
        objectArray[99] = "\u0000\u00028^zC\u001eZ2@AE\u0001f:M.@\u0017V][xT\u0004K=^yTz";
        objectArray[100] = "c2_&\u00107ke\u000f)~ctpr~\u0006qe\fQs\u001eo gH%\fq\u0019";
        objectArray[101] = "r\u0003p\u001ae^-\u0011i\\\u001b\u00c9M\u0002 Ue@-\u0007!U";
        objectArray[102] = "\u0007;k|#1U!}\u0004\u038aVNrjz56Ksj";
        objectArray[103] = "\u000eLJ4M@\u0016OVh$H\u0002\u000e~TKG\u0015K\u001dk\u001dM\f\u0016,";
        objectArray[104] = ":\u000b')\u0002\t9X?!s9\u001e<\u001c\u0004>s:\u000b')\u0002\t9X?!";
        objectArray[105] = "ORvv.\u0010\u0010@o0P\u0465pE\u007f3iNO\u0013u*4";
        objectArray[106] = "\u0012\u0006@C<\u0002P\u001f\u0003\u001b\f\u0005D\u0001RC`7\u0017D\b\u0014\f\u0019\u0010\rLUl\u001c\u0011\r2";
        objectArray[107] = "\u0000\u001eQ%+c\u0011\u000b\u0003\"Wl\u0016\t773~\u0016uV4oi\u001dE\t:gg{";
        objectArray[108] = "\t6+Sb-[,=+\u03a1JY:(Lg%Z|6@";
        objectArray[109] = "H|A@>(\u0017nX\u0006@\u0446w}\u0011\u000f>6\u0017x\u0010\u000f@z\f~UB16\u0017bB\u007f";
        objectArray[110] = "*H@Y/ShQ\u0003\u0001\u001fT|ORYsf*\r\u000e\u0003 1qO@Y}^r\t^U\u001f\bh]PQ#\fu\u0002B>";
        objectArray[111] = "\u0006\u007f\r\\V\u0001\u00009CU&\u0010\b~k\u0004Z\u001f\u0004d\\'K\u001f\f|R\n\\\u007f\u001d|\u000eR\u0019\u0012\u000fkC\u0004&";
        objectArray[112] = "c\u0011Z\u0015Mte\u0010\u001bC0g\u007f\u0010\u0001H]Uq\t\u0016A06c\u0017\u0016\u0011Azx\u000b\u0001,";
        objectArray[113] = "/Q\u0015y\u001bE>DG~g\u01c1TC\u0014r\u0019T4F\u0015rg\u001c-TOm[\u00180\u000b]\u0002";
        objectArray[114] = "K1`8@\u001f\u0019+v@\u0405xK1`8@\u001f\u0019+v";
        objectArray[115] = "D}\u00130/\f\u0006dPh\u001f\u000b\u0012z\u00010s9@=Xg.nB:_%}\u0002G>Z3\u001f";
        objectArray[116] = "h\u001a]\u001fq37\bDY\u000f\u0273W\rTZ6mh[^Ck";
        objectArray[117] = "\u0014l\u001a\u0015vTFv\fm\u03a83]%\u001b\u0013`SX$\u001bm(JJ~\u0004Q,W\u0015lk";
        objectArray[118] = "{K\u0011\u001e+\u0004}ZL\\Z\u0000jZ@\u000662:\u001c\u001fQee{XI\u000e1\u0005v\u001a\u001a\nZ\\~HB\u000efXc\u0017Pa";
        objectArray[119] = "s\u0007\u007f-Jj!\u001diU\u012d\r:N~+\\m?O~U";
        objectArray[120] = "\u0019-8\u0010B\u0004\u001409M|\u001d\u00162\u0001H\u0007\u001c\nip\u0004\u001c\u0000\u001dT<\u000e\u0006\u001bJ%p\u0015\u001a\fw";
        objectArray[121] = "<,\u0010eqQ9(\u0015s\u0013XllNp\u007fj8(\u0014&\u0013\u0000=.\\u\u007f\u00059+J\u0017";
        objectArray[122] = "\u007f\u0019\u0019\\nK>FC\u001a0$=HU:`X-E)\u0002}V!GF\u0001;H-%\u0010\u001boF)\u0019\u0014\u00060TF";
        objectArray[123] = "C9q4\u0010\"F=t\"r \u001fh+*%wE8uFO5\u0004xr7\u0003.\u0018o";
        objectArray[124] = "\u0017]{[\u0002\u0004\u0012Y~M`\rG\u001d%N\f?\u0013Y\u007f\u0010`UQ\u001b8\u0014\u0011\u0019J\u0007/)]T\u0014\u0013'EXP\u0011\u0005E";
        objectArray[125] = "'S+;8\u0018xA2}F\u01a6\u0018Eye7\bvO${<";
        objectArray[126] = "\r*\u0017\u0002?_R8\u000eDA\u04f22m\u0006T~N]2\u0014M8";
        objectArray[127] = "\u001b[&oxoDI?)\u0006\u0121$Zv xqD_w ";
        objectArray[128] = " *7ZB[$e-B+\u0002&k2TG0r(m\u0003\u0010gp',ZE\u0005v| ^+";
        objectArray[129] = "\u0003\u001bQ)\u0015]\u000bL\u0001&{\t\u0014Yqv\u0001\u000b\u0012Y\\p\u001d\u000f\u001d~Ez\u0016\ny\u001eFe\u001cV\u001b\\_&Df\u0019YOp\u0019\t\u001a\u001fQ|{[\u0002_@*\n\u0017\u0019CW\u0017\u001b\u001a\u000bB_x\u0018\\\u0015N=w\u0007\u0014\u001eGRtA\n\u0012%@k\u0014\u0018\u0015ZFyA\u0000y";
        objectArray[130] = "R`U&8tT&\u001b/He\\a p-oX{\u0007R!lXr\u0006mHtKx\u001b(ppIv\u0014\u0017";
        objectArray[131] = "@L\u001dSU+EH\u0018E7\"\u0010\fCF[\u0010DH\u0019\u001a7z\u0006\n^\u001cF6\u001d\u0016I!\n<\u0007\r\u001ePF'\u001b\u001a#\u001cL=\u0000MRPW!\u0017p\u001e\u001d\t5\u001f\u001c\u001b\u0019\f#}";
        objectArray[132] = "zE\\_q\u0015\u007fAYI\u0013\u001c*\u0005\u0002J\u007f.~A[\u001c\u0013D{G\u0010O\u007fA\u007fB\u0006-.Ey\u000b\u0000A+A|\u001db";
        objectArray[133] = "l-tIBv3?m\u000f<\u036cSeo\u0019@&!2#\u0017\u0007";
        objectArray[134] = "\u000eIo@5(G\f*B=NY\u0016qN9\u0010^\u0016kJE.K\u0000qE*-\r\u001e}'";
        objectArray[135] = " \u00190\"l7#J(*\u001d\n\r=M'w0%\u00027$$(-";
        objectArray[136] = "Zb6@\u0002Q\u0005p/\u0006|\u018ae*-\u0010\u0000\u0001\u0017}a\u001eG";
        objectArray[137] = "KH\u001ak\u001aPEGU'`RU\u001b\fz7\u0005\u000bLT\u0016[GF\u0011Xt\u0019^\u0005I";
        objectArray[138] = "\u000fa\rXG\u001b\u0002|\f\u0005y\u0010\u000bc4\u0000\u0002\u0003\u001c%EL\u0019\u001f\u000b\u0018\tF\u0003\u0004\\iE]\u001f\u0013a";
        objectArray[139] = "-L\u000fiP\u001e)\u0018O<9_%\t|cP@\u0001\u0013_\\PX(uLzT\u0015r\u000e\t~FKHLJj[KtHW5I$";
        objectArray[140] = ",O\u001e<g\u0010!R\u001faY\u0019%M'd\"\b?\u000bV(9\u0014(6\u001a\"#\u000f\u007fGV9?\u0018B";
        objectArray[141] = "\u00135X=*\u001f\u0005vL{\u0010\u0013\u00025X!y\u000e%'E(\u0010\u0012\u000e\"D'k\u0018\u001b5AE";
        objectArray[142] = "2MKX6Em_R\u001eH\u0151\r[\u0019\u00069UcQD\u00182";
        objectArray[143] = "YC:/\r\u0005XO;r1ZN\u0002\u0018+UFE~)\"K\u0002\u0019A\u007f(R_(";
        objectArray[144] = "_0A`\u001eG\u0000\"X&`\u0289`&\u0013>\u0011W\u000e,N \u001a";
        objectArray[145] = "L7-qYU\u0013%47'\u0476s\u007f6![\u0005\u0001(z/\u001c";
        objectArray[146] = "\\K\u0005\u001dB\\Z\u0010\t\u0019,P\u0006\u0016\u001f\u0018{\u0007\\@@t\u0017\u000e\u0019\u0012\u0015\u0016\u0011U\u0015\u0016";
        objectArray[147] = "GHq\u0002d\u0004\u0018ZhD\u001a\u0211x\u0000jRfT\nW&\\!";
        objectArray[148] = "\u007f_Mj\nSl\u001aCp{\u0256\u000e\u001d\u001e7\tMb\u0018\u001a2\u001f/3\u001c\u001c{\u0019C6\u0018\u0019m{Hl_Ai\t\u0014jN]\t\u0018\u0016>KAe\u000bFu\u001d\"`GA6^Hb\u0007Ao \u00189\u0001O|EEp\u0007\u0010\u000e";
        objectArray[149] = "\u001c\u001dkvh6N\u0007}\u000e\u0210QL\u0011him>OWve";
        objectArray[150] = "\u001f2~> \u001b\u001c\u007frm@\u0005\u0017<\u001a-!\u000f\u0013:3\u001d)\u0010\u001b<%1-j\u0019=|f0\u0014\u001f{2o@";
        objectArray[151] = "]5\u0018v;~^f\u0000~JiG\"\ft1\u0004\u00015]z,4^;UtJ}\u0007/\u001ba*x\u0006/e";
        objectArray[152] = ".\u001cj\u0003$,|\u0006|{\u0095KgUk\u00052+bTk{";
        objectArray[153] = "\f\u0004`8\b\"\u0001\u0019ae6<\u0005'01W)\u0004\u0006Y`M:\u001f@(,V&\b}d&L=_\f(=P*b";
        objectArray[154] = "?g \u0019\u0016\u007f`/5G\u0005\u0012}0.y\bnm=RA\u0015`a?=BS~m]kX\u0007piaoEXb\u0006";
        objectArray[155] = "{au4b\u001d$slr\u001c\u03efD)nd`M6~\"j'";
        objectArray[156] = "\u0006\u007fTN|0Df\u0017\u0016L7PxFN \u0005\u0006:\u001a\u0014qR]xTN.=^>JBL";
        objectArray[157] = "E\u0004' L/J\na%wr7\u0019v\"\u0013<L\u0013c5\u0016^Z\u0019w*\u0015%P\f`/w";
        objectArray[158] = "vd\b9Fyng\u0014e/pm=\u000b\u0015Ndz1\u00128Hx\u0017gRg]|{bVbK\u001ew&\u001c>Mqt`\u00022/#l \u0013d^ow<\u0004YN q:\u0007>V#mfn";
        objectArray[159] = "${\u001b\u00199\u0016fbXA\t\u001a~m\r\u0012^O.<U~u\u0019.\u007f\u0018\u001fs\bs=";
        objectArray[160] = ")_ZH\"\\vMC\u000e\\\u0460\u0016\u0017A\u0018 \fd@\r\u0016g";
        objectArray[161] = "\nF\u0006\u001a\fOH_EB<H\\A\u0014\u001aPz\n\u0003H@\u0000-QA\u0006\u001a^BR\u0007\u0018\u0016<";
        objectArray[162] = "}+IZ!2n5\tT\u001b(y8\u0011Qw\u001a-|I\u0007\u001bpo>\f\u000bj<t\"\u001b6&6n9LGj-r.q\u000b`7iy\u0000G{+~D\u0018Y#!.;\u000bGc/\u0014";
        objectArray[163] = "\u0003x\u0016sac\tm\u0001v\u0003s\ts\u0006~b~\u0015\u0015C/l(\u0010t\u000b'c}^\u0015\u0003.sf\u001fu\u0006/s\u0018";
        objectArray[164] = "\u001f2\u0017$P\u0019\u001bfWq9B\u0001B@5X]\u0017\u000bRpI]\u000bkWqI#";
        objectArray[165] = "s0RD\u0011~,\"K\u0002o\u0516L&\u0000\u001a\u001en\",]\u0004\u0015";
        objectArray[166] = "Y\u0000-^/D\u001fA|@=!\u0018C F:!\rT-D$Z\u0007A:AF\u0018\u0019W#Oz\u001c\u0004\b1 ";
        objectArray[167] = "\u0016%q\u0016$Y\u0012'\u007f\u0019\u001b\f\u00182\u007f\u001bg\fh2y\n\u007f\u0003\u00138l\u001dza\u0011fd\u0018j\u0001\u0014gdf";
        Object[] objectArray2 = objectArray;
        objectArray[168] = "-D\u0004@\u00046x\u001aOZ\u0010Qq\u0016tGV#i\u0007\u0018IYl%";
    }

    private static Class calcClass_594(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil19.calcInt_804(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil19.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1782(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1783(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1784(long l, long l2) {
        int n = CipherUtil19.calcInt_804(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil19.calcClass_594(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil19.calcClass_594(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil19.calcField_1782(clazz3, string2, clazz2)) != null) {
                    CipherUtil19.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil19.calcField_1783(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil19.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil19.calcClass_594(741977255246277L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1782(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1783(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1784(long l, long l2) {
        int n = CipherUtil19.calcInt_804(l, l2);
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
                clazz3 = CipherUtil19.calcClass_594(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil19.calcClass_594(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil19.calcMethod_1782(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil19.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil19.calcClass_594(741977255246277L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil19.calcMethod_1783(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil19.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil19.calcClass_594(741977255246277L, 0L);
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

    private static MethodHandle calcMethodHandle_594(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'e' || c == 'z' || c == '\u00e5' || c == 'T') {
                field = CipherUtil19.calcField_1784(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'e' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'z' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil19.calcMethod_1784(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'k' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_803(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil19.calcMethodHandle_594(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_905(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_821(int n, long l) {
        CallSite callSite = siteCS_821;
        if (callSite == null) {
            callSite = siteCS_821 = CipherUtil19.calcCallSite_903(MethodHandles.lookup(), "u", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_822(long l, long l2) {
        CallSite callSite = siteCS_822;
        if (callSite == null) {
            callSite = siteCS_822 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_823(int n, long l) {
        CallSite callSite = siteCS_823;
        if (callSite == null) {
            callSite = siteCS_823 = CipherUtil19.calcCallSite_903(MethodHandles.lookup(), "u", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_824(long l, long l2) {
        CallSite callSite = siteCS_824;
        if (callSite == null) {
            callSite = siteCS_824 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_825(int n, long l) {
        CallSite callSite = siteCS_825;
        if (callSite == null) {
            callSite = siteCS_825 = CipherUtil19.calcCallSite_903(MethodHandles.lookup(), "u", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_826(long l, long l2) {
        CallSite callSite = siteCS_826;
        if (callSite == null) {
            callSite = siteCS_826 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_827(long l, long l2) {
        CallSite callSite = siteCS_827;
        if (callSite == null) {
            callSite = siteCS_827 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_828(long l, long l2) {
        CallSite callSite = siteCS_828;
        if (callSite == null) {
            callSite = siteCS_828 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_829(long l, long l2) {
        CallSite callSite = siteCS_829;
        if (callSite == null) {
            callSite = siteCS_829 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_830(long l, long l2) {
        CallSite callSite = siteCS_830;
        if (callSite == null) {
            callSite = siteCS_830 = CipherUtil19.calcCallSite_905(MethodHandles.lookup(), "k", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil19.class, "calcObject_802", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil19.class, "calcInt_803", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil19.class, "calcObject_803", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

