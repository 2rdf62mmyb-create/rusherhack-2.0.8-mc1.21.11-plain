/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritoneProvider;
import baritone.api.Settings;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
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
import net.minecraft.core.BlockPos;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.CipherUtil11;
import org.rusherhack.client.impl.SettingUtil2;
import org.rusherhack.client.impl.Util9;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class GoalBlockUtil2
implements Util9 {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1198;
    private static /* synthetic */ CallSite siteCS_1199;
    private static /* synthetic */ CallSite siteCS_1200;
    private static /* synthetic */ CallSite siteCS_1201;
    private static /* synthetic */ CallSite siteCS_1202;
    private static /* synthetic */ CallSite siteCS_1203;
    private static /* synthetic */ CallSite siteCS_1204;
    private static /* synthetic */ CallSite siteCS_1205;
    private static /* synthetic */ CallSite siteCS_1206;
    private static /* synthetic */ CallSite siteCS_1207;
    private static /* synthetic */ CallSite siteCS_1208;
    private static /* synthetic */ CallSite siteCS_1209;
    private static /* synthetic */ CallSite siteCS_1210;
    private static /* synthetic */ CallSite siteCS_1211;
    private static /* synthetic */ CallSite siteCS_1212;
    private static /* synthetic */ CallSite siteCS_1213;
    private static /* synthetic */ CallSite siteCS_1214;
    private static /* synthetic */ CallSite siteCS_1215;

    @Override
    public void method(boolean bl) {
        long l = longValue ^ 0x56CCA4BE1C27L;
        boolean bl2 = bl;
        GoalBlockUtil2 goalBlockUtil2 = this;
        GoalBlockUtil2.plainSite_1198((long)8301058184377902443L, (long)l).assumeStep.value = bl2;
    }

    @Override
    public void setBool_28(boolean bl) {
        long l = longValue ^ 0x4A28EA72ABB6L;
        boolean bl2 = bl;
        GoalBlockUtil2 goalBlockUtil2 = this;
        GoalBlockUtil2.plainSite_1199((long)-4277763699848178950L, (long)l).assumeExternalAutoTool.value = bl2;
    }

    @Override
    public void setBool_27(boolean bl) {
        long l = longValue ^ 0x4D06B8D0A29L;
        boolean bl2 = bl;
        GoalBlockUtil2 goalBlockUtil2 = this;
        GoalBlockUtil2.plainSite_1200((long)7295016026268414821L, (long)l).assumeWalkOnWater.value = bl2;
        GoalBlockUtil2.plainSite_1201((long)7295016026268414821L, (long)l).assumeWalkOnLava.value = bl2;
    }

    @Override
    public void method(double d, double d2, double d3) {
        block0: {
            long l = longValue ^ 0x5B62E2D2CEBDL;
            Setting[] settingArray = SettingUtil2.getSettingArray_24();
            GoalBlock goalBlock = new GoalBlock((int)d, (int)d2, (int)d3);
            GoalBlockUtil2.plainSite_1202(-6796710765463354415L, l).getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath((Goal)goalBlock);
            Setting[] settingArray2 = settingArray;
            if (Setting.isEnabled_2550()) break block0;
            SettingUtil2.setSettingArray_24(new Setting[4]);
        }
    }

    /*
     * Exception decompiling
     */
    public static String getString() {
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

    @Override
    public void setClass_2338(BlockPos object) {
        long l = longValue ^ 0x13FC6368B09DL;
        GoalBlockUtil2 goalBlockUtil2 = goalBlockUtil22;
        GoalBlockUtil2 goalBlockUtil22 = object;
        object = goalBlockUtil2;
        goalBlockUtil22 = new GoalBlock((BlockPos)goalBlockUtil22);
        GoalBlockUtil2.plainSite_1209(-2338086122220831247L, l).getPrimaryBaritone().getCustomGoalProcess().setGoalAndPath((Goal)goalBlockUtil22);
    }

    public GoalBlockUtil2() {
        long l = longValue ^ 0x182A105A3764L;
        GoalBlockUtil2.plainSite_1210(6373852247347116552L, l).getPrimaryBaritone().getPathingControlManager().registerProcess((IBaritoneProcess)new CipherUtil11());
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            int n;
            block2: {
                Object object2;
                long l = longValue ^ 0x4008A0917116L;
                GoalBlockUtil2 goalBlockUtil2 = object2;
                object2 = object;
                object = goalBlockUtil2;
                object2 = new EventBaritoneControl();
                Setting[] settingArray = SettingUtil2.getSettingArray_24();
                GoalBlockUtil2.plainSite_1211(2163510314810595698L, l).post((Event)object2);
                Object object3 = object2;
                CipherUtil11.boolValue = ((EventCancellable)object3).isCancelled();
                n = ((EventCancellable)object3).isCancelled();
                if (settingArray == null) break block2;
                if (n == 0) break block3;
                n = 3 >> 1;
            }
            CipherUtil11.boolValue = n;
        }
    }

    @Override
    public void setString(String object) {
        long l = longValue ^ 0x56A28ECDF877L;
        GoalBlockUtil2 goalBlockUtil2 = object2;
        Object object2 = object;
        object = goalBlockUtil2;
        GoalBlockUtil2.plainSite_1212(-7536995726314375909L, l).getPrimaryBaritone().getCommandManager().execute((String)object2);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean isEnabled_15() {
        var1_1 = GoalBlockUtil2.longValue ^ 139583238408452L;
        var3_2 = SettingUtil2.getSettingArray_24();
        var4_3 = this;
        v0 = GoalBlockUtil2.plainSite_1213(-1867834959616637848L, var1_1).getPrimaryBaritone();
        if (var3_2 != null) {
            if (v0.getPathingBehavior().isPathing()) {
                return (boolean)(2 ^ 3);
            }
            v0 = GoalBlockUtil2.plainSite_1214(-1867834959616637848L, var1_1).getPrimaryBaritone();
        }
        v1 = this = v0.getPathingControlManager().mostRecentInControl();
        if (var3_2 != null) {
            if (v1.isEmpty()) {
                return (boolean)(3 & 4);
            }
            v1 = this.get();
        }
        this = (IBaritoneProcess)v1;
        v2 = this instanceof ICustomGoalProcess;
        if (var3_2 != null) {
            if (v2) {
                v3 = (ICustomGoalProcess)this;
                if (var3_2 != null) {
                    if (v3.getGoal() != null) {
                        return 3 >> 2;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            } else lbl-1000:
            // 3 sources

            {
                v3 = this;
            }
            v2 = v3.displayName().toLowerCase().contains(PlayerInput.calcString_111(GoalBlockUtil2.plainSite_1215(16009, 8561183111890102209L ^ var1_1)));
        }
        if (var3_2 != null) {
            if (v2) {
                return (boolean)(3 & 4);
            }
            v2 = this.isActive();
        }
        return v2;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                GoalBlockUtil2.longValue = VectorUtil.calcUtil3_2(-2297003378530847868L, -5715368562299222656L, MethodHandles.lookup().lookupClass()).calcLong_10(106086773055821L);
                GoalBlockUtil2.listOfObject = new Object[78];
                GoalBlockUtil2.listOfString_2 = new String[78];
                GoalBlockUtil2.doVoid_894();
                GoalBlockUtil2.map = new HashMap<K, V>(13);
                var0 = GoalBlockUtil2.longValue ^ 70907827595514L;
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
                var6_5 = "\u00cc\u00e0\u00a3B}l\u0085\u00ec\u00c8\u008e\u00f3\u0098.\u008bq\u00b3\u0083_9\u00e2\u00efH\u0083\u00b2\u00fa\u00c6\u00d9\u00cb:\u0002\u0019\u00b0 O\u0006y\n\u00bed]\u00d0:\u00a1\u00c0\u009d/\u00f9\u009f*a\u00e2\"s|\u00a58\u00dc\u00f8t\u00a8\u0019`\u00f32`";
                var8_6 = "\u00cc\u00e0\u00a3B}l\u0085\u00ec\u00c8\u008e\u00f3\u0098.\u008bq\u00b3\u0083_9\u00e2\u00efH\u0083\u00b2\u00fa\u00c6\u00d9\u00cb:\u0002\u0019\u00b0 O\u0006y\n\u00bed]\u00d0:\u00a1\u00c0\u009d/\u00f9\u009f*a\u00e2\"s|\u00a58\u00dc\u00f8t\u00a8\u0019`\u00f32`".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = GoalBlockUtil2.calcString_883(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00e0\u008d%\u009e\u00d6\u00ceoc\u00cc\nZ\u0085\u00d4s\u00da\u00b7 g^\u00b0\u00b0h\u00c9]Qn\u00ba\u00ff\u0088V\u00dco\u00a2\u00b9\u009b@2C\u00aa\u009c\u0085Gb\u00fcQ\u00e7{>`";
                    var8_6 = "\u00e0\u008d%\u009e\u00d6\u00ceoc\u00cc\nZ\u0085\u00d4s\u00da\u00b7 g^\u00b0\u00b0h\u00c9]Qn\u00ba\u00ff\u0088V\u00dco\u00a2\u00b9\u009b@2C\u00aa\u009c\u0085Gb\u00fcQ\u00e7{>`".length();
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
                    var9_3[var7_4++] = GoalBlockUtil2.calcString_883(var10_9).intern();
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
        GoalBlockUtil2.listOfString = var9_3;
        GoalBlockUtil2.listOfString_1 = new String[4];
    }

    private static IdentifierException calcclass_151_418(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_883(byte[] byArray) {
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

    private static String calcString_884(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F53;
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
            GoalBlockUtil2.listOfString_1[n2] = GoalBlockUtil2.calcString_883(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1107(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = GoalBlockUtil2.calcString_884(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1261(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1100(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 1;
            case 2 -> 37;
            case 3 -> 39;
            case 4 -> 46;
            case 5 -> 18;
            case 6 -> 34;
            case 7 -> 54;
            case 8 -> 38;
            case 9 -> 50;
            case 10 -> 9;
            case 11 -> 26;
            case 12 -> 19;
            case 13 -> 49;
            case 14 -> 47;
            case 15 -> 17;
            case 16 -> 0;
            case 17 -> 53;
            case 18 -> 15;
            case 19 -> 7;
            case 20 -> 5;
            case 21 -> 29;
            case 22 -> 4;
            case 23 -> 28;
            case 24 -> 8;
            case 25 -> 45;
            case 26 -> 43;
            case 27 -> 56;
            case 28 -> 2;
            case 29 -> 44;
            case 30 -> 63;
            case 31 -> 30;
            case 32 -> 33;
            case 33 -> 16;
            case 34 -> 22;
            case 35 -> 60;
            case 36 -> 62;
            case 37 -> 61;
            case 38 -> 36;
            case 39 -> 25;
            case 40 -> 27;
            case 41 -> 32;
            case 42 -> 58;
            case 43 -> 40;
            case 44 -> 51;
            case 45 -> 23;
            case 46 -> 52;
            case 47 -> 57;
            case 48 -> 11;
            case 49 -> 55;
            case 50 -> 24;
            case 51 -> 14;
            case 52 -> 35;
            case 53 -> 21;
            case 54 -> 42;
            case 55 -> 41;
            case 56 -> 3;
            case 57 -> 20;
            case 58 -> 10;
            case 59 -> 12;
            case 60 -> 13;
            case 61 -> 6;
            case 62 -> 48;
            default -> 59;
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
        GoalBlockUtil2.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_894() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+>y*H\u0016':%\"L\u0010g\u001dj1U\r&1n\u0002l0";
        objectArray[1] = "\u0012Qnt\r+\u001eU2|\t-^y^|\u000b-\u0004_rx)6\u001fFuy\u001c6";
        objectArray[2] = "X.y\u00180}T*%\u00104{\u0014\u0006I\u00106{N e\u0014";
        objectArray[3] = "nIz<LfrSx`VrbP3qQad\u0015nwJghUz<mvuOt|Y";
        objectArray[4] = Boolean.TYPE;
        GoalBlockUtil2.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "7T=\u0016'P+N?J=D;Mt[9L=H.\u0016<H(Jt\u0475";
        objectArray[6] = "\u001a\u0019s/\u0011&\u001a\u0019ds\u001d)\u0000Rdm\u001d<\u0007#64M";
        objectArray[7] = "P_\u0002\u000f\u0004)\\[^\u0007\u0000/\u001cN\u0002\t\u0013#AM^/33AJ\u001f\u000b7)SR \u0014\u001f%WM\u0003";
        objectArray[8] = "@XE=0\u000eL\\\u001954\b\fIV ,\bL^\u00193+\u0000NJ\u0019\u0013+\u0000N";
        objectArray[9] = Void.TYPE;
        GoalBlockUtil2.listOfString_2[9] = "java/lang/Void";
        objectArray[10] = ":v?\u001e(Q&l=B2E6ovS6M0j,\u001e3I%hv\u03f5";
        objectArray[11] = "G\t\f\rSFn0\u0010\u0017Q\u001at$\u0000\u0014\u001a\u000bs7\u0006QG\rh1\n\u0011SFO \u0017\u000b]\u0006{~";
        objectArray[12] = "R5`&DV{\f|<F\na\u0018l?\r\u001bf\u000bjzP\u001d}\rf:DVZ\u001c{ J\u0016nB";
        objectArray[13] = "E\u0017D;VuI\u0013\u00183Rs\t%S&VsI\u0011Evq\u007fS\u0002_<E";
        objectArray[14] = "I\u0010L*x!B\u001f]e\u0019/I\u0014Y?";
        objectArray[15] = "37&VX\u0006?3z^\\\u0000\u007f\u00051KX\u0000?1'";
        objectArray[16] = "$\u0003T?j7/\fEp\u00064!\u000eG?*";
        objectArray[17] = "#\bV6J0/\f\n>N6o\u000bA7_)(\u0006Vqw\u000f \u001dL6P8\u0003\fL>H6.\u001b";
        objectArray[18] = "\r\u0012wyH;\u0011\bu%R/\u0001\u000b>4V'\u0007\u000edy[>\u000bNe#S\"\u0011N\u007f5P+\u0001\u0014cyj\"\u0003\u0019u%s \u0012\u0015d";
        objectArray[19] = "7S0\u001b>\u001e<\\!TC\u0006/[(\u001d";
        objectArray[20] = "T\u000fFY-\u001aX\u000b\u001aQ)\u001c\u0018\u001eUD1\u001cX\t\u001aS8\u0019U@}`8\u0001^\u0007ZW\u001a\u001aX\u001aF_58W\u0000UW<\u0007";
        objectArray[21] = "0\u0005W\u001e\u0012v<\u0001\u000b\u0016\u0016p|\u0014W\u0018\u0005|!\u0017\u000b>$x \rQ\u0018\b|\u0002\u0016J\u0014\u0003j!";
        objectArray[22] = "Q\u0016@j\n\fO\u001eZ%k\tO\u001eYeE\u0015";
        objectArray[23] = "x(E\u0010~Js'T_\u0013Ns;`\u0014!Sw'P\u0014";
        objectArray[24] = "@lk\u001f\u0018j\\viC\u0002~Lu\"R\u0005mJ0iG\u000fq[0IG\u000fq[\\yB";
        objectArray[25] = "OW_=(aSM]a2uCN\u0016p5fE\u000b]e?zT\u000bLj*q\u000e`Nv4`";
        objectArray[26] = "#F}\u000f8}?\\\u007fS\"i/_4B&a)Zn\u000f#e<X4\u015b";
        objectArray[27] = "=4\u0019\u0014nl!.\u001bHtx1-PYsk7h\u001bLyw&h\nCl||\u0003\b_rm\u0011'\u0010Yyu>'\u001cVy";
        objectArray[28] = "\t\u0001]-#\u001f\u0015\u001b_q9\u000b\u0005\u0018\u0014`=\u0003\u0003\u001dN-\u040e";
        objectArray[29] = "2(or7d9'~=J|* wt[}1%}vk";
        objectArray[30] = "Y'2T?dU#n\\;b\u00156!I#bU!n^*gXh\tm*\u007fS";
        objectArray[31] = "(h\u001d6\u0015~$lA>\u0011xd|\u001b6\rbdK\n+\u0015t8K\u00030\u0002z\u001af\u001c";
        objectArray[32] = "@\u0001P\u0011f7\\\u001bRM|#L\u0018\u0019\\{0J]BK}.\\]cVy']";
        objectArray[33] = "%y\u0005\u0006^\u0002)}Y\u000eZ\u0004i{\u0018\u0002G\f)|Y\u0002K\u0003&\u007f\u0012\u001d\u0004$\u0004w\u001a\u0002K\u0003#U\u0016\u0001K\n\"j";
        objectArray[34] = "\u000f\u0000#1p2\u0000\t#(Aj\u001f2)4!j\u0002\u0005@s-g\u0007\u000b&vp0\u0004j";
        objectArray[35] = "\u0017M Y\u0006\u0002\u0012R(\u00196\u001a\u0005W>\f[,\u0017H .P,\u0017P.\u00136B\u0018GrWV\t@\u0011~";
        objectArray[36] = "\u001b\u0004\u001a*D?\u0006\u0001\u0015JL5\u0005\"H6_9\u001f\u0016^JJ9\u001aI\u0015;O&\u0012\t%";
        objectArray[37] = "\"=\u001eu?15.\tv\u0007-*9\u0010\u000eg;$(Wm>;-,l0k,|z\u0006?\u007fm+B";
        objectArray[38] = "GCITnY\u0006QI\u000b\u0001N|\u0000D\u000ebV\u0006\u0005BVo'@Z\u001fPp]E\\G]\u0001";
        objectArray[39] = "D,ExA=\u0012>\u0015$9x/<Po\\8J,I`GTC(XzU1S1Wa9";
        objectArray[40] = "c\u0011!!m\u001e!\u0012+#\u0017\u001b3\u0003\rx~\u0004\u0017\u0019.G~\u001c>\u007f\u007fcn\u0005!\u0004\"bf\u001a^A.f&X4N:'q`";
        objectArray[41] = "\u0017zTWSc\u0012e\\\u0017c{\u0005`J\u0002\u000eM\u0017\u007fT \u0005V\u0017e^gRt\u0015*\t\u0007\u0019,C&";
        objectArray[42] = "Hhz`\u0016F\u0017-ves\u001bG.gm\u001a\u0006`<zds\u001b^%ze\u0016\u000bG*a\t";
        objectArray[43] = "c\u0013N{\u000f:\"\u0015Y{nl7\b{{\u0012c;\u0012LX\u0003c3\nBu\u0014\u00031\u001e@k_:>\u0017@rn";
        objectArray[44] = "\u00022\u00015\u0014\u0018[<\u000f&h\u0416<s\u001d9UKQs\u00117\tt\u0002/\u0006gP\u001e\r;G0h";
        objectArray[45] = "+E\u001bOvr=\u0017X\u001bMm>v\u001f\u001c6a#ReJ!`&O\u0003O|7%.";
        objectArray[46] = "jru;hW(q\u007f9\u0012F:`Yb{MW!j|wV,|kth)";
        objectArray[47] = "\u0003@fn \n\u0006Wp.\u001f\u000e\nWF2d\u001dgN0?c\u0013\tQd%ea";
        objectArray[48] = "c\u001dq\r[9uO2Y`(`\n\u000fZ\f?}\u001a3N\u0019}pv";
        objectArray[49] = "^^o\u0000[\u001e\u001dJ~\t`\u019ed\u001cr\f\u0003\u001b\u0002\u0019/[\u0000zZKgQX\u0010U_&\u0006`";
        objectArray[50] = "\"Kx\u0000z{cMo\u0000\u001b-vP^\u0014`>|IZ\u000er&CVr\u0002v9`,(\u0007x|aRj\u0004r~\u001b";
        objectArray[51] = "pp.]\u0014{ag{\tzkqos\u001f\u0006|fXh\u0003\u0011|g{\u0012\nGtue#U\u0002xp\u0000,\b\u0003 $j#\u001cBw\u001c";
        objectArray[52] = "04\n\u0001\u0006#9<H\u000bo\u051cR=\u000b\u0012\u0014b6*\u0018\u0005\u0017";
        objectArray[53] = "\u00168\u000brj]\u000b=\u0004\u0012bW\b\u001dNus[\u0018(N\u0012tPD>\bb`B\u000bE";
        objectArray[54] = "W\u000b\u001f(f0\u0014\u001f\u000e!]\u0555mI\u0002$>5\u000bL_s=T";
        objectArray[55] = "mA\u001f6P\u0016&\u0019I:n\b5C\tjn\u001f0_\u0004kR\u000b%\u001d\t";
        objectArray[56] = "%DiN\u0007\u00161V&5T\u000b v#T^\u000f&_\u0013\\A\u0007 I?X;_;C0T\u0002\u001e=T05";
        objectArray[57] = "*]\u0001i6[%T\u0001p\u0007\r,K:y{\u0002AY\tn9Y?O[-mb";
        objectArray[58] = "\u0012w5V2|\u0015&%OHa\u0016\u0010'^){\u001eK7\\8x\u001d.'E7cq";
        objectArray[59] = "4(>]K?w</Tp\u0380\u000ej#Q\u0013:ho~\u0006\u0010[";
        objectArray[60] = "Y\f\u001aO\u0014DT_X\u0006wPZYX\u00120@3\u0006I\u0013\u0014OU\u0003\u0014D\u0017.Y\f\u001aO\u0014DT_X\u0006w";
        objectArray[61] = "~s\u001a\u000e,R?u\r\u000eM\u0004*h/\u000e1\u000b&r\u0018,*\r;n\u0010\u0003\b\u0002!}\u0018\n7k+dK^#\u0001:s\u001e\nM";
        objectArray[62] = "\u000bP,jV6\u001bI#q:/\u0000l;pW),A'b:?\u001fX9c_/\u0006W\"\u000f";
        objectArray[63] = "q(]S|\u001a`?\b\u0007\u0012\u0015z#\u001d0\u007f\u001bp>\u001d+t;z>\u001d\u0010u\u0014\u001d6\n\u0014,Kc XWxp";
        objectArray[64] = "0\u0013\u0014/\u0000)7B\u00046z!+W\u0017;\u0016H?W\n8\u0016-/N\u0005#z+oA\b'\u001b,>Q\u0011]";
        objectArray[65] = "3.+M\u0001Yn\u007f!Ch\u035bR(-@\u000bE4-p\u0017\b";
        objectArray[66] = "R\u0015r>\u001b?MAh8i-Ptn8\b7X/~:\u00194[Jn#\u0016/7";
        objectArray[67] = "omA\r6;y?\u0002Y\r$zKZKq4\u0001=S_n$g8\u000e\bmE";
        objectArray[68] = ".\u000fHj`0>\u0016Gq\f>%\u0011Dfm39wW71:8\u0006Vlo9BLTco4$I\t4lU";
        objectArray[69] = "\u000b\u000eguQJJ\bpu0\u001c_\u0015A{U\u0016[\u000ffYY\u0015[\u0006gf0\u0015YUjxT\u001cH\u0018u\u001c";
        objectArray[70] = ")$'v\u001b\u0002,;/6+\u001a;>9#F(<(<F\u001a\u0015+tz&QM}x";
        objectArray[71] = "\fT\u007f\u0012+rUZq\u0001W\u02392\u0015c\u001ej!_\u0015o\u00106\u001e";
        objectArray[72] = "65c`am>'e*\u001a7,\u0000`wq;3/d}\u001am;'jp|hfpi\u0011";
        objectArray[73] = "\u001c\u001bA\u0002b\u0010C^M\u0007\u0007@\toO\u0017f_\u001f&\u001f\u0007kB\u0013@\u001aZ<Ar";
        objectArray[74] = "\u001c$m\u000eD\u0014\u00155 \u0011 \u001d\n\":\u0013\\\u001dz#)\u001eE\u001c\u001f30\u0011^pA#=\rA\u0016D~j\u000e ";
        objectArray[75] = "y'\u0003]!q~v\u0013D[ybc\u0000I7\u0010!w\u0001L:v$*VO[s&u\u001fU:twe\u0006/";
        objectArray[76] = "6#SR1,3<[\u0012\u00014$9M\u0007l\u0010/>]\u0018g4;\u000bM\u001ef\u00018%Tb0;4s\u000e\u0002{cb\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[77] = "*eB\u001c#\u0002u$L\u0019DTOu\u0004P!\u0014*e\u001d_:x#a\fE(\u001d3x\u0003^D";
    }

    private static Class calcClass_796(long l, long l2) {
        Class<?> clazz = null;
        int n = GoalBlockUtil2.calcInt_1100(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            GoalBlockUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2388(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2389(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2390(long l, long l2) {
        int n = GoalBlockUtil2.calcInt_1100(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = GoalBlockUtil2.calcClass_796(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GoalBlockUtil2.calcClass_796(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GoalBlockUtil2.calcField_2388(clazz3, string2, clazz2)) != null) {
                    GoalBlockUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GoalBlockUtil2.calcField_2389(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GoalBlockUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GoalBlockUtil2.calcClass_796(1054305727612806L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2388(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2389(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2390(long l, long l2) {
        int n = GoalBlockUtil2.calcInt_1100(l, l2);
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
                clazz3 = GoalBlockUtil2.calcClass_796(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GoalBlockUtil2.calcClass_796(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GoalBlockUtil2.calcMethod_2388(clazz, string, clazz2, n2, classArray2)) != null) {
                        GoalBlockUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GoalBlockUtil2.calcClass_796(1054305727612806L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GoalBlockUtil2.calcMethod_2389(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GoalBlockUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GoalBlockUtil2.calcClass_796(1054305727612806L, 0L);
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

    private static MethodHandle calcMethodHandle_796(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00df' || c == 'A' || c == '\u00fe' || c == '\u00c0') {
                field = GoalBlockUtil2.calcField_2390(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'A' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = GoalBlockUtil2.calcMethod_2390(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'j' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1108(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = GoalBlockUtil2.calcMethodHandle_796(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1262(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ Settings plainSite_1198(long l, long l2) {
        CallSite callSite = siteCS_1198;
        if (callSite == null) {
            callSite = siteCS_1198 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/Settings;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ Settings plainSite_1199(long l, long l2) {
        CallSite callSite = siteCS_1199;
        if (callSite == null) {
            callSite = siteCS_1199 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/Settings;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ Settings plainSite_1200(long l, long l2) {
        CallSite callSite = siteCS_1200;
        if (callSite == null) {
            callSite = siteCS_1200 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/Settings;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ Settings plainSite_1201(long l, long l2) {
        CallSite callSite = siteCS_1201;
        if (callSite == null) {
            callSite = siteCS_1201 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/Settings;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1202(long l, long l2) {
        CallSite callSite = siteCS_1202;
        if (callSite == null) {
            callSite = siteCS_1202 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1203(long l, long l2) {
        CallSite callSite = siteCS_1203;
        if (callSite == null) {
            callSite = siteCS_1203 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1204(int n, long l) {
        CallSite callSite = siteCS_1204;
        if (callSite == null) {
            callSite = siteCS_1204 = GoalBlockUtil2.calcCallSite_1261(MethodHandles.lookup(), "x", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1205(long l, long l2) {
        CallSite callSite = siteCS_1205;
        if (callSite == null) {
            callSite = siteCS_1205 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1206(int n, long l) {
        CallSite callSite = siteCS_1206;
        if (callSite == null) {
            callSite = siteCS_1206 = GoalBlockUtil2.calcCallSite_1261(MethodHandles.lookup(), "x", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1207(long l, long l2) {
        CallSite callSite = siteCS_1207;
        if (callSite == null) {
            callSite = siteCS_1207 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1208(int n, long l) {
        CallSite callSite = siteCS_1208;
        if (callSite == null) {
            callSite = siteCS_1208 = GoalBlockUtil2.calcCallSite_1261(MethodHandles.lookup(), "x", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1209(long l, long l2) {
        CallSite callSite = siteCS_1209;
        if (callSite == null) {
            callSite = siteCS_1209 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1210(long l, long l2) {
        CallSite callSite = siteCS_1210;
        if (callSite == null) {
            callSite = siteCS_1210 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ EventBus plainSite_1211(long l, long l2) {
        CallSite callSite = siteCS_1211;
        if (callSite == null) {
            callSite = siteCS_1211 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "\u00fe", MethodType.fromMethodDescriptorString("(JJ)Lorg/rusherhack/core/event/EventBus;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1212(long l, long l2) {
        CallSite callSite = siteCS_1212;
        if (callSite == null) {
            callSite = siteCS_1212 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1213(long l, long l2) {
        CallSite callSite = siteCS_1213;
        if (callSite == null) {
            callSite = siteCS_1213 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1214(long l, long l2) {
        CallSite callSite = siteCS_1214;
        if (callSite == null) {
            callSite = siteCS_1214 = GoalBlockUtil2.calcCallSite_1262(MethodHandles.lookup(), "j", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1215(int n, long l) {
        CallSite callSite = siteCS_1215;
        if (callSite == null) {
            callSite = siteCS_1215 = GoalBlockUtil2.calcCallSite_1261(MethodHandles.lookup(), "x", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(GoalBlockUtil2.class, "calcObject_1107", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(GoalBlockUtil2.class, "calcObject_1108", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

