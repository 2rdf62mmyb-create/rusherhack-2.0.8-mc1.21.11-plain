/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.IReferenceableUtil;
import org.rusherhack.client.impl.ISerializableManager;
import org.rusherhack.client.impl.JsonSerializableUtil;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.StringJoinerUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class CipherUtil31
extends Module {
    private final NumberSetting<Integer> numberSetting;
    public static final File CONST_3615;
    private final AtomicBoolean atomicBoolean;
    private final Timer timer;
    private final BooleanSetting booleanSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventRusherHackUnload(EventRusherHack$Unload object) {
        CipherUtil31 cipherUtil31 = object2;
        Object object2 = object;
        object = cipherUtil31;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    CipherUtil31.longValue = VectorUtil.calcUtil3_2(9110841953834867764L, -5518406421876854753L, MethodHandles.lookup().lookupClass()).calcLong_10(193718617750769L);
                    var14 = CipherUtil31.longValue ^ 123499690267906L;
                    CipherUtil31.listOfObject = new Object[65];
                    CipherUtil31.listOfString_2 = new String[65];
                    CipherUtil31.doVoid_983();
                    CipherUtil31.map = new HashMap<K, V>(13);
                    var5_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[8];
                    var10_4 = 0;
                    var9_5 = "\u000b\u00d9v\u0089j\u0016\u00f6Ml(\u00c7-D\u00fe\u00a2\u0012w\u008e\u00d0\u00efssaC\u0012\u00c7\u00a5\u00846>\u0090\u00ddP\u00d4e:);\u00a5\u001frux\u0010kieK\u0095\u00b7b\u00af\u00e9\u0099\u00f6\u00fbJ\u00ef\u00ec\u00fc\u00f5\u00ec\u001bK09\u00bd\u00e7k\u00cf!|\u0006\u000e,\u00db\u0013\u00d9|\u00b8W\u00f4\u00e1\u00f0\u0093*24\u000e\u00a1\u0083\u00ec;\u008d\u001e\u00b7*\u00f6.a\u00e9I\u00c7M\u00bd\u0011\u001c\u00a3\u00d0O\u00fb\u00b7\u009b\u0010\u00d6N\u0002v\r\u008a3\u00e3\u008f\u0087\u001c\u0097\u00eb\u00a8\u00d4V\u0010r\u00e4H^\u00d7B\u0088{e\u00f0YI\u00cbE\u0093\u00c4\u0018p\u00e0\u00ef\u008d\u00a4^f\u00a4\u00d8\u007f\u00ac\u009e\u000e\u0005\u001f\u00c5\u00a0 N\u001e\u008a\u009a\"L\u0010\u00f6/9\u0096\u001b\u00ec\u0083\u0015\u00aar\u00c7\u0007\u00e3\u00c1,\u00a0";
                    var11_6 = "\u000b\u00d9v\u0089j\u0016\u00f6Ml(\u00c7-D\u00fe\u00a2\u0012w\u008e\u00d0\u00efssaC\u0012\u00c7\u00a5\u00846>\u0090\u00ddP\u00d4e:);\u00a5\u001frux\u0010kieK\u0095\u00b7b\u00af\u00e9\u0099\u00f6\u00fbJ\u00ef\u00ec\u00fc\u00f5\u00ec\u001bK09\u00bd\u00e7k\u00cf!|\u0006\u000e,\u00db\u0013\u00d9|\u00b8W\u00f4\u00e1\u00f0\u0093*24\u000e\u00a1\u0083\u00ec;\u008d\u001e\u00b7*\u00f6.a\u00e9I\u00c7M\u00bd\u0011\u001c\u00a3\u00d0O\u00fb\u00b7\u009b\u0010\u00d6N\u0002v\r\u008a3\u00e3\u008f\u0087\u001c\u0097\u00eb\u00a8\u00d4V\u0010r\u00e4H^\u00d7B\u0088{e\u00f0YI\u00cbE\u0093\u00c4\u0018p\u00e0\u00ef\u008d\u00a4^f\u00a4\u00d8\u007f\u00ac\u009e\u000e\u0005\u001f\u00c5\u00a0 N\u001e\u008a\u009a\"L\u0010\u00f6/9\u0096\u001b\u00ec\u0083\u0015\u00aar\u00c7\u0007\u00e3\u00c1,\u00a0".length();
                    var8_7 = 64;
                    var7_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = CipherUtil31.calcString_998(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00da\u0013ZW\u00830\u0082a9\u00cdkQ\u00e4e\u008d$\u00ca\u0085\u00cd\u001e\u008c\u00e1\u008a\u00ef\u0081\u00be\u0089@Aw;\u009f\u00dd)\u00f6\u00d2\u00862{\u00d9 \u00df\n\u00f1\u0002olX\u00aa\u00c5\"\u00cd\u00f7X\u0087\u00da\u00c6\u0010.\u00147\u0012\u00cb\u0018R9\u0085\u001f\u009f\"#\u00d8\u00bf";
                        var11_6 = "\u00da\u0013ZW\u00830\u0082a9\u00cdkQ\u00e4e\u008d$\u00ca\u0085\u00cd\u001e\u008c\u00e1\u008a\u00ef\u0081\u00be\u0089@Aw;\u009f\u00dd)\u00f6\u00d2\u00862{\u00d9 \u00df\n\u00f1\u0002olX\u00aa\u00c5\"\u00cd\u00f7X\u0087\u00da\u00c6\u0010.\u00147\u0012\u00cb\u0018R9\u0085\u001f\u009f\"#\u00d8\u00bf".length();
                        var8_7 = 40;
                        var7_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var7_8;
                            v4 = var9_5.substring(v6, v6 + var8_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = CipherUtil31.calcString_998(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            CipherUtil31.listOfString = var12_3;
            CipherUtil31.listOfString_1 = new String[8];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl68:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = -1061185262251884071L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        CipherUtil31.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        2524315698848125106L ^ var14;
        var17_14 = "modules";
        var16_15 = RusherHackAPI.getConfigPath();
        var20_16 = var16_15.resolve(var17_14);
        CipherUtil31.CONST_3615 = var20_16.toFile();
        CipherUtil31.listOfString_2[6] = "java/lang/Boolean";
        CipherUtil31.listOfString_2[7] = "java/lang/Void";
        CipherUtil31.listOfString_2[13] = "java/lang/Double";
        CipherUtil31.listOfString_2[17] = "java/lang/Integer";
        CipherUtil31.listOfString_2[20] = "java/lang/Long";
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventUpdate(EventUpdate object) {
        block3: {
            AtomicBoolean atomicBoolean;
            block5: {
                boolean bl;
                block4: {
                    Setting[] settingArray;
                    block2: {
                        Object object2;
                        long l = longValue ^ 0x26636609EAEL;
                        settingArray = SettingUtil.getSettingArray_22();
                        CipherUtil31 cipherUtil31 = object2;
                        object2 = object;
                        Object object3 = object = cipherUtil31;
                        BooleanSetting booleanSetting = ((CipherUtil31)object3).booleanSetting;
                        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                        bl = bl2;
                        if (settingArray == null) break block2;
                        if (!bl) break block3;
                        Object object4 = object;
                        Object object5 = object;
                        NumberSetting<Integer> numberSetting = ((CipherUtil31)object5).numberSetting;
                        Integer n = (Integer)((Setting)numberSetting).getValue();
                        long l2 = n.intValue();
                        TimeUnit timeUnit = TimeUnit.MINUTES;
                        double d = timeUnit.toMillis(l2);
                        Timer timer = ((CipherUtil31)object4).timer;
                        bl = timer.passed(d);
                    }
                    if (settingArray == null) break block4;
                    if (!bl) break block3;
                    Object object6 = object;
                    atomicBoolean = ((CipherUtil31)object6).atomicBoolean;
                    if (settingArray == null) break block5;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    bl = atomicBoolean2.get();
                }
                if (bl) break block3;
                Object object7 = object;
                boolean bl3 = 3 & 5;
                AtomicBoolean atomicBoolean3 = ((CipherUtil31)object7).atomicBoolean;
                atomicBoolean3.set(bl3);
                JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
                boolean bl4 = 4 ^ 5;
                ISerializableManager iSerializableManager = jsonConfigurationUtil.getISerializableManager();
                iSerializableManager.setBool_20(bl4);
                Object object8 = object7;
                Timer timer = ((CipherUtil31)object8).timer;
                timer.reset();
                Object object9 = object7;
                atomicBoolean = ((CipherUtil31)object9).atomicBoolean;
            }
            boolean bl = 3 & 4;
            AtomicBoolean atomicBoolean4 = atomicBoolean;
            atomicBoolean4.set(bl);
        }
    }

    @Override
    public AbstractCommand createCommand() {
        CipherUtil31 cipherUtil31;
        long l = longValue ^ 0x3879B7B19DAL;
        CipherUtil31 cipherUtil312 = cipherUtil31 = this;
        StringJoinerUtil stringJoinerUtil = new StringJoinerUtil(cipherUtil312, cipherUtil312);
        long cfr_ignored_0 = 0xAE96B4D1046CCF8L ^ l;
        long cfr_ignored_1 = 0x3E02E05AF0F9842CL ^ l;
        IFeature iFeature = this = new IReferenceableUtil(cipherUtil31, "globals", "Modify global config");
        StringJoinerUtil stringJoinerUtil2 = stringJoinerUtil;
        ((AbstractCommand)stringJoinerUtil2).registerSubCommand((AbstractCommand)iFeature);
        return stringJoinerUtil2;
    }

    public CipherUtil31() {
        long l = longValue ^ 0x34F2E1DE3D7CL;
        CipherUtil31 cipherUtil31 = this;
        long cfr_ignored_0 = 0x1F749D52AC0B3778L ^ l;
        long cfr_ignored_1 = 0xE20E185A84649F8L ^ l;
        super("Config", "Settings for rusherhack's config system", ModuleCategory.CLIENT);
        CipherUtil31 cipherUtil312 = this;
        long cfr_ignored_2 = 0xE314E57FD1C29D6L ^ l;
        cipherUtil31.booleanSetting = new BooleanSetting("AutoSave", 3 >> 1);
        CipherUtil31 cipherUtil313 = this;
        long cfr_ignored_3 = 0x555C428169D88201L ^ l;
        long cfr_ignored_4 = 0x6C15D27A0A4F5FB0L ^ l;
        NumberSetting<Integer> numberSetting = new NumberSetting<Integer>("Interval", "Minutes between autosaving", 5, 5 >> 2, (int)longValue_1);
        cipherUtil312.numberSetting = numberSetting.clampMin();
        CipherUtil31 cipherUtil314 = this;
        cipherUtil31.timer = new Timer();
        CipherUtil31 cipherUtil315 = this;
        cipherUtil31.atomicBoolean = new AtomicBoolean((3 ^ 3) != 0);
        CipherUtil31 cipherUtil316 = cipherUtil31;
        Setting[] settingArray = new Setting[3 & 5];
        CipherUtil31 cipherUtil317 = this;
        settingArray[3 ^ 3] = cipherUtil317.numberSetting;
        Setting[] settingArray2 = settingArray;
        BooleanSetting booleanSetting = cipherUtil316.booleanSetting;
        ((Setting)booleanSetting).addSubSettings(settingArray2);
        Setting[] settingArray3 = new Setting[2 ^ 3];
        CipherUtil31 cipherUtil318 = this;
        settingArray3[3 & 4] = cipherUtil318.booleanSetting;
        Setting[] settingArray4 = settingArray3;
        CipherUtil31 cipherUtil319 = this;
        ((Module)cipherUtil319).registerSettings(settingArray4);
        JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
        ISerializableManager iSerializableManager = jsonConfigurationUtil.getISerializableManager();
        CipherUtil31 cipherUtil3110 = this;
        JsonSerializableUtil jsonSerializableUtil = iSerializableManager.getJsonSerializableUtil();
        jsonSerializableUtil.calcBool_83(cipherUtil3110);
    }

    private static IdentifierException calcclass_151_467(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_998(byte[] byArray) {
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

    private static String calcString_999(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x684A;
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
            CipherUtil31.listOfString_1[n2] = CipherUtil31.calcString_998(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1233(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CipherUtil31.calcString_999(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1406(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1225(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 39;
            case 2 -> 52;
            case 3 -> 6;
            case 4 -> 43;
            case 5 -> 20;
            case 6 -> 44;
            case 7 -> 50;
            case 8 -> 29;
            case 9 -> 49;
            case 10 -> 22;
            case 11 -> 41;
            case 12 -> 30;
            case 13 -> 38;
            case 14 -> 33;
            case 15 -> 55;
            case 16 -> 19;
            case 17 -> 36;
            case 18 -> 58;
            case 19 -> 63;
            case 20 -> 10;
            case 21 -> 1;
            case 22 -> 62;
            case 23 -> 3;
            case 24 -> 9;
            case 25 -> 11;
            case 26 -> 5;
            case 27 -> 31;
            case 28 -> 35;
            case 29 -> 0;
            case 30 -> 15;
            case 31 -> 45;
            case 32 -> 25;
            case 33 -> 28;
            case 34 -> 23;
            case 35 -> 53;
            case 36 -> 12;
            case 37 -> 2;
            case 38 -> 8;
            case 39 -> 32;
            case 40 -> 51;
            case 41 -> 61;
            case 42 -> 17;
            case 43 -> 7;
            case 44 -> 26;
            case 45 -> 13;
            case 46 -> 42;
            case 47 -> 27;
            case 48 -> 16;
            case 49 -> 40;
            case 50 -> 14;
            case 51 -> 4;
            case 52 -> 59;
            case 53 -> 60;
            case 54 -> 48;
            case 55 -> 47;
            case 56 -> 18;
            case 57 -> 24;
            case 58 -> 56;
            case 59 -> 21;
            case 60 -> 34;
            case 61 -> 54;
            case 62 -> 37;
            default -> 57;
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
        CipherUtil31.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_983() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "<q\u001a:7) k\u0018f-=0hSw)56m\t:,1#oSf 27f\u000f:\u0228";
        objectArray[1] = "hWw\u000f^\u0003cXf@#\u001bp_o\t";
        objectArray[2] = "?E\u001aU[\r#_\u0018\tA\u00193\\S\u0018E\u00115Y\tUH\b9\u0019/\u000eZ\u00105E5\u001aJ\u0013\u0011g4";
        objectArray[3] = "L>_Au\u007fO0\u0007F2}CqyA/y";
        objectArray[4] = "dk9TqLa$\t\\3@";
        objectArray[5] = "+/)+\u0006%5'3dK?/-*8Z5/:q+\\?,'<di$.#6)j?.\":+F";
        objectArray[6] = Boolean.TYPE;
        CipherUtil31.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = Void.TYPE;
        CipherUtil31.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "~G\u0001\u0007H\u001fb]\u0003[R\u000br^HJU\u0018t\u001b\u0015LN\u001ex[\u0001\u0007i\u000feA\u000fG]";
        objectArray[9] = "DXHX7\u000eOWY\u0017V\u0000D\\]M";
        objectArray[10] = "YC0A(XEY2\u001d2LUZy\f6DS_#A3@F]y\u0236";
        objectArray[11] = "EC\u001a1\u0003_lz\u0006+\u0001\u0003vn\u0016(J\u0012q}\u0010m\u0017\u0014j{\u001c-\u0003_Mj\u00017\r\u001fy4";
        objectArray[12] = "\u0013\u007f\u0014}\rr\u000fe\u0016!\u0017f\u001ff]0\u0010u\u0019#\u0006'\u0016k\u000f#':\u0012b\u000e";
        objectArray[13] = Double.TYPE;
        CipherUtil31.listOfString_2[13] = "java/lang/Double";
        objectArray[14] = "V\u007f\u0003=4{Je\u0001a.oZfJp*g\\c\u0010=\u0419";
        objectArray[15] = "\u0007a$SR#\u001b{&\u000fH7\u000bxm\u001eL?\r}7SI;\u0018\u007fm\u0086";
        objectArray[16] = "$1\u0006\u000f\u000e\u007f/>\u0017@i}:5\u0017\u000bR";
        objectArray[17] = Integer.TYPE;
        CipherUtil31.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = ",\u0018Jm9H'\u0017[\"UK)\u0015Ymy";
        objectArray[19] = "[ %@%^E(?\u000fhD_\"&SyN_5}ubFT\u0014=H\u007f";
        objectArray[20] = Long.TYPE;
        CipherUtil31.listOfString_2[20] = "java/lang/Long";
        objectArray[21] = "\u0016 9B@\"\n:;\u001eZ6\u001a9p\u000f^>\u001c<*B[:\t>p\u048d";
        objectArray[22] = "\u0018\u0013\u0003\u0007[+\u0018\u0013\u0014[W$\u0002X\u0014EW1\u0005)F\u001c\u0007";
        objectArray[23] = "=d ']\u001b!~\"{G\u000f1}ij@\u001c784l[\u001a;x 'a\u001b?t\"{|\u000b&b.gH";
        objectArray[24] = "ybcZ&}exa\u0006<iu{*\u0017;zs>w\u0011 |\u007f~cZ\u0016gy|a\u0015:[sdp\u001d:o";
        objectArray[25] = ".2~WR52(|\u000bH!\"+7\u001aO2$nz\u0016M- .}Wa\"24k\u0018C4\u0002/t\u0014A.%";
        objectArray[26] = "L`j6J_PzhjPK@y#{WXF<nwUGB|i6]R@w}lQEMa#\\QYSsy{Po[qhhLCL|";
        objectArray[27] = "iph\u000biAujjWsUei!Fw]cl{\u000brYvn!\u0279";
        objectArray[28] = "i<h\u0010D*u&jL^>e%!]Y-c`fPB:t(n]S,(\u0007][P:t+a]S>d\"j";
        objectArray[29] = "4&R63U(<Pj)A8?\u001b{-I>:A6 P2zS} T.&P6,O?!Y}om40@t$c: P\u007f.R\"";
        objectArray[30] = "h\u0004'\u0019#eA=;\u0003!9[)+\u0000j(\\:-E7.G<!\u0005#e`-<\u001f-%Ts";
        objectArray[31] = "\u001c\u0015vry\u0010\u0000\u000ft.c\u0004\u0010\f??g\f\u0016\terj\u0015\u001aIw9j\u0011\u0006\u0015trf\n\u0017\u0012}9%(\u001c\u0003d0n";
        objectArray[32] = "\\f#h0iu_?r25oK/qy$hX)4$\"s^%t0iTO8n>)`\u0011";
        objectArray[33] = "\u000f'\u0016lYb]2E;!zY?{a]pU$K3Bk]CF7SfPy\u000b#N{4";
        objectArray[34] = "o\fc`K2>W 39c=ZE!SQ<Jb=_e*6{'Xn=P.-_aQ\u000bt.^nkF`3C\n";
        objectArray[35] = "FM>yzPC[0)\nNEE2*M^,K2>hLJ\u001d#.x0FM>yzPC[0)\n";
        objectArray[36] = "?-\u0001&\u0013t'<\u00030v02#\u0019\"\n'%\u0017\u00053=-:)\u0011?\u001aJ?-\u0001&\u0013t'<\u00030vw5>\u001f=L:!#\u0002Y";
        objectArray[37] = "Muvbdr\u001bd-&\u0002\u0229$lg\u007fdkKs\u007fa}\t";
        objectArray[38] = "\u000fV2\u000bh8^\rqX\u001ao\\\u0010\u0011^~}\\lq\\dr]W$^ho1";
        objectArray[39] = "~`\u0011bF3,uB5>?(x|oB!$cL=]:,\u0004";
        objectArray[40] = "a\u0014q\u000e\u0006\rkM{^?J<dt\u0001R6aQt\tO_=Zx\u000f?";
        objectArray[41] = "Iu\n\u0001fGG`\u0011VX\u02b9v~\u001aX<V\u0010+\u0010_3:";
        objectArray[42] = "qPGl\r\u0003\u007f\u0000D\"`C\u0010\u0000\u001b,\u0005\u0012+\u0006An[o)\b\u001ay\u001dT/RX'`";
        objectArray[43] = "X\\\u001f*P\u000fU\u000e\u001fy+\u0014\u0001K\u000e.GlYP\r)\u0016]\bS\rx+P\u0014A\u0014$\u001b\u0002\u000bZ\u001cC";
        objectArray[44] = "/YEf9d<\u001b\njB\u02a7F\t\u0002h;e=_\u00133\u007f\u0003";
        objectArray[45] = ">ZKt9z;LE$I{2Jd#-g96P70x(P\u0006& hT";
        objectArray[46] = ",X(cul,\u0001 a\u00196'\u0002.~p:\u001e\f.nt\\|\u0019;r~l.\u0006 z\u0019";
        objectArray[47] = "=ty.wk-gm:\u001al6Re4~q*\u0017ik~q.ky0vmQz?4{o-jd<g\u0010";
        objectArray[48] = "7qt\u0006}h7lpG\u001e}>d,Lbj)P Kbf5d67{|2o!Q.v5`M\ntu4owG`h)\u000b";
        objectArray[49] = "k%Qd-~x6BjJ\u0573\u0006eBm#;eh\u0010mp";
        objectArray[50] = "T&L;k\u0011G5_5\f\u03c899\u000e?`\u001fW7_%}";
        objectArray[51] = "\u0003>l=\u001c\u0010\u000ellng\t^)k(gNY a0]\u0003M=|T";
        objectArray[52] = "]D=\u001ek\fS\u0015'\u0003[\tV\u0010?\n\u001e\u0003Ty5O<\u000e\u0002\u0017;\u001e&\u00132";
        objectArray[53] = "[ \rVJIH3\u001eX-\u01d56?\u0000LV\u0005P/\bG\u001c";
        objectArray[54] = "}}e 4rbe{9V\u0414\u001ce`v(sv?jw8\u001d {p'1-rdk/V";
        objectArray[55] = " j>Zm\u000f1~mO\t|\u0007@\u001aqU7 j>Zm\u000f1~mO";
        objectArray[56] = "\t\f\u0014j01\u0005\u000e\u0002\u0017\u022eT_COrvoY\u0019\r,\u000bmWB\u001aj0k\r\u0000D\u0017";
        objectArray[57] = "TFvL~/\u001cBcW\u0015.\u0000UGSs/\fFT]i!m\u00132P~xV\u0019kZ.A";
        objectArray[58] = "`WR\u0001FG`\u000eZ\u0003*\te\u000eM\u001cm\u0019\fVL\u0000K\u0010<\u0004S\u001bCw`WR\u0001FG`\u000eZ\u0003*";
        objectArray[59] = "\u0015\f.gAr\u001fU$7x3BI-h\u0006$/\u000b{<\u001d4\u0014\r!~CI\u0015\f.gAr\u001fU$7x";
        objectArray[60] = "Y\u0016\\\u0001\u00044I\u0005H\u0015i\nt3|#$\u00145\u0019B\u0002\u0017\"N\tQ\u0016\u0003";
        objectArray[61] = ",~~\t'4?mm\u0007@cA`{\f?p\"k\u007f\u0006'\n/tg\u0015:i$pm\r@";
        objectArray[62] = "\u0010\u001f\u0007\b\nD\u0003]H\u0004q\u03ebyO\u0001R\u0014X\u001e\\C\u001d\u0018";
        objectArray[63] = "\u0018t \"]F\u000bg3,:\u0173u?;,\u000b\u0000\u0016m.\u007f\\";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "3\u007ffe`Ten=!\u0006\u03c9Z;qmgHjinvo/gm\u007f{b\u0015*ybf\u0006";
    }

    private static Class calcClass_882(long l, long l2) {
        Class<?> clazz = null;
        int n = CipherUtil31.calcInt_1225(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CipherUtil31.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2646(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2647(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2648(long l, long l2) {
        int n = CipherUtil31.calcInt_1225(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CipherUtil31.calcClass_882(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CipherUtil31.calcClass_882(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CipherUtil31.calcField_2646(clazz3, string2, clazz2)) != null) {
                    CipherUtil31.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CipherUtil31.calcField_2647(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CipherUtil31.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CipherUtil31.calcClass_882(645719327041948L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2646(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2647(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2648(long l, long l2) {
        int n = CipherUtil31.calcInt_1225(l, l2);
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
                clazz3 = CipherUtil31.calcClass_882(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CipherUtil31.calcClass_882(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CipherUtil31.calcMethod_2646(clazz, string, clazz2, n2, classArray2)) != null) {
                        CipherUtil31.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CipherUtil31.calcClass_882(645719327041948L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CipherUtil31.calcMethod_2647(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CipherUtil31.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CipherUtil31.calcClass_882(645719327041948L, 0L);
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

    private static MethodHandle calcMethodHandle_882(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f3' || c == '\u00dc' || c == '\u00e1' || c == '\u00e7') {
                field = CipherUtil31.calcField_2648(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00dc' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CipherUtil31.calcMethod_2648(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1234(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CipherUtil31.calcMethodHandle_882(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1407(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CipherUtil31.class, "calcObject_1233", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CipherUtil31.class, "calcObject_1234", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

