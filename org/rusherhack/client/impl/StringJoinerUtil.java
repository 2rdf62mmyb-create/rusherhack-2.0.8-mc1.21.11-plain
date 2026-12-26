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
import java.util.Iterator;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.impl.CipherUtil31;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class StringJoinerUtil
extends FeatureCommand {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor(subCommand={"load", "set"})
    @CommandExecutor.Argument(value={"profile name"})
    private String calcString_289(String object) {
        long l = longValue ^ 0x489EB112A10BL;
        StringJoinerUtil stringJoinerUtil = object2;
        Object object2 = object;
        object = stringJoinerUtil;
        long cfr_ignored_0 = 0x3E09D2CA76521DFCL ^ l;
        object2 = ((String)object2).replace(".json", "");
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        Iterator<File> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList().iterator();
        while (iterator.hasNext()) {
            long cfr_ignored_1 = 0x291B95C6C0C04D1CL ^ l;
            String string = iterator.next().getName().replace(".json", "");
            while (string.equalsIgnoreCase((String)object2)) {
                String string2;
                JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().doString_4(string2, 3 >> 1);
                long cfr_ignored_2 = 0x44C40AD30C1C2911L ^ l;
                Object[] objectArray = new Object[3 >> 1];
                objectArray[3 & 4] = string2;
                string = String.format("Set active module profile to %s", objectArray);
                if (settingArray == null) continue;
                return string;
            }
        }
        long cfr_ignored_3 = 0x52DBF98BA609AF22L ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[5 >> 3] = object2;
        return String.format("Module profile %s not found", objectArray);
    }

    @Override
    @CommandExecutor(subCommand={"list"})
    private String getString() {
        long l;
        block5: {
            block4: {
                File file;
                block3: {
                    l = longValue ^ 0x84AB433A814L;
                    Setting[] settingArray = SettingUtil.getSettingArray_22();
                    StringJoinerUtil stringJoinerUtil = this;
                    file = CipherUtil31.CONST_3615;
                    if (settingArray == null) break block3;
                    if (!file.exists()) break block4;
                    file = CipherUtil31.CONST_3615;
                }
                if (file.listFiles() != null) break block5;
            }
            long cfr_ignored_0 = 0x4390592D3F7B05BBL ^ l;
            return "Modules directory empty";
        }
        long cfr_ignored_1 = 0x38492B565DC8FFE1L ^ l;
        StringJoiner stringJoiner = new StringJoiner(", ");
        Object object = this = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList().iterator();
        while (object.hasNext()) {
            File file = (File)this.next();
            object = this;
            long cfr_ignored_2 = 0x3E09921E737314E3L ^ l;
            stringJoiner.add(file.getName().replace(".json", ""));
        }
        long cfr_ignored_3 = 0x6450744DF15BF590L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 & 4] = stringJoiner.toString();
        return String.format("Module Profiles: %s", objectArray);
    }

    @CommandExecutor(subCommand={"delete"})
    @CommandExecutor.Argument(value={"profile name"})
    private String calcString_290(String object) {
        Setting[] settingArray;
        long l;
        block7: {
            Object object2;
            block6: {
                l = longValue ^ 0x7325B56F7C75L;
                settingArray = SettingUtil.getSettingArray_22();
                StringJoinerUtil stringJoinerUtil = object3;
                Object object3 = object;
                object = stringJoinerUtil;
                long cfr_ignored_0 = 0x6F570CA6BDD31BCBL ^ l;
                object2 = object3 = ((String)object3).replace(".json", "");
                if (settingArray == null) break block6;
                if (!((String)object2).equalsIgnoreCase(JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getString())) break block7;
                long cfr_ignored_1 = 0x1F9FF83C86F5365DL ^ l;
                object2 = "This module profile is currently loaded!";
            }
            return object2;
        }
        block0: for (File file : JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList()) {
            long cfr_ignored_2 = 0x3E09E971722FC082L ^ l;
            String string = file.getName().replace(".json", "");
            do {
                String string2;
                boolean bl = string.equalsIgnoreCase((String)object3);
                if (settingArray != null) {
                    if (!bl) continue block0;
                    bl = file.delete();
                }
                if (!bl) continue block0;
                long cfr_ignored_3 = 0x6F6739587CAB8CADL ^ l;
                Object[] objectArray = new Object[2 ^ 3];
                objectArray[3 ^ 3] = string2;
                string = String.format("Deleted module profile %s", objectArray);
            } while (settingArray == null);
            return string;
        }
        long cfr_ignored_4 = 0x1967D60345ABEC2CL ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[2 & 5] = object3;
        return String.format("Module profile %s not found", objectArray);
    }

    @CommandExecutor(subCommand={"save"})
    public String getString_2() {
        long l = longValue ^ 0x527388F9EB20L;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().save();
        long cfr_ignored_0 = 0x2E9F3564724354CDL ^ l;
        return "Saved configs";
    }

    public StringJoinerUtil(CipherUtil31 cipherUtil31, IFeatureConfigurable iFeature) {
        StringJoinerUtil stringJoinerUtil = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = stringJoinerUtil;
        super((IFeatureConfigurable)iFeature2);
    }

    @CommandExecutor
    public String getString_3() {
        long l = longValue ^ 0x5FC40069DCF1L;
        long cfr_ignored_0 = 0x5281179E647ADA48L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[5 >> 3] = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getString();
        return String.format("Current module profile: %s", objectArray);
    }

    @CommandExecutor(subCommand={"reload"})
    public String getString_4() {
        long l = longValue ^ 0x306FD8D0BF4FL;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().load();
        long cfr_ignored_0 = 0x34F58ACF70D6683DL ^ l;
        return "Reloaded configs";
    }

    @Override
    public boolean isHidden() {
        return 5 >> 3;
    }

    @CommandExecutor(subCommand={"create"})
    @CommandExecutor.Argument(value={"profile name"})
    private String calcString_291(String object) {
        long l = longValue ^ 0x78360198B277L;
        StringJoinerUtil stringJoinerUtil = object2;
        Object object2 = object;
        object = stringJoinerUtil;
        long cfr_ignored_0 = 0x3E09E262C6D80E80L ^ l;
        object2 = ((String)object2).replace(".json", "");
        Iterator<File> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getList().iterator();
        Setting[] settingArray = SettingUtil.getSettingArray_22();
        while (iterator.hasNext()) {
            long cfr_ignored_1 = 0x778F55E722B4D1AFL ^ l;
            String string = iterator.next().getName().replace(".json", "");
            while (string.equalsIgnoreCase((String)object2)) {
                String string2;
                long cfr_ignored_2 = 0x7E5387C23B0A0B30L ^ l;
                Object[] objectArray = new Object[4 ^ 5];
                objectArray[2 & 5] = string2;
                string = String.format("Module profile %s already exists", objectArray);
                if (settingArray == null) continue;
                return string;
            }
        }
        JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().doString_4((String)object2, (3 & 5) != 0);
        long cfr_ignored_3 = 0x4A69287920695897L ^ l;
        Object[] objectArray = new Object[4 ^ 5];
        objectArray[3 ^ 3] = object2;
        return String.format("Created and set active module profile to %s", objectArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                StringJoinerUtil.longValue = VectorUtil.calcUtil3_2(-1547207852057338962L, -7576287576810139521L, MethodHandles.lookup().lookupClass()).calcLong_10(97158383953898L);
                StringJoinerUtil.listOfObject = new Object[46];
                StringJoinerUtil.listOfString_2 = new String[46];
                StringJoinerUtil.doVoid_427();
                StringJoinerUtil.map = new HashMap<K, V>(13);
                var0 = StringJoinerUtil.longValue ^ 139563673288489L;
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
                var9_3 = new String[17];
                var7_4 = 0;
                var6_5 = "\u0011d\u0001\u00c9\t\u00d2WF\t\u00f5\u0006\u0089\fd\u00d0\u000e\u000e\u0010yE\u00c4\u0094b\u009cYu\u00ba\u00f3\u0092\u00f5?We\u0087$*\u0000\u00a4p\u00f58\u00bf:\u00cf\u00ab\r]v\u008eWn)\f_\u00b8x\t\u00f17w\u00d7\u001e\u0012($\u00a0\u009ey\u0086\u0019\u00f7\u00ec\u00817\u00bc_\u00ac\u00fc\u0082\u00ccv\nl\u00d5O\u00e5\u000fKH\u0013\u00d9\u0091\u0015\u00cd\u00d3\u00c28\u0018\u00d4z\u00bf\u00ba\u00a5\b\u00ca\u00c8\">\u00cd\u00c0\u0090s)\u00e1\u00fc\u0015\u00a3\u00fe\u00a5K\u00bb\u009f86Mh\u00cc\u00c1'84$ \u0016\u00ad\u00e5\u00ec\u001b\u0099u\u008c\u00e7\u0014\u008d\u0084\u00c4\u00f1\u00b6\u0019Ei\u00e0-\u007f2\u00fd\u00b7J$\r\u00c0u&V\u00b7\u00e03f\u00ed\u009d\u000exo\u0019#\u0083\u00edQ\u0011\u0010\u009d\u00ceE\u00e9l5\u000eu\u007fG\u00c5.u\u0005*K8\u00ba\u00c5M.Nx5\u00d75\u0082\u00f7\u00eeT\"~\u00ab\u00a0\\\u00cb\u00caA\u00e7k\u0090<\u00fa\u00fd\u0017]%\u00c6h\u00d8s\u0080^\u001f\u00ef,;\u009bB\u008a\u00ba\u00a4\u00eb\u008a\u00ad\u0015}\u0000\u0005\u0094o\u00ab\u00a78\u00d04\u00cf\u00be73\rT|\u001b\u00a1\u00ac\u00c4\u00b6\u00b2\u00a7\u00f3q\u00e0/@@\u00e2\u008fw%\t,\u00a7\u00af\"\u00fa\u00bf\u00eck\u00b1\u00ed\u0002+\u00b9L.\u00e0o\u00c1\u00be\u0082\u008e\u00b8y\u0094\u00db\u0091\u008d\u00f1\t\u0010\u00c6\u00e1LF,|\u001c#\u008f\u0013\u00bb\u00ffq\u0087\u008f\u00fd\u0010\u000e\u00d8\u00e8\u00cf\u0013\u00de&\u00e6NYG$\u00ac`\u00c8\u009ePF\u00bcK\u00d4\u00a1\u00d8\u00f3d\u0087\u00eaa\u00ea\u0015d\u001e\u0094\u0018\u00e8o\u0019\u00e1\u0000\u00e5.y\u00d16\u00cd\u00ebY3\u00d1\u009c*\u0015\u00a3\u00e7E\u00c3-4\u00d4\u00dcZ\u0013\u0006\u009e\u00a0gQqN\u00df*#j CT\u00da\u00e9\u0011H\u00e4\u00ee\u00e89\u0005\u00d4elB\u00f5\u000b\u0099\u00e6\u00eb\u00b6\u00da\u00ac\u0010D\u00bc\u0001\u00ca\u00af\u00c6+$:\u00e4\u00f0\u00d3\r{\u0099\u00f3@94\u00101{M\u00c4W0\u00998\u00c4z\u008aTu\u00e1\u00ca60Tkjv\u00813\u00f8A\u008f\u00c6g\u007f\u00d3I\bO&j\u001d\u009d\u0091\u00f2\u00d5k\u00a6\u00ab\r5\u001f\u00ae\u008b2}:-\u0098})\u0096\u00b0\u00c9\u00b4\u00ff\u00960%\u008c\u00bb?(L\u00e4&\u0080^\u00cdg\u00bf\u0089e\u0085\u00a0\u00e0\u0081\n\u0018\u00c3\u0014\u009c1\u00ec~\u00dc\u00d0`\u00e3k\u00ae\u0091\u00ac\u00ce}\u00b0\u00ca\u0017S\u000b\u00d9\u00af\u00e0\u0099R\u0087\u0010\u00a5\u00d2\u00e8\u008c\u00c1G\u00d9n\u008f\u00ae6\u00dc\tC\u008c\u00fe({ \n?^S!I\u0001\u00fc\u00dc\u00dd \u00dc&\u00eaA\u00f0\u00c2e\u001a\u00ba\u001eE\u009e\u00ce\u009b{\u009f\u00cc\u00c4\u00ba\u0097\u0082,\u00c7Wr\u00c1\u00a3";
                var8_6 = "\u0011d\u0001\u00c9\t\u00d2WF\t\u00f5\u0006\u0089\fd\u00d0\u000e\u000e\u0010yE\u00c4\u0094b\u009cYu\u00ba\u00f3\u0092\u00f5?We\u0087$*\u0000\u00a4p\u00f58\u00bf:\u00cf\u00ab\r]v\u008eWn)\f_\u00b8x\t\u00f17w\u00d7\u001e\u0012($\u00a0\u009ey\u0086\u0019\u00f7\u00ec\u00817\u00bc_\u00ac\u00fc\u0082\u00ccv\nl\u00d5O\u00e5\u000fKH\u0013\u00d9\u0091\u0015\u00cd\u00d3\u00c28\u0018\u00d4z\u00bf\u00ba\u00a5\b\u00ca\u00c8\">\u00cd\u00c0\u0090s)\u00e1\u00fc\u0015\u00a3\u00fe\u00a5K\u00bb\u009f86Mh\u00cc\u00c1'84$ \u0016\u00ad\u00e5\u00ec\u001b\u0099u\u008c\u00e7\u0014\u008d\u0084\u00c4\u00f1\u00b6\u0019Ei\u00e0-\u007f2\u00fd\u00b7J$\r\u00c0u&V\u00b7\u00e03f\u00ed\u009d\u000exo\u0019#\u0083\u00edQ\u0011\u0010\u009d\u00ceE\u00e9l5\u000eu\u007fG\u00c5.u\u0005*K8\u00ba\u00c5M.Nx5\u00d75\u0082\u00f7\u00eeT\"~\u00ab\u00a0\\\u00cb\u00caA\u00e7k\u0090<\u00fa\u00fd\u0017]%\u00c6h\u00d8s\u0080^\u001f\u00ef,;\u009bB\u008a\u00ba\u00a4\u00eb\u008a\u00ad\u0015}\u0000\u0005\u0094o\u00ab\u00a78\u00d04\u00cf\u00be73\rT|\u001b\u00a1\u00ac\u00c4\u00b6\u00b2\u00a7\u00f3q\u00e0/@@\u00e2\u008fw%\t,\u00a7\u00af\"\u00fa\u00bf\u00eck\u00b1\u00ed\u0002+\u00b9L.\u00e0o\u00c1\u00be\u0082\u008e\u00b8y\u0094\u00db\u0091\u008d\u00f1\t\u0010\u00c6\u00e1LF,|\u001c#\u008f\u0013\u00bb\u00ffq\u0087\u008f\u00fd\u0010\u000e\u00d8\u00e8\u00cf\u0013\u00de&\u00e6NYG$\u00ac`\u00c8\u009ePF\u00bcK\u00d4\u00a1\u00d8\u00f3d\u0087\u00eaa\u00ea\u0015d\u001e\u0094\u0018\u00e8o\u0019\u00e1\u0000\u00e5.y\u00d16\u00cd\u00ebY3\u00d1\u009c*\u0015\u00a3\u00e7E\u00c3-4\u00d4\u00dcZ\u0013\u0006\u009e\u00a0gQqN\u00df*#j CT\u00da\u00e9\u0011H\u00e4\u00ee\u00e89\u0005\u00d4elB\u00f5\u000b\u0099\u00e6\u00eb\u00b6\u00da\u00ac\u0010D\u00bc\u0001\u00ca\u00af\u00c6+$:\u00e4\u00f0\u00d3\r{\u0099\u00f3@94\u00101{M\u00c4W0\u00998\u00c4z\u008aTu\u00e1\u00ca60Tkjv\u00813\u00f8A\u008f\u00c6g\u007f\u00d3I\bO&j\u001d\u009d\u0091\u00f2\u00d5k\u00a6\u00ab\r5\u001f\u00ae\u008b2}:-\u0098})\u0096\u00b0\u00c9\u00b4\u00ff\u00960%\u008c\u00bb?(L\u00e4&\u0080^\u00cdg\u00bf\u0089e\u0085\u00a0\u00e0\u0081\n\u0018\u00c3\u0014\u009c1\u00ec~\u00dc\u00d0`\u00e3k\u00ae\u0091\u00ac\u00ce}\u00b0\u00ca\u0017S\u000b\u00d9\u00af\u00e0\u0099R\u0087\u0010\u00a5\u00d2\u00e8\u008c\u00c1G\u00d9n\u008f\u00ae6\u00dc\tC\u008c\u00fe({ \n?^S!I\u0001\u00fc\u00dc\u00dd \u00dc&\u00eaA\u00f0\u00c2e\u001a\u00ba\u001eE\u009e\u00ce\u009b{\u009f\u00cc\u00c4\u00ba\u0097\u0082,\u00c7Wr\u00c1\u00a3".length();
                var5_7 = 40;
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
                    var9_3[var7_4++] = StringJoinerUtil.calcString_292(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = ",\u00ca3\u0095\u0005%w\u00f9e\u00b30\u001d\u00bayq;H\u00b7\u00cbt\u0096R:\u00ddP\u00a0\u00ffn\u00b3*\u00f27\u0082\u00e0\u008e\u00aa3{?\u00c2\u001f\u009e\u00cb2\u0089\u00ff\u00e2\u00be:\t\u00d3\u009e\u0089*\u00e4L\u00b5*t@\u00cc\u00f3p?\u00f9d\u009eF\u00b2\u00b1\u00b3\u00cd(\u00bc\u00ab\u0081A\u0099\u009c*\u00de\u00a7@%\u00a70\\\u00d6Q\u001e0=;V\u00b8\u001a\u000b\u0015k\u00bcs\u0004@?\u00db\u00e6\u00c1\u00db\u0089\u00fd\u00b3\u00adB";
                    var8_6 = ",\u00ca3\u0095\u0005%w\u00f9e\u00b30\u001d\u00bayq;H\u00b7\u00cbt\u0096R:\u00ddP\u00a0\u00ffn\u00b3*\u00f27\u0082\u00e0\u008e\u00aa3{?\u00c2\u001f\u009e\u00cb2\u0089\u00ff\u00e2\u00be:\t\u00d3\u009e\u0089*\u00e4L\u00b5*t@\u00cc\u00f3p?\u00f9d\u009eF\u00b2\u00b1\u00b3\u00cd(\u00bc\u00ab\u0081A\u0099\u009c*\u00de\u00a7@%\u00a70\\\u00d6Q\u001e0=;V\u00b8\u001a\u000b\u0015k\u00bcs\u0004@?\u00db\u00e6\u00c1\u00db\u0089\u00fd\u00b3\u00adB".length();
                    var5_7 = 72;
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
                    var9_3[var7_4++] = StringJoinerUtil.calcString_292(var10_9).intern();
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
        StringJoinerUtil.listOfString = var9_3;
        StringJoinerUtil.listOfString_1 = new String[17];
        StringJoinerUtil.listOfString[4] = "6S!\u00d3)+\u00e1\u00b1";
        StringJoinerUtil.listOfString[7] = "\u00abXQ[p\u00aa\u00fd\u00b1";
        StringJoinerUtil.listOfString[8] = "t\u00a6\u00c9\u00881[?\u00a7";
        StringJoinerUtil.listOfString[13] = "\u00ca\u0083\u00b6\u0083-FM\u0088";
        StringJoinerUtil.listOfString_2[4] = "java/lang/Void";
        StringJoinerUtil.listOfString_2[6] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_199(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_292(byte[] byArray) {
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

    private static String calcString_293(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3A50;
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
            StringJoinerUtil.listOfString_1[n2] = StringJoinerUtil.calcString_292(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_478(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringJoinerUtil.calcString_293(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_521(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_465(long l, long l2) {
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
            case 0 -> 16;
            case 1 -> 39;
            case 2 -> 14;
            case 3 -> 41;
            case 4 -> 8;
            case 5 -> 38;
            case 6 -> 40;
            case 7 -> 45;
            case 8 -> 13;
            case 9 -> 44;
            case 10 -> 15;
            case 11 -> 28;
            case 12 -> 62;
            case 13 -> 9;
            case 14 -> 0;
            case 15 -> 54;
            case 16 -> 42;
            case 17 -> 55;
            case 18 -> 43;
            case 19 -> 24;
            case 20 -> 22;
            case 21 -> 48;
            case 22 -> 52;
            case 23 -> 12;
            case 24 -> 30;
            case 25 -> 61;
            case 26 -> 21;
            case 27 -> 34;
            case 28 -> 11;
            case 29 -> 50;
            case 30 -> 19;
            case 31 -> 29;
            case 32 -> 23;
            case 33 -> 26;
            case 34 -> 6;
            case 35 -> 2;
            case 36 -> 20;
            case 37 -> 27;
            case 38 -> 63;
            case 39 -> 53;
            case 40 -> 1;
            case 41 -> 33;
            case 42 -> 36;
            case 43 -> 60;
            case 44 -> 3;
            case 45 -> 18;
            case 46 -> 4;
            case 47 -> 59;
            case 48 -> 58;
            case 49 -> 10;
            case 50 -> 17;
            case 51 -> 57;
            case 52 -> 49;
            case 53 -> 56;
            case 54 -> 51;
            case 55 -> 5;
            case 56 -> 25;
            case 57 -> 32;
            case 58 -> 7;
            case 59 -> 47;
            case 60 -> 35;
            case 61 -> 37;
            case 62 -> 46;
            default -> 31;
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
        StringJoinerUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_427() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001cA?ExY\u0000[=\u0019bM\u0010Xv\be^\u0016\u001d9\u0005cA\u0012G1\u0004d\u00022]1\u0006kX\u001a\\6";
        objectArray[1] = "C{5%zCHt$j\u0007[[s-#";
        objectArray[2] = "a\u00176pW\u001c}\r4,M\bm\u000e\u007f=I\u0000k\u000b%p\u047a";
        objectArray[3] = "9\r\u0011l.=%\u0017\u001304)5\u0014X!0!3\u0011\u0002l5%&\u0013X\u00b9";
        objectArray[4] = Void.TYPE;
        StringJoinerUtil.listOfString_2[4] = "java/lang/Void";
        objectArray[5] = "\u0000HWl6\u001f\u0005\u0007gdt\u0013";
        objectArray[6] = Boolean.TYPE;
        StringJoinerUtil.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "&\u0002\n\u0006I9:\u0018\bZS-*\u001bCKW%,\u001e\u0019\u0006R!9\u001cC\u0132";
        objectArray[8] = "6SuKI\u00046Sb\u0017E\u000b,\u0018b\tE\u001e+i0P\u0015";
        objectArray[9] = "$;C(0\u00118!At*\u0005(\"\ne.\r.'P(+\t;%\n\u0287";
        objectArray[10] = "\u000bBTkuH\u0015JN$\u0017T\u0012W";
        objectArray[11] = "Q)\u0018>%VM3\u001ab?B]0Qs;J[5\u000b>>NN7Q\u0249";
        objectArray[12] = "I@\u0012\u001dew`y\u000e\u0007g+zm\u001e\u0004,:}~\u0018Aq<fx\u0014\u0001ewAi\t\u001bk7u7";
        objectArray[13] = "YfrN\u0006;Gnh\u0001a:Vue[G<";
        objectArray[14] = "W.J]\u001cD\\![\u0012}JW*_H";
        objectArray[15] = "Yg.k\u0011bRh?$|fRt\u000boN{Vh;o";
        objectArray[16] = "8wop6<MWd\u007f's,Yot#)X";
        objectArray[17] = "QdHf]$M~J:G0]}\u0001+C8[x[fN!W8I-N%KdJfL>S{N&K\u007f_dHfj?]~N&[\u0003[pJ:J?]s";
        objectArray[18] = "G>#\u001d\u001e/Y69Rc._6;\u001bz5D10\u000e";
        objectArray[19] = "Ux;i8k ]>&\bcbQj";
        objectArray[20] = "\n^x?\u000f\u0004\u0016Dzc\u0015\u0010\u0006G1r\u0011\u0018\u0000Bk?\u0014\u001c\u0015@1\u04f0";
        objectArray[21] = "\\\u00078n]!\u0007M ~20\n\u000b\u0003uW2gNxuP#\u0018\u0007>lM_";
        objectArray[22] = "NJfz\bz\\[:jp7Bcwq\u0011-J826\u0019)YG{p\u00004%";
        objectArray[23] = "\u001a+\u000e$c\u0006Sm\u00179\u001f\u0014Zk\u000e\"d8Lp\u0000<r2Jm\nF&DJt\u001b9o\u0002SigzuFYwZ<y\u001cD\u0016";
        objectArray[24] = ">\u0000{Lb\u0007mXi]\u0006\u0019\u0003\u0007m@wO>@wBxu>AhO<Hy[j@\u0006";
        objectArray[25] = "\u0010?R\u000e\tTGm\bPg\u00e9.c\fN\u0018B\\,T]\u001c:";
        objectArray[26] = "\u0014)sj\t/W\u007f6z`\u02de+\u007fjkXeV%q?\u001c]";
        objectArray[27] = "=o82Sv615z>aa\"9@\u000f}qb~!C=m+E";
        objectArray[28] = " \u001c}~\u007f\u001dc\u001fvg\u0002\u0285\u0019X`~eQ&\\3oz!";
        objectArray[29] = "\u0000ZX\u0018{\u0002I\u001cA\u0005\u0007\u0007T\u001fU\u0013l\u00109\u000eME8@E\bA\u0002~}P\u001b\u000eE:\u0001V\u0017I\u0003\u0007D\u0004\u000eS\u0006x\rB\u0017Nz";
        objectArray[30] = "_a\r'g\u0005\u00109\u001e#\u001f\u0016\u001c2\u000e1c\u0010\u001a_Eeb\u0005\r.N;oM`";
        objectArray[31] = "^_yi\u001dN\u0005\u0015ayrT\u0004TxU\u0013T\bT\u0004w\n\u0000\u001dI4|\t\u000e\u0001/";
        objectArray[32] = "RT|\u0016*\u0010Y\nq^G\u0001\n\u0012G\t7\u001dcUk[=\u0000^\u0013g\u0001 a";
        objectArray[33] = "\u0010;gM\u00172Kq\u007f]x F/wC\u0015L\u0017!%E\u0019qQ-\u007fXx";
        objectArray[34] = "9./ji|=}>u\u0019'd*>\r#?`2jjv#x#R";
        objectArray[35] = "9\u000f'\b\bon]}Vf\u0426\u0007UzX\u0004}x\u001c<A\u0019\u0001";
        objectArray[36] = "\u0011\u0014@t{[\u0013_\u0005x\u001a\u001az\u0017\u0006}xJ\u0005^@de6C\u0013RvfI\nUKk\u001a";
        objectArray[37] = "\u0012\u0013J\u001a\u0018\u0011F\u0010\n\u007f_*\u0016\u0016R\u001d\u000fU_PK\u0000s\u0013\u0012BY\u0003\fZT[D\u007f";
        objectArray[38] = ">7Gj)\"e}_zF1u&Ad=\\9-\u0005b'a\u007f!_\u007fF";
        objectArray[39] = "9pH\u000e+sn\"\u0012PE\u01e3\u0007*\u0015^'axcSG:\u001d;y\u0017M$ }uMPE'{pY\u000f\"rghH7";
        objectArray[40] = "\u0015.\u001f,X[\u0011}\u000e3(\u001fF=\u000fK\u0012\u0018L2Z,G\u0004T#b";
        objectArray[41] = "|`'k\u00122-60*x\u011b\u0011g:+\n,o<p3\u001a";
        objectArray[42] = "rE\u000fenD1F\u0004|\u0013\u011aK\u0005\u001cx*\u0016%RN\"tx";
        objectArray[43] = "@3\u007f\u0016S\u0015\tuf\u000b/\u0004\u001ets\u001dSj@3\u007f\u0016S\u0015\tuf\u000b/\u0000\u001eioN@\u0017\u00164kt\u0016W\u0010lj\u000b_\u0011\tq\u0016";
        objectArray[44] = "j[kQS\u0017)X`H.\u03e3S\u001ce\\SVo_fWJ";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "wU&*t\beDz:\fPpKK2p\u0006#\u001a74|Ae' )aHd\u001628=X\u001c";
    }

    private static Class calcClass_378(long l, long l2) {
        Class<?> clazz = null;
        int n = StringJoinerUtil.calcInt_465(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringJoinerUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1134(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1135(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1136(long l, long l2) {
        int n = StringJoinerUtil.calcInt_465(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringJoinerUtil.calcClass_378(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringJoinerUtil.calcClass_378(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringJoinerUtil.calcField_1134(clazz3, string2, clazz2)) != null) {
                    StringJoinerUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringJoinerUtil.calcField_1135(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringJoinerUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringJoinerUtil.calcClass_378(992578129733186L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1134(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1135(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1136(long l, long l2) {
        int n = StringJoinerUtil.calcInt_465(l, l2);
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
                clazz3 = StringJoinerUtil.calcClass_378(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringJoinerUtil.calcClass_378(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringJoinerUtil.calcMethod_1134(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringJoinerUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringJoinerUtil.calcClass_378(992578129733186L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringJoinerUtil.calcMethod_1135(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringJoinerUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringJoinerUtil.calcClass_378(992578129733186L, 0L);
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

    private static MethodHandle calcMethodHandle_378(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'j' || c == '\u00df' || c == '\u00c0' || c == '\u00e1') {
                field = StringJoinerUtil.calcField_1136(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'j' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00c0' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringJoinerUtil.calcMethod_1136(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_479(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringJoinerUtil.calcMethodHandle_378(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_522(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringJoinerUtil.class, "calcObject_478", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringJoinerUtil.class, "calcObject_479", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

