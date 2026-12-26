/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.FeaturelistHudElement;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class FpsHudElement
extends TextHudElement {
    private final BooleanSetting booleanSetting;
    private int intValue;
    private int intValue_1;
    private final BooleanSetting booleanSetting_1;
    private static final long CONST_1598;
    private final LinkedList<Long> linkedList;
    private final IntList intList;
    private int intValue_2;
    private int intValue_3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public String getText() {
        Object object;
        long l = longValue ^ 0x9C22DBFFB37L;
        boolean bl = FeaturelistHudElement.isEnabled_789();
        FpsHudElement fpsHudElement = object;
        int n = ((Boolean)fpsHudElement.booleanSetting.getValue()).booleanValue();
        if (!bl) {
            n = n != 0 ? fpsHudElement.intValue_1 : Globals.Minecraft.method_47599();
        }
        String string = String.valueOf(n);
        object = "";
        if (((Boolean)fpsHudElement.booleanSetting_1.getValue()).booleanValue()) {
            long cfr_ignored_0 = 0x7AC3CE4365CCF328L ^ l;
            Object[] objectArray = new Object[3];
            objectArray[3 & 4] = fpsHudElement.intValue_2;
            objectArray[2 ^ 3] = fpsHudElement.intValue;
            objectArray[2] = fpsHudElement.intValue_3;
            object = String.format(" [Avg: %s, Min: %s, Max: %s]", objectArray);
        }
        return string + (String)object;
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block7: {
            long l = longValue ^ 0x71A69FD9BE17L;
            FpsHudElement fpsHudElement = object2;
            Object object2 = object;
            object = fpsHudElement;
            int n = Globals.Minecraft.method_47599();
            boolean bl = FeaturelistHudElement.isEnabled_790();
            Object object3 = object;
            ((FpsHudElement)object3).intList.add(n);
            IntList intList = ((FpsHudElement)object3).intList;
            if (bl) {
                if (intList.size() > (int)longValue_1) {
                    ((FpsHudElement)object).intList.removeInt(3 >> 2);
                }
                Object object4 = object;
                ((FpsHudElement)object4).intValue = n;
                ((FpsHudElement)object4).intValue_3 = n;
                n = 3 ^ 3;
                intList = ((FpsHudElement)object).intList;
            }
            IntListIterator intListIterator = intList.iterator();
            block0: while (true) {
                int n2 = intListIterator.hasNext();
                while (n2 != 0) {
                    int n3 = (Integer)intListIterator.next();
                    n += n3;
                    if (bl) {
                        n2 = n3;
                        int n4 = ((FpsHudElement)object).intValue_3;
                        if (bl) {
                            if (n2 > n4) {
                                ((FpsHudElement)object).intValue_3 = n3;
                            }
                            n2 = n3;
                            if (!bl) continue;
                            n4 = ((FpsHudElement)object).intValue;
                        }
                        if (n2 >= n4) continue block0;
                        ((FpsHudElement)object).intValue = n3;
                        if (!bl) break block0;
                        continue block0;
                    }
                    break block7;
                }
                break;
            }
            ((FpsHudElement)object).intValue_2 = n / ((FpsHudElement)object).intList.size();
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    FpsHudElement.longValue = VectorUtil.calcUtil3_2(-4861673511923857597L, -1306280827801051143L, MethodHandles.lookup().lookupClass()).calcLong_10(79474188926153L);
                    var14 = FpsHudElement.longValue ^ 19293138029545L;
                    FpsHudElement.listOfObject = new Object[73];
                    FpsHudElement.listOfString_2 = new String[73];
                    FpsHudElement.doVoid_492();
                    FpsHudElement.map = new HashMap<K, V>(13);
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
                    var12_3 = new String[7];
                    var10_4 = 0;
                    var9_5 = "\u00dc\u0000\u0099*\u00d8\u00ee\tx\u00ae\u00fc\u00fc\u0017\u0092V\u00fc\u00ce\"Qb\u00c1\u00aa\u009f\u0017\nf\u00d2\u00a6\u00ad\u0012\u00a3\u008f> IdB\u00ac\u00db\u00e3\u00acnN\u009a\u00a36\u0011\u0012\u001c\u00e3c\u00c8\u00deC\u0090Z\u00f7%1\u008f\u00b8}t\u0001\u009a\u00ee\u0010\u0007\u0086\u0018\u0088@\u00b4\u0016Kj\u00b2\u00e3\u0080\u009c\u00d7\u00a6\u00d8H\u0080\u0012\u00cav\u00d8M\u008d\b\u009c:\u00c5\u001d\u00f6\u00fb\u0097\u00d7#\u00b5\u00cf=W\u0002\u00f2\u00f95(\u00e1\u0098\u0007\u00a0d\u00c5\u00b8\u00da\u00d94\u00ef\u00bc\u00a9B#nN\u0081\u00e4:%\u008d\u001fJ\u00c6\u00ac\u000bG\u00f20R&U.sh\u0001)\u00b0\u00fa\u00a7\u00dbp|<>(g\u008f\\\u00bd\u00b3\u00a6j\u00der\u00aa\u00d2\u00b5\u00e0n\u00b5\u001a\u0014\u00a1qg\u0097\u00f0\u00e48\u0089\u0096KY7~\u00b8 \u00d6%\u0081\u0012M\u00f3\u00fe4";
                    var11_6 = "\u00dc\u0000\u0099*\u00d8\u00ee\tx\u00ae\u00fc\u00fc\u0017\u0092V\u00fc\u00ce\"Qb\u00c1\u00aa\u009f\u0017\nf\u00d2\u00a6\u00ad\u0012\u00a3\u008f> IdB\u00ac\u00db\u00e3\u00acnN\u009a\u00a36\u0011\u0012\u001c\u00e3c\u00c8\u00deC\u0090Z\u00f7%1\u008f\u00b8}t\u0001\u009a\u00ee\u0010\u0007\u0086\u0018\u0088@\u00b4\u0016Kj\u00b2\u00e3\u0080\u009c\u00d7\u00a6\u00d8H\u0080\u0012\u00cav\u00d8M\u008d\b\u009c:\u00c5\u001d\u00f6\u00fb\u0097\u00d7#\u00b5\u00cf=W\u0002\u00f2\u00f95(\u00e1\u0098\u0007\u00a0d\u00c5\u00b8\u00da\u00d94\u00ef\u00bc\u00a9B#nN\u0081\u00e4:%\u008d\u001fJ\u00c6\u00ac\u000bG\u00f20R&U.sh\u0001)\u00b0\u00fa\u00a7\u00dbp|<>(g\u008f\\\u00bd\u00b3\u00a6j\u00der\u00aa\u00d2\u00b5\u00e0n\u00b5\u001a\u0014\u00a1qg\u0097\u00f0\u00e48\u0089\u0096KY7~\u00b8 \u00d6%\u0081\u0012M\u00f3\u00fe4".length();
                    var8_7 = 32;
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
                        var12_3[var10_4++] = FpsHudElement.calcString_363(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00cf)\u0092\u0000\u00d35F\u009c\u0085\u0018\u0087I\u00bc\u00de\u00d3\u00b0\u00a1\u00e0md9\u009b\u00a7a\u00c5\u00dc\u00e6X#\u00bfE\u00af\u008a\u00feU_3\\\u00c4\u00b6\u0081\u00d8\u009bV\u00a1<\nQ3\u008f\u0085\b\u00e0O\u008cM\"6\u00f7>`e\u009d\u00a80\u00c2}\u00a6\u00b19A)\u00b1\u00cb\u0099\u00ddGd\u00bb\r\u00e7\u00bf\u00cd\u0010\u00bd\u0094\u00dfO\u001fJN\u0091yk\u00f0}\u00c9\u001d\u00e0\u00b7H\u0090\u0089\u0010\u00ff-\u0087\u00ec\u00f8\u0002\u00c1\u00ac\u00d8";
                        var11_6 = "\u00cf)\u0092\u0000\u00d35F\u009c\u0085\u0018\u0087I\u00bc\u00de\u00d3\u00b0\u00a1\u00e0md9\u009b\u00a7a\u00c5\u00dc\u00e6X#\u00bfE\u00af\u008a\u00feU_3\\\u00c4\u00b6\u0081\u00d8\u009bV\u00a1<\nQ3\u008f\u0085\b\u00e0O\u008cM\"6\u00f7>`e\u009d\u00a80\u00c2}\u00a6\u00b19A)\u00b1\u00cb\u0099\u00ddGd\u00bb\r\u00e7\u00bf\u00cd\u0010\u00bd\u0094\u00dfO\u001fJN\u0091yk\u00f0}\u00c9\u001d\u00e0\u00b7H\u0090\u0089\u0010\u00ff-\u0087\u00ec\u00f8\u0002\u00c1\u00ac\u00d8".length();
                        var8_7 = 64;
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
                        var12_3[var10_4++] = FpsHudElement.calcString_363(var13_9).intern();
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
            FpsHudElement.listOfString = var12_3;
            FpsHudElement.listOfString_1 = new String[7];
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
        var2_12 = -4162484040183077349L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        FpsHudElement.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        FpsHudElement.CONST_1598 = TimeUnit.SECONDS.toNanos(1L);
        FpsHudElement.listOfString[0] = "\u0085):\u00e7\u00d8\u00f6\u009a\u00c0&\u00c3\u007f\u00c3\u00e6k\u00ffT";
        FpsHudElement.listOfString_2[3] = "java/lang/Integer";
        FpsHudElement.listOfString_2[5] = "java/lang/Boolean";
        FpsHudElement.listOfString_2[6] = "java/lang/Void";
        FpsHudElement.listOfString_2[14] = "java/lang/Long";
    }

    @Subscribe
    private void setEventRender3D(EventRender3D object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x56237B174909L;
                boolean bl = FeaturelistHudElement.isEnabled_789();
                FpsHudElement fpsHudElement = object3;
                Object object3 = object;
                object2 = object = fpsHudElement;
                if (bl) break block2;
                if (!((Boolean)((FpsHudElement)object2).booleanSetting.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            super.doVoid_491();
        }
    }

    private void doVoid_491() {
        FpsHudElement fpsHudElement;
        block2: {
            long l;
            long l2 = longValue ^ 0x55A0FAC2677EL;
            long l3 = System.nanoTime();
            boolean bl = FeaturelistHudElement.isEnabled_789();
            FpsHudElement fpsHudElement2 = this;
            fpsHudElement = fpsHudElement2;
            fpsHudElement2.linkedList.add(l3);
            while (l3 - (l = fpsHudElement.linkedList.getFirst().longValue()) > CONST_1598) {
                FpsHudElement fpsHudElement3 = this;
                fpsHudElement = fpsHudElement3;
                fpsHudElement3.linkedList.remove();
                if (!bl) {
                    continue;
                }
                break block2;
            }
            fpsHudElement = this;
        }
        fpsHudElement.intValue_1 = fpsHudElement.linkedList.size();
    }

    public FpsHudElement() {
        long l = longValue ^ 0x7D36C513093CL;
        FpsHudElement fpsHudElement = this;
        long cfr_ignored_0 = 0x180C22CCCA9F5065L ^ l;
        long cfr_ignored_1 = 0xF0415E963B857D8L ^ l;
        super("FPS");
        FpsHudElement fpsHudElement2 = this;
        long cfr_ignored_2 = 0xC90336640CEC78FL ^ l;
        long cfr_ignored_3 = 0x58E800E883025B0EL ^ l;
        this.booleanSetting = new BooleanSetting("QuickUpdate", "Updates the fps counter at a faster rate", 3 >> 1);
        FpsHudElement fpsHudElement3 = this;
        long cfr_ignored_4 = 0x322741774EC3FDE4L ^ l;
        long cfr_ignored_5 = 0x238DDC69E085BD2AL ^ l;
        fpsHudElement2.booleanSetting_1 = new BooleanSetting("Statistics", "Shows minimum, maximum, and average", 3 >> 2);
        FpsHudElement fpsHudElement4 = this;
        this.linkedList = new LinkedList();
        FpsHudElement fpsHudElement5 = this;
        this.intList = new IntArrayList();
        this.intValue_1 = 2 & 5;
        this.setDescription(WindowViewHandlerBase.calcString_92("/k\bt\fjIi\fkIj\fz\u0006w\r"));
        fpsHudElement.setToggled((3 & 5) != 0);
        fpsHudElement.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
        Setting[] settingArray = new Setting[2];
        settingArray[3 >> 2] = this.booleanSetting;
        settingArray[3 >> 1] = this.booleanSetting_1;
        fpsHudElement.registerSettings(settingArray);
    }

    private static IdentifierException calcclass_151_232(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_363(byte[] byArray) {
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

    private static String calcString_364(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3FD1;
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
            FpsHudElement.listOfString_1[n2] = FpsHudElement.calcString_363(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_559(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = FpsHudElement.calcString_364(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_622(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_559(long l, long l2) {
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
            case 0 -> 27;
            case 1 -> 8;
            case 2 -> 20;
            case 3 -> 11;
            case 4 -> 62;
            case 5 -> 39;
            case 6 -> 35;
            case 7 -> 46;
            case 8 -> 41;
            case 9 -> 34;
            case 10 -> 0;
            case 11 -> 60;
            case 12 -> 2;
            case 13 -> 23;
            case 14 -> 37;
            case 15 -> 26;
            case 16 -> 16;
            case 17 -> 7;
            case 18 -> 61;
            case 19 -> 43;
            case 20 -> 56;
            case 21 -> 58;
            case 22 -> 40;
            case 23 -> 50;
            case 24 -> 9;
            case 25 -> 22;
            case 26 -> 49;
            case 27 -> 53;
            case 28 -> 32;
            case 29 -> 47;
            case 30 -> 30;
            case 31 -> 3;
            case 32 -> 51;
            case 33 -> 24;
            case 34 -> 44;
            case 35 -> 12;
            case 36 -> 29;
            case 37 -> 25;
            case 38 -> 54;
            case 39 -> 4;
            case 40 -> 52;
            case 41 -> 18;
            case 42 -> 15;
            case 43 -> 28;
            case 44 -> 14;
            case 45 -> 57;
            case 46 -> 1;
            case 47 -> 19;
            case 48 -> 59;
            case 49 -> 6;
            case 50 -> 45;
            case 51 -> 42;
            case 52 -> 33;
            case 53 -> 48;
            case 54 -> 13;
            case 55 -> 55;
            case 56 -> 17;
            case 57 -> 38;
            case 58 -> 5;
            case 59 -> 21;
            case 60 -> 63;
            case 61 -> 31;
            case 62 -> 10;
            default -> 36;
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
        FpsHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_492() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ">\u0013+mUf\"\t)1Or2\nb Ha4O97N\u007f\"O\u001c\"Na";
        objectArray[1] = "\u0002\u001bH\u001d7\u0018\t\u0014YRJ\u0000\u001a\u0013P\u001b";
        objectArray[2] = "0_XH_w,EZ\u0014Ec<F\u0011\u0005Ak:CKHDo/A\u0011\u0109";
        objectArray[3] = Integer.TYPE;
        FpsHudElement.listOfString_2[3] = "java/lang/Integer";
        objectArray[4] = "|%3~c\b`?1\"y\u001cp<z3}\u0014v9 ~p\rzy25p\tf%1~y\bwy\u001c%u8\u007f295\u007f\t";
        objectArray[5] = Boolean.TYPE;
        FpsHudElement.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = Void.TYPE;
        FpsHudElement.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "@c\u0018rv0Kl\t=\u001a3En\u000br6";
        objectArray[8] = "\nf8:\u001fn\u0016|:f\u0005z\u0006\u007fqw\u0001r\u0000z+:\fk\f:9q\fo\u0010f::\u0005n\u0001:\u0017a\t^\tq2q\u0003oAG1u\u001dK\n}1`";
        objectArray[9] = "|\u0003\u000b8 ^`\u0019\td:Jp\u001aBu>Bv\u001f\u001883[z_\u0019\u007f|\\z\u001f\by%\u0005D\u0018\u0002r=\\E\u0018\ta\u001aJ}\u0015\u0000s ir\u0002\t";
        objectArray[10] = "5?\u001e\u0012\u0018b)%\u001cN\u0002v9&W_\u0005e?c\nY\u001ec3#\u001e\u0012(x5!\u001c]\u0004D?9\rU\u0004p";
        objectArray[11] = "xPKaYIdJI=C]tI\u0002,DNr\fJ*JHbPIabzrCX:YYTMB)B[bPM-GY";
        objectArray[12] = "|sRPI_UJNJK\u0003O^^I\u0000\u0012HMX\f]\u0014SKTLI_tZIVG\u001f@\u0004";
        objectArray[13] = "g\u001dP=\u0019\u000fl\u0012Ar{\fc\u001b";
        objectArray[14] = Long.TYPE;
        FpsHudElement.listOfString_2[14] = "java/lang/Long";
        objectArray[15] = "\b>qQ3\u0004\b>f\r?\u000b\u0012uf\u0013?\u001e\u0015\u00044Jo";
        objectArray[16] = "\u001cc&\tA\u000e\u0002k<F#\u0012\u0018i5\f#\u0012\u0005v";
        objectArray[17] = "7lu\b|L<cdG\u001dB7h`\u001d";
        objectArray[18] = "$e-\u007f(\u001e/j<0U\u000b=p>s";
        objectArray[19] = "^=+DD@B')\u0018^TR$b\tZ\\T!8D_XA#b\u0164";
        objectArray[20] = "\u00001\u0004Z]N\u000b>\u0015\u0015:L\u001e5\u0015^\u0001";
        objectArray[21] = "^N\u0017kE\rBT\u00157_\u0019RW^&X\nT\u0012\u0003 C\fXR\u0017kd\u001dEH\u0019+P";
        objectArray[22] = "I\u0005&M]\u0011I\u00051\u0011Q\u001eSN1\u000fQ\u000bT?aR\u0000";
        objectArray[23] = "m\u000b[/^(\u0018+P Ogy%[+K=\r";
        objectArray[24] = "C\u001f3\u0014u5_\u00051Ho!O\u0006zYk)I\u0003 \u0014f0EC\u0013Vh\"M\u0001'";
        objectArray[25] = "s\u0011ieK\bm\u0019s*\u0006\u0012w\u0013jv\u0017\u0018w\u00041P\f\u0010|%qm\u0011";
        objectArray[26] = "D\f\u001a/\u0016z@\u0011\u001a>\u000bz\u0003\u001eU)\ffY\u0011Xt\u0011}Y\u000b\u001a\u0013\u0016ga\u0011G.";
        objectArray[27] = "\u001c\b!_*)\u0018\u0015!N7)[\u001anY05\u0001\u0015c\u0004-.\u0001\u000f!c*49\u0015|^\r4\u0010\u000en^+2";
        objectArray[28] = "X\u0003#k\rJF\u000b9$jKW\u00104~LM";
        objectArray[29] = "6ix\u007fV\u00023t)\u001d\u0006p*%~v\u0013\tft`\u001dZM=s d\u0016\u001c#\u0018";
        objectArray[30] = "Z)/\t&#@}1PG6]\u000b?\u000b 1:$=\u0014{6_t6\u0013%JS&/Q;/\u0003-(\u000fG";
        objectArray[31] = "\u001b\u001d*?h,\u0015I!7\n<\u001fGlbM,v\u0019,51'GOhe6B\u001b\u001d*?h,\u0015I!7\n";
        objectArray[32] = "\u001e@\n\u001f\u0003&R\u0011\u0014tD6\n\u0000\u00003T_T@WO_n\u0002\u0004\u0007H:/S\u001a\u0006MCc\u0002\u0004m";
        objectArray[33] = "Ry{G\u0013:Ay}\u0013\",R}@AF>R\u0001tU^![\u007f~YD)?";
        objectArray[34] = "Yw?\u0001\u0002XC#!XcjtX\u0001#/j9s\"\u001c\u0007PPiv\u0002^";
        objectArray[35] = "7\u0005\b[:{*\u0005NX\\z;\u000bU\u001d1A0\u00122Ya:m\u000b\u0003\u000f%jjn\b^f;3_^\u001a6<V";
        objectArray[36] = "f&\\-SY{&\u001a.5Kk!f/\b\u0018<(WyLH;M]e\u000e\u0018z*\u001cvO\u0013\u0007";
        objectArray[37] = "\u0000\u0012:Gr\u0017\u001d\u0012|D\u0014\r\u001d\u0014z\u0016h\u000b\u001bybAv\u001c\u0013\u0004|@y\u0010a";
        objectArray[38] = "BpC7-9\u001f4\u001e+V~|\u007fC5=k\u00053\u0012+V\"Ah\u0015k/n\u0010v~";
        objectArray[39] = "*CgZ\u0016o{B ^*\u020eF\u0014)\b\u0010c!U:I\u001b\u001e";
        objectArray[40] = "7*\r&j<2/\u0010*W*8&\u0011\u001b=1)4\te7=3<m";
        objectArray[41] = "s}\u0017\u0017!C%h\u0005\u0011KMp~\tI'\u007f!=T\u001fz('?S\u0015.\u0019q{\u0003\u0012K";
        objectArray[42] = "7RF\u001f|CfS\u0001\u001b@\u0524[\u0005\bMzO<D\u001b\fq2";
        objectArray[43] = "L\u0014\u0000\u000e\u0010WMR]\u001b|\u0246u\f\u000fPD\u0000\u000e\u0011\u000f\u0016G";
        objectArray[44] = "/tnn,6! efN9$6\u000b7*%/Joctc'{9'$dB";
        objectArray[45] = "\u00190M=8AK)\u0015(\u0005YC7\u0013<lUz9\u0013,h3\u001f LkxT^3\r`\u0005";
        objectArray[46] = "E~\u0016?\u0000\u001fD8K*l\u0160|=OaWKMk\u000b1P";
        objectArray[47] = "obk.f7320\u007fW-237j+:%\u0007;m+693-\u0011g-2cf|17' V->=/,:k63=\\";
        objectArray[48] = "\u0007!ZFXT\u0002$GJeD\f&|\u0016\u0015XefJ@_Y\u0002'Y\u0001T$";
        objectArray[49] = "NiCP\u0019uO/\u001eEu\u04b9w,N^\u00054\u001bjFP\u0017D";
        objectArray[50] = "GN\u0018O\u0015@F\bEZy\u0261~\rA\u0011B\u0014O[\u0005AE";
        objectArray[51] = "9:fP)\u0002ma/\u0015PA>ns\u0017=;9vh\u000b4E3zr\u0003P";
        objectArray[52] = "2\u001d\u0004/M{?A\t36zdD\u0000\u0013_z~Oo$]g?^\ntV`a\"";
        objectArray[53] = "WGSK0?V\u0001\u000e^\\dnWP_g6^G]V-\u000e\u0007YG\u0014d>\u0017TN^\\";
        objectArray[54] = "F}A_\r=G;\u001cJa\u03c1\u007f>\u0018\u0001ZiNh\\Q]";
        objectArray[55] = "ILD^$BH\n\u0019KH\u0431p\u000f\u001d\u0000s\u0016AYYPt";
        objectArray[56] = "c\u0000%\txt7[lL\u0001$e]WZ|1kU)Pp+c1l@:wtV-S{|\t";
        objectArray[57] = "u\r\t\u001b6\u001a)_RN\r\r#\u001a6\u0015b\u0019*\u000b\u0006r6\u0006u\\\u0017\u0015w\u00154WjNd\u001c>\u0016\u0006\bl\u0012,f";
        objectArray[58] = "Ouy\u000f|B\u001dl!\u001aAN\u001bq>\u000e\u0006^r.3X{M\u0015o \u0019p0Ouy\u000f|B\u001dl!\u001aA";
        objectArray[59] = "\u001cB7rI)H\u0019~70k\u0017\u0001(K\n-LH z\\i\u001cOE";
        objectArray[60] = "jv\td.%n#T{J\u001b\u0013\u001e>O\u0007\t\bFW;*(0$Snw7";
        objectArray[61] = "\u0013_zf7i\u0001F=`Mj\u0011Y%\u0001,i\u0015?+640\u0004Z{=3nx";
        objectArray[62] = "\tmP}reU?\u000b(Ir_z\u007fy2bHgKh(nT\u0006C).b\u000b\u007f\u000fx0\t\u000eoYd9eHgWvI";
        objectArray[63] = "Nc\u000f\u00127n\u001a8FWN8I.3J4,XR\u0017V25@,\u001dZ(=$";
        objectArray[64] = "\".A>Q\u001c#h\u001c+=\u0385\u001bh\u0014;\u0007Bt=@>\u0002";
        objectArray[65] = "G5|eF\nFs!p*\u0223~&)s\u0013BGrr:V";
        objectArray[66] = "N\"&\u000bYKOd{\u001e5\u015ew2)\u0016\t\u0006\u0012b\"\u0011W";
        objectArray[67] = "(d;.+{)\"f;G\u0227\u0011\"n+}%~w:.x";
        objectArray[68] = "I~`\u0019.P\u0005/~ryNC&n\u000e\u0017Y\u0004$lKn\u0015U:\u0007\u001d*\u0011S=6JfPHCwOpB\u0000:;\u001en)";
        objectArray[69] = "1vu|lH<*x`\u0017Si-csPC\u0000 ug+Qep~`u-1vu|lH<*x`\u0017";
        objectArray[70] = "fX*<\u000b0{\u0003!?y/ma!%\u0007sl\nw0\u0015u";
        objectArray[71] = "i\u0005^Mpk5W\u0005\u0018K|?\u0012fB\"\u007f\n\t\\B7\u0007l^]K/eh\u000b\u0000TK;;\u0004MT'}3\n_$";
        Object[] objectArray2 = objectArray;
        objectArray[72] = "wx:#+\bjx| M\bwam\u001bwN,(e*!\n|/\u0000";
    }

    private static Class calcClass_432(long l, long l2) {
        Class<?> clazz = null;
        int n = FpsHudElement.calcInt_559(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            FpsHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1296(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1297(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1298(long l, long l2) {
        int n = FpsHudElement.calcInt_559(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = FpsHudElement.calcClass_432(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = FpsHudElement.calcClass_432(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = FpsHudElement.calcField_1296(clazz3, string2, clazz2)) != null) {
                    FpsHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = FpsHudElement.calcField_1297(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        FpsHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = FpsHudElement.calcClass_432(1204108062895271L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1296(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1297(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1298(long l, long l2) {
        int n = FpsHudElement.calcInt_559(l, l2);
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
                clazz3 = FpsHudElement.calcClass_432(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = FpsHudElement.calcClass_432(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = FpsHudElement.calcMethod_1296(clazz, string, clazz2, n2, classArray2)) != null) {
                        FpsHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = FpsHudElement.calcClass_432(1204108062895271L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = FpsHudElement.calcMethod_1297(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        FpsHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = FpsHudElement.calcClass_432(1204108062895271L, 0L);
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

    private static MethodHandle calcMethodHandle_432(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e8' || c == '\u00f3' || c == '\u00c3' || c == '\u00d1') {
                field = FpsHudElement.calcField_1298(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e8' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c3' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = FpsHudElement.calcMethod_1298(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'm' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_560(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = FpsHudElement.calcMethodHandle_432(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_623(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(FpsHudElement.class, "calcObject_559", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(FpsHudElement.class, "calcObject_560", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

