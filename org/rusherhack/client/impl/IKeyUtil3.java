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
import net.minecraft.client.Minecraft;
import net.minecraft.client.CameraType;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.accessors.render.IMixinCamera;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.FreeLookMode;
import org.rusherhack.client.impl.FreeLookMode2;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventEntity;
import org.rusherhack.client.impl.events.game.render.EventCamera;
import org.rusherhack.client.impl.events.game.render.StringBufferUtil;
import org.rusherhack.client.impl.events.game.render.StringBufferUtil3;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class IKeyUtil3
extends ToggleableModule {
    private final EnumSetting<FreeLookMode> enumSetting;
    private CameraType CameraType;
    private final EnumSetting<FreeLookMode2> enumSetting_1;
    private final Animation animation;
    private float floatValue;
    private float floatValue_1;
    private final BooleanSetting booleanSetting;
    private final BooleanSetting booleanSetting_1;
    private boolean boolValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block4: {
            boolean bl;
            block3: {
                long l = longValue ^ 0x389C5F96CB17L;
                String string = Search.getString();
                IKeyUtil3 iKeyUtil3 = object2;
                Object object2 = object;
                object = iKeyUtil3;
                object2 = ((FreeLookMode)((Object)((IKeyUtil3)object).enumSetting.getValue())).cameraType;
                Object object3 = object2;
                if (string != null) {
                    if (object3 != null) {
                        Globals.Minecraft.options.method_31043((CameraType)object2);
                    }
                    object3 = ((IKeyUtil3)object).enumSetting_1.getValue();
                }
                bl = ((FreeLookMode2)((Object)object3)).equals((Object)FreeLookMode2.HOLD);
                if (string == null) break block3;
                if (!bl) break block4;
                bl = ((IKey)JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().getBindRegistry().get(object)).isKeyDown();
            }
            if (!bl) {
                ((ToggleableModule)object).toggle();
            }
        }
    }

    @Override
    public void onEnable() {
        block3: {
            block6: {
                IKeyUtil3 iKeyUtil3;
                block5: {
                    Object object;
                    IKeyUtil3 iKeyUtil32;
                    block4: {
                        Object object2;
                        String string;
                        block2: {
                            long l = longValue ^ 0x2D10C2042F3BL;
                            string = Search.getString();
                            iKeyUtil32 = iKeyUtil33;
                            Minecraft class_3102 = Globals.Minecraft;
                            object2 = class_3102.player;
                            if (string == null) break block2;
                            if (object2 == null) break block3;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer class_7462 = MonsterRoomFeature.player;
                            iKeyUtil32.floatValue_1 = ((Entity)class_7462).method_36454();
                            Minecraft SaveAllCommand = Globals.Minecraft;
                            LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                            iKeyUtil32.floatValue = ((Entity)ChatTypeDecoration).method_36455();
                            object2 = iKeyUtil32.enumSetting.getValue();
                        }
                        IKeyUtil3 iKeyUtil33 = ((FreeLookMode)((Object)object2)).cameraType;
                        object = iKeyUtil33;
                        if (string == null) break block4;
                        if (object == null) break block3;
                        iKeyUtil3 = iKeyUtil32;
                        iKeyUtil32.CameraType = Globals.Minecraft.options.method_31044();
                        if (string == null) break block5;
                        object = iKeyUtil3.CameraType;
                    }
                    if (!object.method_31034()) break block6;
                    iKeyUtil3 = iKeyUtil32;
                }
                iKeyUtil3.animation.restart().play();
            }
            Globals.Minecraft.options.method_31043((CameraType)iKeyUtil33);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Subscribe
    private void setEventEntity(EventEntity var1_1) {
        block5: {
            var2_2 = IKeyUtil3.longValue ^ 124405506645155L;
            var4_3 = Search.getString();
            v0 = this;
            this = var1_1;
            var1_1 = v0;
            v1 = var1_1.boolValue;
            if (var4_3 != null) {
                if (v1) {
                    return;
                }
                var9_4 = this;
                var12_5 = Globals.Minecraft;
                var16_6 = var12_5.player;
                var15_7 = ((EventEntity)var9_4).getclass_1297();
                v1 = var15_7.equals((Object)var16_6);
            }
            if (!v1) break block5;
            v2 = this;
            v2.setCancelled((boolean)(2 ^ 3));
            var5_8 = v2.getDouble_5();
            var7_9 = v2.getDouble_4();
            v3 = ((Boolean)var1_1.booleanSetting_1.getValue()).booleanValue();
            if (var4_3 == null) ** GOTO lbl40
            if (v3 == 0) {
                v4 = var1_1;
                v5 = v4;
                v4.floatValue_1 = (float)((double)v4.floatValue_1 + var7_9 * 0.15);
            } else {
                var1_1.boolValue = 5 >> 2;
                var19_10 = Globals.Minecraft;
                var25_11 = 0.0;
                var23_12 = this.getDouble_4();
                var22_13 = var19_10.player;
                ((Entity)var22_13).method_5872(var23_12, var25_11);
                var1_1.boolValue = 3 >> 2;
                cfr_temp_0 = Math.abs(var7_9) / Math.abs(var5_8) - 0.5;
                v3 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
lbl40:
                // 2 sources

                if (v3 > 0) {
                    return;
                }
                v5 = var1_1;
            }
            v5.floatValue = (float)((double)var1_1.floatValue + var5_8 * 0.15);
            var1_1.floatValue = MathUtils.clamp(var1_1.floatValue, -90.0f, 90.0f);
        }
    }

    @Subscribe
    private void setStringBufferUtil(StringBufferUtil object) {
        block3: {
            Object object2;
            block2: {
                long l = longValue ^ 0x400478F4B740L;
                String string = Search.getString();
                IKeyUtil3 iKeyUtil3 = object3;
                Object object3 = object;
                object2 = object = iKeyUtil3;
                if (string == null) break block2;
                if (!((Boolean)((IKeyUtil3)object2).booleanSetting.getValue()).booleanValue()) break block3;
                object2 = object;
            }
            Object object4 = object3;
            ((StringBufferUtil)object4).setFloat_12((float)(((IKeyUtil3)object2).animation.get() * (double)((StringBufferUtil)object4).getFloat_6()));
        }
    }

    @Override
    public void onDisable() {
        block2: {
            block3: {
                long l = longValue ^ 0x2BC3C272A1AL;
                String string = Search.getString();
                Minecraft class_3102 = Globals.Minecraft;
                if (class_3102.player == null) break block2;
                IKeyUtil3 iKeyUtil3 = this;
                if (string == null) break block3;
                if (iKeyUtil3.CameraType == null) break block2;
                Globals.Minecraft.options.method_31043(this.CameraType);
                iKeyUtil3 = this;
            }
            iKeyUtil3.CameraType = null;
        }
    }

    @Subscribe
    private void setStringBufferUtil3(StringBufferUtil3 object) {
        long l = longValue ^ 0x4EF71C984032L;
        IKeyUtil3 iKeyUtil3 = object2;
        Object object2 = object;
        Object object3 = object = iKeyUtil3;
        ((IMixinCamera)((EventCamera)object2).getclass_4184()).invokeSetRotation(((IKeyUtil3)object3).floatValue_1, ((IKeyUtil3)object3).floatValue);
    }

    public IKeyUtil3() {
        long l = longValue ^ 0x305975A4FF5FL;
        long cfr_ignored_0 = 0x976141CB7FC3BA0L ^ l;
        long cfr_ignored_1 = 0x4DF7312683C13AF8L ^ l;
        super("FreeLook", "Allows you to look around freely without changing your moving direction", ModuleCategory.RENDER);
        IKeyUtil3 iKeyUtil3 = this;
        long cfr_ignored_2 = 0x85775830DAC9AEEL ^ l;
        this.enumSetting_1 = new EnumSetting<FreeLookMode2>("Usage", FreeLookMode2.HOLD);
        IKeyUtil3 iKeyUtil32 = this;
        long cfr_ignored_3 = 0x245EF03B573023BAL ^ l;
        iKeyUtil3.enumSetting = new EnumSetting<FreeLookMode>("Camera", FreeLookMode.THIRD_PERSON);
        IKeyUtil3 iKeyUtil33 = this;
        long cfr_ignored_4 = 0x7F8166A836524739L ^ l;
        this.booleanSetting = new BooleanSetting("Smooth", (2 ^ 3) != 0).setVisibility(() -> {
            long l = longValue ^ 0x21A731CB561FL;
            if (this.enumSetting.getValue() == FreeLookMode.THIRD_PERSON) {
                return 5 >> 2;
            }
            return false;
        });
        IKeyUtil3 iKeyUtil34 = this;
        IKeyUtil3 iKeyUtil35 = this;
        IKeyUtil3 iKeyUtil36 = this;
        long cfr_ignored_5 = 0x10CF1432DE6B8A20L ^ l;
        iKeyUtil35.booleanSetting_1 = new BooleanSetting("OnlyPitch", (3 & 4) != 0);
        iKeyUtil35.CameraType = null;
        this.boolValue = 2 & 5;
        IKeyUtil3 iKeyUtil37 = this;
        this.animation = new Animation(Easing.EASE_OUT, longValue_1).play();
        this.setNotify(5 >> 3);
        iKeyUtil34.setDrawn((3 & 5) != 0);
        Setting[] settingArray = new Setting[4];
        settingArray[3 & 4] = this.enumSetting_1;
        settingArray[2 ^ 3] = this.enumSetting;
        settingArray[2] = this.booleanSetting;
        settingArray[3] = this.booleanSetting_1;
        iKeyUtil34.registerSettings(settingArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    IKeyUtil3.longValue = VectorUtil.calcUtil3_2(-7919238597914316524L, 4979622450019255250L, MethodHandles.lookup().lookupClass()).calcLong_10(194561899050872L);
                    IKeyUtil3.listOfObject = new Object[98];
                    IKeyUtil3.listOfString_2 = new String[98];
                    IKeyUtil3.doVoid_718();
                    IKeyUtil3.map = new HashMap<K, V>(13);
                    var5 = IKeyUtil3.longValue ^ 126496992830177L;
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
                    var14_3 = new String[6];
                    var12_4 = 0;
                    var11_5 = "a+=\u001d\u00f3\u0094\u00f3W\r\"W{\u00f0\u00ef\u0085Nx\u008d(\u0081\u0095\u00f7\u00ebj\u00fd\u00ee\u00f0\u0013\u00c8C\u00d6\u00e8\u00f1\u00b6\u00dd!:\u00f4\u00a0\u00a6\u0091M\u00a9f\u00fc-\u0096\u00c9\u00e7\u00a0\u00d5\u00e5\u0094\u00da>Y\u00f9\u00a6\u0012X6\u00c4\u00d5\u00e6\u0088p\u009f\u00c6\u0088\u00a67C?\u00ed\u00be\u00b7\u0011\u00e2\u0094&\u0005%zob\u00b8Te\u00fb\u00cf&b\u00ca\u008bG\u00fd\u00faJvv\u00bb\u0093\u00a8\u00ae\u00e9\u00b4\u00c5\u00b7Z\u008a\u00cd\u00adx\u0013\u0093\"\u00f7\u00bcDv\u000e{\f\u00d1\u009fn&\u00f8W\u00b0\u00da\u0084d\u0082\u00df\u009c\u001a\u0010.\u00d9\u00fd\u00e6\u0094\u0091\u009d\u0000u\u00a0\u00b9\u00c8\u00daR\u0085@ d\u00892\u0018\u0005Zr\\4\u00f2ot\u00cc\u00ff\u00ef\u0005\u0015k\u00dd\u00d2R\u00b2+\u0016}p\u0015n\u00de\u00c0\u0013\u00aa";
                    var13_6 = "a+=\u001d\u00f3\u0094\u00f3W\r\"W{\u00f0\u00ef\u0085Nx\u008d(\u0081\u0095\u00f7\u00ebj\u00fd\u00ee\u00f0\u0013\u00c8C\u00d6\u00e8\u00f1\u00b6\u00dd!:\u00f4\u00a0\u00a6\u0091M\u00a9f\u00fc-\u0096\u00c9\u00e7\u00a0\u00d5\u00e5\u0094\u00da>Y\u00f9\u00a6\u0012X6\u00c4\u00d5\u00e6\u0088p\u009f\u00c6\u0088\u00a67C?\u00ed\u00be\u00b7\u0011\u00e2\u0094&\u0005%zob\u00b8Te\u00fb\u00cf&b\u00ca\u008bG\u00fd\u00faJvv\u00bb\u0093\u00a8\u00ae\u00e9\u00b4\u00c5\u00b7Z\u008a\u00cd\u00adx\u0013\u0093\"\u00f7\u00bcDv\u000e{\f\u00d1\u009fn&\u00f8W\u00b0\u00da\u0084d\u0082\u00df\u009c\u001a\u0010.\u00d9\u00fd\u00e6\u0094\u0091\u009d\u0000u\u00a0\u00b9\u00c8\u00daR\u0085@ d\u00892\u0018\u0005Zr\\4\u00f2ot\u00cc\u00ff\u00ef\u0005\u0015k\u00dd\u00d2R\u00b2+\u0016}p\u0015n\u00de\u00c0\u0013\u00aa".length();
                    var10_7 = 16;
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
                        var14_3[var12_4++] = IKeyUtil3.calcString_650(var15_9).intern();
                        if ((var9_8 += var10_7) < var13_6) {
                            var10_7 = var11_5.charAt(var9_8);
                            ** continue;
                        }
                        var11_5 = "\u0094v\u00d8\u008d\u008f=\u00df\u00d7)\"\u00b8\u001bw\u00d9|S \u00a20\u00eak\u001e4\u0081y\u00dc\u009e$\u009b\u00d4\u00d9\u00e6\u00a8\u009e\u0095nJgZ\u00cd\u001ek\u00c9\u00ffE\u000f;~\u0000";
                        var13_6 = "\u0094v\u00d8\u008d\u008f=\u00df\u00d7)\"\u00b8\u001bw\u00d9|S \u00a20\u00eak\u001e4\u0081y\u00dc\u009e$\u009b\u00d4\u00d9\u00e6\u00a8\u009e\u0095nJgZ\u00cd\u001ek\u00c9\u00ffE\u000f;~\u0000".length();
                        var10_7 = 16;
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
                        var14_3[var12_4++] = IKeyUtil3.calcString_650(var15_9).intern();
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
            IKeyUtil3.listOfString = var14_3;
            IKeyUtil3.listOfString_1 = new String[6];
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
        var2_12 = -1068148713499650640L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        IKeyUtil3.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        IKeyUtil3.listOfString[0] = "\u00d0\u00c2E\u00cav\u00c6+&";
        IKeyUtil3.listOfString[2] = "\u009f89\u00b6\u00dcM\u00d5N";
        IKeyUtil3.listOfString[3] = "\u00c1\u007f\u00e0K\u00b5u\u00af{S\u0083\u00fa%i\u0098\u0089x";
        IKeyUtil3.listOfString_2[3] = "java/lang/Void";
        IKeyUtil3.listOfString_2[11] = "java/lang/Float";
        IKeyUtil3.listOfString_2[15] = "java/lang/Boolean";
        IKeyUtil3.listOfString_2[18] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_332(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_650(byte[] byArray) {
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

    private static String calcString_651(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6019;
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
            IKeyUtil3.listOfString_1[n2] = IKeyUtil3.calcString_650(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_860(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IKeyUtil3.calcString_651(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_972(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_863(long l, long l2) {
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
            case 1 -> 24;
            case 2 -> 18;
            case 3 -> 60;
            case 4 -> 17;
            case 5 -> 8;
            case 6 -> 21;
            case 7 -> 41;
            case 8 -> 23;
            case 9 -> 33;
            case 10 -> 7;
            case 11 -> 40;
            case 12 -> 27;
            case 13 -> 19;
            case 14 -> 53;
            case 15 -> 2;
            case 16 -> 4;
            case 17 -> 26;
            case 18 -> 1;
            case 19 -> 46;
            case 20 -> 15;
            case 21 -> 25;
            case 22 -> 43;
            case 23 -> 28;
            case 24 -> 51;
            case 25 -> 12;
            case 26 -> 11;
            case 27 -> 0;
            case 28 -> 5;
            case 29 -> 32;
            case 30 -> 59;
            case 31 -> 22;
            case 32 -> 38;
            case 33 -> 48;
            case 34 -> 39;
            case 35 -> 36;
            case 36 -> 29;
            case 37 -> 47;
            case 38 -> 44;
            case 39 -> 56;
            case 40 -> 14;
            case 41 -> 13;
            case 42 -> 16;
            case 43 -> 61;
            case 44 -> 30;
            case 45 -> 37;
            case 46 -> 57;
            case 47 -> 34;
            case 48 -> 50;
            case 49 -> 52;
            case 50 -> 54;
            case 51 -> 20;
            case 52 -> 45;
            case 53 -> 58;
            case 54 -> 35;
            case 55 -> 49;
            case 56 -> 3;
            case 57 -> 62;
            case 58 -> 9;
            case 59 -> 42;
            case 60 -> 55;
            case 61 -> 10;
            case 62 -> 6;
            default -> 63;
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
        IKeyUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_718() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "O{ ~\u0019fSa\"\"\u0003rCbi3\u0007zEg3~\u0002~Pei\u01db";
        objectArray[1] = " ?*s`\" ?=/l-:t=1l8=\u0005ki4s";
        objectArray[2] = "|\u0005[]\u001d\u000b|\u0005L\u0001\u0011\u0004fNL\u001f\u0011\u0011a?\u001cBE";
        objectArray[3] = Void.TYPE;
        IKeyUtil3.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "N_aP\u0002\rREc\f\u0018\u0019BF(\u001d\u001f\nD\u0003g\u0010\u0019\u0015@Yo\u0011\u001eV`Co\u0013\u0011\fHBh";
        objectArray[5] = "\u0003]yz\u00119\u0003]n&\u001d6\u0019\u0016n8\u001d#\u001eg>eL";
        objectArray[6] = "\u0001l;o^\u0018\u0001l,3R\u0017\u001b',-R\u0002\u001cVxu\u0005";
        objectArray[7] = "RZH8=MN@Jd'Y^C\u0001u JX\u0006\\s;LTFH8\u001c]I\\Fx(";
        objectArray[8] = "2[\u0019\u001cLQ9T\bS-_2_\f\t";
        objectArray[9] = "\u0004\u001a`{P\t\u0018\u0000b'J\u001d\b\u0003)6N\u0015\u000e\u0006s{K\u0011\u001b\u0004)\u02c8";
        objectArray[10] = "|57\u0000G?`/5\\]+p,~MZ8vi#KA>z)7\u0000p$f*\u0003KA>z)7";
        objectArray[11] = Float.TYPE;
        IKeyUtil3.listOfString_2[11] = "java/lang/Float";
        objectArray[12] = "\u0013\u0001\u0012_T\u007f\u000f\u001b\u0010\u0003Nk\u001f\u0018[\u0012Jc\u0019\u001d\u0001_Og\f\u001f[\u0301";
        objectArray[13] = "X-MZD\u007fS\"\\\u00159g@%U\\";
        objectArray[14] = "u*\u0017xX[u*\u0000$TToa\u0000:TAh\u0010Rc\u0004";
        objectArray[15] = Boolean.TYPE;
        IKeyUtil3.listOfString_2[15] = "java/lang/Boolean";
        objectArray[16] = "(/_ACc45]\u001dYw$6\u0016\f]\u007f\"3LAPf.s\u007f\u0003^t&1K";
        objectArray[17] = "\u0006J\f\"tl\u001aP\u000e~nx\nSEojp\fV\u001f\"ot\u0019TEip|\u0007L\u0018\"ax\u0004]E~cw\r]\u0019\"\u00cf";
        objectArray[18] = Double.TYPE;
        IKeyUtil3.listOfString_2[18] = "java/lang/Double";
        objectArray[19] = "'eZW^\u001d,jK\u00182\u001e\"hIW\u001e";
        objectArray[20] = "\u0017CcM-I\u000bYa\u00117]\u001bZ*\u00000N\u001d\u001fw\u0006+H\u0011_cM\u001dS\u0017]a\u00021o\u001dEp\n1[";
        objectArray[21] = "w.$&\u000bgk4&z\u0011s{7mk\u0015{}27&\u0018bqr%m\u0018fm.&&\u0014}|)/mW_w86d\u001cQy(&o\u0016`a";
        objectArray[22] = "#aq6&#?{sj<7/x8{8?)}b6=;<\u007f8\u04b0";
        objectArray[23] = "\u0013\u0017XFAj\u000f\rZ\u001a[~\u001f\u000e\u0011\u000b_v\u0019\u000bKFRo\u0015KY\rRk\t\u0017ZF^p\u0018\u0010S\r\u001dR\u0013\u0001J\u0004V";
        objectArray[24] = "Gm;\u0005[U[w9YAAKtrHEIMq(\u0005@MXsr\u0382";
        objectArray[25] = "t/xr^Jh5z.D^x61?@V~3krMOrsy9MKn/zrOPv0~2H\u0011z/xrnSt>t\u000eIY~/z2OZ";
        objectArray[26] = "\u0002 DL?\u0011\u001c(^\u0003w\u0011\u0006\"FD~\nF\u0003]B}\u0001\t/aXa\u0014\u0004(W_";
        objectArray[27] = "m@:W\u0018%Dy&M\u001ay^m6NQhY~0\u000b\fnBx<K\u0018%ei!Q\u0016eQ7";
        objectArray[28] = "\u001b)w)_\n\u00073uuE\u001e\u00170>dB\r\u0011uqiD\u0012\u0015/yhCQ1:cnC\u0018";
        objectArray[29] = "h\u0019\n[-\u0014t\u0003\b\u00077\u0000d\u0000C\u00163\bb\u0005\u0019[>\u0011nE\f\u0016<\u0004t\u0018\u0002\u0007,Ou\u000e\u0003\u0011:\u0013)\" \u001c'\bi(\f\u0018:\u0013f";
        objectArray[30] = "CIc\u007fgQ_Sa#}EOP*2yMIUp\u007f|I\\W*4cABOw\u007frEA^*#pJH^v\u007f\u01dc";
        objectArray[31] = ">\u0012\rcWs>\u0012\u001a?[|$Y\u001a![i#(M|\u0002.";
        objectArray[32] = "Yx\tIa'Eb\u000b\u0015{3Ua@\u0004| S$\f\u000e}6\u0018a\u000b\u001e=\u001b}o\u0017";
        objectArray[33] = "\tq&p\u001fG\u0015k$,\u0005S\u0005ho=\u0002@\u0003-#7\u0003VHA(0\t\u007f\u0007m 9\b@$b2;";
        objectArray[34] = "e\u00040\u0007\b~a\u00190\u0016\u0015~\"\u0016\u007f\u0001\u0012bx\u0019r\\\tuf\u0015}\u0006\u00159C\u0012t\u0017\u0005c>?|\u0018\u0003tx=\u007f\u0002";
        objectArray[35] = "0R\u0017VfS,H\u0015\n|G<K^\u001bxO:N\u0004VuV6\u000e\u0016\u001duR*R\u0015VyI;U\u001c\u001d:r0G\u0017\u0014qG=L\u00155{B*L\u0015";
        objectArray[36] = "\t\u001d-6c\"\u0015\u0007/jy6\u0005\u0004d{}>\u0003\u0001>6\u044e";
        objectArray[37] = "T8yH{\fH\"{\u0014a\u0018X!0\u0005e\u0010^$jH`\u0014K&0\u0166";
        objectArray[38] = "F\u0003a\u0011T~Z\u0019cMNjJ\u001a(\\JbL\u001fr\u0011OfY\u001d(ZPnG\u0005u\u0011AjD\u0014(\u03e8";
        objectArray[39] = "$F\t?c7/I\u0018p\u0000::O";
        objectArray[40] = "+[\\Zs\u001e+[K\u0006\u007f\u00111\u0010K\u0018\u007f\u00046a\u0019F'@";
        objectArray[41] = "e\u000by\u0011\u0016ey\u0011{M\fqi\u00120\\\u000bboWkK\r|yWS^\u0010x_\rwS\u0017";
        objectArray[42] = "~D\u0012A\u0017>b^\u0010\u001d\r*r][\f\n9t\u0018\u0010\u0019\u0000%e\u0018\u0001\u0016\u0015.?s\u0003\n\u000b?RW\u001b\f\u0000'}W\u0017\u0003\u0000";
        objectArray[43] = "=S\u0004\\5@3^\u000bI\\\u0018#w\tQ\u0010\u001e'RdI\"\u000b)\u000b^[;\u0007d4";
        objectArray[44] = "\u0005_FV\bvCEEWw\u0564|CE\u0010F2M\u0011CAKL";
        objectArray[45] = "\u0002CNYL@WC\u0019H}\u03b7h\u000fK\u0007BP\u0002Z]F\u0019!RZA\t\fC\u0002^^]}";
        objectArray[46] = "0h}b<\u00064m}kRQ`/^{6C`S>*;@k7ql=]\r";
        objectArray[47] = "i?/&wd6.aeG\u04a8Wi)g$g<lpy\"";
        objectArray[48] = "]:w\"\u0011YD+v$k\u0006V*_\u007f\r\u0005a;z\u007f\u0010\u0015A'\u0015y[P\u0000=j|\u0000T\u0006V";
        objectArray[49] = "6r<.Biph?/=\u0277On?h\f-~<99\u0001S";
        objectArray[50] = "\u001f\u001c\u000b\u0003\u0006\u0017\u0015\u0001\u001eXc\u0001\u0014\u0000\u0015\n\n\r-\u000e\u0015\u001a\u000ek\u001a\u0019\u0003\u0016\\Q\b\u0000\u000f[c";
        objectArray[51] = ")hJ/q;vy\u0004lA\u0013\u0017\u007fJl#-koKq";
        objectArray[52] = "X\u001e\u0010`@IFI\u0011;*xr~l\fmhg%B`\u001b\u000eQY\\7\u001aU";
        objectArray[53] = "9\u0016UUDub[H\n)\u00a6]N[\u001b\u0015.;CZ\u001cLO";
        objectArray[54] = "\u000b#Q|8\u000f\u0017:\u000e!E\u049fs0\u0014;=\u0011C4\u0018#<v";
        objectArray[55] = "P\u0015\u000e]L\tM\b\u0004L-\u001dA\u0013#]K\rA\u000b\fYAfE\u0011\u001aE\u0012\\W\b\u0016\b-\\I\fYEO\fM\u0013\r4";
        objectArray[56] = "ml:\bMq2}tK}qSl6W\u0013bjt{\tA\u0018:5c\\\u0007!\"x=\u000e}";
        objectArray[57] = "LXr\u0004+V\u001bSpSJ_\u0013\\ebqJ\u0011Su\u0013&A\u0013\u0004\u0014";
        objectArray[58] = "&f\u0010H7t-6C\u0018H(1zC\u00103Ev?C\n.!9yE\u0017H,6u[Kr>/y\u0016t";
        objectArray[59] = "<86\u000b\u0018\u00166%#P}\u00149'1\u0002:\u0004P*2\u001d\fUj8+\u0011Aj<86\u000b\u0018\u00166%#P}";
        objectArray[60] = "EW\u0005mvv\u0012\u0017P\r\u0015P:psZ\u0011]!qxKI.\u0006\u0010_2/yFE";
        objectArray[61] = "\u000f\u0019uXg)P\b;\u001bW\u040b1@ ]h1[\u00156\u001c3";
        objectArray[62] = "66X\\$\fsfRXC\f.eR]CW#3\bT)\u00025rS%s\u000eu3FO&\u00184h7\u0015*Xu}]@<\u0019.\f\u0007L|X;fRZ=\u0003J";
        objectArray[63] = "\u0007JYrX<\rU\u0007(c/\u0007KX.\u000eSZAT{\u00121\nEK/c";
        objectArray[64] = "F\u0001nzg\f\u0019\u0010 9W\u03fexS?&1\u0004\t\u00044$f";
        objectArray[65] = "\u000f\nS\t\"\u0018\u001f\u000bNk8\t\rVM\u0007\n_H\u000e\u0011W]\r\u000fD[Tg\u001f\u0016H\u0016k";
        objectArray[66] = "H\u0001\\Q$lT\u0018\u0003\fY\u03dd0\u0012\fTghI\u000e\u0015\u000b:";
        objectArray[67] = "OG@\"Cs\u0010V\u000eas\u057dqG\u0002j\u0002%KU\u001bfO";
        objectArray[68] = "\rcB/\u001b5Rr\fl+\u000e35DnH6X0\u001dpN";
        objectArray[69] = "\u0017&\t$[IV?\u0016\u007fgEC#\u0013(\u000bw\u0015fKs\\ Pc\n-\u0018\\@b\u0017O]EMn\u0002-\rAR:s";
        objectArray[70] = "WF;8\n-\u001e\u000b<x2{\rY`ke,S\u000e8\u0007\u000eqSX}cBg\u0017I";
        objectArray[71] = "B\u007fS'CQ@pEv1\u0014@il+M\u000eCd*%O\u001d\\*\u00107V\u0011\u0011\u0015\u0010)R^\\w@-M\n-";
        objectArray[72] = "{PDT{57F\u0000E\u00024*H\u001b_n\u0006z\u0004D\u0002\u0002=~\bJF3oxYG8nh{\u0005\u0005\t<n*\b{\u0002g2vE\u0019Rc-\"4";
        objectArray[73] = "\tsDc,/\u0019\u007f\u0013pH)\u0019o/uq|Bj\u001e'w-O\u0014C tq\r%\u0011&%|s";
        objectArray[74] = "\u001fl*2\u001d&Hg(e|-Iz0=\u0006+$:!2\u001a6Um*0MW";
        objectArray[75] = "Q\"{\u007f{Q\b 1{\u001f\u001a1k(#&U\\ >aq6\u00001~'|[K'<p\u001f";
        objectArray[76] = "=w|tG\u0001!2v~*\u0000?1~\u007fQmxt~eL\t72xx*\u00048>f$\u0010\u0016!2+\u001b";
        objectArray[77] = "\u0013cCy\u0016#Uy@xi\u04bcjhBh\u0006t\u0006t\u0007b\f\u0019";
        objectArray[78] = "+g\u0004uCX)$\u0006;sR+$8$\bH,9\u0002$\u000fXF9^=\nM&:\b?\u001e)+g\u0004uCX)$\u0006;s";
        objectArray[79] = "\u001fexAh\n\u001djn\u0010\u001aN\u001d``QfY\nTlVfU\u0016`z*x\u000e\u0016?~Xd\u0004\n5\u0001\u0010\u007fWA~c@{H\u0015\u000f";
        objectArray[80] = "7\u001a`x1$5\u0015v)Ca5\fUi*e>ppm1kgJbt=&XJ|prk:\u001axo&\u001a";
        objectArray[81] = "_lu@P\u000f\u0000};\u0003`\u015dahv\u0018PV\u0010j5\u001a\u001e";
        objectArray[82] = "X/4I\u0010M\u00196+\u0012,A\f*.E@sZov\u001e\u0010$\u001fj7@SX\u000fk*\"";
        objectArray[83] = "r\r\u0013ug\u0004%MF\u00153\u000b)\u001dS|\u0004\u00134\u001d)kd\u001b.\u000fU{e\u0006";
        objectArray[84] = "\u0018elw\u007f1\u001c {u\u0004Z8]LU^\u0000\u0018elw\u007f1\u001c {u";
        objectArray[85] = "Q\u0002\u0010sN6\u0004\u0002Gb\u007f\u032c;N\u0015-@&Q\u001b\u0003l\u001bW";
        objectArray[86] = "lN<K)=g\u001eo\u001bVLEkJw8m8\u0013yF3=kC";
        objectArray[87] = "r*|\u001f\u0000C%!~Ha]$;\u001a\u0015X\u000ex9+G^_uG";
        objectArray[88] = "`\u0017gqQ$,\u0001#`(%1\u000f8zD\u0017gMd \u0015@l\u001ag\"Y*9\f&y(";
        objectArray[89] = "L\u0014?:\u0007\u0016\u0012Z|za,#[m<X\u0012N\u0010{~\u000fq\u0012\u0001;8\u0002\u001cY\u0017yoa";
        objectArray[90] = "M\u001d\u007fe\u001c+FC7l'\u055a}K-`\u001ev\u0010\u0000;\"I\u0015";
        objectArray[91] = "\u000b\u0003-\ra!BN*MYwQ\u001cv^\u000e \u000e@*2``J\u001a.[!yUA";
        objectArray[92] = "\u001b@\u000b!afWVO0\u0018gJXT*tU\u001c\u001a\bp$\u0002\u0017M\u000brihB[J)\u0018";
        objectArray[93] = "E\\\u0018#\u0014KW\u0012\u0006t%F@\u001c\u001b)H|K\u001e&-YNZ\u0003\u001b,%\u0017O]C;OBY\u001c\u0018J\u0015N\u0019]\r @XX\u0006|p@D\u0017\u0013\u001e D[Cb";
        objectArray[94] = "\\\u001f8f/\u0002YD<`D\u0012VS\u0001c|\u0014EIe,:\u0012X/?e-\u0003]Kp#+\u001e;";
        objectArray[95] = "TM\\\u0002B4\u0005[\u0003Vs5U+_\u001dLo\u0006\u0013\u0016PK/";
        objectArray[96] = ".\r\u0017o39q\u001cY,\u0003\u03ef\u0010TBj<!z\u0001T+g";
        Object[] objectArray2 = objectArray;
        objectArray[97] = "G}\u0019\u0011I9\u0018lWRy\u02d7yy\u001aII`\b{YK\u0007";
    }

    private static Class calcClass_635(long l, long l2) {
        Class<?> clazz = null;
        int n = IKeyUtil3.calcInt_863(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IKeyUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1905(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1906(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1907(long l, long l2) {
        int n = IKeyUtil3.calcInt_863(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IKeyUtil3.calcClass_635(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IKeyUtil3.calcClass_635(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IKeyUtil3.calcField_1905(clazz3, string2, clazz2)) != null) {
                    IKeyUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IKeyUtil3.calcField_1906(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IKeyUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IKeyUtil3.calcClass_635(610212289524932L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1905(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1906(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1907(long l, long l2) {
        int n = IKeyUtil3.calcInt_863(l, l2);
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
                clazz3 = IKeyUtil3.calcClass_635(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IKeyUtil3.calcClass_635(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IKeyUtil3.calcMethod_1905(clazz, string, clazz2, n2, classArray2)) != null) {
                        IKeyUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IKeyUtil3.calcClass_635(610212289524932L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IKeyUtil3.calcMethod_1906(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IKeyUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IKeyUtil3.calcClass_635(610212289524932L, 0L);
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

    private static MethodHandle calcMethodHandle_635(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d4' || c == '\u00a3' || c == 'g' || c == 'Q') {
                field = IKeyUtil3.calcField_1907(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'g' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IKeyUtil3.calcMethod_1907(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_861(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IKeyUtil3.calcMethodHandle_635(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_973(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IKeyUtil3.class, "calcObject_860", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IKeyUtil3.class, "calcObject_861", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

