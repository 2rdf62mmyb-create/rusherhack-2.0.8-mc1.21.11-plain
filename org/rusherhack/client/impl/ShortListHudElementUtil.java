/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.impl.EntitylistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ShortListHudElementUtil
extends ShortListHudElement {
    private final BooleanSetting booleanSetting;
    private final Timer timer;
    private int intValue;
    private final BooleanSetting booleanSetting_1;
    private int intValue_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public ShortListHudElementUtil() {
        long l = longValue ^ 0x191C2ADA6BCAL;
        ShortListHudElementUtil shortListHudElementUtil = this;
        long cfr_ignored_0 = 0x237525C78523AB82L ^ l;
        ShortListHudElementUtil shortListHudElementUtil2 = this;
        long cfr_ignored_1 = 0x41F799C355141901L ^ l;
        super("Queue");
        ShortListHudElementUtil shortListHudElementUtil3 = this;
        long cfr_ignored_2 = 0x68A79BC240F81412L ^ l;
        this.booleanSetting = new BooleanSetting("Normal", (3 & 5) != 0);
        ShortListHudElementUtil shortListHudElementUtil4 = this;
        long cfr_ignored_3 = 0x461736511DE4FA6AL ^ l;
        shortListHudElementUtil3.booleanSetting_1 = new BooleanSetting("Priority", (4 ^ 5) != 0);
        ShortListHudElementUtil shortListHudElementUtil5 = this;
        this.timer = new Timer(0L);
        shortListHudElementUtil2.intValue_1 = -1;
        shortListHudElementUtil2.intValue = -1;
        shortListHudElementUtil.setDescription(Notification.calcString_1223("\fQ9@3PxW0FxM-N:F*\u00037ExS4B!F*PxJ6\u0003jAjW\u007fPxR-F-F"));
        Setting[] settingArray = new Setting[2];
        settingArray[3 & 4] = this.booleanSetting;
        settingArray[2 ^ 3] = this.booleanSetting_1;
        shortListHudElementUtil.registerSettings(settingArray);
    }

    private void doVoid_805() {
        long l = longValue ^ 0x38F24B013BD0L;
        CipherUtil2.CONST_4143.execute(() -> {
            long l = longValue ^ 0x5489E4C0096CL;
            ShortListHudElementUtil shortListHudElementUtil = object;
            try {
                int[] nArray = ShortListHudElementUtil.getIntArray_23();
                Object object = nArray;
                ShortListHudElementUtil shortListHudElementUtil2 = shortListHudElementUtil;
                shortListHudElementUtil2.intValue_1 = (int)object[3 >> 2];
                shortListHudElementUtil2.intValue = nArray[3 >> 1];
                return;
            }
            catch (Throwable throwable) {
                long cfr_ignored_0 = 0x1430F584F911152BL ^ l;
                Object[] objectArray = new Object[2];
                objectArray[5 >> 3] = throwable.getMessage();
                objectArray[3 >> 1] = throwable;
                shortListHudElementUtil.getLogger().warn("Unable to update queue length: {0}", objectArray);
                return;
            }
        });
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            Timer timer;
            block2: {
                long l = longValue ^ 0xEA0D833F7E4L;
                String[] stringArray = EntitylistHudElement.getStringArray_21();
                ShortListHudElementUtil shortListHudElementUtil = object2;
                Object object2 = object;
                object = shortListHudElementUtil;
                timer = ((ShortListHudElementUtil)object).timer;
                if (stringArray != null) break block2;
                if (!timer.passed(TimeUnit.MINUTES.toMillis(longValue_1))) break block3;
                Object object3 = object;
                super.doVoid_805();
                timer = ((ShortListHudElementUtil)object3).timer;
            }
            timer.reset();
        }
    }

    public static int[] getIntArray_23() {
        long l = longValue ^ 0x8A7D069DA85L;
        long cfr_ignored_0 = 0x1E3E7E98B5CBF3ECL ^ l;
        Class<JsonObject> clazz = JsonObject.class;
        HttpResponse.BodyHandler<JsonObject> bodyHandler = WebUtils.ofJson(clazz);
        URI uRI = URI.create("https://api.2b2t.vc/queue");
        JsonObject jsonObject = WebUtils.sendGetRequest(uRI, bodyHandler).body();
        int[] nArray = new int[2];
        long cfr_ignored_1 = 0x3A1A432BDE00596BL ^ l;
        nArray[3 ^ 3] = jsonObject.get("regular").getAsInt();
        long cfr_ignored_2 = 0x509B2E82CFD25357L ^ l;
        nArray[5 >> 2] = jsonObject.get("prio").getAsInt();
        return nArray;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public Component[] getComponents() {
        block6: {
            block4: {
                block5: {
                    var1_1 = ShortListHudElementUtil.longValue ^ 23869488489298L;
                    var4_2 = this;
                    this = new ArrayList<E>();
                    var3_3 = EntitylistHudElement.getStringArray_21();
                    v0 = (Boolean)var4_2.booleanSetting.getValue();
                    if (var3_3 != null) break block4;
                    if (!v0) break block5;
                    v1 = var4_2.intValue_1;
                    if (var3_3 != null) ** GOTO lbl19
                    if (v1 == -1) {
                        861204909287362016L ^ var1_1;
                        v2 = "Grabbing normal queue length";
                    } else {
                        v1 = var4_2.intValue_1;
lbl19:
                        // 2 sources

                        1441545692656229639L ^ var1_1;
                        v2 = "Queue: " + v1;
                    }
                    this.add(Component.method_43470((String)v2));
                }
                v0 = (Boolean)var4_2.booleanSetting_1.getValue();
            }
            if (!v0) break block6;
            v3 = var4_2.intValue;
            if (var3_3 != null) ** GOTO lbl40
            if (v3 == -1) {
                3794557946235938328L ^ var1_1;
                v4 = "Grabbing priority queue length";
            } else {
                v3 = var4_2.intValue;
lbl40:
                // 2 sources

                3900126472008159870L ^ var1_1;
                v4 = "Priority Queue: " + v3;
            }
            this.add(Component.method_43470((String)v4));
        }
        return this.toArray(new Component[3 ^ 3]);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    ShortListHudElementUtil.longValue = VectorUtil.calcUtil3_2(8467860576453008216L, -6341636109417251224L, MethodHandles.lookup().lookupClass()).calcLong_10(194221498368466L);
                    ShortListHudElementUtil.listOfObject = new Object[75];
                    ShortListHudElementUtil.listOfString_2 = new String[75];
                    ShortListHudElementUtil.doVoid_806();
                    ShortListHudElementUtil.map = new HashMap<K, V>(13);
                    var5 = ShortListHudElementUtil.longValue ^ 79497439802117L;
                    var7_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var5 >>> 56);
                    for (var8_2 = 1; var8_2 < 8; ++var8_2) {
                        v2 = v2;
                        v2[var8_2] = (byte)(var5 << var8_2 * 8 >>> 56);
                    }
                    var7_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var14_3 = new String[12];
                    var12_4 = 0;
                    var11_5 = "fs73A'\u00d2\u0007\u00a8\u009b\b\u00c2\u00ab\u00e0-\u00dd\u0093B\u00c6,/'\u00cb\u00f9\u00c5\u009c\u0099\u00f4\u0015X\u008e$\u0083\u00ea\u008e\u001aI\u0007N4wW\u00b6\u00ca\u008acF&QJ\u00e4\u00a4Y\u00efIy\u00b3\u000e\u001aF\u00c6\u00e4\u001a\u00b9\u0010\u00a2\u00ac\u00f8@\u0091\u00b0?\u00fd\u00a1\u00a2\u0002\u00f8\u0083X@\u00e0\u0010\u0091\u0096\u00e3_0\u00bc\u008faP\u00cf\u00d4\u00cb\u0015\u008b\u00b6\u00be0\u00ac\u00b5'-*i\u00ceTw/\u00c3\u00c3[2\"\u00fd\u00ed\u00a8\u00c8\r\b\u00d9\u00ed\u00c7\u0097\u00ee\u0017\u00cf\u00f3\u0019\u00f3O\u0004C\u00b1X\u00fd>=\u00a4+\u0080N\u00b3\u00ad\u00ca\u00dcQ\u0010*\u00c8\u0006\u00b1\u00d5\n\u0087sY\u00a1\u0002\u00ac\u00ce\u00aa\u00d2w0uS\u0019\u00cc\u00c9\u00e8\u0096\u0015hU\u001c\u00c0\u0017{2\u00f8\u00f9fx\u00f0_\u00a8\u00b7\f\u00dc\u008b\u00c1\u0085N.\u00cas\u00ba*K\u00ecJ\u00a0\u0005[\u0001jM\u00dc\u00d7\u0012|\u0014\u0010e0\u00c5\u00b6\u00c5'H\u00fe\u0006Q\u00c1\b\u00bd\u0011iW8\u00e1!\u00a2\u0013\u0084j\u00b9:\"Jb<L\u00e5\u009f\u0016\u009c\u00c2\\m\u00ba]ngW\u00ac<\u00b6`,\u009c\\\u0002\u00a72\u00a3\u000b\u0093\u00a9t\u00f7\u0004\u00e46\u00ac\u0005,\\g $\u00b8\u0018|>\u0093\u0018*\u00f0#\u00bbs\u00a41~VM\u0006c\u00cf\u00cb0\u00d9\u00b8\u00da\u00ac\u0080\u00a6\u00e0\u00a4\\\u0010\u00ac\u0096\u00f5v{\u00b0Zk\u00fe%\u00b0~~\u0085cm";
                    var13_6 = "fs73A'\u00d2\u0007\u00a8\u009b\b\u00c2\u00ab\u00e0-\u00dd\u0093B\u00c6,/'\u00cb\u00f9\u00c5\u009c\u0099\u00f4\u0015X\u008e$\u0083\u00ea\u008e\u001aI\u0007N4wW\u00b6\u00ca\u008acF&QJ\u00e4\u00a4Y\u00efIy\u00b3\u000e\u001aF\u00c6\u00e4\u001a\u00b9\u0010\u00a2\u00ac\u00f8@\u0091\u00b0?\u00fd\u00a1\u00a2\u0002\u00f8\u0083X@\u00e0\u0010\u0091\u0096\u00e3_0\u00bc\u008faP\u00cf\u00d4\u00cb\u0015\u008b\u00b6\u00be0\u00ac\u00b5'-*i\u00ceTw/\u00c3\u00c3[2\"\u00fd\u00ed\u00a8\u00c8\r\b\u00d9\u00ed\u00c7\u0097\u00ee\u0017\u00cf\u00f3\u0019\u00f3O\u0004C\u00b1X\u00fd>=\u00a4+\u0080N\u00b3\u00ad\u00ca\u00dcQ\u0010*\u00c8\u0006\u00b1\u00d5\n\u0087sY\u00a1\u0002\u00ac\u00ce\u00aa\u00d2w0uS\u0019\u00cc\u00c9\u00e8\u0096\u0015hU\u001c\u00c0\u0017{2\u00f8\u00f9fx\u00f0_\u00a8\u00b7\f\u00dc\u008b\u00c1\u0085N.\u00cas\u00ba*K\u00ecJ\u00a0\u0005[\u0001jM\u00dc\u00d7\u0012|\u0014\u0010e0\u00c5\u00b6\u00c5'H\u00fe\u0006Q\u00c1\b\u00bd\u0011iW8\u00e1!\u00a2\u0013\u0084j\u00b9:\"Jb<L\u00e5\u009f\u0016\u009c\u00c2\\m\u00ba]ngW\u00ac<\u00b6`,\u009c\\\u0002\u00a72\u00a3\u000b\u0093\u00a9t\u00f7\u0004\u00e46\u00ac\u0005,\\g $\u00b8\u0018|>\u0093\u0018*\u00f0#\u00bbs\u00a41~VM\u0006c\u00cf\u00cb0\u00d9\u00b8\u00da\u00ac\u0080\u00a6\u00e0\u00a4\\\u0010\u00ac\u0096\u00f5v{\u00b0Zk\u00fe%\u00b0~~\u0085cm".length();
                    var10_7 = 64;
                    var9_8 = -1;
lbl23:
                    // 2 sources

                    while (true) {
                        v3 = ++var9_8;
                        v4 = var11_5.substring(v3, v3 + var10_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl28:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ShortListHudElementUtil.calcString_769(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "E7lJ\u001f\u008a \u008bF\u00c5\u001f\u00b7\u0085[\u00f7E\u00a7\u001fm+`]\u00cf\u00f8\u0086\u000f\u00ca\f\u0001&\u00cf(Y\u00be\u00fb\u0087\u00edi\u0005I\u00d3\u0082\u0006\u00f0\u0007#B\u0001jD*\n\u0010T\u00f0\u0090P\u00ab+\u0088\u000b\u000e\u000bf\u0003\u00ae\u001dR\u008d\u00e4\u0007\u00c7cC\u0092\u00f6\u00eb\u0094\u00e7#\u0081\u00eb\u00e0\u00d1f\"\u00bb.\u00c4#\u00f8\u00e1\u0014\u00e4\u0014\u008c\u0013\u008e\u00f6N{Z\u00d5\u008c\u00e8d\u0013\u008e~^e\u00f8\u000bi\u00a1\u00ae\u0012^\u00d7\u009e\u00ba\u00f9\u0015\u00b8\u00a3\u00e4jLps\u00fc\u00dbB\u009f\u00d1\u00e4c";
                        var13_6 = "E7lJ\u001f\u008a \u008bF\u00c5\u001f\u00b7\u0085[\u00f7E\u00a7\u001fm+`]\u00cf\u00f8\u0086\u000f\u00ca\f\u0001&\u00cf(Y\u00be\u00fb\u0087\u00edi\u0005I\u00d3\u0082\u0006\u00f0\u0007#B\u0001jD*\n\u0010T\u00f0\u0090P\u00ab+\u0088\u000b\u000e\u000bf\u0003\u00ae\u001dR\u008d\u00e4\u0007\u00c7cC\u0092\u00f6\u00eb\u0094\u00e7#\u0081\u00eb\u00e0\u00d1f\"\u00bb.\u00c4#\u00f8\u00e1\u0014\u00e4\u0014\u008c\u0013\u008e\u00f6N{Z\u00d5\u008c\u00e8d\u0013\u008e~^e\u00f8\u000bi\u00a1\u00ae\u0012^\u00d7\u009e\u00ba\u00f9\u0015\u00b8\u00a3\u00e4jLps\u00fc\u00dbB\u009f\u00d1\u00e4c".length();
                        var10_7 = 56;
                        var9_8 = -1;
lbl37:
                        // 2 sources

                        while (true) {
                            v6 = ++var9_8;
                            v4 = var11_5.substring(v6, v6 + var10_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl42:
                    // 1 sources

                    while (true) {
                        var14_3[var12_4++] = ShortListHudElementUtil.calcString_769(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var15_9 = var7_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            ShortListHudElementUtil.listOfString = var14_3;
            ShortListHudElementUtil.listOfString_1 = new String[12];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var5 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var5 << var1_11 * 8 >>> 56);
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
        var2_12 = 9000358160267464763L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        ShortListHudElementUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        ShortListHudElementUtil.listOfString_2[6] = "java/lang/Boolean";
        ShortListHudElementUtil.listOfString_2[9] = "java/lang/Integer";
        ShortListHudElementUtil.listOfString_2[26] = "java/lang/Void";
        ShortListHudElementUtil.listOfString_2[38] = "java/lang/Double";
        ShortListHudElementUtil.listOfString_2[40] = "java/lang/Long";
    }

    private static IdentifierException calcclass_151_381(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_769(byte[] byArray) {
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

    private static String calcString_770(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x71B;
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
            ShortListHudElementUtil.listOfString_1[n2] = ShortListHudElementUtil.calcString_769(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_986(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ShortListHudElementUtil.calcString_770(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1118(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_981(long l, long l2) {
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
            case 0 -> 62;
            case 1 -> 50;
            case 2 -> 28;
            case 3 -> 47;
            case 4 -> 37;
            case 5 -> 24;
            case 6 -> 1;
            case 7 -> 55;
            case 8 -> 45;
            case 9 -> 8;
            case 10 -> 49;
            case 11 -> 42;
            case 12 -> 3;
            case 13 -> 26;
            case 14 -> 25;
            case 15 -> 5;
            case 16 -> 14;
            case 17 -> 9;
            case 18 -> 48;
            case 19 -> 43;
            case 20 -> 33;
            case 21 -> 63;
            case 22 -> 22;
            case 23 -> 15;
            case 24 -> 12;
            case 25 -> 34;
            case 26 -> 7;
            case 27 -> 21;
            case 28 -> 23;
            case 29 -> 53;
            case 30 -> 19;
            case 31 -> 4;
            case 32 -> 40;
            case 33 -> 2;
            case 34 -> 46;
            case 35 -> 31;
            case 36 -> 58;
            case 37 -> 20;
            case 38 -> 52;
            case 39 -> 10;
            case 40 -> 29;
            case 41 -> 60;
            case 42 -> 17;
            case 43 -> 57;
            case 44 -> 18;
            case 45 -> 39;
            case 46 -> 36;
            case 47 -> 0;
            case 48 -> 32;
            case 49 -> 13;
            case 50 -> 30;
            case 51 -> 38;
            case 52 -> 11;
            case 53 -> 59;
            case 54 -> 44;
            case 55 -> 27;
            case 56 -> 51;
            case 57 -> 6;
            case 58 -> 61;
            case 59 -> 35;
            case 60 -> 56;
            case 61 -> 41;
            case 62 -> 16;
            default -> 54;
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
        ShortListHudElementUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_806() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "+[\u0019\u0014+X7A\u001bH1L'BPY5D!G\n\u00140@4EP\u03b2";
        objectArray[1] = "F\u0014D\tI\u007fM\u001bUF4g^\u001c\\\u000f";
        objectArray[2] = "\u000bMLK5\u000b\u0017WN\u0017/\u001f\u0007T\u0005\u0006+\u0017\u0001Q_K.\u0013\u0014S\u0005\u03b7";
        objectArray[3] = "\n0\u00151.Z\n0\u0002m\"U\u0010{\u0002s\"@\u0017\nP*r";
        objectArray[4] = "MIp0^USAj\u007f<IT\\";
        objectArray[5] = "t\u0002oiO*\u007f\r~&.$t\u0006z|";
        objectArray[6] = Boolean.TYPE;
        ShortListHudElementUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "!~\u007f\u001d`\u0005=d}Az\u0011-g6P}\u0002+\"kVf\u0004'b\u007f\u001dA\u0015:xq]u";
        objectArray[8] = "\f\u0013Y6\u0012]\u0010\t[j\bI\u0000\n\u0010{\u000fZ\u0006OM}\u0014\\\n\u000fY6\"G\f\r[y\u000e{\u0006\u0015Jq\u000eO";
        objectArray[9] = Integer.TYPE;
        ShortListHudElementUtil.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "wGeM\t9wGr\u0011\u00056m\fr\u000f\u0005#j}#VRa";
        objectArray[11] = "\u00076\u0006C\u0000}\u00076\u0011\u001f\fr\u001d}\u0011\u0001\fg\u001a\fG_X$";
        objectArray[12] = "1_)4j\u0015:P8{\u0006\u00164R:4*";
        objectArray[13] = "{(q<\u0012\rg2s`\b\u0019w18q\f\u0011q4b<\t\u0015d68\u04cc";
        objectArray[14] = "\u0006g {(gsG+t9(\u000e_8s0af";
        objectArray[15] = "gH@U\r7{RB\t\u0017#kQ\t\u0018\u00100m\u0014I\u0014\u000b+nSD\u001a\u000b+gT\t\u000f\u00062m\u0014i\u0014\u000b+nSD\u001a\u000b+gT";
        objectArray[16] = "h\u001by@l:\u001d;rO}u|5yDy/\b";
        objectArray[17] = "q\u001b&#sr\u0004;-,b=e5&'fg\u0011";
        objectArray[18] = "ixZ-/\nfm\u0002\u0019S-";
        objectArray[19] = "W=4\u001a\u001cf[55QUnG=7\u001a1z[<\u001cX\u001edQ<-";
        objectArray[20] = "V&Io^\fZ.H$\u0017\u0004F&Jos\u0010Z'k#S\u0006V=";
        objectArray[21] = "C'uUHW_=w\tRCO><\u0018VKI;fU[RE{g\u000fSN_{E\u001eXwX<~\b";
        objectArray[22] = "s/uSUV|:-Z\u000fLi`KF\u000fHK+pB\u0014Vj+'p\u0014\\`\u0006b\\\u001fT|<";
        objectArray[23] = "YRX<[lVG\u00005\u0001vC\u001df)\u0001raV]-\u001al@V";
        objectArray[24] = "vm\u0018\tSL}b\tF>L}\u007f\u001d";
        objectArray[25] = "Tjf\u0011g\u0000HpdM}\u0014Xs/\\y\u001c^vu\u0011t\u0005R6gZt\u0001Njd\u0011}\u0000_6IJq0W}lZ{\u0001";
        objectArray[26] = Void.TYPE;
        ShortListHudElementUtil.listOfString_2[26] = "java/lang/Void";
        objectArray[27] = "egj#6^y}h\u007f,Ji~#n+Yo;kh%_\u007fgh#\rmotyx6NIzck-L\u007fglo(N";
        objectArray[28] = "\u0014k\u0016\n\u00121=R\n\u0010\u0010m'F\u001a\u0013[| U\u001cV\u0006z;S\u0010\u0016\u00121\u001cB\r\f\u001cq(\u001c";
        objectArray[29] = "4dL\u0016\u0001y*lVYLc0fO\u0005]i0q\u00142Wi=pN\u0018]_;wL\u001eLi";
        objectArray[30] = "2g1~{v9h 1\u0007o6h&}9\u007f";
        objectArray[31] = "zoYM\u0011lfu[\u0011\u000bxvv\u0010\u0000\u000fppsJM\u0137";
        objectArray[32] = "`\u000eZ\u0003j\u001e|\u0014X_p\nl\u0017\u0013Nw\u0019jRQB\u007f\ff\u0012Z\u0003Q'`\u001bZHj";
        objectArray[33] = "$hZb=;8rX>'/(q\u0013/ <.4Q#()\"tZb\u0006\u0002$}";
        objectArray[34] = "r\u001eg$y~\u0007>l+h1f0g lk\u0012";
        objectArray[35] = "2<";
        objectArray[36] = "`5,*<;k:=eF?x;-*p;o";
        objectArray[37] = "bty\u001aYY~n{FCMnm0WD^h(k@B@~(J]FI\u007f";
        objectArray[38] = Double.TYPE;
        ShortListHudElementUtil.listOfString_2[38] = "java/lang/Double";
        objectArray[39] = "r$_Gill,E\b$vv&\\T5|v1\u0007r.t}\u0010GO3";
        objectArray[40] = Long.TYPE;
        ShortListHudElementUtil.listOfString_2[40] = "java/lang/Long";
        objectArray[41] = "B53w=\u0013H*)o\u0005\u0005S8;hhn\u0010m1lx\fJm7}\u0005\u0005I41,x\u000fV.)\u0014";
        objectArray[42] = "\nf?\u0004+3\u0010g+m6ZSf!\u001538\tf'\u0004NcR=:\u0010,9R;+m";
        objectArray[43] = "'('<lX|>:4\u0002K\u001e}bvlF`z4or\"$z-jf\\#,4t\u0002";
        objectArray[44] = "Ry\\LvT\u000b9\fK\u0004]\u00028m\u001a`O\u0002D\b\u0012~]R?KOu\ro";
        objectArray[45] = "Z\u0014\u001eFY>JD\u0016Ee*JP\u0017L\tRZ[\rE\u0017kHV\fQen\u0013K]C\u0018=]L\\!";
        objectArray[46] = "2$3\u0010|) ydK\u0012=1|1d\u007f:\u0006w$V\u007f= \u001a6Ks%dg<Ti=\\t\"D|<<j2B}F3\u007f1Hm80&mL\u0012";
        objectArray[47] = "\u0004\u000fcbbkG\u001bg?\u001d0V\u0017?`q\u0002\u0007Pc8%U\u0002S<\u007f`7XS:n\u001de\u0000\f'6fj\u0006\u000e1\u0007";
        objectArray[48] = "\u0003_Kl\u007f\u0004\tV\u001ewE\bT]@},\u0004mS@m(b\u000f\nD!'\u001f\\DC E";
        objectArray[49] = "\u001aH'E!\u0017[\u001b9Y\u001e\u0015\u0007d4]z\b\u001b!/@.\b\u001a\u001a5Ve\u0003`[,\t\u007f\u0013[A:Bti";
        objectArray[50] = "G\u0006=O.\u000fU[j\u0014@\u0007Gz(\u0013&`F@n\tpPLG.\r@\u000eVW=\u000e \u0010FQ<t";
        objectArray[51] = "}\f\u0007I{G~U[M\u0004Su\u0005\u001a*?Xh\u0006VQ|\u0005cVk";
        objectArray[52] = "y\u001f\u0018ep\u000f%\u0006T{\u001a\u001fu\b\u000bbf\bb<\u0007ef\u0004~\b\u0011\u0019x\u0018 \u001f\u0018#\"Y'\u0004jx+U![\u000e\u007fyY%g";
        objectArray[53] = "5<_w?'n/C3Vt82bm9t84&o;t(0Ea1|'N";
        objectArray[54] = "Nu|grK\u0014ghfN_B}`\u0007w\u0018H\u007f{e-\u0018Nn\u0006a5ER<tgqRM\u0007g6~\u0019\u0017c`dr\u001d+";
        objectArray[55] = "\u0011o(\u001e|v\tkyG\u0016\u009duvy\u001du:\u001ej>\u000bw";
        objectArray[56] = "\u001c \u0003\u0012)\u0006\fp\u000b\u0011\u0015\u0010\bd\u001c\t\u0015\u000bT/HIq\f\u0006#Lu";
        objectArray[57] = "\u0012\\\u0005oLJV]\nb2AE\t`=SRFX\u001b~\u000eY\u0016e\\6R\u0019K\u0018\u000fxU\u0018)";
        objectArray[58] = "o2X(Ioe;\r3sw63J94g_k\u00074Bk\"8I3C\to2X(Ioe;\r3s";
        objectArray[59] = "\u0018\u0016x*A8\b\rn#<m\u0019\u0017U*}d\bk\"6[nN\u0000`*@nt";
        objectArray[60] = "\u0013>\u0001C\u0004fH-\u001d\u0007m!\u001e04S\u00161\t-\u0000B\f=\u0015LA\u0006\u000e\"\u000e.\u001b\u0006\b3s-I\u000eTf\u0017*\u001b\u0002PZ";
        objectArray[61] = "uk*,i\u001a.}7$\u0007\u0222L:ium\trc5ha";
        objectArray[62] = ":Wn&\u000f=aAs.a\u017b\u0003\u0006-\u007f\u000b.=_qb\u0007";
        objectArray[63] = "Q\u0015{V\\\u0006\n\u0003f^2\u01f6hDd\t^F\u0003\u0006x\u0012^";
        objectArray[64] = "B\u00180\u000b\u00009O\bnMf+B\t\u0001J^'W\bc\u0010^!Fum\u000e\u0002?RO}\u0015\u00146/";
        objectArray[65] = "\u0015\u001a=5\u0013\u0014N\f =}\u02f8,K\"j\u0011TG\t>q\u0011";
        objectArray[66] = "\u0014)ON=LUzQR\u0002w/\u0006`nOin:T@~\r\u0010{\u0007^b";
        objectArray[67] = "i>F_\u0012Q'?A\u001bm\u03c1X=\u001a\r\u0016C63E\u0000\n>";
        objectArray[68] = "*BAT=~$B[\u0016M9C\u001b\u0000M5h!A\u0000K$\u0015z\u001a[V0w \u001a]GM";
        objectArray[69] = "\t\u001bn1x\u0010\u0015\\x3\u0005\u0016\u001aJb/y\u0016jDx(|\u0016\u0007Bo(b{\u000b\u00169k9\u001f\fD5o\u0005";
        objectArray[70] = "VZ\u001dTA9\rL\u0000\\/\u02edoRTQ\u0017\u007f\u0002\\]\u0001OC";
        objectArray[71] = "\u001f+fyy\\D={q\u0017\u043c&%/q.\u001aB\"}}*&";
        objectArray[72] = "oj?w:N+k0zDP3\u001a d-]T5!{=\u0017&3el\",2(?g\u007f^4l(xD";
        objectArray[73] = "N\u0011vNU-U\u0003gH3y[\u0000Z\u0019Hm_\u0013rt\n.U\u0004b\u0016P.S\u0015\u001f";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "*$vjGaq2kb)\u0409\u001321 N'\u007f\"a(M";
    }

    private static Class calcClass_715(long l, long l2) {
        Class<?> clazz = null;
        int n = ShortListHudElementUtil.calcInt_981(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ShortListHudElementUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2145(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2146(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2147(long l, long l2) {
        int n = ShortListHudElementUtil.calcInt_981(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ShortListHudElementUtil.calcClass_715(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ShortListHudElementUtil.calcClass_715(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ShortListHudElementUtil.calcField_2145(clazz3, string2, clazz2)) != null) {
                    ShortListHudElementUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ShortListHudElementUtil.calcField_2146(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ShortListHudElementUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ShortListHudElementUtil.calcClass_715(357610859820367L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2145(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2146(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2147(long l, long l2) {
        int n = ShortListHudElementUtil.calcInt_981(l, l2);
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
                clazz3 = ShortListHudElementUtil.calcClass_715(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ShortListHudElementUtil.calcClass_715(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ShortListHudElementUtil.calcMethod_2145(clazz, string, clazz2, n2, classArray2)) != null) {
                        ShortListHudElementUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ShortListHudElementUtil.calcClass_715(357610859820367L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ShortListHudElementUtil.calcMethod_2146(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ShortListHudElementUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ShortListHudElementUtil.calcClass_715(357610859820367L, 0L);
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

    private static MethodHandle calcMethodHandle_715(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == '\u00ea' || c == '\u00d8' || c == 'M') {
                field = ShortListHudElementUtil.calcField_2147(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ea' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ShortListHudElementUtil.calcMethod_2147(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'x' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_987(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ShortListHudElementUtil.calcMethodHandle_715(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1119(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ShortListHudElementUtil.class, "calcObject_986", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ShortListHudElementUtil.class, "calcObject_987", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

