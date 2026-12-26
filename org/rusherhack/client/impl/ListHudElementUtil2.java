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
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ColorMode;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.PotioneffectsHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ListHudElementUtil2
extends ListHudElement$ListItem {
    public final /* synthetic */ PotioneffectsHudElement potioneffectsHudElement;
    private MobEffectInstance MobEffectInstance;
    private final Holder<MobEffect> Holder;
    private static final long longValue = VectorUtil.calcUtil3_2(-2772473424184931685L, -4639111555945776803L, MethodHandles.lookup().lookupClass()).calcLong_10(276679864313548L);
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString;

    public ListHudElementUtil2(PotioneffectsHudElement potioneffectsHudElement, ListHudElement listHudElement, MobEffectInstance object) {
        long l = longValue ^ 0x5509FBFCB72AL;
        ListHudElementUtil2 listHudElementUtil2 = listHudElementUtil22;
        ListHudElementUtil2 listHudElementUtil22 = object;
        object = listHudElementUtil2;
        object.potioneffectsHudElement = potioneffectsHudElement;
        super(potioneffectsHudElement, listHudElement);
        ListHudElementUtil2 listHudElementUtil23 = listHudElementUtil22;
        object.Holder = ((MobEffectInstance)listHudElementUtil23).method_5579();
        ListHudElementUtil2 listHudElementUtil24 = listHudElementUtil22;
        Object object2 = object;
        ((ListHudElementUtil2)object2).MobEffectInstance = listHudElementUtil24;
    }

    @Override
    public boolean shouldRemove() {
        boolean bl;
        block4: {
            block5: {
                block3: {
                    LocalPlayer class_7462;
                    Setting[] settingArray;
                    block2: {
                        long l = longValue ^ 0x202D1D8DD3E5L;
                        settingArray = PlayerviewHudElement.getSettingArray_25();
                        Minecraft class_3102 = Globals.Minecraft;
                        class_7462 = class_3102.player;
                        if (settingArray != null) break block2;
                        if (class_7462 == null) break block3;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        class_7462 = MonsterRoomFeature.player;
                    }
                    Holder<MobEffect> class_68802 = this.Holder;
                    LocalPlayer ChatTypeDecoration = class_7462;
                    bl = ((LivingEntity)ChatTypeDecoration).method_6059(class_68802);
                    if (settingArray != null) break block4;
                    if (bl) break block5;
                }
                return true;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1_1, int var2_2) {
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

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public double getWidth() {
        long l = longValue ^ 0x2430082ED485L;
        Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
        double d = this.getFontRenderer().getStringWidth(this.toString());
        int n = ((Boolean)this.potioneffectsHudElement.booleanSetting_1.getValue()).booleanValue();
        if (settingArray != null) return d + (double)n;
        if (n != 0) {
            ListHudElementUtil2 listHudElementUtil2 = this;
            MobEffectInstance class_12932 = listHudElementUtil2.MobEffectInstance;
            n = class_12932.method_5592();
            if (settingArray != null) return d + (double)n;
            if (n != 0) {
                long cfr_ignored_0 = 0x49FD447EEFF0C8EL ^ l;
                n = 10;
                return d + (double)n;
            }
        }
        n = 0;
        return d + (double)n;
    }

    @Override
    public Component getText() {
        MutableComponent class_52502;
        block6: {
            ListHudElementUtil2 listHudElementUtil2;
            ListHudElementUtil2 listHudElementUtil22;
            block5: {
                boolean bl;
                block4: {
                    long l = longValue ^ 0x4DCBC48C7403L;
                    ListHudElementUtil2 listHudElementUtil23 = listHudElementUtil22 = listHudElementUtil26;
                    MobEffectInstance class_12932 = listHudElementUtil23.MobEffectInstance;
                    class_52502 = Component.method_43473().method_10852((Component)PotioneffectsHudElement.calcclass_5250(class_12932));
                    Setting[] settingArray = PlayerviewHudElement.getSettingArray_25();
                    bl = ((ListHudElement$ColorMode)((Object)PotioneffectsHudElement.calcEnumSetting(listHudElementUtil22.potioneffectsHudElement).getValue())).equals((Object)ListHudElement$ColorMode.DYNAMIC);
                    if (settingArray != null) break block4;
                    if (bl) {
                        ListHudElementUtil2 listHudElementUtil24 = listHudElementUtil22;
                        MobEffectInstance class_12933 = listHudElementUtil24.MobEffectInstance;
                        MobEffect class_12912 = (MobEffect)class_12933.method_5579().value();
                        class_52502.method_27696(Style.EMPTY.method_36139(class_12912.method_5556()));
                    }
                    listHudElementUtil2 = listHudElementUtil22;
                    if (settingArray != null) break block5;
                    bl = (Boolean)listHudElementUtil2.potioneffectsHudElement.booleanSetting.getValue();
                }
                if (!bl) break block6;
                listHudElementUtil2 = listHudElementUtil22;
            }
            ListHudElementUtil2 listHudElementUtil25 = listHudElementUtil2;
            Minecraft class_3102 = Globals.Minecraft;
            ClientLevel NarrationElementOutput = class_3102.level;
            float f = NarrationElementOutput.method_54719().method_54748();
            float f2 = 1.0f;
            MobEffectInstance class_12934 = listHudElementUtil25.MobEffectInstance;
            ListHudElementUtil2 listHudElementUtil26 = MobEffectUtil.method_5577((MobEffectInstance)class_12934, (float)f2, (float)f);
            listHudElementUtil26 = Component.method_43473().method_27693((Boolean)listHudElementUtil22.potioneffectsHudElement.booleanSetting_2.getValue() != false ? "(" : "").method_10852((Component)listHudElementUtil26).method_27693((Boolean)listHudElementUtil22.potioneffectsHudElement.booleanSetting_2.getValue() != false ? ")" : "").method_27696(Style.EMPTY.method_36139(listHudElementUtil22.potioneffectsHudElement.colorSetting.getValueRGB()));
            class_52502.method_10852(CommonComponents.SPACE).method_10852((Component)listHudElementUtil26);
        }
        return class_52502;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[105];
        listOfString = new String[105];
        ListHudElementUtil2.doVoid_526();
        map = new HashMap(13);
        long l = longValue ^ 0x5D98ED693B1L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[3];
        int n = 0;
        String string = "\u009c\u00ee\u00eb\u00bc-x@\u00bc\u0081\u00b9`T\f\u00e3\u00a2\u00d0\u00f6\u00e7\u00a75\u00abu\u00854";
        int n2 = "\u009c\u00ee\u00eb\u00bc-x@\u00bc\u0081\u00b9`T\f\u00e3\u00a2\u00d0\u00f6\u00e7\u00a75\u00abu\u00854".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        listOfLong = lArray;
        listOfInteger = new Integer[3];
        ListHudElementUtil2.listOfString[9] = "java/lang/Boolean";
        ListHudElementUtil2.listOfString[10] = "java/lang/Double";
        ListHudElementUtil2.listOfString[23] = "java/lang/Integer";
        ListHudElementUtil2.listOfString[24] = "java/lang/Void";
        ListHudElementUtil2.listOfString[29] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_244(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static int calcInt_604(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F38;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            ListHudElementUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_605(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = ListHudElementUtil2.calcInt_604(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_675(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_606(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 26;
            case 2 -> 8;
            case 3 -> 33;
            case 4 -> 47;
            case 5 -> 7;
            case 6 -> 61;
            case 7 -> 9;
            case 8 -> 59;
            case 9 -> 2;
            case 10 -> 46;
            case 11 -> 56;
            case 12 -> 5;
            case 13 -> 3;
            case 14 -> 52;
            case 15 -> 30;
            case 16 -> 48;
            case 17 -> 40;
            case 18 -> 19;
            case 19 -> 41;
            case 20 -> 13;
            case 21 -> 54;
            case 22 -> 37;
            case 23 -> 27;
            case 24 -> 63;
            case 25 -> 62;
            case 26 -> 14;
            case 27 -> 24;
            case 28 -> 58;
            case 29 -> 36;
            case 30 -> 29;
            case 31 -> 16;
            case 32 -> 50;
            case 33 -> 49;
            case 34 -> 0;
            case 35 -> 60;
            case 36 -> 12;
            case 37 -> 11;
            case 38 -> 53;
            case 39 -> 42;
            case 40 -> 57;
            case 41 -> 38;
            case 42 -> 17;
            case 43 -> 34;
            case 44 -> 10;
            case 45 -> 32;
            case 46 -> 6;
            case 47 -> 35;
            case 48 -> 39;
            case 49 -> 18;
            case 50 -> 28;
            case 51 -> 1;
            case 52 -> 25;
            case 53 -> 43;
            case 54 -> 45;
            case 55 -> 15;
            case 56 -> 4;
            case 57 -> 21;
            case 58 -> 51;
            case 59 -> 31;
            case 60 -> 44;
            case 61 -> 55;
            case 62 -> 20;
            default -> 23;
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
        ListHudElementUtil2.listOfString[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_526() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "Z~\n\r+tFd\bQ1`VgC@5hPb\u0019\r0lE`C\u01b2";
        objectArray[1] = "\u0011[\u0005r/C\rA\u0007.5W\u001dBL?1_\u001bG\u0016r4[\u000eEL\u0447";
        objectArray[2] = "<P\\U\u001cC J^\t\u0006W0I\u0015\u0018\u0002_6LOU\u000fF:\f]\u001e\u000fB&P^U\u0006C7\fw\u0012\u001dB\u001bW_>\u0002S>GU\u000fJz:QO2\u001aS>";
        objectArray[3] = "!\u0014\u00128\u0012k*\u001b\u0003wos9\u001c\n>";
        objectArray[4] = ",Te|b\\0Ng xH M,1|@&Hv|qY*\bp7~M&T,4\u007fG7\bK\u0014\u007fG7tg<tL1Cp";
        objectArray[5] = "g,yk \u001bg,n7,\u0014}gn),\u0001z\u0016<wtA";
        objectArray[6] = "Nc\u0004sc{Ry\u0006/yoBzM>~|D?\u00108ezH\u007f\u0004sSaN}\u0006<\u007f]De\u00174\u007fi";
        objectArray[7] = "\u0013e I\u0006z\u000f\u007f\"\u0015\u001cn\u001f|i\u0004\u001b}\u001994\u0002\u0000{\u0015y I'j\bc.\t\u0013";
        objectArray[8] = "e\u0019C^M6n\u0016R\u0011,8e\u001dVK";
        objectArray[9] = Boolean.TYPE;
        ListHudElementUtil2.listOfString[9] = "java/lang/Boolean";
        objectArray[10] = Double.TYPE;
        ListHudElementUtil2.listOfString[10] = "java/lang/Double";
        objectArray[11] = "\\(\u001fY?6W'\u000e\u0016S5Y%\fY\u007f";
        objectArray[12] = "!\u000el9XY!\u000e{eTV;E{{TC<4)\"\u0004";
        objectArray[13] = "yDkkC\u001de^i7Y\tu]\"&]\u0001sXxkX\u0005fZ\"\u0460";
        objectArray[14] = "@.\u0016G/\"i\u0017\n]-~s\u0003\u001a^fot\u0010\u001c\u001b;io\u0016\u0010[/\"H\u0007\rA!b|Y";
        objectArray[15] = "DcT\u000f/6XyVS5\"Hz\u001dB1*N\u007fG\u000f<3B?UD<7^cV\u000f56O?{T9\u0006Gt^D37\u000fP_H:-Ft]U";
        objectArray[16] = "\rq_\u0018A<\u000fo\u0016{J'\u0010j@\u0005Sa\u0004PLWH8";
        objectArray[17] = "pzBT6sl`@\b,g|c\u000b\u0019(ozfQT%vv&C\u001f%rjz@T,s{&i\u00137rW}A?(crmK\u000e";
        objectArray[18] = "3\bp,C\u000e/\u0012rpY\u001a?\u00119a]\u00129\u0014c,P\u000b5Teg_\u001f9\b9PT\u00158\u001feA^\u0015(\u001fov";
        objectArray[19] = "\r\u001dISib\r\u001d^\u000fem\u0017V^\u0011ex\u0010'\u000eN6";
        objectArray[20] = "\u001b\"\r\u001f_f\u001b\"\u001aCSi\u0001i\u001a]S|\u0006\u0018K\u0004\u0004>";
        objectArray[21] = "\u0013\tA\"Ji\u001a\u0007Bk\td\u001c\u0007Vi\u0014b^\u0016E|Bj\u0019\bI\"uc\u001e\u0002I~wo\u0000\u0003@eIc";
        objectArray[22] = "\u0011+E\u001e\u0001-\u0011+RB\r\"\u000b`R\\\r7\f\u0011\u0003\tZt";
        objectArray[23] = Integer.TYPE;
        ListHudElementUtil2.listOfString[23] = "java/lang/Integer";
        objectArray[24] = Void.TYPE;
        ListHudElementUtil2.listOfString[24] = "java/lang/Void";
        objectArray[25] = "vdP^>4j~R\u0002$ z}\u0019\u0013 (|xC^-1p8Q\u0015-5ldR^$4}8\u007f\u0005(\u0004usZ\u0015\"5";
        objectArray[26] = "_rA2\u007fI_rVnsFE9VpsSBH\u0003$*\u0010";
        objectArray[27] = "\r*2\u001an&\r*%Fb)\u0017a%Xb<\u0010\u0010u\u0006:";
        objectArray[28] = "[^nM4\u0014[^y\u00118\u001bA\u0015y\u000f8\u000eFd+SnD\f";
        objectArray[29] = Float.TYPE;
        ListHudElementUtil2.listOfString[29] = "java/lang/Float";
        objectArray[30] = "-\u001bb5&\r/\u0005+V-\u00160\u0000}(4P$";
        objectArray[31] = "e\\\u000e>Ube\\\u0019bYm\u007f\u0017\u0019|YxxfO#\f3";
        objectArray[32] = "6gS\u0012\u000f\u0012*}QN\u0015\u0006:~\u001a_\u0011\u000e<{@\u0012\u0014\n)y\u001a\u03b4";
        objectArray[33] = "\u0006\u001eDdiV\u001a\u0004F8sB\n\u0007\r)wJ\f\u0002WdzS\u0000BP/oW\u0000\u0002DdXL\u0005\u0003Q\u0019~W\u001d\u0005M-";
        objectArray[34] = "\u0010A\u0012{B\u0017\u0010A\u0005'N\u0018\n\n\u00059N\r\r{Sg\u001aN";
        objectArray[35] = "\u000e\u0000/W?\u0003\u000e\u00008\u000b3\f\u0014K8\u00153\u0019\u0013:mJj";
        objectArray[36] = "z\u0012V\u000fK\u000fz\u0012ASG\u0000`YAMG\u0015g(\u001a\u0018\u0014W";
        objectArray[37] = "q\u001dVoZ7m\u0007T3@#}\u0004\u001f\"D+{\u0001EoI2wAW$I6k\u001dTo@7zA}([6V\u001aU\u0004D's\n_5\f\u0001q\u0003^3e-z\n";
        objectArray[38] = ",\u001f\u001f:PI,\u001f\bf\\F6T\bx\\S1%Y!\u0005\u0013";
        objectArray[39] = "_%j\u001b\u000bh_%}G\u0007gEn}Y\u0007rB\u001f-\u0004V";
        objectArray[40] = "TLYHbPTLN\u0014n_N\u0007N\nnJIv\u001cT6\b";
        objectArray[41] = "`D\u0014\u001b\u0016@`D\u0003G\u001aOz\u000f\u0003Y\u001aZ}~Q\u0007B\u001b";
        objectArray[42] = "9R3U\u0000\u007f%H1\t\u001ak5Kz\u0018\u001dx3\u000e5\u0015\u001bg7T=\u0014\u001c$\u0017N=\u0016\u0013~?O:";
        objectArray[43] = "\u0005>Rtm\u000e\u0019$P(w\u001a\t'\u001b9p\t\u000fbF?k\u000f\u0003\"RtZ\u0015\u001f!f?k\u000f\u0003\"R";
        objectArray[44] = "\u001d*ZJ\u00079\u001d*M\u0016\u000b6\u0007aM\b\u000b#\u0000\u0010\u001bV^d";
        objectArray[45] = "&\u0006/\u0017o\u0012:\u001c-Ku\u0006*\u001ffZq\u000e,\u001a<\u0017|\u0017 Z\u000fUr\u0005(\u0018;";
        objectArray[46] = "9_\u0006\u0012U\u00069_\u0011NY\t#\u0014\u0011PY\u001c$eE\b\u000e";
        objectArray[47] = "V0;~V/\u001e:&n2c\b\u001b>oSy\u0000@x)\rm\u00152$i\nbo";
        objectArray[48] = "\fmo\u0002]\u001b\u001apy\u007f\u0184}P`mN\u0006L\u001b>q\u001a";
        objectArray[49] = "x\u001b2\u0004g\u0013\"[s\u001e\u001c\u0007\u001dX7Fn\u0005o\u0004wAa\u007f'^4\u000bf\r{\u001e3\u0004\u001c";
        objectArray[50] = "\u0004\u000feh\r1\r^n,i\u0385=\u0001{*\u000e)^\u0006a,R";
        objectArray[51] = "{P+.udmX<.\u000f<pO,\"c\u000e'\frt4Y'\u000fs7u+{Ot8\u000f?~T'?2)vC'E";
        objectArray[52] = "H\u0013\u0013EbmCF\u001b\u001cXyB\u0005\u0001C4K\u0012E^\u001di\u001cH\b\u0001I*s^C\u001bKX";
        objectArray[53] = "\u0019\u007f\u0000/\\*If\f-\"'IbnzF5I\u001e\rwF8FpNkZ7$";
        objectArray[54] = "9X\u0018ZG`)Y\u001b@\u007f4(H\u0002G\u001e0)!\u0016K\u001879Z\u001bXFcR";
        objectArray[55] = "ct\u0002!\u000f\u000e'8\u0017~uXc7\u0013y\u000e5'.\u001em\u0017[d2\u0002bu\u000bu7\u0019g\u001fOeu\u0010\u001d";
        objectArray[56] = "ly(w31'z?eMa:j\u0018k7o1y\u001cv!r7\u0016y+r|-d%kusW)ze=s.($tt\u000e";
        objectArray[57] = "'\u001ef\u0006?B \u0004`ZCN/\u001dG\b'\\/;V+CN'\u000b\"Q9\u001c(\u000eya";
        objectArray[58] = "~P\u0007xW\u0010-\u001d\u0012*9tPx QtfK \u001eeIEy\u0018M(\\\u0017";
        objectArray[59] = "F/\"$hIMst8\u0014L]! (C\u001b\u0002|{DsHN-~5x\u001dFt";
        objectArray[60] = "\bq77\u001d\u0014\u001e:-5o\u001e\u0002|7=\u0003,R<hf_{\fkh;\u0000\u001c\u0005c5eo";
        objectArray[61] = "iX\u000e;C\u00129TK\"*B>V\u00123CN\u0007X\u0012#G(g^\u000b=PB#NI4*";
        objectArray[62] = "\b>:W\u0018=\u001e#,*\u0249[\u000eog\u0010\u001ab\u001eb;M";
        objectArray[63] = "]ja%m\u001c\u001f3{)S\u0016K\u007f{)?$\u001b>&pS\u001cCi ~)NLl{N";
        objectArray[64] = "\u001dFaMH|\u0010U?\u0019#b\u001cVfFOPL\u00109\u0019\u001d\u0007\u001f\u0017}]YuNG=G#i\rGvDLdJDa!Lb\u001b\u00116[\u001em\u001eJ\u0006NFmJ\u001a|\u001cIh\u0011*iDI<AP;KLgqEcK\u00187\u000b\u0017lNC\u0007\u001eRt@\u001e:KXb\u0011#";
        objectArray[65] = "4:u4\u0007$-pkex1H0+`\ng:lkg\u0005\u001dr6(-\u0002o.v/\"x";
        objectArray[66] = "?+kC\u000f\u00176z`\u0007k\u01bc\u0006ya\u001fV\u0017bp0\u0014\u0012s{p7\u0000\r\u0013m24Nk";
        objectArray[67] = "\u0006\u001cR\u000bw\n\u0016\u001dQ\u0011OI\n\u001e]v%P\u0006\u0004Z\u000f1IV\u001d0";
        objectArray[68] = "\u0007\u001fh;QK\u0011\u0017\u007f;+\u0013\f\u0000o7G!XD?m\u0011v\f\u001do!\u0013L\u001a\u001c0 +\u0010\u0002\u001bd*\u0016\u0006\n\fdP";
        objectArray[69] = "\r\u000b_\u001dh\\\u0004ZTY\f\u02284\\RRpJU]\u000fF`";
        objectArray[70] = "Is- 2X]j}9XZH{\",XBH-'.?K@pyA;J\u001cs)&2BA-F%dCNn(z*]\u0013\u0012";
        objectArray[71] = "L\u0013]*\u0007k\u0004\u0019@:c4\u0018\u001fo&\u0007<\u000fcK$\t`E\u0019\u0019+\f;u\fA+Xk\u000f^N.\u0003[";
        objectArray[72] = "zne<c\u0019nw5%\t\u001cjfh&m\tlb\u000e>b_q`i7j\u0002/\u000fm66\u0001\u007fhd>k_\u0010k2?d\u001c~4|!9`";
        objectArray[73] = "\u0003^kz\u0018IH]|hf\u001aBX\u007fA\u001a\fYWo\u001a\u0002\u0006\\Oqw\u0007\u0017DX\u0000%_\u0004HLy$\u0001\u0015\u00011?#\u0014\u0006EH>}\u0005O8^ep]FB\fju\u0006v\u0007\brj\u001b\u000f\u0006Vc#f";
        objectArray[74] = "\u0016\u0015:s8\u0003\u0002\fjjR\u0002\u0001\u000f1W;\u0006\u0006\u0015!\u00128\u001b\u0017\u0015;k,\u0002G\fQ";
        objectArray[75] = "\u001c\tu1Ag\bKi9p6\u0000\u0018`l'dXE;<p5\u0000\u0015u8J#\u0001Jt";
        objectArray[76] = "X\u0000Y\u0003\u001d4\u001a\u0011\u000e\u0018 6@\f\u0007\u0017wb\u001dZ]C !@[\u001bFLcQ\f\u0000";
        objectArray[77] = "\"\n\u0014sX=;\u0019A(251\u0004\u0010%^\u0007b@Ms21`IJ{\u000b!m\u0015\u0017B\f?!\u001b\n(H/c\u0012p";
        objectArray[78] = "J\u0002\u0014 \u0017?\u001dU\u000b)+\u02cc{\t\u0000q\u001b5\u0004@\na\u0010N";
        objectArray[79] = "\u000b\u007fk=Gz\u001db}@\u0296\u001cUyf}\u0018x\\(m9";
        objectArray[80] = "oTO7Y}<\u0019Ze7\u0019A|h\u0011z\u0003ZieZ^5vIQb\rxc\u001b";
        objectArray[81] = "f66a\u0012+v;j<+y`o\u007f\f\u0010.6\n:?Obedy#Sm\u0007";
        objectArray[82] = "}c6wL]5i+g(\u0002)o\u0001{N\u0011\u001e~)pE\u0017)iO'G\u0006$mplD\u00116\u0013";
        objectArray[83] = "8DFhm\u0014,]\u0016q\u0007\u00155]h`{\u00173U-cf\u00063OTw\u007fV*%";
        objectArray[84] = "=gV\t\u0006!n*C[ht-jO\u0000\u0013\u0019isB\u0014\nw*o^\u001bh';jE\u001e\u0002c+(Ld";
        objectArray[85] = "-=[6P\u0017$lPr4\u0190\u0014jVyH\u0001uk\u000bmX";
        objectArray[86] = "*%.<W+!yx +.1+,0|yo|t\\U24w\"1L!a,";
        objectArray[87] = "SX\u0007j\u00166\u001bR\u001azri\u0007T&h\bk\fT~jM9\u000fU\u0012nN}\t(";
        objectArray[88] = "P\bR36%YYYwR\u025ai__|.3\b^\u0002h>";
        objectArray[89] = "x\u0001\u001eQ\tZn\u001c\b,]Qc0\u001f\\N<r\r\u0012]\n\u0006d\fM\\2";
        objectArray[90] = "p+\r\u0012%\bf#\u001a\u0012_P{4\n\u001e3b,wTHa5o)P\u0001bY-8\u0007\u001a_Su/\u0001\u0003bE}8\u0001y";
        objectArray[91] = "\ta)JnE\u0000js\n\u0013\u0011\u0004{]\u0015r\u0011\u000fby\u0017o~\u0000wd\u001c}FS:qN\u0013";
        objectArray[92] = "\u0001ZigwO\u0017G\u007f\u001a%)W\u000f<p*[\u0003\fk L\u0018^\u000eo|>L]Y?\u001a";
        objectArray[93] = "Bz$)!<\t$8}Ah\u0014f*\u007f-ZD'u)AlE+p!x|Hw-\u0018";
        objectArray[94] = "1|J7}kb1_e\u0013\u0019\u001fPf\u001dV\u0004\u001cAt\u0006\u0013:(|W4+iei\u0005";
        objectArray[95] = "F?#>\tf\u0004.t%4oR\"y!X]\u0004` }\u0005\nP;s}\u0004p\u00024v&4s^da{X1O3zF";
        objectArray[96] = "\n,|8\u0005@Vxmf\u007f\u001e\u0005mwd\u0013,W()?C{\t-&9FB\u0019 zd\u007f\u0015\u0014|gf\u0010\u0018S\u007fp\u0003";
        objectArray[97] = "g@5%1j{Qw4NtqGn<\"F!\u00061dN*|U?;\u007fa\"Ik[-z#Za<$r~\u0004\u000e8%.}Ti1-s#;c:.`$\u0001u;qa\u001c";
        objectArray[98] = "\u0007\u001fX)~\u0000\u0011\u0002NT*\u000b\u001c-U89\u0006`M\r&5\u001b\u0019LS7|f";
        objectArray[99] = "Y\u0001xxV>\u0012_d,6j\u000f\u001dv.ZX_\\'s61\r\u001cu3\\u\u001d^|I";
        objectArray[100] = "k_\r\u0007}`pD\u0003\u000f@ihW\u0018\u0000\u0017:7\nLW@i4A\u0000\u001628d\u0001\u001a";
        objectArray[101] = "-\t`h-RiEu7W%\u0005qQ\u0011\u0016\"TN&,k\u0013o\nj94";
        objectArray[102] = "\u0017\u0002.L<<\u001eS%\bX\u016f.R/\u001fi8\u001f\u0019q\u0003=XH\n(\u001a\"e^\u0002?\u001aX";
        objectArray[103] = "\u001a-.p#9\u000f22{M=\u000fJ/v+8\u0018!$*}$";
        Object[] objectArray2 = objectArray;
        objectArray[104] = "|\f\f\bmSj\rS\tU\f|\u0011\f\u001e9>-VPFniw\u000e\u000b\u0012/Ta\u0006\u001c\u0012U";
    }

    private static Class calcClass_461(long l, long l2) {
        Class<?> clazz = null;
        int n = ListHudElementUtil2.calcInt_606(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListHudElementUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1383(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1384(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1385(long l, long l2) {
        int n = ListHudElementUtil2.calcInt_606(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString[n];
            int n2 = string.indexOf(8);
            Class clazz = ListHudElementUtil2.calcClass_461(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListHudElementUtil2.calcClass_461(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListHudElementUtil2.calcField_1383(clazz3, string2, clazz2)) != null) {
                    ListHudElementUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListHudElementUtil2.calcField_1384(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListHudElementUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListHudElementUtil2.calcClass_461(568761748193012L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1383(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1384(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1385(long l, long l2) {
        int n = ListHudElementUtil2.calcInt_606(l, l2);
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
                clazz3 = ListHudElementUtil2.calcClass_461(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListHudElementUtil2.calcClass_461(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListHudElementUtil2.calcMethod_1383(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListHudElementUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListHudElementUtil2.calcClass_461(568761748193012L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListHudElementUtil2.calcMethod_1384(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListHudElementUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListHudElementUtil2.calcClass_461(568761748193012L, 0L);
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

    private static MethodHandle calcMethodHandle_461(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'x' || c == 'L' || c == '\u00e7' || c == '\u00d8') {
                field = ListHudElementUtil2.calcField_1385(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e7' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListHudElementUtil2.calcMethod_1385(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'D' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_605(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListHudElementUtil2.calcMethodHandle_461(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_676(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListHudElementUtil2.class, "calcInt_605", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(ListHudElementUtil2.class, "calcObject_605", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

