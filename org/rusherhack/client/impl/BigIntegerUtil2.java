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
import java.math.BigInteger;
import java.security.Key;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.FancyChatMode;
import org.rusherhack.client.impl.PlayerInfoUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class BigIntegerUtil2
extends ToggleableModule {
    private final String[] listOfString;
    private final String[] listOfString_1;
    private final String[] listOfString_2;
    private final String[] listOfString_3;
    private final String[] listOfString_4;
    private final String[] listOfString_5;
    private final String[] listOfString_6;
    private final String[] listOfString_7;
    private final String[] listOfString_8;
    private final String[] listOfString_9;
    private final String[] listOfString_10;
    private final EnumSetting<FancyChatMode> enumSetting;
    private final String[] listOfString_11;
    private final String[] listOfString_12;
    private final String[] listOfString_13;
    private final String[] listOfString_14;
    private final String[] listOfString_15;
    private final String[] listOfString_16;
    private final String[] listOfString_17;
    private final String[] listOfString_18;
    private final String[] listOfString_19;
    private final String[] listOfString_20;
    private final String[] listOfString_21;
    private final String[] listOfString_22;
    private final String[] listOfString_23;
    private final String[] listOfString_24;
    private final String[] listOfString_25;
    private final String[] listOfString_26;
    private final String[] listOfString_27;
    private final String[] listOfString_28;
    private final String[] listOfString_29;
    private final String[] listOfString_30;
    private final String[] listOfString_31;
    private final String[] listOfString_32;
    private final String[] listOfString_33;
    private final String[] listOfString_34;
    private final String[] listOfString_35;
    private final String[] listOfString_36;
    private final String[] listOfString_37;
    private static final long longValue;
    private static final String[] listOfString_38;
    private static final String[] listOfString_39;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_40;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String calcString_337(String string) {
        Object object;
        long l = longValue ^ 0x3F36A9D31CE0L;
        String string2 = PlayerInfoUtil.getString_4();
        BigIntegerUtil2 bigIntegerUtil2 = this;
        try {
            long cfr_ignored_0 = 0x2755D24E965041E1L ^ l;
            long cfr_ignored_1 = 0x371E4E2A3378A09L ^ l;
            object = this = new BigInteger(5 >> 2, MessageDigest.getInstance("MD5").digest(string.getBytes())).toString(16);
            while (true) {
                long cfr_ignored_2 = 0x5C9851EE93D4BFADL ^ l;
                if (((String)object).length() < 32) {
                    object = "0".concat((String)this);
                    if (string2 != null) return object;
                    continue;
                }
                break;
            }
        }
        catch (Throwable throwable) {
            long cfr_ignored_3 = 0x5F28B5820EF4A8DCL ^ l;
            ChatUtils.print("Failed to convert text to MD5 -> { " + throwable.getMessage());
            return string;
        }
        {
            object = this;
            return object;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Subscribe
    private void setEventChatMessage(EventChatMessage var1_40) {
        block29: {
            block28: {
                block27: {
                    var2_41 = BigIntegerUtil2.longValue ^ 120152519944694L;
                    var4_42 = PlayerInfoUtil.getString_4();
                    var5_43 = this;
                    v0 = var1_40;
                    var8_44 = v0.getMessage();
                    v1 = v0.getMessage().startsWith(JsonConfigurationUtil.jsonConfigurationUtil.getSettingUtil3().getPrefix());
                    if (var4_42 != null) break block27;
                    if (v1) break block28;
                    v1 = var8_44.startsWith("#");
                }
                if (!v1) break block29;
            }
            return;
        }
        block0 : switch (((FancyChatMode)var5_43.enumSetting.getValue()).ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 0: {
                var1_40 = new StringBuilder();
                v2 = var7_45 = 3 ^ 3;
                while (v2 < var8_44.toCharArray().length) {
                    v3 = var8_44;
                    if (var4_42 != null) break block0;
                    v4 = v3.toCharArray()[var7_45];
                    if (var4_42 != null) ** GOTO lbl44
                    680316164571257197L ^ var2_41;
                    if (v4 == 97) ** GOTO lbl43
                    v5 = var6_48;
                    1303746030607386829L ^ var2_41;
                    v6 = 65;
                    if (var4_42 != null) ** GOTO lbl56
                    if (v5 != v6) ** GOTO lbl48
lbl43:
                    // 2 sources

                    v4 = new Random().nextInt(var5_43.listOfString_21.length);
lbl44:
                    // 2 sources

                    var0_1 = v4;
                    var1_40.append(var5_43.listOfString_21[var0_1]);
                    if (var4_42 == null) ** GOTO lbl778
lbl48:
                    // 2 sources

                    v5 = var6_48;
                    if (var4_42 != null) ** GOTO lbl67
                    4451518345245415741L ^ var2_41;
                    v6 = 98;
lbl56:
                    // 2 sources

                    if (v5 == v6) ** GOTO lbl66
                    v7 = var6_48;
                    4915807649872650985L ^ var2_41;
                    v8 = 66;
                    if (var4_42 != null) ** GOTO lbl79
                    if (v7 != v8) ** GOTO lbl71
lbl66:
                    // 2 sources

                    v5 = new Random().nextInt(var5_43.listOfString_19.length);
lbl67:
                    // 2 sources

                    var0_2 = v5;
                    var1_40.append(var5_43.listOfString_19[var0_2]);
                    if (var4_42 == null) ** GOTO lbl778
lbl71:
                    // 2 sources

                    v7 = var6_48;
                    if (var4_42 != null) ** GOTO lbl90
                    4017916954184612231L ^ var2_41;
                    v8 = 99;
lbl79:
                    // 2 sources

                    if (v7 == v8) ** GOTO lbl89
                    v9 = var6_48;
                    507533540904482310L ^ var2_41;
                    v10 = 67;
                    if (var4_42 != null) ** GOTO lbl102
                    if (v9 != v10) ** GOTO lbl94
lbl89:
                    // 2 sources

                    v7 = new Random().nextInt(var5_43.listOfString_7.length);
lbl90:
                    // 2 sources

                    var0_3 = v7;
                    var1_40.append(var5_43.listOfString_7[var0_3]);
                    if (var4_42 == null) ** GOTO lbl778
lbl94:
                    // 2 sources

                    v9 = var6_48;
                    if (var4_42 != null) ** GOTO lbl113
                    9216970580159882350L ^ var2_41;
                    v10 = 100;
lbl102:
                    // 2 sources

                    if (v9 == v10) ** GOTO lbl112
                    v11 = var6_48;
                    134163087357631845L ^ var2_41;
                    v12 = 68;
                    if (var4_42 != null) ** GOTO lbl125
                    if (v11 != v12) ** GOTO lbl117
lbl112:
                    // 2 sources

                    v9 = new Random().nextInt(var5_43.listOfString_33.length);
lbl113:
                    // 2 sources

                    var0_4 = v9;
                    var1_40.append(var5_43.listOfString_33[var0_4]);
                    if (var4_42 == null) ** GOTO lbl778
lbl117:
                    // 2 sources

                    v11 = var6_48;
                    if (var4_42 != null) ** GOTO lbl136
                    2925760642597603210L ^ var2_41;
                    v12 = 101;
lbl125:
                    // 2 sources

                    if (v11 == v12) ** GOTO lbl135
                    v13 = var6_48;
                    2634161273815509099L ^ var2_41;
                    v14 = 69;
                    if (var4_42 != null) ** GOTO lbl148
                    if (v13 != v14) ** GOTO lbl140
lbl135:
                    // 2 sources

                    v11 = new Random().nextInt(var5_43.listOfString_29.length);
lbl136:
                    // 2 sources

                    var0_5 = v11;
                    var1_40.append(var5_43.listOfString_29[var0_5]);
                    if (var4_42 == null) ** GOTO lbl778
lbl140:
                    // 2 sources

                    v13 = var6_48;
                    if (var4_42 != null) ** GOTO lbl159
                    1847096636706461301L ^ var2_41;
                    v14 = 102;
lbl148:
                    // 2 sources

                    if (v13 == v14) ** GOTO lbl158
                    v15 = var6_48;
                    8563268639237972751L ^ var2_41;
                    v16 = 70;
                    if (var4_42 != null) ** GOTO lbl171
                    if (v15 != v16) ** GOTO lbl163
lbl158:
                    // 2 sources

                    v13 = new Random().nextInt(var5_43.listOfString_34.length);
lbl159:
                    // 2 sources

                    var0_6 = v13;
                    var1_40.append(var5_43.listOfString_34[var0_6]);
                    if (var4_42 == null) ** GOTO lbl778
lbl163:
                    // 2 sources

                    v15 = var6_48;
                    if (var4_42 != null) ** GOTO lbl182
                    2706133792607266833L ^ var2_41;
                    v16 = 103;
lbl171:
                    // 2 sources

                    if (v15 == v16) ** GOTO lbl181
                    v17 = var6_48;
                    1450237239499800851L ^ var2_41;
                    v18 = 71;
                    if (var4_42 != null) ** GOTO lbl194
                    if (v17 != v18) ** GOTO lbl186
lbl181:
                    // 2 sources

                    v15 = new Random().nextInt(var5_43.listOfString_20.length);
lbl182:
                    // 2 sources

                    var0_7 = v15;
                    var1_40.append(var5_43.listOfString_20[var0_7]);
                    if (var4_42 == null) ** GOTO lbl778
lbl186:
                    // 2 sources

                    v17 = var6_48;
                    if (var4_42 != null) ** GOTO lbl205
                    3880571573426078875L ^ var2_41;
                    v18 = 104;
lbl194:
                    // 2 sources

                    if (v17 == v18) ** GOTO lbl204
                    v19 = var6_48;
                    3329028715088694058L ^ var2_41;
                    v20 = 72;
                    if (var4_42 != null) ** GOTO lbl217
                    if (v19 != v20) ** GOTO lbl209
lbl204:
                    // 2 sources

                    v17 = new Random().nextInt(var5_43.listOfString_6.length);
lbl205:
                    // 2 sources

                    var0_8 = v17;
                    var1_40.append(var5_43.listOfString_6[var0_8]);
                    if (var4_42 == null) ** GOTO lbl778
lbl209:
                    // 2 sources

                    v19 = var6_48;
                    if (var4_42 != null) ** GOTO lbl228
                    7411593461415082164L ^ var2_41;
                    v20 = 105;
lbl217:
                    // 2 sources

                    if (v19 == v20) ** GOTO lbl227
                    v21 = var6_48;
                    2609438077073464150L ^ var2_41;
                    v22 = 73;
                    if (var4_42 != null) ** GOTO lbl240
                    if (v21 != v22) ** GOTO lbl232
lbl227:
                    // 2 sources

                    v19 = new Random().nextInt(var5_43.listOfString_32.length);
lbl228:
                    // 2 sources

                    var0_9 = v19;
                    var1_40.append(var5_43.listOfString_32[var0_9]);
                    if (var4_42 == null) ** GOTO lbl778
lbl232:
                    // 2 sources

                    v21 = var6_48;
                    if (var4_42 != null) ** GOTO lbl251
                    5290008431850874596L ^ var2_41;
                    v22 = 106;
lbl240:
                    // 2 sources

                    if (v21 == v22) ** GOTO lbl250
                    v23 = var6_48;
                    2122144357147719132L ^ var2_41;
                    v24 = 74;
                    if (var4_42 != null) ** GOTO lbl263
                    if (v23 != v24) ** GOTO lbl255
lbl250:
                    // 2 sources

                    v21 = new Random().nextInt(var5_43.listOfString_15.length);
lbl251:
                    // 2 sources

                    var0_10 = v21;
                    var1_40.append(var5_43.listOfString_15[var0_10]);
                    if (var4_42 == null) ** GOTO lbl778
lbl255:
                    // 2 sources

                    v23 = var6_48;
                    if (var4_42 != null) ** GOTO lbl274
                    1431616759602785681L ^ var2_41;
                    v24 = 107;
lbl263:
                    // 2 sources

                    if (v23 == v24) ** GOTO lbl273
                    v25 = var6_48;
                    7660149305605225242L ^ var2_41;
                    v26 = 75;
                    if (var4_42 != null) ** GOTO lbl286
                    if (v25 != v26) ** GOTO lbl278
lbl273:
                    // 2 sources

                    v23 = new Random().nextInt(var5_43.listOfString_4.length);
lbl274:
                    // 2 sources

                    var0_11 = v23;
                    var1_40.append(var5_43.listOfString_4[var0_11]);
                    if (var4_42 == null) ** GOTO lbl778
lbl278:
                    // 2 sources

                    v25 = var6_48;
                    if (var4_42 != null) ** GOTO lbl297
                    6491914785615304248L ^ var2_41;
                    v26 = 108;
lbl286:
                    // 2 sources

                    if (v25 == v26) ** GOTO lbl296
                    v27 = var6_48;
                    3154469534396949039L ^ var2_41;
                    v28 = 76;
                    if (var4_42 != null) ** GOTO lbl309
                    if (v27 != v28) ** GOTO lbl301
lbl296:
                    // 2 sources

                    v25 = new Random().nextInt(var5_43.listOfString_31.length);
lbl297:
                    // 2 sources

                    var0_12 = v25;
                    var1_40.append(var5_43.listOfString_31[var0_12]);
                    if (var4_42 == null) ** GOTO lbl778
lbl301:
                    // 2 sources

                    v27 = var6_48;
                    if (var4_42 != null) ** GOTO lbl320
                    147095778734129432L ^ var2_41;
                    v28 = 109;
lbl309:
                    // 2 sources

                    if (v27 == v28) ** GOTO lbl319
                    v29 = var6_48;
                    6961188568573573027L ^ var2_41;
                    v30 = 77;
                    if (var4_42 != null) ** GOTO lbl332
                    if (v29 != v30) ** GOTO lbl324
lbl319:
                    // 2 sources

                    v27 = new Random().nextInt(var5_43.listOfString_3.length);
lbl320:
                    // 2 sources

                    var0_13 = v27;
                    var1_40.append(var5_43.listOfString_3[var0_13]);
                    if (var4_42 == null) ** GOTO lbl778
lbl324:
                    // 2 sources

                    v29 = var6_48;
                    if (var4_42 != null) ** GOTO lbl343
                    5124505498353203165L ^ var2_41;
                    v30 = 110;
lbl332:
                    // 2 sources

                    if (v29 == v30) ** GOTO lbl342
                    v31 = var6_48;
                    3709704200766441981L ^ var2_41;
                    v32 = 78;
                    if (var4_42 != null) ** GOTO lbl355
                    if (v31 != v32) ** GOTO lbl347
lbl342:
                    // 2 sources

                    v29 = new Random().nextInt(var5_43.listOfString_9.length);
lbl343:
                    // 2 sources

                    var0_14 = v29;
                    var1_40.append(var5_43.listOfString_9[var0_14]);
                    if (var4_42 == null) ** GOTO lbl778
lbl347:
                    // 2 sources

                    v31 = var6_48;
                    if (var4_42 != null) ** GOTO lbl366
                    3433384240552159893L ^ var2_41;
                    v32 = 111;
lbl355:
                    // 2 sources

                    if (v31 == v32) ** GOTO lbl365
                    v33 = var6_48;
                    1216419227954622066L ^ var2_41;
                    v34 = 79;
                    if (var4_42 != null) ** GOTO lbl378
                    if (v33 != v34) ** GOTO lbl370
lbl365:
                    // 2 sources

                    v31 = new Random().nextInt(var5_43.listOfString_5.length);
lbl366:
                    // 2 sources

                    var0_15 = v31;
                    var1_40.append(var5_43.listOfString_5[var0_15]);
                    if (var4_42 == null) ** GOTO lbl778
lbl370:
                    // 2 sources

                    v33 = var6_48;
                    if (var4_42 != null) ** GOTO lbl389
                    5755142332660929747L ^ var2_41;
                    v34 = 112;
lbl378:
                    // 2 sources

                    if (v33 == v34) ** GOTO lbl388
                    v35 = var6_48;
                    8107654308502663352L ^ var2_41;
                    v36 = 80;
                    if (var4_42 != null) ** GOTO lbl401
                    if (v35 != v36) ** GOTO lbl393
lbl388:
                    // 2 sources

                    v33 = new Random().nextInt(var5_43.listOfString_23.length);
lbl389:
                    // 2 sources

                    var0_16 = v33;
                    var1_40.append(var5_43.listOfString_23[var0_16]);
                    if (var4_42 == null) ** GOTO lbl778
lbl393:
                    // 2 sources

                    v35 = var6_48;
                    if (var4_42 != null) ** GOTO lbl412
                    9150112565347273082L ^ var2_41;
                    v36 = 113;
lbl401:
                    // 2 sources

                    if (v35 == v36) ** GOTO lbl411
                    v37 = var6_48;
                    6957073341880426459L ^ var2_41;
                    v38 = 81;
                    if (var4_42 != null) ** GOTO lbl424
                    if (v37 != v38) ** GOTO lbl416
lbl411:
                    // 2 sources

                    v35 = new Random().nextInt(var5_43.listOfString_1.length);
lbl412:
                    // 2 sources

                    var0_17 = v35;
                    var1_40.append(var5_43.listOfString_1[var0_17]);
                    if (var4_42 == null) ** GOTO lbl778
lbl416:
                    // 2 sources

                    v37 = var6_48;
                    if (var4_42 != null) ** GOTO lbl435
                    7048369495873545244L ^ var2_41;
                    v38 = 114;
lbl424:
                    // 2 sources

                    if (v37 == v38) ** GOTO lbl434
                    v39 = var6_48;
                    5524335520505810833L ^ var2_41;
                    v40 = 82;
                    if (var4_42 != null) ** GOTO lbl447
                    if (v39 != v40) ** GOTO lbl439
lbl434:
                    // 2 sources

                    v37 = new Random().nextInt(var5_43.listOfString_13.length);
lbl435:
                    // 2 sources

                    var0_18 = v37;
                    var1_40.append(var5_43.listOfString_13[var0_18]);
                    if (var4_42 == null) ** GOTO lbl778
lbl439:
                    // 2 sources

                    v39 = var6_48;
                    if (var4_42 != null) ** GOTO lbl458
                    1166991129053836394L ^ var2_41;
                    v40 = 115;
lbl447:
                    // 2 sources

                    if (v39 == v40) ** GOTO lbl457
                    v41 = var6_48;
                    6179366468301978562L ^ var2_41;
                    v42 = 83;
                    if (var4_42 != null) ** GOTO lbl470
                    if (v41 != v42) ** GOTO lbl462
lbl457:
                    // 2 sources

                    v39 = new Random().nextInt(var5_43.listOfString_18.length);
lbl458:
                    // 2 sources

                    var0_19 = v39;
                    var1_40.append(var5_43.listOfString_18[var0_19]);
                    if (var4_42 == null) ** GOTO lbl778
lbl462:
                    // 2 sources

                    v41 = var6_48;
                    if (var4_42 != null) ** GOTO lbl481
                    1202793485235693427L ^ var2_41;
                    v42 = 116;
lbl470:
                    // 2 sources

                    if (v41 == v42) ** GOTO lbl480
                    v43 = var6_48;
                    7658845882131030066L ^ var2_41;
                    v44 = 84;
                    if (var4_42 != null) ** GOTO lbl493
                    if (v43 != v44) ** GOTO lbl485
lbl480:
                    // 2 sources

                    v41 = new Random().nextInt(var5_43.listOfString_22.length);
lbl481:
                    // 2 sources

                    var0_20 = v41;
                    var1_40.append(var5_43.listOfString_22[var0_20]);
                    if (var4_42 == null) ** GOTO lbl778
lbl485:
                    // 2 sources

                    v43 = var6_48;
                    if (var4_42 != null) ** GOTO lbl504
                    1305184920845429135L ^ var2_41;
                    v44 = 117;
lbl493:
                    // 2 sources

                    if (v43 == v44) ** GOTO lbl503
                    v45 = var6_48;
                    5881255663901201589L ^ var2_41;
                    v46 = 85;
                    if (var4_42 != null) ** GOTO lbl516
                    if (v45 != v46) ** GOTO lbl508
lbl503:
                    // 2 sources

                    v43 = new Random().nextInt(var5_43.listOfString_35.length);
lbl504:
                    // 2 sources

                    var0_21 = v43;
                    var1_40.append(var5_43.listOfString_35[var0_21]);
                    if (var4_42 == null) ** GOTO lbl778
lbl508:
                    // 2 sources

                    v45 = var6_48;
                    if (var4_42 != null) ** GOTO lbl527
                    7571433106442778999L ^ var2_41;
                    v46 = 118;
lbl516:
                    // 2 sources

                    if (v45 == v46) ** GOTO lbl526
                    v47 = var6_48;
                    5828997973883309761L ^ var2_41;
                    v48 = 86;
                    if (var4_42 != null) ** GOTO lbl539
                    if (v47 != v48) ** GOTO lbl531
lbl526:
                    // 2 sources

                    v45 = new Random().nextInt(var5_43.listOfString_25.length);
lbl527:
                    // 2 sources

                    var0_22 = v45;
                    var1_40.append(var5_43.listOfString_25[var0_22]);
                    if (var4_42 == null) ** GOTO lbl778
lbl531:
                    // 2 sources

                    v47 = var6_48;
                    if (var4_42 != null) ** GOTO lbl550
                    3900331446857563731L ^ var2_41;
                    v48 = 119;
lbl539:
                    // 2 sources

                    if (v47 == v48) ** GOTO lbl549
                    v49 = var6_48;
                    1593272958995663905L ^ var2_41;
                    v50 = 87;
                    if (var4_42 != null) ** GOTO lbl562
                    if (v49 != v50) ** GOTO lbl554
lbl549:
                    // 2 sources

                    v47 = new Random().nextInt(var5_43.listOfString_37.length);
lbl550:
                    // 2 sources

                    var0_23 = v47;
                    var1_40.append(var5_43.listOfString_37[var0_23]);
                    if (var4_42 == null) ** GOTO lbl778
lbl554:
                    // 2 sources

                    v49 = var6_48;
                    if (var4_42 != null) ** GOTO lbl573
                    7747974601019797458L ^ var2_41;
                    v50 = 120;
lbl562:
                    // 2 sources

                    if (v49 == v50) ** GOTO lbl572
                    v51 = var6_48;
                    3287962479319423619L ^ var2_41;
                    v52 = 88;
                    if (var4_42 != null) ** GOTO lbl585
                    if (v51 != v52) ** GOTO lbl577
lbl572:
                    // 2 sources

                    v49 = new Random().nextInt(var5_43.listOfString_24.length);
lbl573:
                    // 2 sources

                    var0_24 = v49;
                    var1_40.append(var5_43.listOfString_24[var0_24]);
                    if (var4_42 == null) ** GOTO lbl778
lbl577:
                    // 2 sources

                    v51 = var6_48;
                    if (var4_42 != null) ** GOTO lbl596
                    1563899493824271987L ^ var2_41;
                    v52 = 121;
lbl585:
                    // 2 sources

                    if (v51 == v52) ** GOTO lbl595
                    v53 = var6_48;
                    3905562455222921902L ^ var2_41;
                    v54 = 89;
                    if (var4_42 != null) ** GOTO lbl608
                    if (v53 != v54) ** GOTO lbl600
lbl595:
                    // 2 sources

                    v51 = new Random().nextInt(var5_43.listOfString_12.length);
lbl596:
                    // 2 sources

                    var0_25 = v51;
                    var1_40.append(var5_43.listOfString_12[var0_25]);
                    if (var4_42 == null) ** GOTO lbl778
lbl600:
                    // 2 sources

                    v53 = var6_48;
                    if (var4_42 != null) ** GOTO lbl619
                    2393090309931525673L ^ var2_41;
                    v54 = 122;
lbl608:
                    // 2 sources

                    if (v53 == v54) ** GOTO lbl618
                    v2 = var6_48;
                    412105558123347621L ^ var2_41;
                    v55 = 90;
                    if (var4_42 != null) ** GOTO lbl630
                    if (v2 != v55) ** GOTO lbl623
lbl618:
                    // 2 sources

                    v53 = new Random().nextInt(var5_43.listOfString_17.length);
lbl619:
                    // 2 sources

                    var0_26 = v53;
                    var1_40.append(var5_43.listOfString_17[var0_26]);
                    if (var4_42 == null) ** GOTO lbl778
lbl623:
                    // 2 sources

                    v2 = var6_48;
                    7141715983252383833L ^ var2_41;
                    v55 = 48;
lbl630:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl643
                    if (v2 != v55) ** GOTO lbl636
                    var0_27 = new Random().nextInt(var5_43.listOfString_10.length);
                    var1_40.append(var5_43.listOfString_10[var0_27]);
                    if (var4_42 == null) ** GOTO lbl778
lbl636:
                    // 2 sources

                    v2 = var6_48;
                    5867835085113875982L ^ var2_41;
                    v55 = 49;
lbl643:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl656
                    if (v2 != v55) ** GOTO lbl649
                    var0_28 = new Random().nextInt(var5_43.listOfString_11.length);
                    var1_40.append(var5_43.listOfString_11[var0_28]);
                    if (var4_42 == null) ** GOTO lbl778
lbl649:
                    // 2 sources

                    v2 = var6_48;
                    8502980061884555959L ^ var2_41;
                    v55 = 50;
lbl656:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl669
                    if (v2 != v55) ** GOTO lbl662
                    var0_29 = new Random().nextInt(var5_43.listOfString_16.length);
                    var1_40.append(var5_43.listOfString_16[var0_29]);
                    if (var4_42 == null) ** GOTO lbl778
lbl662:
                    // 2 sources

                    v2 = var6_48;
                    1361843954079195609L ^ var2_41;
                    v55 = 51;
lbl669:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl682
                    if (v2 != v55) ** GOTO lbl675
                    var0_30 = new Random().nextInt(var5_43.listOfString_30.length);
                    var1_40.append(var5_43.listOfString_30[var0_30]);
                    if (var4_42 == null) ** GOTO lbl778
lbl675:
                    // 2 sources

                    v2 = var6_48;
                    6176899574119713798L ^ var2_41;
                    v55 = 52;
lbl682:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl695
                    if (v2 != v55) ** GOTO lbl688
                    var0_31 = new Random().nextInt(var5_43.listOfString_36.length);
                    var1_40.append(var5_43.listOfString_36[var0_31]);
                    if (var4_42 == null) ** GOTO lbl778
lbl688:
                    // 2 sources

                    v2 = var6_48;
                    4694455392274999916L ^ var2_41;
                    v55 = 53;
lbl695:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl708
                    if (v2 != v55) ** GOTO lbl701
                    var0_32 = new Random().nextInt(var5_43.listOfString_27.length);
                    var1_40.append(var5_43.listOfString_27[var0_32]);
                    if (var4_42 == null) ** GOTO lbl778
lbl701:
                    // 2 sources

                    v2 = var6_48;
                    972556481559837753L ^ var2_41;
                    v55 = 54;
lbl708:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl721
                    if (v2 != v55) ** GOTO lbl714
                    var0_33 = new Random().nextInt(var5_43.listOfString_14.length);
                    var1_40.append(var5_43.listOfString_14[var0_33]);
                    if (var4_42 == null) ** GOTO lbl778
lbl714:
                    // 2 sources

                    v2 = var6_48;
                    7875059925000021578L ^ var2_41;
                    v55 = 55;
lbl721:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl734
                    if (v2 != v55) ** GOTO lbl727
                    var0_34 = new Random().nextInt(var5_43.listOfString_26.length);
                    var1_40.append(var5_43.listOfString_26[var0_34]);
                    if (var4_42 == null) ** GOTO lbl778
lbl727:
                    // 2 sources

                    v2 = var6_48;
                    2161914707949439302L ^ var2_41;
                    v55 = 56;
lbl734:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl747
                    if (v2 != v55) ** GOTO lbl740
                    var0_35 = new Random().nextInt(var5_43.listOfString_2.length);
                    var1_40.append(var5_43.listOfString_2[var0_35]);
                    if (var4_42 == null) ** GOTO lbl778
lbl740:
                    // 2 sources

                    v2 = var6_48;
                    7392254535138649204L ^ var2_41;
                    v55 = 57;
lbl747:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl760
                    if (v2 != v55) ** GOTO lbl753
                    var0_36 = new Random().nextInt(var5_43.listOfString_28.length);
                    var1_40.append(var5_43.listOfString_28[var0_36]);
                    if (var4_42 == null) ** GOTO lbl778
lbl753:
                    // 2 sources

                    v2 = var6_48;
                    5379158190063175141L ^ var2_41;
                    v55 = 32;
lbl760:
                    // 2 sources

                    if (var4_42 != null) ** GOTO lbl774
                    if (v2 != v55) ** GOTO lbl766
                    var0_37 = new Random().nextInt(var5_43.listOfString.length);
                    var1_40.append(var5_43.listOfString[var0_37]);
                    if (var4_42 == null) ** GOTO lbl778
lbl766:
                    // 2 sources

                    v2 = var6_48;
                    if (var4_42 != null) continue;
                    1484711547609271449L ^ var2_41;
                    v55 = 33;
lbl774:
                    // 2 sources

                    if (v2 == v55) {
                        var0_38 = new Random().nextInt(var5_43.listOfString_8.length);
                        var1_40.append(var5_43.listOfString_8[var0_38]);
                    }
lbl778:
                    // 40 sources

                    v2 = ++var7_45;
                }
                v3 = var1_40.toString();
                break;
            }
            case 1: {
                var1_40 = new StringBuilder();
                var7_46 = var8_44.toCharArray();
                var6_49 = var7_46.length;
                v56 = var0_39 = 5 >> 3;
                while (v56 < var6_49) {
                    v57 = var7_46[var0_39];
                    7165153933212474490L ^ var2_41;
                    v58 = 33;
                    if (var4_42 != null) ** GOTO lbl807
                    if (v57 < v58) ** GOTO lbl821
                    v57 = var9_51;
                    if (var4_42 != null) ** GOTO lbl812
                    2643961837505126051L ^ var2_41;
                    v58 = 128;
lbl807:
                    // 2 sources

                    if (v57 > v58) ** GOTO lbl821
                    1262075165263706946L ^ var2_41;
                    v57 = (int)"(){}[]|".contains(Character.toString((char)var9_51));
lbl812:
                    // 2 sources

                    if (v57 != 0) ** GOTO lbl821
                    8341086204583245249L ^ var2_41;
                    var1_40.append(new String(Character.toChars(var9_51 + 65248)));
                    if (var4_42 == null) ** GOTO lbl823
lbl821:
                    // 4 sources

                    var1_40.append((char)var9_51);
lbl823:
                    // 2 sources

                    v56 = ++var0_39;
                }
                v3 = var1_40.toString();
                break;
            }
            case 2: {
                v59 = var8_44;
lbl829:
                // 2 sources

                while (true) {
                    var1_40 = v59;
                    var7_47 = v59.toCharArray();
                    v60 = var6_50 = 2 & 5;
                    while (v60 < var1_40.length()) {
                        v61 = var6_50;
                        v62 = Character.isUpperCase(var7_47[v61]);
                        if (var4_42 != null) ** GOTO lbl843
                        if (v62 != 0) {
                            v63 = Character.toLowerCase(var7_47[var6_50]);
                        } else {
                            v62 = var6_50;
lbl843:
                            // 2 sources

                            v63 = Character.toUpperCase(var7_47[v62]);
                        }
                        var7_47[v61] = v63;
                        v60 = var6_50 += 2;
                    }
                    v3 = new String(var7_47);
                    break block0;
                    break;
                }
            }
            case 5: {
                v3 = var8_44.replace("o", "0").replace("l", "1").replace("a", "4").replace("e", "3").replace("i", "!").replace("s", "$");
                break;
            }
            case 6: {
                v3 = new StringBuilder(var8_44).reverse().toString();
                break;
            }
            case 3: {
                v3 = var8_44.replace("a", "\u2801").replace("b", "\u2803").replace("c", "\u2809").replace("d", "\u2819").replace("e", "\u2811").replace("f", "\u280b").replace("g", "\u281b").replace("h", "\u2813").replace("i", "\u280a").replace("j", "\u281a").replace("k", "\u2805").replace("l", "\u2807").replace("m", "\u280d").replace("n", "\u281d").replace("o", "\u2815").replace("p", "\u280f").replace("q", "\u281f").replace("r", "\u2817").replace("s", "\u280e").replace("t", "\u281e").replace("u", "\u2825").replace("v", "\u2827").replace("w", "\u283a").replace("x", "\u282d").replace("y", "\u283d").replace("z", "\u2835");
                break;
            }
            case 4: {
                3647696191544458039L ^ var2_41;
                5626269022922165816L ^ var2_41;
                5316920856340643311L ^ var2_41;
                3059166118689086266L ^ var2_41;
                2881714453309374460L ^ var2_41;
                3369812117340253859L ^ var2_41;
                5312377966940288336L ^ var2_41;
                1017978531982735591L ^ var2_41;
                4799760069894216677L ^ var2_41;
                7842694544924178418L ^ var2_41;
                4474735076144831444L ^ var2_41;
                8628293465177036084L ^ var2_41;
                5918387794660199375L ^ var2_41;
                1257279926368600129L ^ var2_41;
                8405849311742895941L ^ var2_41;
                5014577178807253146L ^ var2_41;
                8165860748163443547L ^ var2_41;
                5777801930272208671L ^ var2_41;
                6103742963460981745L ^ var2_41;
                7991266747471145534L ^ var2_41;
                9161969324259255385L ^ var2_41;
                8208655111979390154L ^ var2_41;
                8809398746262236737L ^ var2_41;
                5367367437258245996L ^ var2_41;
                v3 = var8_44.replace("a", ".-").replace("b", "-...").replace("c", "-.-.").replace("d", "-..").replace("e", ".").replace("d", "-..").replace("g", "--.").replace("h", "....").replace("i", "..").replace("j", ".---").replace("k", "-.-").replace("l", ".-..").replace("m", "--").replace("n", "-.").replace("o", "---").replace("p", ".--.").replace("q", "--.-").replace("r", ".-.").replace("s", "...").replace("t", "-").replace("u", "..-").replace("v", "...-").replace("w", ".--").replace("x", "-..-").replace("y", "-.--").replace("z", "--..");
                break;
            }
            case 7: {
                v3 = var5_43.calcString_337(var8_44);
                if (var4_42 == null) break;
                ** continue;
            }
            case 8: {
                4823036220924196612L ^ var2_41;
                4646627374672278843L ^ var2_41;
                3806455719088646328L ^ var2_41;
                7073086274284569982L ^ var2_41;
                6804994662970090925L ^ var2_41;
                8088626215627464463L ^ var2_41;
                5521137132755729782L ^ var2_41;
                3120989717916658399L ^ var2_41;
                2661448568672954968L ^ var2_41;
                v3 = var8_44.toLowerCase().replace("l", "w").replace("r", "w").replace("ve", "v").replace("is", "ish").replace("ove", "uv").replace("tha", "da").replace("the ", "da ") + "~";
            }
        }
        var1_40.setMessage((String)v3);
    }

    public BigIntegerUtil2() {
        long l = longValue ^ 0x7F3D580F2AEAL;
        long cfr_ignored_0 = 0x58FE8A5366F4C8C3L ^ l;
        long cfr_ignored_1 = 0x6A3C6F7F350F5D8AL ^ l;
        super("FancyChat", "Makes your text look gamer", ModuleCategory.CHAT);
        BigIntegerUtil2 bigIntegerUtil2 = this;
        long cfr_ignored_2 = 0x6554C39218D5ADECL ^ l;
        this.enumSetting = new EnumSetting<FancyChatMode>("Mode", FancyChatMode.NHACK);
        String[] stringArray = new String[3];
        stringArray[5 >> 3] = "\u2081";
        stringArray[4 ^ 5] = "\u2780";
        stringArray[2] = "\uff11";
        this.listOfString_11 = stringArray;
        String[] stringArray2 = new String[3];
        stringArray2[2 & 5] = "\u2082";
        stringArray2[3 >> 1] = "\u2781";
        stringArray2[2] = "\uff12";
        this.listOfString_16 = stringArray2;
        String[] stringArray3 = new String[3];
        stringArray3[2 & 5] = "\u2083";
        stringArray3[3 >> 1] = "\u2782";
        stringArray3[2] = "\uff13";
        this.listOfString_30 = stringArray3;
        String[] stringArray4 = new String[3];
        stringArray4[3 >> 2] = "\u2084";
        stringArray4[2 ^ 3] = "\u2783";
        stringArray4[2] = "\uff14";
        this.listOfString_36 = stringArray4;
        String[] stringArray5 = new String[3];
        stringArray5[3 & 4] = "\u2085";
        stringArray5[4 ^ 5] = "\u2784";
        stringArray5[2] = "\uff15";
        this.listOfString_27 = stringArray5;
        String string = PlayerInfoUtil.getString_4();
        String[] stringArray6 = new String[3];
        stringArray6[5 >> 3] = "\u2086";
        stringArray6[3 & 5] = "\u2785";
        stringArray6[2] = "\uff16";
        this.listOfString_14 = stringArray6;
        String[] stringArray7 = new String[3];
        stringArray7[3 ^ 3] = "\u2087";
        stringArray7[3 & 5] = "\u2786";
        stringArray7[2] = "\uff17";
        this.listOfString_26 = stringArray7;
        String[] stringArray8 = new String[3];
        stringArray8[3 & 4] = "\u2088";
        stringArray8[3 >> 1] = "\u2787";
        stringArray8[2] = "\uff18";
        this.listOfString_2 = stringArray8;
        String[] stringArray9 = new String[3];
        stringArray9[3 >> 2] = "\u2089";
        stringArray9[3 >> 1] = "\u2788";
        stringArray9[2] = "\uff19";
        this.listOfString_28 = stringArray9;
        String[] stringArray10 = new String[4];
        stringArray10[5 >> 3] = "\u2080";
        stringArray10[2 ^ 3] = "\u2070";
        stringArray10[2] = "\u24ea";
        stringArray10[3] = "\uff10";
        this.listOfString_10 = stringArray10;
        String[] stringArray11 = new String[2 ^ 3];
        stringArray11[3 >> 2] = "\uff01";
        this.listOfString_8 = stringArray11;
        String[] stringArray12 = new String[5];
        stringArray12[5 >> 3] = "\u224b";
        stringArray12[3 & 5] = "\u2591";
        stringArray12[2] = "\u2665";
        stringArray12[3] = "\u2022";
        stringArray12[4] = "\u2500";
        this.listOfString = stringArray12;
        long cfr_ignored_3 = 0x1D36A137DF41D217L ^ l;
        String[] stringArray13 = new String[6];
        stringArray13[3 >> 2] = "\u249c";
        stringArray13[5 >> 2] = "\u249c";
        stringArray13[2] = "\u24d0";
        stringArray13[3] = "\uff41";
        stringArray13[4] = "\u24d0";
        stringArray13[5] = "\uff41";
        this.listOfString_21 = stringArray13;
        long cfr_ignored_4 = 0x761B932F8DDCA2DDL ^ l;
        String[] stringArray14 = new String[6];
        stringArray14[3 & 4] = "\u249d";
        stringArray14[3 >> 1] = "\u24d1";
        stringArray14[2] = "\uff42";
        stringArray14[3] = "\u249d";
        stringArray14[4] = "\u24d1";
        stringArray14[5] = "\uff42";
        this.listOfString_19 = stringArray14;
        String[] stringArray15 = new String[3];
        stringArray15[3 & 4] = "\u249e";
        stringArray15[3 & 5] = "\u24d2";
        stringArray15[2] = "\uff43";
        this.listOfString_7 = stringArray15;
        String[] stringArray16 = new String[3];
        stringArray16[5 >> 3] = "\u249f";
        stringArray16[2 ^ 3] = "\u24d3";
        stringArray16[2] = "\uff44";
        this.listOfString_33 = stringArray16;
        String[] stringArray17 = new String[3];
        stringArray17[2 & 5] = "\u24d4";
        stringArray17[2 ^ 3] = "\u24a0";
        stringArray17[2] = "\uff45";
        this.listOfString_29 = stringArray17;
        String[] stringArray18 = new String[3];
        stringArray18[3 >> 2] = "\uff46";
        stringArray18[3 >> 1] = "\u24d5";
        stringArray18[2] = "\u24a1";
        this.listOfString_34 = stringArray18;
        String[] stringArray19 = new String[3];
        stringArray19[5 >> 3] = "\u24a2";
        stringArray19[5 >> 2] = "\u24d6";
        stringArray19[2] = "\uff47";
        this.listOfString_20 = stringArray19;
        String[] stringArray20 = new String[3];
        stringArray20[5 >> 3] = "\u24d7";
        stringArray20[2 ^ 3] = "\u24a3";
        stringArray20[2] = "\uff48";
        this.listOfString_6 = stringArray20;
        String[] stringArray21 = new String[3];
        stringArray21[5 >> 3] = "\uff49";
        stringArray21[2 ^ 3] = "\u24d8";
        stringArray21[2] = "\u24a4";
        this.listOfString_32 = stringArray21;
        String[] stringArray22 = new String[3];
        stringArray22[3 ^ 3] = "\u24d9";
        stringArray22[3 & 5] = "\u24a5";
        stringArray22[2] = "\uff4a";
        this.listOfString_15 = stringArray22;
        String[] stringArray23 = new String[3];
        stringArray23[3 >> 2] = "\uff4b";
        stringArray23[4 ^ 5] = "\u24a6";
        stringArray23[2] = "\uff4b";
        this.listOfString_4 = stringArray23;
        String[] stringArray24 = new String[3];
        stringArray24[3 ^ 3] = "\uff4c";
        stringArray24[3 & 5] = "\u24a7";
        stringArray24[2] = "\u24db";
        this.listOfString_31 = stringArray24;
        String[] stringArray25 = new String[3];
        stringArray25[3 & 4] = "\u24dc";
        stringArray25[3 >> 1] = "\u24a8";
        stringArray25[2] = "\uff4d";
        this.listOfString_3 = stringArray25;
        String[] stringArray26 = new String[3];
        stringArray26[2 & 5] = "\uff4e";
        stringArray26[3 >> 1] = "\u24a9";
        stringArray26[2] = "\u24dd";
        this.listOfString_9 = stringArray26;
        String[] stringArray27 = new String[3];
        stringArray27[2 & 5] = "\u24aa";
        stringArray27[3 >> 1] = "\u24de";
        stringArray27[2] = "\uff4f";
        this.listOfString_5 = stringArray27;
        String[] stringArray28 = new String[3];
        stringArray28[3 >> 2] = "\u24df";
        stringArray28[3 & 5] = "\u24ab";
        stringArray28[2] = "\uff50";
        this.listOfString_23 = stringArray28;
        String[] stringArray29 = new String[3];
        stringArray29[3 & 4] = "\u24ac";
        stringArray29[2 ^ 3] = "\u24e0";
        stringArray29[2] = "\uff51";
        this.listOfString_1 = stringArray29;
        String[] stringArray30 = new String[3];
        stringArray30[3 >> 2] = "\u24ad";
        stringArray30[3 & 5] = "\u24e1";
        stringArray30[2] = "\uff52";
        this.listOfString_13 = stringArray30;
        String[] stringArray31 = new String[3];
        stringArray31[2 & 5] = "\uff53";
        stringArray31[2 ^ 3] = "\u24ae";
        stringArray31[2] = "\u24e2";
        this.listOfString_18 = stringArray31;
        String[] stringArray32 = new String[3];
        stringArray32[3 & 4] = "\u24e3";
        stringArray32[2 ^ 3] = "\u24af";
        stringArray32[2] = "\uff54";
        this.listOfString_22 = stringArray32;
        String[] stringArray33 = new String[3];
        stringArray33[0] = "\u24b0";
        stringArray33[1] = "\u24e4";
        stringArray33[2] = "\uff55";
        this.listOfString_35 = stringArray33;
        String[] stringArray34 = new String[3];
        stringArray34[0] = "\uff56";
        stringArray34[1] = "\u24b1";
        stringArray34[2] = "\u24e5";
        this.listOfString_25 = stringArray34;
        String[] stringArray35 = new String[3];
        stringArray35[0] = "\u24e6";
        stringArray35[1] = "\u24b2";
        stringArray35[2] = "\uff57";
        this.listOfString_37 = stringArray35;
        String[] stringArray36 = new String[3];
        stringArray36[0] = "\uff58";
        stringArray36[1] = "\u24b3";
        stringArray36[2] = "\u24e7";
        this.listOfString_24 = stringArray36;
        String[] stringArray37 = new String[3];
        stringArray37[0] = "\u24e8";
        stringArray37[1] = "\u24b4";
        stringArray37[2] = "\uff59";
        this.listOfString_12 = stringArray37;
        String[] stringArray38 = new String[3];
        stringArray38[0] = "\uff5a";
        stringArray38[1] = "\u24b5";
        stringArray38[2] = "\u24e9";
        this.listOfString_17 = stringArray38;
        Setting[] settingArray = new Setting[1];
        settingArray[0] = this.enumSetting;
        this.registerSettings(settingArray);
        if (string != null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
    }

    @Override
    public String getMetadata() {
        long l = longValue ^ 0x17B027BD56FEL;
        return this.enumSetting.getDisplayValue();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        BigIntegerUtil2.longValue = VectorUtil.calcUtil3_2(7945819067823271801L, -4887203187632316138L, MethodHandles.lookup().lookupClass()).calcLong_10(66518763273894L);
                        BigIntegerUtil2.listOfObject = new Object[150];
                        BigIntegerUtil2.listOfString_40 = new String[150];
                        BigIntegerUtil2.doVoid_467();
                        BigIntegerUtil2.map = new HashMap<K, V>(13);
                        var11 = BigIntegerUtil2.longValue ^ 138997932681899L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[39];
                        var18_4 = 0;
                        var17_5 = "|\u00ad\u00c3s{k\u00da\f\u00dd\u00a4\\\b\u0002\u00dd\u00ee\u0085\u0010'\u00d9f\u00b4\u00a7n!\u0093\u0012\u00f8\u00e6\r;\u00a5p\u0099\u0010r\u00fdtY\u008a\u008a\u009aR \u008e`\u00ab\u00840\u00e4\u0016\u0010\u0080.N\u00cb\u00d0\r\u00c9\u00bb\u00c7j\u00b1\u008e\u00ae\u009a\u00f6R\u0010\u009f\u00cc\u009ac\u00b0\u00cc\u0081p7\u00ca\u00fab\u001bfVv\u0010\u008a\u00f3\u00bd\u00f2MAM\u00b3y\u009d\u009d\u0094\u00d3A\u00a4I\u0010\u0004}\u00f2\u00c2]\u00b3-\u0013\u00e7\u00c4%&r\u00d3!\u0097\u0010Z\u000e\u000e&c/4\u0013b\u00b6&\u0003\u0090a\u0093\r\u0010q\u0088T\u0002\u00d5\u0017PBc\u009eX\u0014|\u00b1\u009d\u008f\u0010\u00fcI\u009e\u00de\u00cd\u00f4\u00f1\u00de\u00f2\u0011\u0085\u00e5\u0097\u0011\u00d3\u00f6\u0010\u001d\u00a9\u00ee\u00e1\u00012,q$\u00feb\u00af\u00b6\u00a4\u00f3\u0093\u0010\u0002P\u008b\u00acW\u00f2g\u001b\u00c0\u00f3SD7\u0081:\u00a2\u00105w\u00a5gC\u0092\u0088=WJ\fZ,eu-\u0010\u00d0\u00ad\u0011\u007f\u00e3\u0013\u0002\u00c3\b\u0007\u00b5\u001e\u00d5\u00e8\u00ff\u009a@o+\u000f\u008f|%\u0015O+\u008a\f\u00b8\u00a7\u001f\u00e8)\u0099m\u00a2\u0088\u008d\u00ec|\u009b\u000f\u00e8\u00eb\u00cb>\u00d7\u001f\u00d4v\u00d5.\u0018\f\u00e8\u008f\u00f3v\u00e0VF\u00a2T\u00d6\u00a5?:\u0010_\u008eK\u009e\u00ce\u00a5\u00b7K\u00e4\u0090x.\u009a\u0010>\u00d5\u008cgmt\r\u00ea\u00c0\u00fa\u0082j\u00d0*\u00bb\u00ef\u0010\\\u007fu%\u00e6\u00194\u00d8\u0007\u00cd^\u00a9J\u00c1\u0000\u0087\u0010\u00b7\u00bc$\u00d6X\u00c1\"\u0088\u001e\u00cax\u00a3\u00dam\u009d\u0084\u0010'nv\u00e3'Ad\u00be\u0089\"\u00fb]\u00f5A\u00e5\u0012\u0010\u00e2y#\u00f8\u00e3 \u00a6\u0014\u009a8\u00d6\u00ac\u0090\u00f9\u001c\u00a0\u0010E'\u00f1\u00f6\u00e5mx&\u00d0X\u0014\u00e58\u00a4\u0017q\u0018,\u008f[iN\f\u00a1\u00c7\u0002\u00b4\u00cb\u00b9vs\u001e\u00e7W\u00de@\u00c3\u00e4%K\u00f7\u0010f\u00da\u00e9yK/\u00e4}\\\u00bc\u0006\u0001\u00ee\u00a4\u00e0\u00f8\u0010\u00823\u00db\u00b5*\u00ad\u0019\u00de\u00eb\u00fc_a\u00b5\u00bb\u00b6\u00ad\u0010\u000e\u00dc#Qh\u00d1\u0017\u000f\u00e0\u009c.=\u008e!p\u0006\u0010\u001drwi\u00b4\"\u00c0\u00f8\u00fe9?\u0080\u00de\u00b09V\u0010\u00b1\f\u00fd\u00b5\u00d2\u00d5\u001d8@\u00a2\u001a\u00ce=q\u00ab\u00f6\u0010@#\u00d3\u0088@I]\u0090\u0085\u00c2\u0094] \u00a7q4\u0010\u00fe\u00f6\u00a5\u00150\u00b3g\u00c0\u00a3\u0093\u00cd\u00df\u00c8\u00b1B \u00103Z\u0097\u00f9\u0094\u001a\u00f6eE\u00dds\u0090\u00e3\u00b7\u00b2\u009e\u0010\u009c\u008b\u00fb\u0007\u00d9\u00a3\u00f6\n\u00b9\u00eb}\u00d6bJm{\u0010\u00f1\u00ccw\u00e2\u00c2\\J2\n\u008c#\u00e6~R\u00b8\u0085\u0010\u00b7SpKS\u009d\u00a4D\u00e8\u0088\u008e\u00fd\u00e4\\\u0018\u0004\u0010\u00fc'\u00a0\u0007\u0002\u00b1\u00c0|\tq\u00aaZ\u009bn\u00a3\u008e\u0010\u008e\u00e6x\"\u00b8\u00ca\u00e3U]5w\u0018^\u0086\u00c6 \u0010qt\u009c\u00b9U\u00c1+<i|\b\u0004\u0080\u00fc_\f8I\u0016\u00a8f`\u0010\u0004\u000b\u00dd\u0087f\u00f3\u00be\u00a7\u00db\u0095\u00cbT{\u0094K\u0098\u0081\u00cf5]j\u00d9\u0019\u00a0\u00c7\u00ec\u00bdo\u00b7@\u00a2N\u00e7\u00ac\u00b3\u00d2\u0090\u00a8\u00ce\u0016\u001f\u00a9\u00b4\u00fe\u0004\u001b\u008d\u0093q\u0089";
                        var19_6 = "|\u00ad\u00c3s{k\u00da\f\u00dd\u00a4\\\b\u0002\u00dd\u00ee\u0085\u0010'\u00d9f\u00b4\u00a7n!\u0093\u0012\u00f8\u00e6\r;\u00a5p\u0099\u0010r\u00fdtY\u008a\u008a\u009aR \u008e`\u00ab\u00840\u00e4\u0016\u0010\u0080.N\u00cb\u00d0\r\u00c9\u00bb\u00c7j\u00b1\u008e\u00ae\u009a\u00f6R\u0010\u009f\u00cc\u009ac\u00b0\u00cc\u0081p7\u00ca\u00fab\u001bfVv\u0010\u008a\u00f3\u00bd\u00f2MAM\u00b3y\u009d\u009d\u0094\u00d3A\u00a4I\u0010\u0004}\u00f2\u00c2]\u00b3-\u0013\u00e7\u00c4%&r\u00d3!\u0097\u0010Z\u000e\u000e&c/4\u0013b\u00b6&\u0003\u0090a\u0093\r\u0010q\u0088T\u0002\u00d5\u0017PBc\u009eX\u0014|\u00b1\u009d\u008f\u0010\u00fcI\u009e\u00de\u00cd\u00f4\u00f1\u00de\u00f2\u0011\u0085\u00e5\u0097\u0011\u00d3\u00f6\u0010\u001d\u00a9\u00ee\u00e1\u00012,q$\u00feb\u00af\u00b6\u00a4\u00f3\u0093\u0010\u0002P\u008b\u00acW\u00f2g\u001b\u00c0\u00f3SD7\u0081:\u00a2\u00105w\u00a5gC\u0092\u0088=WJ\fZ,eu-\u0010\u00d0\u00ad\u0011\u007f\u00e3\u0013\u0002\u00c3\b\u0007\u00b5\u001e\u00d5\u00e8\u00ff\u009a@o+\u000f\u008f|%\u0015O+\u008a\f\u00b8\u00a7\u001f\u00e8)\u0099m\u00a2\u0088\u008d\u00ec|\u009b\u000f\u00e8\u00eb\u00cb>\u00d7\u001f\u00d4v\u00d5.\u0018\f\u00e8\u008f\u00f3v\u00e0VF\u00a2T\u00d6\u00a5?:\u0010_\u008eK\u009e\u00ce\u00a5\u00b7K\u00e4\u0090x.\u009a\u0010>\u00d5\u008cgmt\r\u00ea\u00c0\u00fa\u0082j\u00d0*\u00bb\u00ef\u0010\\\u007fu%\u00e6\u00194\u00d8\u0007\u00cd^\u00a9J\u00c1\u0000\u0087\u0010\u00b7\u00bc$\u00d6X\u00c1\"\u0088\u001e\u00cax\u00a3\u00dam\u009d\u0084\u0010'nv\u00e3'Ad\u00be\u0089\"\u00fb]\u00f5A\u00e5\u0012\u0010\u00e2y#\u00f8\u00e3 \u00a6\u0014\u009a8\u00d6\u00ac\u0090\u00f9\u001c\u00a0\u0010E'\u00f1\u00f6\u00e5mx&\u00d0X\u0014\u00e58\u00a4\u0017q\u0018,\u008f[iN\f\u00a1\u00c7\u0002\u00b4\u00cb\u00b9vs\u001e\u00e7W\u00de@\u00c3\u00e4%K\u00f7\u0010f\u00da\u00e9yK/\u00e4}\\\u00bc\u0006\u0001\u00ee\u00a4\u00e0\u00f8\u0010\u00823\u00db\u00b5*\u00ad\u0019\u00de\u00eb\u00fc_a\u00b5\u00bb\u00b6\u00ad\u0010\u000e\u00dc#Qh\u00d1\u0017\u000f\u00e0\u009c.=\u008e!p\u0006\u0010\u001drwi\u00b4\"\u00c0\u00f8\u00fe9?\u0080\u00de\u00b09V\u0010\u00b1\f\u00fd\u00b5\u00d2\u00d5\u001d8@\u00a2\u001a\u00ce=q\u00ab\u00f6\u0010@#\u00d3\u0088@I]\u0090\u0085\u00c2\u0094] \u00a7q4\u0010\u00fe\u00f6\u00a5\u00150\u00b3g\u00c0\u00a3\u0093\u00cd\u00df\u00c8\u00b1B \u00103Z\u0097\u00f9\u0094\u001a\u00f6eE\u00dds\u0090\u00e3\u00b7\u00b2\u009e\u0010\u009c\u008b\u00fb\u0007\u00d9\u00a3\u00f6\n\u00b9\u00eb}\u00d6bJm{\u0010\u00f1\u00ccw\u00e2\u00c2\\J2\n\u008c#\u00e6~R\u00b8\u0085\u0010\u00b7SpKS\u009d\u00a4D\u00e8\u0088\u008e\u00fd\u00e4\\\u0018\u0004\u0010\u00fc'\u00a0\u0007\u0002\u00b1\u00c0|\tq\u00aaZ\u009bn\u00a3\u008e\u0010\u008e\u00e6x\"\u00b8\u00ca\u00e3U]5w\u0018^\u0086\u00c6 \u0010qt\u009c\u00b9U\u00c1+<i|\b\u0004\u0080\u00fc_\f8I\u0016\u00a8f`\u0010\u0004\u000b\u00dd\u0087f\u00f3\u00be\u00a7\u00db\u0095\u00cbT{\u0094K\u0098\u0081\u00cf5]j\u00d9\u0019\u00a0\u00c7\u00ec\u00bdo\u00b7@\u00a2N\u00e7\u00ac\u00b3\u00d2\u0090\u00a8\u00ce\u0016\u001f\u00a9\u00b4\u00fe\u0004\u001b\u008d\u0093q\u0089".length();
                        var16_7 = 16;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = BigIntegerUtil2.calcString_338(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            var17_5 = "J\u00bb:\u0083\u00f6\u00ae\u00e2i\u00a0\u0096g\u00be\u00ad\u00ecOQ\u00108\u0018\u00e7kG\u00cfl-\u00d7Bd\u00ae\u00e0\u0099\u00a9 ";
                            var19_6 = "J\u00bb:\u0083\u00f6\u00ae\u00e2i\u00a0\u0096g\u00be\u00ad\u00ecOQ\u00108\u0018\u00e7kG\u00cfl-\u00d7Bd\u00ae\u00e0\u0099\u00a9 ".length();
                            var16_7 = 16;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = BigIntegerUtil2.calcString_338(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                BigIntegerUtil2.listOfString_38 = var20_3;
                BigIntegerUtil2.listOfString_39 = new String[39];
                BigIntegerUtil2.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[71];
                var3_13 = 0;
                var4_14 = "\u00e0\u00fe:p\u00e9r\u001ez\u00a7E8\u000b\u008f\u00e1t\u00fb\u00bd\u00d3H\u00ae\u0080\u0091_y\u0017\u0081\u00e5a,yw\u00f5\u0089\u0017\u00feX\u00f8\u00aat\u0087\u0086\u0019A\u001c\u0017\u00bf\u00c9\u00efz\u00b1\u0019-H\u00e3\u0086S\u00a0\u00b1Y&\u0084\u0004*\u00c0;]\u0085SH2\u00ad\u00bdly[\u00cdj\u00024\u00df\u00ffj\u0002\u00f3\u00dbQOfV j\u00eb\u00843\u00c71&\u00fd!`\u00e8O\u00ae\u0010\u00ceC\u00ad\u00b2\u0013\u00b0\u000f\u0013\u00fb(7\u00f0Y\u008f\u0001\u001a\u00be1\u00c5\n\u00be\u0081O\u009f\u009b\u0000\u0017\u00ff\u0013\u00da<\u00c6\fL\u001c\u00c9\u000e\u00e9\u00cey\f\u009a\u00a1\u00db\u00a4\u00b0C\u0002L\u00e1\u00b9\u00d6\u001c\u0005\u0014\u00aax\u00e5bY\u0089\u0005\u00db\u0013L\u00a9\u00b5t\u00e5\u00da\u00f8\u001cM\u001a\u0085\u00df!c\u00d4J0\u001d8{\u00ea\u00b5\u00b2/\u00df\u00e6\u00b9\u0088\u00f5\u0084d\u00be\u0089\u00a3W\u00e9Y\u0088\u00c5\u0091s\u00bc\u00aaW!\u001f\u001d\u00a9\u00f4\\\u0006R\u00f5\u00bcD\u00cc\u00e2\u00b5\u00e6\u00d0\u008c\u008et\n\u0092\u009a\u00ae\u0094Y\u00b7\u0097|\u0098^\u00a9%\u00ab(\u0004\u00f5P\u00ea\u00bdx_\u00caN\u00af\u00b4\u00d4\u0007\u00b01b\u00a5\u00bd\u0004\u00fe\\\u00a7\u00c4M\u0099f6<L$\u0003Z\u00efD\u00906\u00b9\u0007\u0091\u00c3:]\u00e2k?\u0088\u00cd\u00d9\u0091{TqS\"\u00b8ie\u00a0\u00ae\u000e:7\u0084\u0014y\u00f1i\u00dcY\u001dCO\u00b3\u00b3>\u0096\u00f8\u00984\u00cels\u00fb\n\tc\u00d5\u00bcE\u0007\u0084hD}k\"q\u0005@\u00c8*\u00e8\u0087)Ab_K\u00d5#\u0086t\u00c5M\n\u00d5\"\u00a6^\u00d9&\u0081*s]\u00dc\u0086\u00dc\u00a2+\u00c1\u00f3\u0012\u00f2\u009f|6\u00e4\u00f6]]kQ|\u00a7\u0001nf\u0082.\u001eF\u008c\u00e8\u00108\u0095\u00b1\u00a1\u007f#kxu\u0081\u00fa\u00d3\u00deW7\u00a8\u00c3\u00cd\u00caY'!\u00aa\u00b2[:&\u00ad<\u00d4b\u00f3\u001c(\u0091\u00eb\u0083L\u00d4\u00d5\u00b02\u00b9\u00bc\u0084\u00e4+E\u0094\u00d8\u0094\u0003\u00df%\u00ef\u001d!\u009d\u00c8c\u00ba\u0099\u00cb\u00dclT\u008bAu\u00d1\u00f8\u001f\u00eci\u00dc#\u00f2\u00ac\u001f\u00c0\u00df\u00c9\u00f1\u00c0u+\u0002^4\u00af!y\u0097\u009b\u00ff\u00a3z5\u0001(\u00b7e\u0099\u00d96\u00e5\u00a5kYX\u0099\u0002\u00d7k\u00cb]\u00eb@\u0013A69\u00c9\u00a6ZB\t\u00ab\u00cb\b\u009f\u008bea\u00a8\u00a7\u00ea\u00c8W\u00fd\u00da\u00a5<\u0001\u0086\u00fdT\u00a3}\u00b3\u0011";
                var5_15 = "\u00e0\u00fe:p\u00e9r\u001ez\u00a7E8\u000b\u008f\u00e1t\u00fb\u00bd\u00d3H\u00ae\u0080\u0091_y\u0017\u0081\u00e5a,yw\u00f5\u0089\u0017\u00feX\u00f8\u00aat\u0087\u0086\u0019A\u001c\u0017\u00bf\u00c9\u00efz\u00b1\u0019-H\u00e3\u0086S\u00a0\u00b1Y&\u0084\u0004*\u00c0;]\u0085SH2\u00ad\u00bdly[\u00cdj\u00024\u00df\u00ffj\u0002\u00f3\u00dbQOfV j\u00eb\u00843\u00c71&\u00fd!`\u00e8O\u00ae\u0010\u00ceC\u00ad\u00b2\u0013\u00b0\u000f\u0013\u00fb(7\u00f0Y\u008f\u0001\u001a\u00be1\u00c5\n\u00be\u0081O\u009f\u009b\u0000\u0017\u00ff\u0013\u00da<\u00c6\fL\u001c\u00c9\u000e\u00e9\u00cey\f\u009a\u00a1\u00db\u00a4\u00b0C\u0002L\u00e1\u00b9\u00d6\u001c\u0005\u0014\u00aax\u00e5bY\u0089\u0005\u00db\u0013L\u00a9\u00b5t\u00e5\u00da\u00f8\u001cM\u001a\u0085\u00df!c\u00d4J0\u001d8{\u00ea\u00b5\u00b2/\u00df\u00e6\u00b9\u0088\u00f5\u0084d\u00be\u0089\u00a3W\u00e9Y\u0088\u00c5\u0091s\u00bc\u00aaW!\u001f\u001d\u00a9\u00f4\\\u0006R\u00f5\u00bcD\u00cc\u00e2\u00b5\u00e6\u00d0\u008c\u008et\n\u0092\u009a\u00ae\u0094Y\u00b7\u0097|\u0098^\u00a9%\u00ab(\u0004\u00f5P\u00ea\u00bdx_\u00caN\u00af\u00b4\u00d4\u0007\u00b01b\u00a5\u00bd\u0004\u00fe\\\u00a7\u00c4M\u0099f6<L$\u0003Z\u00efD\u00906\u00b9\u0007\u0091\u00c3:]\u00e2k?\u0088\u00cd\u00d9\u0091{TqS\"\u00b8ie\u00a0\u00ae\u000e:7\u0084\u0014y\u00f1i\u00dcY\u001dCO\u00b3\u00b3>\u0096\u00f8\u00984\u00cels\u00fb\n\tc\u00d5\u00bcE\u0007\u0084hD}k\"q\u0005@\u00c8*\u00e8\u0087)Ab_K\u00d5#\u0086t\u00c5M\n\u00d5\"\u00a6^\u00d9&\u0081*s]\u00dc\u0086\u00dc\u00a2+\u00c1\u00f3\u0012\u00f2\u009f|6\u00e4\u00f6]]kQ|\u00a7\u0001nf\u0082.\u001eF\u008c\u00e8\u00108\u0095\u00b1\u00a1\u007f#kxu\u0081\u00fa\u00d3\u00deW7\u00a8\u00c3\u00cd\u00caY'!\u00aa\u00b2[:&\u00ad<\u00d4b\u00f3\u001c(\u0091\u00eb\u0083L\u00d4\u00d5\u00b02\u00b9\u00bc\u0084\u00e4+E\u0094\u00d8\u0094\u0003\u00df%\u00ef\u001d!\u009d\u00c8c\u00ba\u0099\u00cb\u00dclT\u008bAu\u00d1\u00f8\u001f\u00eci\u00dc#\u00f2\u00ac\u001f\u00c0\u00df\u00c9\u00f1\u00c0u+\u0002^4\u00af!y\u0097\u009b\u00ff\u00a3z5\u0001(\u00b7e\u0099\u00d96\u00e5\u00a5kYX\u0099\u0002\u00d7k\u00cb]\u00eb@\u0013A69\u00c9\u00a6ZB\t\u00ab\u00cb\b\u009f\u008bea\u00a8\u00a7\u00ea\u00c8W\u00fd\u00da\u00a5<\u0001\u0086\u00fdT\u00a3}\u00b3\u0011".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl81:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "p\u008f\u00fd_\u008a\u0081b\u00d4\u00c0\u008c\u00aalZ[>\u0086";
                    var5_15 = "p\u008f\u00fd_\u008a\u0081b\u00d4\u00c0\u008c\u00aalZ[>\u0086".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl94:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl107:
                // 1 sources

                ** continue;
            }
        }
        BigIntegerUtil2.listOfLong = var6_12;
        BigIntegerUtil2.listOfInteger = new Integer[71];
        BigIntegerUtil2.listOfString_38[3] = "|\u00f9K-\u00fb\u00be*\u0099";
        BigIntegerUtil2.listOfString_38[7] = "\u00f1\\5\u0086U\u009b\u00b1\u00bb";
        BigIntegerUtil2.listOfString_38[12] = "f'\u00c7\u00e1F=\u00be/";
        BigIntegerUtil2.listOfString_38[13] = "\u0085l-!\u0092M3>";
        BigIntegerUtil2.listOfString_38[15] = "03\u00de*\u00bf@\u0083\u0099";
        BigIntegerUtil2.listOfString_38[18] = "x\u008dI\u00f5\u00aeo\u0082\u0088";
        BigIntegerUtil2.listOfString_38[19] = " lfi\u00fe\u0080\u0094\u0091";
        BigIntegerUtil2.listOfString_38[20] = "\u00b9\u0095\u00ad\u0085^\u00c6\\!";
        BigIntegerUtil2.listOfString_38[26] = "TgeR\u009b\u009b\u00b9\u00e6";
        BigIntegerUtil2.listOfString_38[28] = "vekq\u00b4xA\u00aa";
        BigIntegerUtil2.listOfString_38[29] = "\u008a\u009b@[f\u00bb\u00b2W";
        BigIntegerUtil2.listOfString_38[32] = "\u00d4H\u00f8y\u00ed\u00d6\u008fJ";
        BigIntegerUtil2.listOfString_38[34] = "j\u00b4\u00d2S\u0087TyT";
        BigIntegerUtil2.listOfString_38[37] = "b\u0090\u00e7\u0081fu\u00d5\u00e0";
        BigIntegerUtil2.listOfString_38[38] = "sC\u00a0\u00f9\u00fa\u00c5\u00b88";
        BigIntegerUtil2.listOfString_40[1] = "java/lang/Integer";
        BigIntegerUtil2.listOfString_40[11] = "java/lang/Void";
        BigIntegerUtil2.listOfString_40[21] = "java/lang/Character";
        BigIntegerUtil2.listOfString_40[43] = "java/lang/Boolean";
    }

    private static Throwable calcThrowable_16(Throwable throwable) {
        return throwable;
    }

    private static String calcString_338(byte[] byArray) {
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

    private static String calcString_339(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x94F;
        if (listOfString_39[n2] == null) {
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
            byte[] byArray2 = listOfString_38[n2].getBytes("ISO-8859-1");
            BigIntegerUtil2.listOfString_39[n2] = BigIntegerUtil2.calcString_338(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_39[n2];
    }

    private static Object calcObject_531(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = BigIntegerUtil2.calcString_339(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_583(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_519(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xB8B;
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
            BigIntegerUtil2.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_520(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = BigIntegerUtil2.calcInt_519(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_584(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_521(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_40[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 34;
            case 1 -> 46;
            case 2 -> 47;
            case 3 -> 18;
            case 4 -> 49;
            case 5 -> 60;
            case 6 -> 59;
            case 7 -> 33;
            case 8 -> 12;
            case 9 -> 13;
            case 10 -> 20;
            case 11 -> 50;
            case 12 -> 53;
            case 13 -> 19;
            case 14 -> 8;
            case 15 -> 5;
            case 16 -> 48;
            case 17 -> 38;
            case 18 -> 44;
            case 19 -> 36;
            case 20 -> 30;
            case 21 -> 43;
            case 22 -> 35;
            case 23 -> 16;
            case 24 -> 63;
            case 25 -> 37;
            case 26 -> 11;
            case 27 -> 2;
            case 28 -> 51;
            case 29 -> 29;
            case 30 -> 1;
            case 31 -> 17;
            case 32 -> 0;
            case 33 -> 27;
            case 34 -> 56;
            case 35 -> 15;
            case 36 -> 10;
            case 37 -> 25;
            case 38 -> 42;
            case 39 -> 57;
            case 40 -> 41;
            case 41 -> 62;
            case 42 -> 40;
            case 43 -> 45;
            case 44 -> 3;
            case 45 -> 26;
            case 46 -> 54;
            case 47 -> 7;
            case 48 -> 21;
            case 49 -> 55;
            case 50 -> 22;
            case 51 -> 58;
            case 52 -> 24;
            case 53 -> 31;
            case 54 -> 6;
            case 55 -> 23;
            case 56 -> 9;
            case 57 -> 32;
            case 58 -> 4;
            case 59 -> 14;
            case 60 -> 61;
            case 61 -> 39;
            case 62 -> 28;
            default -> 52;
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
        BigIntegerUtil2.listOfString_40[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_467() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0002,z%U^\t9dj9Z\u000f\u0004b0\u001eT\r?";
        objectArray[1] = Integer.TYPE;
        BigIntegerUtil2.listOfString_40[1] = "java/lang/Integer";
        objectArray[2] = "y9hQ\u000f]r6y\u001erEa1pW";
        objectArray[3] = "Z\u001dOJ\r\u001bF\u0007M\u0016\u0017\u000fV\u0004\u0006\u0007\u0013\u0007P\u0001\\J\u0016\u0003E\u0003\u0006\u0137";
        objectArray[4] = "G\u0014\u0006|\u0019|L\u001b\u00173cx_\u001a\u0007|U|H";
        objectArray[5] = "qj1R\u0012`mp3\u000e\bt}sx\u001f\f|{v\"R\txntx\u0255";
        objectArray[6] = "s\u0013D/QKo\tFsK_\u007f\n\rbLLyOVuJRoOn`WVI\u0015JmP";
        objectArray[7] = "?\u0019VzM\n0\u001bUi\n\r,Vm~\u0010\n4\u001fE_\n\u001e0\u000bT";
        objectArray[8] = "\u0015l";
        objectArray[9] = "\u0001p";
        objectArray[10] = "*\u000b^\u00157b6\u0011\\I-v&\u0012\u0017X)~ \u0017M\u0015$g,WLO,{6WzS$c\u0010\rPW6";
        objectArray[11] = Void.TYPE;
        BigIntegerUtil2.listOfString_40[11] = "java/lang/Void";
        objectArray[12] = "\"\u001fZ:\u000bN>\u0005Xf\u0011Z.\u0006\u0013w\u0015R(\u0003I:\u0018K$CH}WL$\u0003Y{\u000e\u0015\u001a\u0004Sp\u0016L\u000e\u0002S`\u001cU9%\\z\u001dW(\u001f\u007fu\n^";
        objectArray[13] = "\n\u001b";
        objectArray[14] = "tOs\u00040k\u0001ox\u000b!$|wk\f(m\u0014";
        objectArray[15] = "3U\\&\"j/O^z8~?L\u0015k<v9IO&9r,K\u0015\u04f0";
        objectArray[16] = "Z\u001f8 ez/?3/t5R' (}|:";
        objectArray[17] = "\u0012\u007fV\tua\u000eeTUou\u001ef\u001fDhf\u0018#BBs`\u0014cV\tTq\tyXI`";
        objectArray[18] = "\u0010Z-5\u001e<\u001bU<z\u007f2\u0010^8 ";
        objectArray[19] = "T\u0003Pj-\u001eH\u0019R67\nX\u001a\u0019'3\u0002^\u001fCj\u0400";
        objectArray[20] = "X9FPYKS6W\u001f4OS*QR\u0003B@";
        objectArray[21] = Character.TYPE;
        BigIntegerUtil2.listOfString_40[21] = "java/lang/Character";
        objectArray[22] = "\"o|\u0017_dWOw\u0018N+*Wd\u001fGbB";
        objectArray[23] = "x{9\u00156[\r[2\u001a'\u0014pC!\u001d.]\u0018";
        objectArray[24] = "eRdxNE\u0010row_\nmj|pVC\u0005";
        objectArray[25] = "5D]C;s@dVL*<=|EK#uU";
        objectArray[26] = ",C=-Q\u0005Yc6\"@J${%%I\u0003L";
        objectArray[27] = "\u001a\u0002(Sp(o\"#\\ag\u0012:0[h.z";
        objectArray[28] = "6H*mG\u000eCh!bVA>p2e_\bV";
        objectArray[29] = "Y\u0005\u001dr%\u0012,%\u0016}4]Q=\u0005z=\u00149";
        objectArray[30] = "R\\\u0017E\u001f.'|\u001cJ\u000eaZd\u000fM\u0007(2";
        objectArray[31] = "`\u0017\u0012\u000f%b\u00157\u0019\u00004-h/\n\u0007=d\u0000";
        objectArray[32] = "\u001dN:m7qhn1b&>\u0015v\"e/w}";
        objectArray[33] = "`\u0014}qo\u000e\u00154v~~Ah,eyw\b\u0000";
        objectArray[34] = "s{\u001bEV+\u0006[\u0010JGd{C\u0003MN-\u0013";
        objectArray[35] = ";$\u001f?$\u0001N\u0004\u001405N3\u001c\u00077<\u0007[";
        objectArray[36] = "U;2\u0012t?I!0Nn+Y\"{_j#_'!\u0012g:Sg0Jc$N:{_j#_'!\u0012e\"[={yp/T=\u0016Tg>w,&Og-_";
        objectArray[37] = "BX\u001cxy\u00187x\u0017whWJ`\u0004pa\u001e\"";
        objectArray[38] = "\u0004\u0002dYFWq\"oVW\u0018\f:|Q^Qd";
        objectArray[39] = "CYw\u000f<W6y|\u0000-\u0018Kao\u0007$Q#";
        objectArray[40] = "~>\fM\u0019-\u000b\u001e\u0007B\bbv\u0006\u0014E\u0001+\u001e";
        objectArray[41] = "2U";
        objectArray[42] = "g~ Z\u0010 \u0012^+U\u0001ooF8R\b&\u0007";
        objectArray[43] = Boolean.TYPE;
        BigIntegerUtil2.listOfString_40[43] = "java/lang/Boolean";
        objectArray[44] = "D\tT\u0011\u0013pX\u0013VM\tdH\u0010\u001d\\\rlN\u0015G\u0011\bh[\u0017\u001d\u0158";
        objectArray[45] = "\u0001\u000f`Vc\u0004t/kYrK\t7x^{\u0002a";
        objectArray[46] = "c6c&\u0004\u000e\u0016\u0016h)\u0015Ak\u000e{.\u001c\b\u0003";
        objectArray[47] = "yUVq>\u0001\fu]~/NqmNy&\u0007\u0019";
        objectArray[48] = "]E@\u0013O\b(eK\u001c^GU}X\u001bW\u000e=";
        objectArray[49] = "C)";
        objectArray[50] = "K5,6g<>\u0015'9vsC\r4>\u007f:+";
        objectArray[51] = "\nKZg}\u0018\u007fkQhlW\u0002sBoe\u001ej";
        objectArray[52] = "I;8\u0002\u001cjB4)MqnB(\u001d\u0006CsF4-\u0006";
        objectArray[53] = "\u0016n%lJ1cN.c[~\u001eV=dR7v";
        objectArray[54] = "E)DU_k0\tOZN$M\u0011\\]Gm%";
        objectArray[55] = "vI\u0016$7\u001f\u0003i\u001d+&P~q\u000e,/\u0019\u0016";
        objectArray[56] = "q$\u001eiP{\u0004\u0004\u0015fA4y\u001c\u0006aH}\u0011";
        objectArray[57] = "TV-\u0017:(!v&\u0018+g\\n5\u001f\".4";
        objectArray[58] = "e4'pU]\u0010\u0014,\u007fD\u0012m\f?xM[\u0005";
        objectArray[59] = "Wtb@tY\"TiOe\u0016_LzHl_7";
        objectArray[60] = "#!`\u0019re(.qV\u000f};)x\u001f\u001e| ,r\u001d.";
        objectArray[61] = "v'\u001eR]X\u0003\u0007\u0015]L\u0017~\u001f\u0006ZE^\u0016";
        objectArray[62] = "Nsm\u0005\u0016U;Sf\n\u0007\u001aFKu\r\u000eS.";
        objectArray[63] = "UjA}~$ JJrok]RYuf\"5";
        objectArray[64] = "P3]g\u000eF%\u0013Vh\u001f\tX\u000bEo\u0016@0";
        objectArray[65] = "\u001b\u0014[p\u0010>\u0007\u000eY,\n*\u0017\r\u0012=\r9\u0011HO;\u0016?\u001d\b[p'%\u0001\u000bo;\u0016?\u001d\b[";
        objectArray[66] = "\u0013wA\\>\u000b\r\u007f[\u0013B\u001f\u0017rXP";
        objectArray[67] = "6|h^;R*fj\u0002!F:e!\u0013%N<`{^(W0 i\u0015(S,|j^$H={c\u0015gj6jz\u001c,d8zj\u0017&U ";
        objectArray[68] = "PK\ts\u0005bLQ\u000b/\u001fv\\R@>\u001b~ZW\u001as\u0016gV\u0017\b8\u0016cJK\u000bs\u001ax[L\u00028YZP]\u001b1\u0012";
        objectArray[69] = "{\u001d=IZgR$!SX;H01P\u0013*O#7\u0015N,T%;UZgs4&OT'Gj";
        objectArray[70] = "9\u001dI\u007f+4a@Y\"\u0012\u0175\u0003A\t\u007f~\u007fs\nBsq#";
        objectArray[71] = "\u0010m-jV\u0012\u0014q\"k9\u001a\u0014\u007f\u0017zT\u001b\u0018sO:\u0001\u0011\u00009>xV\u0005B\u0003";
        objectArray[72] = "*wHe?zr*X8\u0006\u0518\u0010+\bej1``Ciem";
        objectArray[73] = "h7jP\u0016l\u007f#5Vtso;\bX\u0010aoG:\bKn=7i@\u0006#\u0002";
        objectArray[74] = "]l(;A?Z;t: \u00f51l\u007fiJnVhcfK\u0001";
        objectArray[75] = "37\tI*\u0017 2\u0011_PQ9\u0019\u0004N=W\u00154\u0018\\P@ 8Z\n4\u0010e6\\1=S;dXUm\u00165bc";
        objectArray[76] = "\u0006\f@DqtD[T\u0006Kn[ROT7\u0005\u0006\f@DqtD[T\u0006K?\u0004P]\u0007:}SD\u001f=";
        objectArray[77] = "L\u001e{1pn\u0014CklI\u039fvB;1%%\u0006\tp=*y";
        objectArray[78] = "\u000b\u0019\u0014+]\u0016SD\u0004vd\u02751ET+\b]A\u000e\u001f'\u0007\u0001";
        objectArray[79] = "^$\f\u001fnf\u0006y\u001cBW\u01d8dxL\u001f;-\u00143\u0007\u00134q";
        objectArray[80] = "m!d;\u000bB5|tf2\u03c1W}$;^\t'6o7QU";
        objectArray[81] = ":AiQQ_b\u001cy\fh\u01f9\u0000\u001d)Q\u0004\u0014pVb]\u000bH";
        objectArray[82] = "g^w\u001aN\u0015t[o\f4Smie\u001aYUA]f\u000f4BtQ$YP\u00121_\"bYQo\r&\u0006\t\u0014a\u000b\u001d";
        objectArray[83] = ")\u000b3<qi>\u001fl:\u0013\u01fdC\u000671m|sKi2}\u0019sKp>jp$\t7`\u0013";
        objectArray[84] = "`\u0015I@#G8HY\u001d\u001a\u03a0ZI\t@v\f*\u0002BLyP";
        objectArray[85] = "\\W2~\u0000S\u0004\n\"#9\u0517f\u000br~U\u0018\u0016@9rZD";
        objectArray[86] = "-/viRhurf4k\u02d1\u0017s6i\u0007#g8}e\b\u007f";
        objectArray[87] = "p$ob8J=4z0\u0006\u0006@p&j\u007f\u001012q~=*zrzw<[8%n5\u0006";
        objectArray[88] = "-\u0003y\u00146@u^iI\u000f\u0458\u0017_9\u0014c\u000bg\u0014r\u0018lW";
        objectArray[89] = "Jv\u0016&'\u0007\u0012+\u0006{\u001e\u0102p*V&rL\u0000a\u001d*}\u0010";
        objectArray[90] = "\u001bsOKi{\fg\u0010M\u000b\u050aq~KFunA3\u0015Ee\u000b";
        objectArray[91] = "XG\u001eb\u0017O\u0000\u001a\u000e?.\u0167b\u001b^bB\u0004\u0012P\u0015nMX";
        objectArray[92] = "W\u0004n\u0007\u001f{W\niNI\u0019%-Y*# \u0007\u0013aJA \t\u0014(\u001c";
        objectArray[93] = "\u0016\fkVu^NQ{\u000bL\u055c,P+V \u0015\\\u001b`Z/I";
        objectArray[94] = "!7\u0010\u001dlyyj\u0000@U\u0505\u001bkP\u001d92k \u001b\u00116n";
        objectArray[95] = "5K\u0013rt\u001em\u0016\u0003/M\u0135\u000f\u0017Sr!U\u007f\\\u0018~.\t";
        objectArray[96] = "\\)MuO}\u000e-Mx1$gs\u0012xH\u007f\u00161El\nE";
        objectArray[97] = "zR-W};\"\u000f=\nD\u019c@\reQ=q1O2E\u007fKz\u000f9L~:8X-\u000eD";
        objectArray[98] = ",z\u007fxn\u001c:/ r\u000b\u001e9=Ydp\u001e=.q\t1]08&xs\n$z\u001c9;\u001a78uny]iA";
        objectArray[99] = " \t\u00057Y\u0002\"\fN3$&\u001d%>\n$\u001d8\u001c\u000b4F\u001f=W\u000f";
        objectArray[100] = "{Y~\u0019;$9\u000ej[\u0001)&%}\u001fl/\n\ba\r\u0001oy\u0005cZp-.\u0011!`";
        objectArray[101] = "eZE>Zu=\u0007UccN_\u0006\u0005>\u000f>/MN2\u0000b";
        objectArray[102] = "iBs\u001e!H1\u001fcC\u0018\u042bS\u001e3\u001et\u0003#Ux\u0012{_";
        objectArray[103] = "-\u0005\\ym_uXL$TJ\u0017Y\u001cy8\u0014g\u0012Wu7H";
        objectArray[104] = "{\u0017B}#;#JR \u001a\u042eAK\u0002}vp1\u0000Iqy,";
        objectArray[105] = "Kx]b_P\t/I e]\u0016\u000bYr\u001fh\u000b:PjeP\u0013}Wi\u0000YO\u007f\\\u001b";
        objectArray[106] = "J%Q\u0001'\u001e\brEC\u001d\u000b\u001d{Z\u0004}oI\"K\u001a`\u0016\r#\u0004\u0002\u001d";
        objectArray[107] = "C5\u001a]\u0014\u0000\u001bh\n\u0000-\u0380yiZ]AK\t\"\u0011QN\u0017";
        objectArray[108] = "B\u0019\u0006\u000f>T\u0000N\u0012M\u0004^\u0004H\u0018\n\u007fz\u0019]\u0002v>\u001d\u001cXX\u0007|J\b\u001ab\u000b<I\u0006DRFbJ\u0016!";
        objectArray[109] = "Mj;rO]J=gs.\u03ab!ok{\u001e\u0002\u001fh<'\u001f";
        objectArray[110] = "rag*M\u0003pd,.0\u0006uhv2Y\u0005\u000f=(*R\u001cvy)eJa";
        objectArray[111] = "R 1jS(A%)|)nX\u0011'hHtPJ6lL+\u0004.f)B-?pcvP(N24b\u0012\u0012";
        objectArray[112] = "8\u0018Qaq!`EA<H\u03ec\u0002D\u0011a$jr\u000fZm+6";
        objectArray[113] = "8k3Z\"XcasWK\nn'KQ0\u001ej4c<q]g\"4M3\ns`\u000e";
        objectArray[114] = "xY\u0000^\n\u000f/FUb\u0015P\u0012^F\u0003\u000fXI\u001b\u0003\u001c\u000bJ0_\u0002S\u00137s\u001aX\u001bSF1MLYi";
        objectArray[115] = "B~})\u0018K\u001a#mt!\u039dx\"=)M\u0000\biv%B\\";
        objectArray[116] = ":q'\u0007U\fb,7Zl\u015a\u0000-g\u0007\u0000Gpf,\u000b\u000f\u001b";
        objectArray[117] = ">\u001dDN)Rf@T\u0013\u0010\u0552\u0004A\u0004N|\u0019t\nOBsE";
        objectArray[118] = "R<\u0015Y\fXA9\rOv\u001eX\u001d\u001fH\f\u0019?o@_\u0014\u001fF+A\u0010\fbN4BO\u0004\u0007Gh@Dv";
        objectArray[119] = "v(/\u001eFB-f!J\u0018r t><C\t7}+\u0001|\u001b+d/p\u0018J+`x\u0001Z\u001d?\"B";
        objectArray[120] = "]pp\u0001\bwY`\u007f\rek\u0000`w\u0011\u0019\u0007P>y\u000f\n>\u001f4fVe6Pl\u007f\u0005\\yZs&j";
        objectArray[121] = "%L(\bt\u001c}\u00118UM\u0224\u001f\u0010h\b!Wo[#\u0004.\u000b";
        objectArray[122] = "Y$<U \u0014\u0001y,\b\u0019\u0446cx|Uu_\u001337Yz\u0003";
        objectArray[123] = "lZ#]\u0003c.\r7\u001f9h;\u001a#MR\u007fV[\u007fJA*n\u0000}\\PhV[\u007fJA*n\u0000}\\PhVX\u007f@@('\u001a(T\u0002\u0012";
        objectArray[124] = "qh|1P\u0005)5lli\u04ebK4<1\u0005N;\u007fw=\n\u0012";
        objectArray[125] = "Mu}xfY\u0015(m%_\u053aw)=x3\u0012\u0007bvt<N";
        objectArray[126] = "(pY\np<s|\u0014ShMkw\u0006\u000ev1|`2\u0002q1p|\u0006\u0014\rt{k\f\u000b6u,e\u0010R\r}!e\n\u0016d*c\"To";
        objectArray[127] = "V0Mb#k\u000em]?\u001a\u0535ll\rbv \u001c'Fny|";
        objectArray[128] = "\u0018_<MG;\u000e\ncG\"-\r\u0018\u001aQY9\t\u000b2<\u0018z\u0004\u001deMZ-\u0010__";
        objectArray[129] = "\f~[;y\u0004T#Kf@\u03e96\"\u001b;,OFiP7#\u0013";
        objectArray[130] = "WxXo/?\u0015/L-\u0015!\u0000<vgi#\u0016@\r'v+\u0002yB-irm";
        objectArray[131] = "juS\u001e\u0003u2(CC:\u026dP)\u0013\u001eV> bX\u0012Yb";
        objectArray[132] = "\u001di$}EkE44 |r'7d\"\u001ar\u001alnb\u0017\u001b\u001c<iy\u0015&G6)t|";
        objectArray[133] = "\fi3\u0005=LT4#X\u0004\u010e65s\u0005h\u0007F~8\tg[";
        objectArray[134] = "B;R3R\u0016\u001afBnk\u0261xg\u00123\u0007]\b,Y?\b\u0001";
        objectArray[135] = ".B\fG\b++\u000e\u0016N\u001aRk\u00181^\u00023q\u0010j\u0018@6nE\u001bZ\u0017\",\u007f";
        objectArray[136] = "lx,$C=4%<yz\u013dV$l$\u0016v&o'(\u0019*";
        objectArray[137] = "_\f\u0004>\u001cz\u0007Q\u0014c%\u0527ePD>I1\u0015\u001b\u000f2Fm";
        objectArray[138] = "<7\f^_8dj\u001c\u0003f\u0463\u0006kL^\nsv \u0007R\u0005/";
        objectArray[139] = "ZZ0L\u001f~\u0018\u0016h\u001d|(f\u001chD\u0005>\u0017^?PG\u0004\\\u001e4YFu\u001eI \u001b|";
        objectArray[140] = "\bl-)j)P1=tS\u055720m)?bB{&%0>";
        objectArray[141] = "*7Xq/i92@gU2<\u0000Jq8)\f4IdU>98\u000b21n|6\r\t(k+#W9e5(32";
        objectArray[142] = "LdR82Y\u00149Be\u000b\u01b4v8\u00137eMFc]91\u0013";
        objectArray[143] = "0N0Fk,5\u0002*OyU`\u000b.N}9\tInGbox\u000b9S U0N0Fk,5\u0002*OyU";
        objectArray[144] = "\u0017Q8J\u00167\u0013A7F{(FR\u0013G\u0000;BH9L{}\u0013J+\u001b\n?D^i!G8AE?QC(NIR";
        objectArray[145] = "|\u00195J\"P>N!\b\u0018J!G-ZyG=!h\u000bvY~\u00193\t`H<!,\u000bt_#\u0011aUwOF";
        objectArray[146] = "\t^v5D\u0017\f\u0012l<VnJ\u000en=N\u0015]c)mR\u000b@\u001a,!H\u0002Rc";
        objectArray[147] = "\u001az~{lZ\u001f6dr~#J?`szO#*f{%\u0018Gz#u##\u001az~{lZ\u001f6dr~#";
        objectArray[148] = "HswXVsN6'Y*k\r)-T*)O,2\u0012[k\u00188p(\u001a#\b+2AMaOuK";
        Object[] objectArray2 = objectArray;
        objectArray[149] = "k`d\u0019\u0012l4l`\u0019\u0000V4d,_>0.\te\u001c\u00014/p!\u001dN,R0c]\u001d++tb\u0012\u0005V";
    }

    private static Class calcClass_414(long l, long l2) {
        Class<?> clazz = null;
        int n = BigIntegerUtil2.calcInt_521(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            BigIntegerUtil2.listOfObject[n] = clazz = RenameBridge.forName(listOfString_40[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1242(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1243(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1244(long l, long l2) {
        int n = BigIntegerUtil2.calcInt_521(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_40[n];
            int n2 = string.indexOf(8);
            Class clazz = BigIntegerUtil2.calcClass_414(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BigIntegerUtil2.calcClass_414(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BigIntegerUtil2.calcField_1242(clazz3, string2, clazz2)) != null) {
                    BigIntegerUtil2.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BigIntegerUtil2.calcField_1243(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BigIntegerUtil2.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BigIntegerUtil2.calcClass_414(1323725762189779L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1242(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1243(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1244(long l, long l2) {
        int n = BigIntegerUtil2.calcInt_521(l, l2);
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
                String string2 = listOfString_40[n];
                int n3 = string2.indexOf(8);
                clazz3 = BigIntegerUtil2.calcClass_414(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BigIntegerUtil2.calcClass_414(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BigIntegerUtil2.calcMethod_1242(clazz, string, clazz2, n2, classArray2)) != null) {
                        BigIntegerUtil2.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BigIntegerUtil2.calcClass_414(1323725762189779L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BigIntegerUtil2.calcMethod_1243(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BigIntegerUtil2.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BigIntegerUtil2.calcClass_414(1323725762189779L, 0L);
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

    private static MethodHandle calcMethodHandle_414(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f4' || c == 'J' || c == '\u00d4' || c == 'M') {
                field = BigIntegerUtil2.calcField_1244(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'J' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d4' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = BigIntegerUtil2.calcMethod_1244(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c6' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_532(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = BigIntegerUtil2.calcMethodHandle_414(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_585(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(BigIntegerUtil2.class, "calcObject_531", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(BigIntegerUtil2.class, "calcInt_520", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(BigIntegerUtil2.class, "calcObject_532", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

