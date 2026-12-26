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
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketType;
import org.rusherhack.client.FileInputStreamUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.BooleanSetting;
import org.rusherhack.client.impl.BooleanSetting10;
import org.rusherhack.client.impl.BooleanSetting5;
import org.rusherhack.client.impl.BooleanSetting9;
import org.rusherhack.client.impl.CipherUtil26;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VoidUtil8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class AnimationUtil
extends ToggleableModule {
    private final org.rusherhack.core.setting.BooleanSetting booleanSetting;
    private final HashMap<PacketType<?>, org.rusherhack.core.setting.BooleanSetting> hashMap;
    private final org.rusherhack.core.setting.BooleanSetting booleanSetting_1;
    private final org.rusherhack.core.setting.BooleanSetting booleanSetting_2;
    private final HashMap<PacketType<?>, org.rusherhack.core.setting.BooleanSetting> hashMap_1;
    private final org.rusherhack.core.setting.BooleanSetting booleanSetting_3;
    public static AnimationUtil animationUtil;
    private final org.rusherhack.core.setting.BooleanSetting booleanSetting_4;
    private final StringSetting stringSetting;
    private final StringSetting stringSetting_1;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public AnimationUtil() {
        block5: {
            PacketType<?> class_91452;
            Map.Entry<PacketType<?>, Supplier<String>> entry;
            Iterator<Map.Entry<PacketType<?>, Supplier<String>>> iterator;
            Iterator<Map.Entry<PacketType<?>, Supplier<String>>> iterator2;
            int n;
            AnimationUtil animationUtil;
            block4: {
                long l = longValue ^ 0x29DEB89F9280L;
                animationUtil = this;
                int n2 = VoidUtil8.getInt_78();
                AnimationUtil animationUtil2 = animationUtil;
                AnimationUtil animationUtil3 = animationUtil;
                long cfr_ignored_0 = 0x348A95195BA74208L ^ l;
                long cfr_ignored_1 = 0x732E9BEE2B5CCC4DL ^ l;
                super("AntiPacket", "Allows you to cancel certain packets", ModuleCategory.MISC);
                AnimationUtil animationUtil4 = animationUtil;
                long cfr_ignored_2 = 0x3C35C3A2658EFDA0L ^ l;
                animationUtil3.booleanSetting = new org.rusherhack.core.setting.BooleanSetting("Debug", 3 >> 2);
                AnimationUtil animationUtil5 = animationUtil;
                long cfr_ignored_3 = 0x233315D35ECA02F3L ^ l;
                animationUtil4.booleanSetting_3 = new org.rusherhack.core.setting.BooleanSetting("Clientbound", (3 ^ 3) != 0);
                AnimationUtil animationUtil6 = animationUtil;
                long cfr_ignored_4 = 0x44B06E7B52006A7FL ^ l;
                animationUtil3.booleanSetting_1 = new org.rusherhack.core.setting.BooleanSetting("Serverbound", (3 & 4) != 0);
                AnimationUtil animationUtil7 = animationUtil;
                long cfr_ignored_5 = 0x4C6D27FB35A0793FL ^ l;
                animationUtil3.booleanSetting_4 = new BooleanSetting10(animationUtil, "Toggle All", (Boolean)((3 ^ 3) != 0));
                AnimationUtil animationUtil8 = animationUtil;
                long cfr_ignored_6 = 0x609FB38BCAAF66DAL ^ l;
                animationUtil3.booleanSetting_2 = new BooleanSetting9(animationUtil, "Toggle All", (Boolean)((2 & 5) != 0));
                AnimationUtil animationUtil9 = animationUtil;
                long cfr_ignored_7 = 0x7AA74452F84BB3DEL ^ l;
                animationUtil3.stringSetting_1 = new StringSetting("Search", "");
                AnimationUtil animationUtil10 = animationUtil;
                long cfr_ignored_8 = 0x68B36B26D2DD0407L ^ l;
                animationUtil3.stringSetting = new StringSetting("Search", "");
                AnimationUtil animationUtil11 = animationUtil;
                animationUtil3.hashMap_1 = new HashMap();
                AnimationUtil animationUtil12 = animationUtil;
                animationUtil3.hashMap = new HashMap();
                AnimationUtil.animationUtil = animationUtil3;
                animationUtil3.stringSetting_1.setParent(animationUtil.booleanSetting_3);
                animationUtil3.booleanSetting_4.setParent(animationUtil.booleanSetting_3);
                animationUtil3.stringSetting.setParent(animationUtil.booleanSetting_1);
                animationUtil2.booleanSetting_2.setParent(animationUtil.booleanSetting_1);
                animationUtil2.stringSetting_1.setShouldSerialize((3 ^ 3) != 0);
                animationUtil.booleanSetting_4.setShouldSerialize(3 >> 2);
                animationUtil.stringSetting.setShouldSerialize((3 & 4) != 0);
                animationUtil.booleanSetting_2.setShouldSerialize(5 >> 3);
                AnimationUtil animationUtil13 = animationUtil;
                animationUtil13.booleanSetting_3.getSubSettings().add(2 & 5, animationUtil.booleanSetting_4);
                AnimationUtil animationUtil14 = animationUtil;
                animationUtil13.booleanSetting_3.getSubSettings().add(5 >> 3, animationUtil14.stringSetting_1);
                animationUtil14.booleanSetting_1.getSubSettings().add(3 ^ 3, animationUtil.booleanSetting_2);
                animationUtil13.booleanSetting_1.getSubSettings().add(3 & 4, animationUtil.stringSetting);
                Setting[] settingArray = new Setting[3 >> 1];
                settingArray[3 ^ 3] = animationUtil.booleanSetting;
                animationUtil2.registerSettings(settingArray);
                n = n2;
                iterator = iterator2 = CipherUtil26.CONST_3210.entrySet().iterator();
                while (iterator.hasNext()) {
                    entry = iterator2.next();
                    class_91452 = entry.getKey();
                    JsonSerializable jsonSerializable = this = new BooleanSetting5(animationUtil, class_91452.id().method_12832(), (2 & 5) != 0, entry);
                    ((org.rusherhack.core.setting.BooleanSetting)jsonSerializable).setVisibility(() -> animationUtil.lambda$new$0((org.rusherhack.core.setting.BooleanSetting)jsonSerializable));
                    animationUtil.hashMap_1.put(class_91452, (org.rusherhack.core.setting.BooleanSetting)this);
                    Setting[] settingArray2 = new Setting[3 >> 1];
                    settingArray2[3 & 4] = this;
                    animationUtil.booleanSetting_3.addSubSettings(settingArray2);
                    iterator = iterator2;
                    if (n == 0) {
                        continue;
                    }
                    break block4;
                }
                iterator = CipherUtil26.CONST_3211.entrySet().iterator();
            }
            Iterator<Map.Entry<PacketType<?>, Supplier<String>>> iterator3 = iterator2 = iterator;
            while (iterator3.hasNext()) {
                entry = iterator2.next();
                class_91452 = entry.getKey();
                JsonSerializable jsonSerializable = this = new BooleanSetting(animationUtil, class_91452.id().method_12832(), 5 >> 3, entry);
                ((org.rusherhack.core.setting.BooleanSetting)jsonSerializable).setVisibility(() -> animationUtil.lambda$new$1((org.rusherhack.core.setting.BooleanSetting)jsonSerializable));
                animationUtil.hashMap.put(class_91452, (org.rusherhack.core.setting.BooleanSetting)this);
                Setting[] settingArray = new Setting[4 ^ 5];
                settingArray[5 >> 3] = this;
                animationUtil.booleanSetting_1.addSubSettings(settingArray);
                if (n == 0) {
                    iterator3 = iterator2;
                    continue;
                }
                break block5;
            }
            FileInputStreamUtil.setRunnable(() -> {
                long l = longValue ^ 0x7D5FB87D2E99L;
                this.booleanSetting_3.getSubSettings().sort(Comparator.comparing(Setting::getDisplayName));
                this.booleanSetting_1.getSubSettings().sort(Comparator.comparing(Setting::getDisplayName));
            });
            Setting[] settingArray = new Setting[2];
            settingArray[3 ^ 3] = animationUtil.booleanSetting_3;
            settingArray[5 >> 2] = animationUtil.booleanSetting_1;
            animationUtil.registerSettings(settingArray);
        }
    }

    @Subscribe
    private void setEventPacketSend(EventPacket$Send eventPacket$Send) {
        block8: {
            boolean bl;
            long l;
            block7: {
                l = longValue ^ 0x74C87DF97B9L;
                int n = VoidUtil8.getInt_79();
                Packet<?> class_25962 = class_25963;
                if (!((Boolean)class_25962.booleanSetting_1.getValue()).booleanValue()) {
                    return;
                }
                Packet<?> class_25963 = eventPacket$Send.getPacket();
                bl = class_25962.hashMap.containsKey(class_25963.method_65080());
                if (n != 0) {
                    if (!bl) {
                        return;
                    }
                    bl = (Boolean)class_25962.hashMap.get(class_25963.method_65080()).getValue();
                }
                if (n == 0) break block7;
                if (!bl) break block8;
                bl = (Boolean)class_25962.booleanSetting.getValue();
            }
            if (bl) {
                long cfr_ignored_0 = 0x7962B1E951C65032L ^ l;
                ChatUtils.print("Cancelled " + String.valueOf(class_25963.method_65080().id()));
            }
            eventPacket$Send.setCancelled(5 >> 2);
        }
    }

    private /* synthetic */ boolean lambda$new$1(org.rusherhack.core.setting.BooleanSetting jsonSerializable) {
        long l = longValue ^ 0x6E77D264D009L;
        AnimationUtil animationUtil = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = animationUtil;
        return ((Setting)jsonSerializable2).getDisplayName().toLowerCase().contains(((String)((AnimationUtil)jsonSerializable).stringSetting.getValue()).toLowerCase());
    }

    @Subscribe
    private void setEventPacketReceive(EventPacket$Receive eventPacket$Receive) {
        block8: {
            boolean bl;
            long l;
            block7: {
                l = longValue ^ 0x701AED1D0C7L;
                int n = VoidUtil8.getInt_78();
                Packet<?> class_25962 = class_25963;
                if (!((Boolean)class_25962.booleanSetting_3.getValue()).booleanValue()) {
                    return;
                }
                Packet<?> class_25963 = eventPacket$Receive.getPacket();
                bl = class_25962.hashMap_1.containsKey(class_25963.method_65080());
                if (n == 0) {
                    if (!bl) {
                        return;
                    }
                    bl = (Boolean)class_25962.hashMap_1.get(class_25963.method_65080()).getValue();
                }
                if (n != 0) break block7;
                if (!bl) break block8;
                bl = (Boolean)class_25962.booleanSetting.getValue();
            }
            if (bl) {
                long cfr_ignored_0 = 0x3A6B1655459C77B8L ^ l;
                ChatUtils.print("Cancelled " + String.valueOf(class_25963.method_65080().id()));
            }
            eventPacket$Receive.setCancelled((2 ^ 3) != 0);
        }
    }

    private /* synthetic */ boolean lambda$new$0(org.rusherhack.core.setting.BooleanSetting jsonSerializable) {
        long l = longValue ^ 0x775CC34EEE33L;
        AnimationUtil animationUtil = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = animationUtil;
        return ((Setting)jsonSerializable2).getDisplayName().toLowerCase().contains(((String)((AnimationUtil)jsonSerializable).stringSetting_1.getValue()).toLowerCase());
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                AnimationUtil.longValue = VectorUtil.calcUtil3_2(-1629132847393620799L, -4173801454835416481L, MethodHandles.lookup().lookupClass()).calcLong_10(33203538001731L);
                AnimationUtil.listOfObject = new Object[86];
                AnimationUtil.listOfString_2 = new String[86];
                AnimationUtil.doVoid_344();
                AnimationUtil.map = new HashMap<K, V>(13);
                var0 = AnimationUtil.longValue ^ 70604132298160L;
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
                var9_3 = new String[11];
                var7_4 = 0;
                var6_5 = "G\u0085\u00dd\u001cBG.\u0096\u00e0\u0094:f\u00e9\u00f8\u00fa\u001e!\u00cb\u0011\u0019^\u00bd\u00e3F +\u0003\u00a4F\u00df\u0093sw\u0080E\u00b1\u009b\u00b2\u00a5@\u00c4\u00c5\u008bm\u00f5\u00f7_\u00e8\u00b7mz\u0004\\\u0094\u00a0\u00a3-\u0010\u00d7\u00ba\u0013]\u0012\u0096\u00f9\u0099\u00a6gjI-C\u00ae\u001b \u00f1\u00db~!hi\u00c5R\u0011\u00df\u00dfi,<n?\u000f\u0099W/\u00be\u00c5c\u0090\u008c\\\bw\u00bb\u00fe\u008f2\u0018M\u00f2\u00bb\u00c0L;\u001a\u00a0S\u00da\u0095;@\t\u00ae\u00dd\u00bc\u00eb14d\u00a4\u00df. \u000bk$\u0099\u00d78\u00cb\u00f5y\t\u00b3\t\u0097\u00ccc;\u00d7\u00f7P\u009c\u00fc\u00e27Y9;\\g\u00ec\u001fW\b\u0010V\u00e5\u00963\u00ed\u0097@\\x\u00ca\u00d9?\u00fa5\rb@\u00fe\u00a7+Ib/\u00ea\u00b9K\u00f6\u00e4\u000b\u00d3\u0085\u00ca\u0095\u00b4\u008f\u00f6\u009f\u00fe\u0001\u00ca\u00a3j\u00c2\u00bd0\u00fe\u00a3\u00c1\u00cf\u0011\u007f\u00dc\u00e7\u0084\u009fH\u008a\u00ad\u0015q\u0090\u00c1n\u00ef]\u00ceyH\u00b3\u00d5'N\u0002\u001b\u009b{\u00a9\u00fd7\u00ce\u00ce\u0010\u00f5\u00e7\u0098G\u00fa\u001f\u009a\u00b9I \u00b3,\u001c\u00e4\u00ef\u001a";
                var8_6 = "G\u0085\u00dd\u001cBG.\u0096\u00e0\u0094:f\u00e9\u00f8\u00fa\u001e!\u00cb\u0011\u0019^\u00bd\u00e3F +\u0003\u00a4F\u00df\u0093sw\u0080E\u00b1\u009b\u00b2\u00a5@\u00c4\u00c5\u008bm\u00f5\u00f7_\u00e8\u00b7mz\u0004\\\u0094\u00a0\u00a3-\u0010\u00d7\u00ba\u0013]\u0012\u0096\u00f9\u0099\u00a6gjI-C\u00ae\u001b \u00f1\u00db~!hi\u00c5R\u0011\u00df\u00dfi,<n?\u000f\u0099W/\u00be\u00c5c\u0090\u008c\\\bw\u00bb\u00fe\u008f2\u0018M\u00f2\u00bb\u00c0L;\u001a\u00a0S\u00da\u0095;@\t\u00ae\u00dd\u00bc\u00eb14d\u00a4\u00df. \u000bk$\u0099\u00d78\u00cb\u00f5y\t\u00b3\t\u0097\u00ccc;\u00d7\u00f7P\u009c\u00fc\u00e27Y9;\\g\u00ec\u001fW\b\u0010V\u00e5\u00963\u00ed\u0097@\\x\u00ca\u00d9?\u00fa5\rb@\u00fe\u00a7+Ib/\u00ea\u00b9K\u00f6\u00e4\u000b\u00d3\u0085\u00ca\u0095\u00b4\u008f\u00f6\u009f\u00fe\u0001\u00ca\u00a3j\u00c2\u00bd0\u00fe\u00a3\u00c1\u00cf\u0011\u007f\u00dc\u00e7\u0084\u009fH\u008a\u00ad\u0015q\u0090\u00c1n\u00ef]\u00ceyH\u00b3\u00d5'N\u0002\u001b\u009b{\u00a9\u00fd7\u00ce\u00ce\u0010\u00f5\u00e7\u0098G\u00fa\u001f\u009a\u00b9I \u00b3,\u001c\u00e4\u00ef\u001a".length();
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
                    var9_3[var7_4++] = AnimationUtil.calcString_211(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "^D\u00a3\u000b\u00c5\u00d2\u00b6\u0011\u0019JI\u001e\u00f4\u0003\u00aa\u00bb\u00ed\u00b1%5\u00fdi\u0097@\u00f4\u00a7\u00aa\u00a5$ok9\u0018\u0088\u00ecb\u00fe{\"W\u0094{+\u00a3nX[\u0094\u0094\u00b4x\u00f3\u00b1\u0001\u00d8{\u00f5";
                    var8_6 = "^D\u00a3\u000b\u00c5\u00d2\u00b6\u0011\u0019JI\u001e\u00f4\u0003\u00aa\u00bb\u00ed\u00b1%5\u00fdi\u0097@\u00f4\u00a7\u00aa\u00a5$ok9\u0018\u0088\u00ecb\u00fe{\"W\u0094{+\u00a3nX[\u0094\u0094\u00b4x\u00f3\u00b1\u0001\u00d8{\u00f5".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = AnimationUtil.calcString_211(var10_9).intern();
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
        AnimationUtil.listOfString = var9_3;
        AnimationUtil.listOfString_1 = new String[11];
        AnimationUtil.listOfString[8] = "\u00b3<\u00a0%\u009d\u00b6\u00d1'";
        AnimationUtil.listOfString_2[7] = "java/lang/Integer";
        AnimationUtil.listOfString_2[14] = "java/lang/Boolean";
        AnimationUtil.listOfString_2[16] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_160(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_211(byte[] byArray) {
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

    private static String calcString_212(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x78F5;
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
            AnimationUtil.listOfString_1[n2] = AnimationUtil.calcString_211(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_380(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = AnimationUtil.calcString_212(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_402(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_355(long l, long l2) {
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
            case 0 -> 54;
            case 1 -> 4;
            case 2 -> 59;
            case 3 -> 50;
            case 4 -> 0;
            case 5 -> 1;
            case 6 -> 56;
            case 7 -> 9;
            case 8 -> 17;
            case 9 -> 29;
            case 10 -> 24;
            case 11 -> 51;
            case 12 -> 22;
            case 13 -> 6;
            case 14 -> 40;
            case 15 -> 2;
            case 16 -> 41;
            case 17 -> 10;
            case 18 -> 57;
            case 19 -> 55;
            case 20 -> 15;
            case 21 -> 26;
            case 22 -> 16;
            case 23 -> 35;
            case 24 -> 18;
            case 25 -> 21;
            case 26 -> 19;
            case 27 -> 63;
            case 28 -> 62;
            case 29 -> 60;
            case 30 -> 43;
            case 31 -> 12;
            case 32 -> 38;
            case 33 -> 46;
            case 34 -> 52;
            case 35 -> 39;
            case 36 -> 30;
            case 37 -> 47;
            case 38 -> 42;
            case 39 -> 58;
            case 40 -> 8;
            case 41 -> 5;
            case 42 -> 28;
            case 43 -> 61;
            case 44 -> 3;
            case 45 -> 33;
            case 46 -> 49;
            case 47 -> 37;
            case 48 -> 13;
            case 49 -> 36;
            case 50 -> 20;
            case 51 -> 7;
            case 52 -> 48;
            case 53 -> 31;
            case 54 -> 32;
            case 55 -> 53;
            case 56 -> 27;
            case 57 -> 23;
            case 58 -> 14;
            case 59 -> 25;
            case 60 -> 45;
            case 61 -> 44;
            case 62 -> 34;
            default -> 11;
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
        AnimationUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_344() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "PjF~\r\u0012[eW1p\nHb^x";
        objectArray[1] = "*Wy1>=!Xh~_3*Sl$";
        objectArray[2] = "`Q\n/Ug|K\bsOslHCbH`j\r\u001edSffM\n/tw{W\u0004o@";
        objectArray[3] = "\fweVN`\u0010mg\nTt\u0000n,\u001bP|\u0006kvVUx\u0013i,\u000b";
        objectArray[4] = ")Kx+$z5Qzw>n%R1f9}#\u0017l`\"{/Wx+\u0014`)Uzd8\\#Mkl8h";
        objectArray[5] = "86f&54&>|iS !?]&k";
        objectArray[6] = "\r\u007foE'{\u0011em\u0019=o\u0001f&\b9g\u0007c|E<c\u0012a&\u0317";
        objectArray[7] = Integer.TYPE;
        AnimationUtil.listOfString_2[7] = "java/lang/Integer";
        objectArray[8] = ")\u0013&w\u0015]5\t$+\u000fI%\no:\u000bA#\u000f5w\u0006X/O$/\u0002F2\u0012o7\u0002\\1\u000e32Im0\u0004/-7I%\n$-";
        objectArray[9] = "77\u0000\u0001 \u000f77\u0017],\u0000-|\u0017C,\u0015*\rF\u001atP";
        objectArray[10] = "(ps>f!(pdbj.2;d|j;5J>!?}";
        objectArray[11] = "pDz2F\npDmnJ\u0005j\u000fmpJ\u0010m~<%\u001dS";
        objectArray[12] = ".\u007f\n2\u00078.\u007f\u001dn\u000b744\u001dp\u000b\"3EO)[";
        objectArray[13] = "\u000b;r.\u0014Y\u00004caxZ\u000e6a.T";
        objectArray[14] = Boolean.TYPE;
        AnimationUtil.listOfString_2[14] = "java/lang/Boolean";
        objectArray[15] = "3\u0015+icJ/\u000f)5y^?\fb$~M9I)1tQ(I8>aZr\":\"\u007fK\u001f\u0006\"$tS0\u0006.+t";
        objectArray[16] = Void.TYPE;
        AnimationUtil.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "JPy:\u0012!VJ{f\b5FI0w\f=@Lj:\u0001$L\fk`\t8V\f]|\u0001 pVwx\u0013";
        objectArray[18] = "S\u0010|P/SO\n~\f5G_\t5\u001d2TYLh\u001b)RU\f|P\u000eRN\u000bu\u0019\u000eCH\u0016r\u0010:";
        objectArray[19] = "E[uU|\u0002NTd\u001a\u0011\u0006NHPQ#\u001bJT`Q";
        objectArray[20] = "\u0014Fk5\u00165\nNqzt)\rS";
        objectArray[21] = "Rv#3&FL~9|K\\Ug4 iGWe";
        objectArray[22] = "AZCX\u00165_RY\u0017^5EXAPW.\u0005}@W[4BT[";
        objectArray[23] = "\u0001\u001e\u0013H?\u0018('\u000fR=D23\u001fQvU5 \u0019\u0014+S.&\u0015T?\u0018\t7\bN1X=i";
        objectArray[24] = "<baok? xc3q+0{(\"u#6~rox::>`$x>&bcot%7ej$7\u0007<ts-|\t2dc&v8*";
        objectArray[25] = "2)'aJ\u0003.3%=P\u0017>0n,T\u001f854aQ\u001b-7n\u047d";
        objectArray[26] = "FKK@V\u0004XCQ\u000f1\u0005IX\\U\u0017\u0003";
        objectArray[27] = "pE\fD\u0007UnM\u0016\u000bOUtG\u000eLFN4f\u0015JEE{J)PYPvM\u001fW";
        objectArray[28] = "\u0011kT,\u0012W\rqVp\bC\u001dr\u001da\fK\u001bwG,\u0001R\u00177Ug\u0001V\u000bkV,\rM\u001al_gNo\u0011}Fn\u0005";
        objectArray[29] = "3$/\u0018oP\u001a\u001d3\u0002m\f\u0000\t#\u0001&\u001d\u0007\u001a%D{\u001b\u001c\u001c)\u0004oP;\r4\u001ea\u0010\u000fS";
        objectArray[30] = "Br,\fI\u000f\\z6C*\u001bX7\u001f\u0003\u0013\bQ";
        objectArray[31] = "9\b\\+d\u001c'\u0000Fd\u0019\f'";
        objectArray[32] = "z\u0014\u0002+,Mf\u000e\u0000w6Yv\rKf2Qp\b\u0011+\u0176";
        objectArray[33] = "Iu-J\u001e\u0013Bz<\u0005b\nMz:I\\\u001a";
        objectArray[34] = "~bt0arbxvl{fr{=}|ut>rpzjpdzq})P~zsrsx\u007f}";
        objectArray[35] = "\u0017\bw\u0001e.\u000b\u0012u]\u007f:\u001b\u0011>L{2\u001d\u0014d\u0001~6\b\u0016>\u0386";
        objectArray[36] = "\u0014q76\u0010{\u0015\",ez0B7\u000bg\u001d6K'\u000bj\u0000*F/1u\u0017K\u001e:0zF!Hu<dzp\u0015,amJqF72\u0007";
        objectArray[37] = "*\u0015SO1+%N\u0002_[0+Qg_<6\"AgR!*/I]M6Kw\\\\Bg!!\u0013P\\['~BLU;(%\u0013\\?";
        objectArray[38] = "H-0#CaB)-*=\u0149r*jt\fvB+9o_";
        objectArray[39] = "w\u001eHQ!\u000b(G]V\u001d\u0006!KlQw4 [KM{\u00006'TMm\u000esHTA\u007fPMMYUz\u00127DJ\u0012po";
        objectArray[40] = "4\u0007vDuOk^cCIDcBWP-Vc>sT3GdL`\u0007;+";
        objectArray[41] = "nV4\u0010\u0003^cDeA8w@rB,WM<\u00152@Z_mD";
        objectArray[42] = "\u001an\"Se]\u001f=gS\u0015\u043cz68\u0001%\u000f\u0011\u007f4Wj";
        objectArray[43] = "^v.C _[%kCP\u0112>.4\u0011`\rUg8G/";
        objectArray[44] = "\u001b>a-Ml\u001a~~y13K<W!Z?K<\u000fvA`\u00181c'XmK@";
        objectArray[45] = "\u0017K\u007fa.oMN\u007fc\u0015<A\u0017cg|0x\u0019cwxV\u0017\u0001gw)<ANki\u0015";
        objectArray[46] = ",jpd\u0016O&nmmh\u00c1\u0016l,4XLkf()Q";
        objectArray[47] = "Nt\u00126u\u0005\u001fp\u00190K\u001bJw+e-\u000bJo\u0004a'`\u0016z\u0000qw\n@5\foK\nIr\u0007q1\u0003Z5\r\f";
        objectArray[48] = "\u0001i\u0018\u000e\u0007AUd\u001e\u0014}\u057fd?\u001c\u0010\u0006_\u001c2MS\u001c3\u000e7[\b\u0000I\u0007$\u001c\u0002}";
        objectArray[49] = "|\u0018\u001bIR=5\u0014M\u0006b;!\u0003\\\b9;;\u007fCD\u00195w\u0014\\\u0015\u001cfG";
        objectArray[50] = "=n\n[p\u00111n\u0013[\u000bA[~\f\u001beP7z\n\u000f\u000b\u0004\"f\u001bWg\u0000$ru";
        objectArray[51] = "vgJ\u0001$#yv\u0012\u0005\\#wj{P\"8r6\u0005\u000f-+*\u0006\u0001\u0001&&qt\u0012R.Jqh\u0002\u000b!0x{E\u0001\\";
        objectArray[52] = "\u000eQr0\b2Q\bg749Y\u0014V0^\rY\u0014q,R9Oh`,\u0005;L\u0001o=]?4";
        objectArray[53] = "RoT\u0012\u0004rXkI\u001bz\u0495hh\u000eEKeXi]^\u0018";
        objectArray[54] = "S\u0013\u000f\u0000\u001f|\t\u0016\u000f\u0002$;\u000bL\n\u0006c+b\u0019\u0006\u000bYy\bOI\u0007GES\u0013\u000f\u0000\u001f|\t\u0016\u000f\u0002$";
        objectArray[55] = "p3\u00017g\u001az7\u001c>\u0019\u04a5JcYhi\r*l\u00029y";
        objectArray[56] = "OI5}&SEM(tX\u0218uNo*iDEO<1:";
        objectArray[57] = ".\u001b:2.^g\u0017l}\u001eZx\u0000\u0007xsOy\u0016uk G\u0015\u0006jxr_g\u00159p\u001e";
        objectArray[58] = "]2j\u0017O\u0011Y4~y\u000e\u001ap,d\u0014\b6]0vy\u001b\u0004E%&\u0015\u001f\u0002QK";
        objectArray[59] = "\u000f78!*h\u00053%(T|5;)\u007fk\u007fQm2.8\u0015\u0005z6.>qSag}T";
        objectArray[60] = "x370h]1?a\u007fX]$2vi9P8\u0017gqXL..fj*_}&\n1)V>h`gfZ T";
        objectArray[61] = "n\u0015\u001d\u0005 \u0004'\u0019KJ\u0010\u0017(\u000e O}\u00159\u0018R\\.\u001dU\bMO|\u0005'\u001b\u001eG\u0010\u00158\bL_b\u0006k\u0000 ";
        objectArray[62] = "\u0002+Qocp\u0006-E\u0001 u\u000f/MF0\u001c\u0011?Zm4n\u0002lR\u00017e\u001a<\u001dm3c\u000eR";
        objectArray[63] = "rc.\u0014Z5qz\u007f\u0011+\u01d5N#l\u0019B50|c\n\u001a\u0005";
        objectArray[64] = "B\u00011\u0018FxI\u0014hE\u007fzN\u001fs \u0005qY\u0003eR\u0016\"Qo";
        objectArray[65] = "nT\u0019EJ\"?M\u0014\u0016;+=XE\u001cW\u0019n\u0019\u001dK\u0003No\u0014\u0018\u0001F60ZG\u001e;";
        objectArray[66] = "X\u0005t\u0002LcR\u0001i\u000b2\u03c5b\u0002s\u000f\u0002.\tK\u007fYM";
        objectArray[67] = "4\u0017bH{(5Dy\u001b\u0011cbQ[\u0018jyeLa\u0018mi\u000fO9E)vmI{F{\u00184\u0017bH{(5Dy\u001b\u0011";
        objectArray[68] = " \u000eH#\u0015`yF]dpd.XUd\fs9lYc\f\u007f%XO\u001f\u0013\u007f3V\np\u0013s!\b4u\u001eg$JN|\r .7";
        objectArray[69] = "p\u0015f\u001cQHk\u0003'G2\u0017y\u0000]HCxn\u0011dIX\n}Bl%";
        objectArray[70] = "{\u0007\rk\u0011\u000e$^\u0018l-\u0011,B*\u007fW\u0007'Br,\u0014\u0015<\u0002\u0016sM\u0000;>\u0018xT\r<D\u0011k\u0013\u0007A";
        objectArray[71] = "\u000eO|={v\u0004Ka4\u0005\u01194\u001f$buaT\u0010\u007f3e";
        objectArray[72] = "\u000bw8o!F\u0000ba2\u0018B\u0003b@:h^j(w7e\u001e\u0000~8;{\"";
        objectArray[73] = "`\u001fdW.Y\u007fNa\u0004\u001eSyOe]bU\u007f\"~Z \n<FuOyW\u0005";
        objectArray[74] = "tk\u0005\\A\u0018)k\r\u0018|C&e\u0007E\u0010qr#W\u0019F&\"`\u0016LAJ&f\u0002\"";
        objectArray[75] = ":U*\u0013\u001d80Q7\u001ac\u05cd\u0000RpDR/0S#_\u0001";
        objectArray[76] = "F:DUb?E#\u0015P\u0013\u04c2zz\u0006Xz?\u0004%\tK\"\u000f";
        objectArray[77] = "olg\u0005.&05r\u0002\u0012-8)T\u0019i:1<i>{'8Uq\u0001c,h9u\u0007wB";
        objectArray[78] = " \u0002xO/N,\u000eh@\u0015-G\u0017x_{M+\u0013~K\u0015\u0019>\u000fo\u0013y\u001d8\u001b\u0001";
        objectArray[79] = "\u000ecz\u001c:\u0002Q-%\u0003G\u0011V6?1}@\njGY5\u0018Ony\u00045\u0010\u000bS";
        objectArray[80] = "\u001e\u0017T.\bo\u0014\u0013I'v\u01bf$\u0010\u000eyGx\u0014\u0011]b\u0014";
        objectArray[81] = "\u0007vE5o'\u0003pQ[9,\bs]:40ncR*4,\u000e>\u000e58K_~T&n!\t1X8R";
        objectArray[82] = ";^@MKh1Z]D5\u03c0\u0001YG@\u0005%j\u0010K\u0016J";
        objectArray[83] = "8^\u000ebGub\u0018\nd-k)\u0002Ve-z*\u0012^$A~,\u00060sCj4\u001eJzP->c";
        objectArray[84] = "l\u0012\n'lY=\u001b@uRYf\u0013Js(Sg\u00192t(\fx\u001fHt(X8v_~j\u000f?\u001d\u000ew ]\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "\u0004FVC\f+\u000bW\u000eGt9\u000e]\u001b.\u0019&Q\u001aYEH/\u001bHgD\u001a;\u000eZ\u001dM\t|\u0004'";
    }

    private static Class calcClass_309(long l, long l2) {
        Class<?> clazz = null;
        int n = AnimationUtil.calcInt_355(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            AnimationUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_927(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_928(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_929(long l, long l2) {
        int n = AnimationUtil.calcInt_355(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = AnimationUtil.calcClass_309(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AnimationUtil.calcClass_309(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AnimationUtil.calcField_927(clazz3, string2, clazz2)) != null) {
                    AnimationUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AnimationUtil.calcField_928(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AnimationUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AnimationUtil.calcClass_309(77326645103963L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_927(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_928(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_929(long l, long l2) {
        int n = AnimationUtil.calcInt_355(l, l2);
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
                clazz3 = AnimationUtil.calcClass_309(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AnimationUtil.calcClass_309(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AnimationUtil.calcMethod_927(clazz, string, clazz2, n2, classArray2)) != null) {
                        AnimationUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AnimationUtil.calcClass_309(77326645103963L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AnimationUtil.calcMethod_928(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AnimationUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AnimationUtil.calcClass_309(77326645103963L, 0L);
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

    private static MethodHandle calcMethodHandle_309(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00c9' || c == '\u00cd' || c == 'Q' || c == 'H') {
                field = AnimationUtil.calcField_929(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c9' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = AnimationUtil.calcMethod_929(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ee' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_381(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = AnimationUtil.calcMethodHandle_309(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_403(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(AnimationUtil.class, "calcObject_380", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(AnimationUtil.class, "calcObject_381", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

