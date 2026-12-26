/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ToggleableModule
extends Module
implements IToggleable,
IBindable {
    private boolean boolValue;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public void onDisable() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean deserialize(JsonElement jsonElement) {
        long l = longValue ^ 0x237781B9A34FL;
        ToggleableModule toggleableModule = toggleableModule2;
        JsonElement jsonElement2 = jsonElement;
        boolean bl = super.deserialize(jsonElement2);
        ToggleableModule toggleableModule2 = jsonElement2.getAsJsonObject();
        Setting[] settingArray = Module.getSettingArray_2();
        boolean bl2 = bl;
        if (settingArray == null) return bl2;
        if (!bl2) return false;
        long cfr_ignored_0 = 0x3D6F1EFF2A0931F0L ^ l;
        bl2 = toggleableModule2.has("toggled");
        if (settingArray == null) return bl2;
        if (!bl2) return false;
        long cfr_ignored_1 = 0x2F59BD23D90D28F2L ^ l;
        toggleableModule.setToggled(toggleableModule2.get("toggled").getAsBoolean());
        return 5 >> 2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void setToggled(boolean var1_3) {
        var2_5 = ToggleableModule.longValue ^ 32919870694503L;
        var4_6 = Module.getSettingArray_2();
        var0_1 = var1_3;
        var1_4 = this;
        v0 = var1_4.boolValue;
        if (var4_6 == null) ** GOTO lbl13
        if (v0 == var0_1) {
            return;
        }
        var1_4.boolValue = var0_1;
        try {
            block7: {
                if (var4_6 == null) break block7;
                v0 = var0_1;
lbl13:
                // 2 sources

                if (v0) {
                    var1_4.onEnable();
                    return;
                }
                var1_4.onDisable();
            }
            return;
        }
        catch (Throwable var0_2) {
            1459359923336815911L ^ var2_5;
            v1 = new Object[2];
            v1[5 >> 3] = var1_4.getName();
            v1[4 ^ 5] = var0_2;
            var1_4.getLogger().error("Error while toggling module {0}", v1);
            return;
        }
    }

    public ToggleableModule(String string, ModuleCategory iReferenceable) {
        ToggleableModule toggleableModule = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = toggleableModule;
        super(string, "", (ModuleCategory)iReferenceable2);
    }

    public ToggleableModule(String string, String string2, ModuleCategory iReferenceable) {
        long l = longValue ^ 0x4FF5C8835747L;
        ToggleableModule toggleableModule = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = toggleableModule;
        super(string, string2, (ModuleCategory)iReferenceable2);
        ((ToggleableModule)iReferenceable).boolValue = 3 & 4;
        RusherHackAPI.getBindManager().register((IBindable)((Object)iReferenceable));
    }

    @Override
    public JsonElement serialize() {
        long l = longValue ^ 0x43892055A0F9L;
        JsonObject jsonObject = super.serialize().getAsJsonObject();
        long cfr_ignored_0 = 0x30E66548620C21A9L ^ l;
        jsonObject.addProperty("toggled", Boolean.valueOf(this.boolValue));
        return jsonObject;
    }

    @Override
    public void toggle() {
        long l = longValue ^ 0x7E829DD7712BL;
        Setting[] settingArray = Module.getSettingArray_2();
        ToggleableModule toggleableModule = this;
        int n = toggleableModule.boolValue;
        if (settingArray != null) {
            n = n == 0 ? 2 ^ 3 : 0;
        }
        toggleableModule.setToggled(n != 0);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean isListening() {
        long l = longValue ^ 0x115BEBEF06AFL;
        Setting[] settingArray = Module.getSettingArray_2();
        boolean bl = super.isListening();
        if (settingArray == null) return bl;
        if (!bl) return false;
        bl = this.boolValue;
        if (settingArray == null) return bl;
        if (!bl) return false;
        return (3 & 5) != 0;
    }

    @Override
    public boolean isToggled() {
        long l = longValue ^ 0x278266F29095L;
        return this.boolValue;
    }

    @Override
    public void onKeybindEvent() {
        block6: {
            String string;
            boolean bl;
            ToggleableModule toggleableModule;
            long l;
            block7: {
                Setting[] settingArray;
                block5: {
                    l = longValue ^ 0x68F12EE1E173L;
                    settingArray = Module.getSettingArray_2();
                    ToggleableModule toggleableModule2 = toggleableModule = toggleableModule3;
                    toggleableModule2.toggle();
                    bl = toggleableModule2.shouldNotify();
                    if (settingArray == null) break block5;
                    if (!bl) break block6;
                    bl = RusherHackAPI.getNotificationManager().shouldNotifyModuleToggles();
                }
                if (settingArray == null) break block7;
                if (!bl) break block6;
                bl = toggleableModule.boolValue;
            }
            if (bl) {
                long cfr_ignored_0 = 0x7AA0CD1F7CD172CEL ^ l;
                string = "enabled";
            } else {
                long cfr_ignored_1 = 0x3E921CBE42D31681L ^ l;
                string = "disabled";
            }
            ToggleableModule toggleableModule3 = Component.method_43470((String)string).method_27696(Style.EMPTY.method_36139(RusherHackAPI.getHudManager().getModuleToggleColor(toggleableModule.boolValue).getRGB()));
            long cfr_ignored_2 = 0x2AD615A8F7E7F174L ^ l;
            Object[] objectArray = new Object[4 ^ 5];
            objectArray[2 & 5] = toggleableModule.getDisplayName();
            toggleableModule3 = Component.method_43470((String)String.format("%s has been ", objectArray)).method_10852((Component)toggleableModule3);
            RusherHackAPI.getNotificationManager().send(NotificationType.INFO, (Component)toggleableModule3, toggleableModule.hashCode());
        }
    }

    @Override
    public void onEnable() {
    }

    @Override
    public String getBindReference() {
        long l = longValue ^ 0x3F98E9C05317L;
        long cfr_ignored_0 = 0x47A6A50356AD2768L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[3 >> 2] = this.getName().toLowerCase();
        return String.format("feature_module_toggle_%s", objectArray);
    }

    public static void setIntArray_9(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_9() {
        return listOfInt;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ToggleableModule.longValue = VectorUtil.calcUtil3_2(-5560433557242228508L, 8862123832742745108L, MethodHandles.lookup().lookupClass()).calcLong_10(8349108264448L);
                var9 = ToggleableModule.longValue ^ 35011029923519L;
                ToggleableModule.listOfObject = new Object[68];
                ToggleableModule.listOfString_2 = new String[68];
                ToggleableModule.doVoid_90();
                ToggleableModule.map = new HashMap<K, V>(13);
                ToggleableModule.setIntArray_9(new int[1]);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[8];
                var5_4 = 0;
                var4_5 = "\u00b3\u00b1\u00f9\u00ab\u00c4\u008b\u00eaRIV\u00b3>\r\u00a3\u00f2Q8z\u0000\u008c\u00f0\u009a\u0093\u00ecC\u00ec@\u00e6\u0087\u00e1h\u009a4\u0085!\u00ba\u00df\u00f9#+4\u00ec\u008cb\u009e\u001a\u0081d\u00adI\u00ac\u00e2S\u00f7\u00be\u0018`\u00deL'U\u0012\u001545\u0019\u0082\u00f8\u0080\u0010\u0011\u0086W\u0010e<\u00f4\u00ca\u00f7\u00c0\u009c\u009b\u0000\u007f\u00fa\u00ab\u009a\u0098\u00b5-8I\u00a5h\u0095\u00d3J.\u00b9y\u00aa\u0005\u008f\u009f\u00d4\u00fek\u00fa\u00b4c\u00e3\u001b\u00abK\u00f9\u0014>\u0092GJ,\u00ae\u00fbO>\u00e7 \u00a2\u00a9M\u00ea\u00efc\u0015\u0003\u0080t\u00e4\t\u00a2TA\u0088\u00ffo'\u0089\u0010\u00a1\u00fd\u000fd\u00be\u00c3|\u00f8lZ\u00e2\u0086\u00d2\u00eb\u00ef\u0082\u0018\u00ef2\u00a7\n\u00de\u00f0\u00c6em\u00da\u00e0\u00c0\u00fd?O=\u00a4Uzf\u0091\u00af\u00ef\u00c3";
                var6_6 = "\u00b3\u00b1\u00f9\u00ab\u00c4\u008b\u00eaRIV\u00b3>\r\u00a3\u00f2Q8z\u0000\u008c\u00f0\u009a\u0093\u00ecC\u00ec@\u00e6\u0087\u00e1h\u009a4\u0085!\u00ba\u00df\u00f9#+4\u00ec\u008cb\u009e\u001a\u0081d\u00adI\u00ac\u00e2S\u00f7\u00be\u0018`\u00deL'U\u0012\u001545\u0019\u0082\u00f8\u0080\u0010\u0011\u0086W\u0010e<\u00f4\u00ca\u00f7\u00c0\u009c\u009b\u0000\u007f\u00fa\u00ab\u009a\u0098\u00b5-8I\u00a5h\u0095\u00d3J.\u00b9y\u00aa\u0005\u008f\u009f\u00d4\u00fek\u00fa\u00b4c\u00e3\u001b\u00abK\u00f9\u0014>\u0092GJ,\u00ae\u00fbO>\u00e7 \u00a2\u00a9M\u00ea\u00efc\u0015\u0003\u0080t\u00e4\t\u00a2TA\u0088\u00ffo'\u0089\u0010\u00a1\u00fd\u000fd\u00be\u00c3|\u00f8lZ\u00e2\u0086\u00d2\u00eb\u00ef\u0082\u0018\u00ef2\u00a7\n\u00de\u00f0\u00c6em\u00da\u00e0\u00c0\u00fd?O=\u00a4Uzf\u0091\u00af\u00ef\u00c3".length();
                var3_7 = 16;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ToggleableModule.calcString_42(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ee!\u00de\u0014\u00e0i\u00db\u00c5\u0085\u00b2\u00e3\u00c3\u00c0\u00fedr\u00d9z5\u0093\u0091\u009dt\u00c2\u0010\u00d8\u00a9\u00b0.\u0012\u00e2\bqM)\u001d\u00e6G\u0017\u00ebz";
                    var6_6 = "\u00ee!\u00de\u0014\u00e0i\u00db\u00c5\u0085\u00b2\u00e3\u00c3\u00c0\u00fedr\u00d9z5\u0093\u0091\u009dt\u00c2\u0010\u00d8\u00a9\u00b0.\u0012\u00e2\bqM)\u001d\u00e6G\u0017\u00ebz".length();
                    var3_7 = 24;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = ToggleableModule.calcString_42(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl55:
                // 1 sources

                ** continue;
            }
        }
        ToggleableModule.listOfString = var7_3;
        ToggleableModule.listOfString_1 = new String[8];
        ToggleableModule.listOfString[0] = "p\u00b6\u0096\u00e0l\u00b2\u00cd6";
        ToggleableModule.listOfString[2] = "!;\u00c5\u00ab\u00b75\u00b7\"";
        ToggleableModule.listOfString[4] = "h\u00b1\u00a9\u0096\u00c9B\u00b3D";
        ToggleableModule.listOfString[7] = "\u00e0b_aP\u00d4]0";
        ToggleableModule.listOfString_2[2] = "java/lang/Boolean";
        ToggleableModule.listOfString_2[5] = "java/lang/Integer";
        ToggleableModule.listOfString_2[14] = "java/lang/Void";
    }

    private static Throwable calcThrowable_3(Throwable throwable) {
        return throwable;
    }

    private static String calcString_42(byte[] byArray) {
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

    private static String calcString_43(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1220;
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
            ToggleableModule.listOfString_1[n2] = ToggleableModule.calcString_42(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_104(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ToggleableModule.calcString_43(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_107(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_96(long l, long l2) {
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
            case 0 -> 49;
            case 1 -> 60;
            case 2 -> 8;
            case 3 -> 52;
            case 4 -> 56;
            case 5 -> 6;
            case 6 -> 21;
            case 7 -> 57;
            case 8 -> 41;
            case 9 -> 33;
            case 10 -> 12;
            case 11 -> 62;
            case 12 -> 27;
            case 13 -> 2;
            case 14 -> 59;
            case 15 -> 16;
            case 16 -> 54;
            case 17 -> 53;
            case 18 -> 13;
            case 19 -> 5;
            case 20 -> 48;
            case 21 -> 7;
            case 22 -> 34;
            case 23 -> 50;
            case 24 -> 39;
            case 25 -> 40;
            case 26 -> 63;
            case 27 -> 28;
            case 28 -> 17;
            case 29 -> 25;
            case 30 -> 32;
            case 31 -> 47;
            case 32 -> 19;
            case 33 -> 55;
            case 34 -> 58;
            case 35 -> 38;
            case 36 -> 30;
            case 37 -> 20;
            case 38 -> 43;
            case 39 -> 22;
            case 40 -> 26;
            case 41 -> 51;
            case 42 -> 29;
            case 43 -> 42;
            case 44 -> 9;
            case 45 -> 37;
            case 46 -> 61;
            case 47 -> 24;
            case 48 -> 36;
            case 49 -> 1;
            case 50 -> 45;
            case 51 -> 31;
            case 52 -> 0;
            case 53 -> 14;
            case 54 -> 3;
            case 55 -> 4;
            case 56 -> 18;
            case 57 -> 35;
            case 58 -> 44;
            case 59 -> 11;
            case 60 -> 10;
            case 61 -> 23;
            case 62 -> 15;
            default -> 46;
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
        ToggleableModule.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_90() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = ";,qlB<'6s0X(758!\\ 10blQ9=pp'Q=!,sl]&0+z'\u001e\u001d;9q.U(62s\u000f_-!2s";
        objectArray[1] = "\u0015T\u00117\u0005\u0013\u0019\\\u0010|L\u001b\u0005T\u00127(\u000f\u0019U9u\u0007\u0011\u0013U\b";
        objectArray[2] = Boolean.TYPE;
        ToggleableModule.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "G\\OX05[FM\u0004*!KE\u0006\u0015.)M@\\X#0A\u0000[\u000f14MC\u0006?\f/\\GN\u001f!!\\GG\u0018\u000f!FOO\u00130";
        objectArray[4] = "v\u0004\u0001kvRv\u0004\u00167z]lO\u0016)zHk>Gp#\b";
        objectArray[5] = Integer.TYPE;
        ToggleableModule.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = "l\u0019r@k%p\u0003p\u001cq1`\u0000;\rv\"fEt\u0000p=b\u001f|\u0001w~B\u0005|\u0003x$j\u0004{";
        objectArray[7] = "\u0013\u001d\bL#U\u0018\u0012\u0019\u0003^M\u000b\u0015\u0010J";
        objectArray[8] = "*\u000f>1P\u00006\u0015<mJ\u0014&\u0016w|N\u001c \u0013-1C\u0005,S?zC\u00010\u000f<1O\u001a!\b5z\f8*\u0019,sG";
        objectArray[9] = "\u00053,U|8\u0019).\tf,\t*e\u0018b$\u000f/?Uo=\u0003o\u0019\u000e}%\u000f3\u0003\u001am&+\u0011\u0002";
        objectArray[10] = "W\u001c\u0016I`#K\u0006\u0014\u0015z7[\u0005_\u0004~?]\u0000\u0005Is&Q@\u0002\u001ea\"]\u0003_.Z#\\#\u0010\ts1]\u001c";
        objectArray[11] = "Z\u00124ILvG\u0007lk\r{_\u0001";
        objectArray[12] = "'\u001b34M ;\u00011hW4+\u0002zyP'-G:uK<.\u00007{K<'\u0007zTP!!\u000f=y^!!\u0006:NF%-";
        objectArray[13] = "eCTa\u0007PeCC=\u000b_\u007f\bC#\u000bJxy\u0012z\\\b";
        objectArray[14] = Void.TYPE;
        ToggleableModule.listOfString_2[14] = "java/lang/Void";
        objectArray[15] = "fcMJ\u0006qfcZ\u0016\n~|(Z\b\nk{Y\fV^(";
        objectArray[16] = "K\u00022\"=J@\r#mGNS\f3\"qJD";
        objectArray[17] = "K;\u001eg'V>\u001b\u0015h6\u0019_\u0015\u001ec2C+";
        objectArray[18] = "\u0015\u0001N\u001f\u0012N<8R\u0005\u0010\u0012&,B\u0006[\u0003!?DC\u0006\u0005:9H\u0003\u0012N\u001d(U\u0019\u001c\u000e)v";
        objectArray[19] = "hKeH>CtQg\u0014$WdR,\u0005#Db\u0017g\u0010)Xs\u0017q\u0013.EdKk\u0004)\u0018TL`\u0015/Dn[g\u0014\u000eWt\\";
        objectArray[20] = "\u0004\u0000EZ\u001d;\u0018\u001aG\u0006\u0007/\b\u0019\f\u0017\u0003'\u000e\u001cVZ\u000e>\u0002\\@\u001d\u0001*E;`\u001d\u0001*&\u0013L\u0015\b+\u0019";
        objectArray[21] = "\nM-\u001fU_\u0016W/COK\u0006TdRHX\u0000\u0011(XINKv\bXIN\u0004]&T";
        objectArray[22] = "+[IP\u001ag7AK\f\u0000s'B\u0000\u001d\u0007`!\u0007B\u0011\u000fu-GIP!^+N";
        objectArray[23] = "\u0015HQ@eP`hZOt\u001f\u0001fQDpEu";
        objectArray[24] = "\f\u0007I>\u0004P\u0010\u001dKb\u001eD\u0000\u001e\u0000s\u0019W\u0006[B\u007f\u0011B\n\u001bI>?i\f\u0012Iu\u0004";
        objectArray[25] = "\\\u000e";
        objectArray[26] = "T)= G\nX!<k\u000e\u0002D)> j\u0016X(\u001flJ\u0000T2";
        objectArray[27] = "v+1T\u0011\u0000}$ \u001b}\u0003s&\"TQ";
        objectArray[28] = ":\\rS3%1Sc\u001cR+:XgF";
        objectArray[29] = "W\u0019\u001c\t}jRI\u001d\b\u0013a\rN\r\n\u007f\\\nU\u0011\u0000b_\nE\r\n~F\nF\u001f\n~am\u0010\bU*\"R\u0016\b^-\u001a";
        objectArray[30] = "\u001c\u001fGH\u0014'B\u0005\u0007y\u0010-Y9\u0010\u0016\u0004$H\tw@\u0013{\u001c]HF\u0013p\u001be\u001e\u0010\u0002~_[\u0017\u0003S=%";
        objectArray[31] = "G>\u001c(z\u0007W{\u0015h\u001f\u0017GmMmc\u0000P\u0002B-n\u0013V9]nq\u0003*kE\u007f!\u0017\u0014bV.bm";
        objectArray[32] = "5M&\u0016P]kWf'H\\@VmNE^a7\u007fNF\u0004v\tv]\u0017G\f";
        objectArray[33] = "(KZ}FbkFY=*i{\u0007o\"LjS\u0012C*Ekl{H\u007f\u001a8s\u0011X:\u0013x\u0016";
        objectArray[34] = "Om]\u001bE.\b-JB\u007f%\u001c)h\u001c\u00042\u0015<U;\u0016/\u001cU\u0019\u0011\u0014/Io\u0018\u0013\u000e q";
        objectArray[35] = "[\u0015T\b\u0007P\u0005\u000f\u00149\u01d17\u0002\u001d\u0002\u0006\u0013J\u001bT\u0016Hx^\u000b\u0006ZCFW\u0018W\u00199";
        objectArray[36] = "!V-\tBHb[.I.Cr\u001a\u0012JBiv\u0000;XCV\u001fY<L\u0012\u0013|\u001f(T\u0016,";
        objectArray[37] = "&\u001c9Zd1a\\.\u0003^:uX\u0006U;8\u0018\u0019,W;m\"\u0018.M4U";
        objectArray[38] = "\u001d\b:@G=C\u0012zq\u04d8Z\u001d\n1H\u0000e\u001b\n:O";
        objectArray[39] = "C*\u007fy\u0016m\u0000'|9zf\u0010fF \u0006h\u0013{k.\u0006h\u001a|E.\u001c`\u0012wzG@9\u0011}n7Ei\u0010|\u0000";
        objectArray[40] = "w\u0016?F}\u000ep\u0005\"\u0000\f[s\u001b$\\`i$Xz\n2>$\u00155\u0003gF\"];K\fWo\u001c9J<P|\u0001\u007f;";
        objectArray[41] = "\u0012\u001bN#-3U[Yz\u00178A_s\"x8AY7*efJG],)-]#";
        objectArray[42] = "\\/\u000b\u0019\u0015pCo\u0007\u007f\u0005,^Z\u0010=\u0011&DT\u0001\u001d\u0007*^\u0013\nF\u00043Sq\u0007\u001b\rq\"";
        objectArray[43] = "Id)hc5\u0012}$0\u0011)\u0015x6f}\u001bD?j>)LEh=d)vDj'k\u0011%\t\u007f+p!\"\u001abm\u0001";
        objectArray[44] = "\u0016xv3_\u001dHb6\u0002L\u0017To<cI\u001eNp+\u0002^FOd93A\u0006C\u0002\u007fz\u001bC\u0017=yz\u0010D/";
        objectArray[45] = "e\u0004\u0014]\u0019h4\u001dI^rO\u0013:m!B~k\bAG\u0013g6\u000b";
        objectArray[46] = "3[06\u0014\u001c5\u0013>~\u007f\u0001dU!i\u001332\u0017x5Nd2L'e\u0007\rqT<k\u007f^{Xye\u0007X3V1\u000e";
        objectArray[47] = "}#et(v}u<iQ*i>2\u007fQz\u007f/0=k{}5?\u0005?5(+;c=*.}Ul8.->ke+\u007fnD";
        objectArray[48] = ":\u00023~\u007fMz\f2>@\u001f\u0006[9)%\u000b<Z;3*3;\n>'x\t:\b$(@";
        objectArray[49] = "~}M\rmS8iU\tR_,osV>M%~jV=_%~}V6W;\u0013\u000fIi\ty,\tIb\u000eA#\u0006Ck[.~SZ70";
        objectArray[50] = "K+;<\"\\\u0012.<:ZXC3&/\u001dH*n#yc\u001e\u0015h#rd&K+;<\"\\\u0012.<:Z";
        objectArray[51] = "wD\u001eG?L*\u0011\u0007\u001bTL*\b61\u001e#|\u0011\n\u0015,J?\t\u0011\u001bT";
        objectArray[52] = "^:wPc1[jvQ\r:\tlw7=1ZvpQl(\u0007u\u001b\u0006m>\rxb]t3U\n Rk*\u001cccJp$dcr^3;Zja\u000fpA";
        objectArray[53] = "\r\u0017@\u0012&P\n\u0004]TW\u0005\t\u001a[\b;7]^\u000bRm`U\u0006D\u0006%\u0019\u000e\u001fI^W\t\u0015\u001dF\u001eg\u000e\u0006\u0000\u0000o";
        objectArray[54] = ";N~=br:Ld2Z4afr'72MKn5ZujIp``thS\u007fX";
        objectArray[55] = "%\u001e \u000ff=(C)M\u00170)[N@{4!\u001ftAy..'0Aw9;\u0016/\u0001{_";
        objectArray[56] = "u|t,NO2<cutP+#p.\u0018m,8l$\u0005+r<6sL\u0014t<=tt";
        objectArray[57] = "R!\\I I\f;\u001cx$C\u0011:\u0005\u001c>\\\u0006[\u0012D?H\u0014j\r\u00043.";
        objectArray[58] = "o\u001fR\u001c\u001a\u00071\u0005\u0012-\u0019\u00079\n\u0006@e\t?\f\\W[\u0000,]\u001f-";
        objectArray[59] = "O\fXyuk\u0011\u0016\u0018H`\f\u001c\u001aT$75\u0011\u0016\r*\nf\u001aJ\u0004u3k\u0016\u0013\nH";
        objectArray[60] = "6\u0005/,Jo;X&n;m>GAcWf2\u0004{bU|=<x&\u00004o\u0003~&\u000b3W";
        objectArray[61] = "q\r\u001fTWf/\u0017_eOg\u0005\u0011F\u000fLlH\u001eF\f\u0016{v\u0017U]U\u0001";
        objectArray[62] = "K(^\u007fm7ThR\u0019}kI]ESuaQyW\u007f\u0012?M/\u0007!-9M$\u0000\u0019";
        objectArray[63] = "*\u000b#q+x+\t9~\u0013,p\u001d-}oB*\u000b#q+x+\t9~\u0013,e\\'zu.zZq\u0014..|\u0002p./,f\rH";
        objectArray[64] = "\u0014'ML\u0018f\u0012oC\u0004spO8X\u0018$$\u0012n\u0002Ls$\\$\u0004\u001f\u000b\"\u0014*L";
        objectArray[65] = ">q}@S-y1j\u0019i\u03a7\u0000\"g\u0019X 0uoJWI";
        objectArray[66] = "W]](>{[GPxSo;\u0003Q*6{\u0001\u0002S09C\u0006RV$ky\u0007PL+S";
        Object[] objectArray2 = objectArray;
        objectArray[67] = "\u000b\u001c\u0007'5\f\u0006A\u000eeD\u0007\u0006I1/#\u0016\u0007_\u0015$DS\u0006N\fm~R\u0004T\u0003U%\u0012\n[\u0011/|\u0017\r]i<-\u0007T_W5>V\u0017%";
    }

    private static Class calcClass_90(long l, long l2) {
        Class<?> clazz = null;
        int n = ToggleableModule.calcInt_96(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ToggleableModule.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_270(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_271(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_272(long l, long l2) {
        int n = ToggleableModule.calcInt_96(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ToggleableModule.calcClass_90(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ToggleableModule.calcClass_90(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ToggleableModule.calcField_270(clazz3, string2, clazz2)) != null) {
                    ToggleableModule.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ToggleableModule.calcField_271(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ToggleableModule.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ToggleableModule.calcClass_90(1988223435451009L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_270(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_271(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_272(long l, long l2) {
        int n = ToggleableModule.calcInt_96(l, l2);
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
                clazz3 = ToggleableModule.calcClass_90(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ToggleableModule.calcClass_90(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ToggleableModule.calcMethod_270(clazz, string, clazz2, n2, classArray2)) != null) {
                        ToggleableModule.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ToggleableModule.calcClass_90(1988223435451009L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ToggleableModule.calcMethod_271(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ToggleableModule.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ToggleableModule.calcClass_90(1988223435451009L, 0L);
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

    private static MethodHandle calcMethodHandle_90(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00da' || c == '\u00d3' || c == 'O' || c == '\u00c5') {
                field = ToggleableModule.calcField_272(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00da' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'O' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ToggleableModule.calcMethod_272(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_105(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ToggleableModule.calcMethodHandle_90(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_108(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ToggleableModule.class, "calcObject_104", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ToggleableModule.class, "calcObject_105", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

