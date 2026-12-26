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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PairUtil3
extends ToggleableModule {
    public final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    public static PairUtil3 pairUtil3;
    private final BooleanSetting booleanSetting_2;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public PairUtil3() {
        long l = longValue ^ 0x292B84F50CE7L;
        PairUtil3 pairUtil3 = this;
        long cfr_ignored_0 = 0xDFF4C8F792E6628L ^ l;
        long cfr_ignored_1 = 0x5870B76797598AF9L ^ l;
        super("EntityControl", "Ride entities without saddles and modify their speed", ModuleCategory.MOVEMENT);
        PairUtil3 pairUtil32 = this;
        long cfr_ignored_2 = 0x1E4E428B7674CD75L ^ l;
        this.booleanSetting = new BooleanSetting("Control", 5 >> 2);
        PairUtil3 pairUtil33 = this;
        long cfr_ignored_3 = 0x168A8F9B9D5AFF47L ^ l;
        pairUtil32.booleanSetting_2 = new BooleanSetting("HorseJump", 3 >> 1);
        PairUtil3 pairUtil34 = this;
        long cfr_ignored_4 = 0xE8A3FE0762DCB5BL ^ l;
        pairUtil3.booleanSetting_1 = new BooleanSetting("BoatFixYaw", 3 >> 2);
        PairUtil3.pairUtil3 = pairUtil3;
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.booleanSetting;
        settingArray[2 ^ 3] = this.booleanSetting_2;
        settingArray[2] = this.booleanSetting_1;
        pairUtil3.registerSettings(settingArray);
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block5: {
            Object object2;
            block6: {
                long l = longValue ^ 0x690F42891499L;
                Setting[] settingArray = ElytraFly.getSettingArray_18();
                PairUtil3 pairUtil3 = object3;
                Object object3 = object;
                object = pairUtil3;
                boolean bl = (Boolean)((PairUtil3)object).booleanSetting_2.getValue();
                if (settingArray != null) {
                    if (bl) {
                        Minecraft class_3102 = Globals.Minecraft;
                        ((IMixinLocalPlayer)class_3102.player).setJumpRidingScale(1.0f);
                    }
                    bl = (Boolean)((PairUtil3)object).booleanSetting_1.getValue();
                }
                if (!bl) break block5;
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                object3 = ((Entity)class_7462).method_5854();
                object2 = object3;
                if (settingArray == null) break block6;
                if (!(object2 instanceof Boat)) break block5;
                object2 = object3;
            }
            Minecraft SaveAllCommand = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
            float f = ((Entity)ChatTypeDecoration).method_36454();
            Boat class_16902 = (Boat)object2;
            ((Entity)class_16902).method_36456(f);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                PairUtil3.longValue = VectorUtil.calcUtil3_2(-2568455030879231067L, 6098828822568956721L, MethodHandles.lookup().lookupClass()).calcLong_10(274480590815523L);
                PairUtil3.listOfObject = new Object[42];
                PairUtil3.listOfString_2 = new String[42];
                PairUtil3.doVoid_816();
                PairUtil3.map = new HashMap<K, V>(13);
                var0 = PairUtil3.longValue ^ 114169495071587L;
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
                var6_5 = "Oa\u00c0\u0017R7\nA\u00b3\u00d7\u0012\u00f4\u009e\u0084\u0010\u00c7\"4R\u00bf\u00d5\u008e\u00b3\u00ad :[jS[\u00ee\u00ce\u00e9\t\u00bbW/\n\u009bp\u0013c\u008ea\u00fd\u00ce\u008c%\u0091\u00afB\u00ad\u00cd\u00d5N\u00a7\u001f\u0010\u00a4{4:$a\u0098Z\u00b0k.]\u0010\u0093\u000b1";
                var8_6 = "Oa\u00c0\u0017R7\nA\u00b3\u00d7\u0012\u00f4\u009e\u0084\u0010\u00c7\"4R\u00bf\u00d5\u008e\u00b3\u00ad :[jS[\u00ee\u00ce\u00e9\t\u00bbW/\n\u009bp\u0013c\u008ea\u00fd\u00ce\u008c%\u0091\u00afB\u00ad\u00cd\u00d5N\u00a7\u001f\u0010\u00a4{4:$a\u0098Z\u00b0k.]\u0010\u0093\u000b1".length();
                var5_7 = 24;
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
                    var9_3[var7_4++] = PairUtil3.calcString_788(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0015~\u00b6c^\f\u0097\u00c3\u00a0Cp\u00b1\u00ca\u00b3\u0086\u00cc=S\u00ee%^\u001f\u000e\u0085\u00c9g\n\f\n\u0019o\u00b6Cw\u0093\u00c3A\u0098\u00b4\u0003M5\u0002\u00f9P9\n\u00f0[LH\u0084\u0019\u00de\u00a6\u00bd\n\u00c1[\u00ed\u00fd<X\u0098\u0007\u0000&\u0083U\u00a7\u0097\u00b1\t\u00b6h\u0095\u00ab\u00a3\u00a6\u00a0\u00beE\u0094\u0000\u00ec\u00d4\u009f\u009a\u00e4?\u0092\u00b5\u00ff\u0006\u008b\u001c\u0018[\u008b\u0099\u00ebn\u008b]\u00f0\u0006\u009c\u00b1\u008c\u00da\u00b7\u001e]\u00ff(\u009e\u00df\u00ba\u00de\u00fe\u001b";
                    var8_6 = "\u0015~\u00b6c^\f\u0097\u00c3\u00a0Cp\u00b1\u00ca\u00b3\u0086\u00cc=S\u00ee%^\u001f\u000e\u0085\u00c9g\n\f\n\u0019o\u00b6Cw\u0093\u00c3A\u0098\u00b4\u0003M5\u0002\u00f9P9\n\u00f0[LH\u0084\u0019\u00de\u00a6\u00bd\n\u00c1[\u00ed\u00fd<X\u0098\u0007\u0000&\u0083U\u00a7\u0097\u00b1\t\u00b6h\u0095\u00ab\u00a3\u00a6\u00a0\u00beE\u0094\u0000\u00ec\u00d4\u009f\u009a\u00e4?\u0092\u00b5\u00ff\u0006\u008b\u001c\u0018[\u008b\u0099\u00ebn\u008b]\u00f0\u0006\u009c\u00b1\u008c\u00da\u00b7\u001e]\u00ff(\u009e\u00df\u00ba\u00de\u00fe\u001b".length();
                    var5_7 = 96;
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
                    var9_3[var7_4++] = PairUtil3.calcString_788(var10_9).intern();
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
        PairUtil3.listOfString = var9_3;
        PairUtil3.listOfString_1 = new String[5];
        PairUtil3.listOfString_2[7] = "java/lang/Boolean";
        PairUtil3.listOfString_2[10] = "java/lang/Void";
        PairUtil3.listOfString_2[16] = "java/lang/Float";
    }

    private static IdentifierException calcclass_151_386(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_788(byte[] byArray) {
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

    private static String calcString_789(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5FAF;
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
            PairUtil3.listOfString_1[n2] = PairUtil3.calcString_788(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1002(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PairUtil3.calcString_789(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1138(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_997(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 56;
            case 2 -> 47;
            case 3 -> 43;
            case 4 -> 42;
            case 5 -> 32;
            case 6 -> 6;
            case 7 -> 11;
            case 8 -> 27;
            case 9 -> 7;
            case 10 -> 33;
            case 11 -> 52;
            case 12 -> 46;
            case 13 -> 15;
            case 14 -> 3;
            case 15 -> 36;
            case 16 -> 57;
            case 17 -> 13;
            case 18 -> 1;
            case 19 -> 9;
            case 20 -> 53;
            case 21 -> 30;
            case 22 -> 59;
            case 23 -> 25;
            case 24 -> 31;
            case 25 -> 12;
            case 26 -> 23;
            case 27 -> 18;
            case 28 -> 34;
            case 29 -> 8;
            case 30 -> 10;
            case 31 -> 39;
            case 32 -> 20;
            case 33 -> 51;
            case 34 -> 41;
            case 35 -> 14;
            case 36 -> 21;
            case 37 -> 44;
            case 38 -> 58;
            case 39 -> 28;
            case 40 -> 19;
            case 41 -> 45;
            case 42 -> 62;
            case 43 -> 22;
            case 44 -> 55;
            case 45 -> 4;
            case 46 -> 48;
            case 47 -> 0;
            case 48 -> 50;
            case 49 -> 54;
            case 50 -> 63;
            case 51 -> 26;
            case 52 -> 29;
            case 53 -> 61;
            case 54 -> 37;
            case 55 -> 17;
            case 56 -> 40;
            case 57 -> 49;
            case 58 -> 38;
            case 59 -> 5;
            case 60 -> 16;
            case 61 -> 60;
            case 62 -> 24;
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
        PairUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_816() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7cz\f}S+yxPgG;z3A`T=?hVfJ+?MCfT";
        objectArray[1] = "\u001f>R@\u000b\u0005\u00141C\u000fv\u001d\u00076JF";
        objectArray[2] = "D+\u000bFN\u000bX1\t\u001aT\u001fH2B\u000bP\u0017N7\u0018FU\u0013[5B\u038a";
        objectArray[3] = "\u0003>\u001fn\u000fS\u001f$\u001d2\u0015G\u000f'V#\u0012T\tb\u000b%\tR\u0005\"\u001fn?I\u0003 \u001d!\u0013u\t8\f)\u0013A";
        objectArray[4] = ",{Y2#\u00160a[n9\u0002 b\u0010\u007f=\n&gJ20\u0013*'Xy0\u00176{[2<\f'|Ry\u007f.,mKp4 \"}[{>\u0011:";
        objectArray[5] = "y\u001a\u0001Yy\u0012e\u0000\u0003\u0005c\u0006u\u0003H\u0014g\u000es\u0006\u0012Yj\u0017\u007fF\u0013\u0003b\u000beF\t\u0015a\u0002u\u001c\u0015Y[\u000bw\u0011\u0003\u0005B\tf\u001d\u0012";
        objectArray[6] = "]\ts\r\u0018TV\u0006bBtWX\u0004`\rX";
        objectArray[7] = Boolean.TYPE;
        PairUtil3.listOfString_2[7] = "java/lang/Boolean";
        objectArray[8] = "B=]p\u0003\u0010^'_,\u0019\u0004N$\u0014=\u001d\fH!Np\u0010\u0015Da\\;\u0010\u0011X=_p\u001c\nI:V;_(B+O2\u0014";
        objectArray[9] = "\u0013RS&f\u001b:kO<dG \u007f_?/V'lYzrP<jU:f\u001b\u001b{H h[/%";
        objectArray[10] = Void.TYPE;
        PairUtil3.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "8i)\r\u0004:8i>Q\b5\"\">O\b %Sj\u0017_";
        objectArray[12] = "Pm9\u000bp8Pm.W|7J&.I|\"MW|\u0017$f";
        objectArray[13] = "\u0013d\u0019Qvm\u0013d\u000e\rzb\t/\u000e\u0013zw\u000e^^N+";
        objectArray[14] = "\u0004Q\u0013gAQ\u0018K\u0011;[E\bHZ*\\V\u000e\r\u0007,GP\u0002M\u0013g`A\u001fW\u001d'T";
        objectArray[15] = "A3jHa\u0011J<{\u0007\u0000\u001fA7\u007f]";
        objectArray[16] = Float.TYPE;
        PairUtil3.listOfString_2[16] = "java/lang/Float";
        objectArray[17] = "d\n\f\u0002Vix\u0010\u000e^L}h\u0013EOHun\u0016\u001f\u0002Mq{\u0014E\u015c";
        objectArray[18] = "sw>=n\bZN\"'lT@Z2$'EGI4azC\\O8!n\b{^%;`HO\u0000";
        objectArray[19] = "JNuQL\u0013VTw\rV\u0007FW<\u001cR\u000f@RfQ_\u0016L\u0012s\u001c]\u0003VO}\rMH@Rf\u0016J\u001f\u000bu_\u0016F\u000fKp}\u001c_\nuPs\u0006[\u0014";
        objectArray[20] = "\u0013\bX/\f\u001e\u0013\bOs\u0000\u0011\tCOm\u0000\u0004\u000e2\u001d7XG";
        objectArray[21] = "p9QT\u001d\u0006p9F\b\u0011\tjrF\u0016\u0011\u001cm\u0003\u0014OA";
        objectArray[22] = "'L\u000b2<#;V\tn&7+UB\u007f\"?-P\u00182/&!\u0010+p!4)R\u001f";
        objectArray[23] = "\u000fr}(P0\u0005k>SM\n\u0011&p!\u0018q\u0014kmS\u001f7\u001fiy(\u001az\u0002\u001b";
        objectArray[24] = "%Mz\u001b\u000bl,@b\u001e6\u0398\u001c\u0013}B\u000f8u\u001apZ\n";
        objectArray[25] = ";\fbU\u001062\u0001zP-/\u0002Qe\u0014T1z\u0007~\u0006\\";
        objectArray[26] = ":\f\\,\u0010\u0004{\u0018S#--G-x\u0003`.\\s\u000f9D\u0002=\u001fN-K\r";
        objectArray[27] = "7jyEK\u00117ozO%\u0006j.x\u0018I4:b%C%S{,'D\u001a\u001ae1%\u007f";
        objectArray[28] = "DWU'9}@\u0018\u0001pBh\u007fWVf0=\u0004R\u001b{B:BY\u0019o9?\u000fDk";
        objectArray[29] = "\u0007m=>&%R#,nF9W<)n\u0011n\tkq\u0002voWk#pvjTa";
        objectArray[30] = "8vR(W;l3Ce(k<7f}Ly<KQiQ}jv\u0005~J;Q";
        objectArray[31] = "\u0015p/?}kVl8;E,@m45\u0002<)4)9t+\u0012u$>\u007fR\u0015p/?}kVl8;E";
        objectArray[32] = "~5@\u001f\"Vw8X\u001a\u001f\u03bbGhG^fQ?>\\Ln";
        objectArray[33] = "4jQ\u0003Hs4oR\t&di.P^JV?l\f\u0004\u001a\u0001n(O\\A?{kQ]&";
        objectArray[34] = ")s\u00107\u0006Hjo\u00073>\u001brm\u0012=W\u0017Kc\u0012-Sq(j\u0017aGJig\u0010j>";
        objectArray[35] = "\u0004\u000e2g\u0018<\fK.h(\u009en\u0019/?V1\u0004\u000028HU";
        objectArray[36] = "QZ$yk\rVYkt\u0019\u0015\u0002\n5ce\u0002\u0015>9de\u000e\t\n/\u0018r\r\t\u001b0rk\u0010\u000e\u0005T'zS\n\u0005j%k\u0013\u000be";
        objectArray[37] = "Y\u00166J^9HC(\u0004g+XT\u0006E\u0002(oI(Y\u0001?nC-\\\nP_R;]\u0000nJ\u0011%\\goV\u0014!XYmGT 8";
        objectArray[38] = "l{\u00188\u001dekz\u001c=zdlf\u001e$\u0016V:$B~D\u0001k`\u0001&\u001d?~#\u001f'z>b&\u001b#D<sf\u001aC";
        objectArray[39] = "\u0007\tI\u0001m\t\u000e\u0004Q\u0004P\t>\u0000\u0019\u00011]]\t\u0013_5`P^\u0010Ym\u0003YTN]P";
        objectArray[40] = "\u001bnExdz\u0012c]}Y\u00e0\"3B9 }ZeY+(";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "z\u000e30y\u001bzL5t\u0006\u001d\u007ft83vDt\u0006m}g\u0014";
    }

    private static Class calcClass_725(long l, long l2) {
        Class<?> clazz = null;
        int n = PairUtil3.calcInt_997(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            PairUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2175(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2176(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2177(long l, long l2) {
        int n = PairUtil3.calcInt_997(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = PairUtil3.calcClass_725(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PairUtil3.calcClass_725(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PairUtil3.calcField_2175(clazz3, string2, clazz2)) != null) {
                    PairUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PairUtil3.calcField_2176(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PairUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PairUtil3.calcClass_725(1102327118559907L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2175(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2176(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2177(long l, long l2) {
        int n = PairUtil3.calcInt_997(l, l2);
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
                clazz3 = PairUtil3.calcClass_725(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PairUtil3.calcClass_725(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PairUtil3.calcMethod_2175(clazz, string, clazz2, n2, classArray2)) != null) {
                        PairUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PairUtil3.calcClass_725(1102327118559907L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PairUtil3.calcMethod_2176(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PairUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PairUtil3.calcClass_725(1102327118559907L, 0L);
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

    private static MethodHandle calcMethodHandle_725(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == 'U' || c == 'e' || c == 'J') {
                field = PairUtil3.calcField_2177(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'e' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = PairUtil3.calcMethod_2177(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1003(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PairUtil3.calcMethodHandle_725(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1139(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(PairUtil3.class, "calcObject_1002", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PairUtil3.class, "calcObject_1003", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

