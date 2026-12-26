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
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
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
import org.rusherhack.client.impl.CipherUtil31;
import org.rusherhack.client.impl.IBindableUtil;
import org.rusherhack.client.impl.JsonSerializableUtil;
import org.rusherhack.client.impl.SettingUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class IReferenceableUtil
extends AbstractCommand {
    private final JsonSerializableUtil jsonSerializableUtil;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor(subCommand={"clear"})
    private String getString() {
        long l = longValue ^ 0x30208F77BC6CL;
        long cfr_ignored_0 = 0x256E4D03AD3B4870L ^ l;
        IReferenceableUtil iReferenceableUtil = this;
        iReferenceableUtil.jsonSerializableUtil.getHashMap().clear();
        IReferenceableUtil iReferenceableUtil2 = this;
        JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(iReferenceableUtil2.jsonSerializableUtil);
        return IBindableUtil.calcString_731("\\JzGmC{\u0006sOlR?Iy\u0006xJpD~J?EpHyOxU");
    }

    @CommandExecutor(subCommand={"remove", "rm", "del", "delete"})
    @CommandExecutor.Argument(value={"feature", "setting"})
    private String calcString_835(IFeature iFeature, Optional<Setting<?>> object) {
        long l;
        block9: {
            block8: {
                boolean bl;
                Setting[] settingArray;
                block4: {
                    block5: {
                        block7: {
                            block6: {
                                l = longValue ^ 0x499EFFF876A2L;
                                settingArray = SettingUtil.getSettingArray_22();
                                IReferenceableUtil iReferenceableUtil = object2;
                                Object object2 = object;
                                object = iReferenceableUtil;
                                bl = ((Optional)object2).isPresent();
                                if (settingArray == null) break block4;
                                if (!bl) break block5;
                                Object object3 = object;
                                boolean bl2 = ((IReferenceableUtil)object3).jsonSerializableUtil.calcBool_84((IReferenceable)((Optional)object2).get());
                                if (settingArray == null) break block6;
                                if (!bl2) break block7;
                                Object object4 = object;
                                bl2 = JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(((IReferenceableUtil)object4).jsonSerializableUtil);
                            }
                            long cfr_ignored_0 = 0x24DC0A3593F6A99BL ^ l;
                            Object[] objectArray = new Object[4 ^ 5];
                            objectArray[3 >> 2] = ((Setting)((Optional)object2).get()).getReferenceKey();
                            return String.format("Removed %s from global config", objectArray);
                        }
                        long cfr_ignored_1 = 0x3A526BF9F4D8044BL ^ l;
                        Object[] objectArray = new Object[2 ^ 3];
                        objectArray[2 & 5] = ((Setting)((Optional)object2).get()).getReferenceKey();
                        throw new CommandException(String.format("%s is not in the global config", objectArray));
                    }
                    Object object5 = object;
                    bl = ((IReferenceableUtil)object5).jsonSerializableUtil.calcBool_84(iFeature);
                }
                if (settingArray == null) break block8;
                if (!bl) break block9;
                Object object6 = object;
                bl = JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(((IReferenceableUtil)object6).jsonSerializableUtil);
            }
            long cfr_ignored_2 = 0x5956C2659CF0A5F3L ^ l;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 ^ 3] = iFeature.getReferenceKey();
            return String.format("Removed %s from global config", objectArray);
        }
        long cfr_ignored_3 = 0x6E45E87743E5F4EEL ^ l;
        throw new CommandException("Failed to remove from global config");
    }

    public IReferenceableUtil(CipherUtil31 cipherUtil31, String string, String object) {
        long l = longValue ^ 0x2CEF9BB60C59L;
        IReferenceableUtil iReferenceableUtil = object2;
        Object object2 = object;
        object = iReferenceableUtil;
        ((AbstractCommand)object)(string, (String)object2);
        ((IReferenceableUtil)object).jsonSerializableUtil = JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().getJsonSerializableUtil();
    }

    @CommandExecutor(subCommand={"list"})
    private String getString_2() {
        StringJoiner stringJoiner;
        block2: {
            long l = longValue ^ 0x44AA123FCEF0L;
            IReferenceableUtil iReferenceableUtil = iterator;
            StringJoiner stringJoiner2 = new StringJoiner("\n");
            IReferenceableUtil iReferenceableUtil2 = iReferenceableUtil;
            Iterator iterator = iReferenceableUtil2.jsonSerializableUtil.getHashMap();
            Setting[] settingArray = SettingUtil.getSettingArray_22();
            int n = 4 ^ 5;
            Iterator iterator2 = iterator = ((HashMap)((Object)iterator)).keySet().iterator();
            while (iterator2.hasNext()) {
                String string = (String)iterator.next();
                int n2 = n++;
                long cfr_ignored_0 = 0x62532ADFDB9896E8L ^ l;
                stringJoiner = stringJoiner2.add(n2 + ". " + string);
                if (settingArray != null) {
                    iterator2 = iterator;
                    continue;
                }
                break block2;
            }
            stringJoiner = stringJoiner2;
        }
        return stringJoiner.toString();
    }

    /*
     * Unable to fully structure code
     */
    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"feature", "setting"})
    private String calcString_836(IFeature var1_1, Optional<Setting<?>> var2_2) {
        block10: {
            block9: {
                var3_3 = IReferenceableUtil.longValue ^ 52190426529984L;
                var5_4 = SettingUtil.getSettingArray_22();
                v0 = this;
                this = var2_2;
                var2_2 = v0;
                v1 = this.isPresent();
                if (var5_4 != null) {
                    if (v1) {
                        var6_5 = var2_2;
                        v1 = ((IReferenceableUtil)var6_5).jsonSerializableUtil.calcBool_83((IReferenceable)this.get());
                        if (var5_4 != null) {
                            if (v1) {
                                var9_6 = var2_2;
                                JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(((IReferenceableUtil)var9_6).jsonSerializableUtil);
                                8699031120397046344L ^ var3_3;
                                v2 = new Object[5 >> 2];
                                v2[5 >> 3] = ((Setting)this.get()).getReferenceKey();
                                return String.format("Added %s to global config", v2);
                            } else {
                                ** GOTO lbl-1000
                            }
                        }
                    } else lbl-1000:
                    // 3 sources

                    {
                        var12_7 = var2_2;
                        v1 = ((IReferenceableUtil)var12_7).jsonSerializableUtil.calcBool_83(var1_1);
                    }
                }
                if (var5_4 == null) break block9;
                if (!v1) break block10;
                var15_8 = var2_2;
                v1 = JsonConfigurationUtil.jsonConfigurationUtil.getISerializableManager().saveConfig(((IReferenceableUtil)var15_8).jsonSerializableUtil);
            }
            9067034863316223581L ^ var3_3;
            v3 = new Object[4 ^ 5];
            v3[5 >> 3] = var1_1.getReferenceKey();
            return String.format("Added %s to global config", v3);
        }
        4563718214290525521L ^ var3_3;
        throw new CommandException("Failed to add to global config");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                IReferenceableUtil.longValue = VectorUtil.calcUtil3_2(-6122722331068295634L, -417942748548236910L, MethodHandles.lookup().lookupClass()).calcLong_10(140301275669417L);
                IReferenceableUtil.listOfObject = new Object[48];
                IReferenceableUtil.listOfString_2 = new String[48];
                IReferenceableUtil.doVoid_857();
                IReferenceableUtil.map = new HashMap<K, V>(13);
                var0 = IReferenceableUtil.longValue ^ 123615517255596L;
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
                var9_3 = new String[9];
                var7_4 = 0;
                var6_5 = "\u00b7\u0007\u0086sZCq_E\u00c1\u0084\u00f5\u00853>\u00f38\u0094L\u00df\u00ca\u00fa'\u00d7B\u00ff\u0012\u0096\u00f4\u0017Ck\u00a4\u00d1~\u000bW\u0082K\u00aa\u0015\u00e0/\u001cP^\bV\u00ba]\u00af5\u00fc\u00e9\u00fe\u00fe0\u00fe(Y\u001fF\u00da\u0005V:I\n\u00e3h\u0006\u00f81\u0000^\u00cb\u009e\u0097\u00b6\u00a4=X\u00a2\u00ce\u00c4]\u00bc\u00d2jn\u00ef\u0085\u00f2\u00eeJ} $\u00c5\u00bd\u00cc \u0092\u00be\u0082\u00108\u0082\u00c1\u00af\u00b0\u00af\u0080\u00b2\u00f0\u0006\u0015r\u008ey,\u00c6@x\u00c6\u00a4\u0086\f\u00fb\u009d\\?\u00ef\u0006]\u0082\u00bb'$\u00cd\u001c*\u00f4\u00b8\u00bc\u00e4\u00fb3i\u00fc\u0085\u0095;H\u0087\u00ad\u0097\u00de\u00c6<nt\u00f3f\u008e\u00a5O\u0007\u00bd)\u00cc'6\u00e3\u00d8\u00cd\u00f1\u00f9\u0091\u00bf\u009d\u0017@\f`\u00a8\u00a88\u00bd\u0091b\u000f\u00fc\u001aF\u008dO\u00bbe\u0003OT-G\u009c\u00ea\b\u00d5\u009d\u0019\u00a6\u000e,\u00d7{\u00d5\u00b3\u00a7)\u007f\u00ad7\u00efJ\u00fdY\u00b5\u00d3\u00fe\u00f4B\u0012B\\8\u00c0t>\u00ec\u000b\u0019D\n\u00f38\u00f6&\u00e1\u00ae\bt\u00a7+0x\u0088\"\u00b8Ny\u009e\u00c6)\u00bf\u0097\u00c5@\u0098\u00ab\u0085\u008e:8\u00a7\u00e83\u00fd\u00fa\u00e3w\r\b\u0087\u008e8M<\u00b5\u00de.\u00a05\u00c9\u0085\u00e86i\u00df\u0004\u00a4\u00cc8\u00ee;L/\u001e%;>#\u00de\u0012\u0006\u00bf\u00d7\u00b4W\u00bb_O)\"\u001aI\u00f5\u00f2\u00e7\u0086\r]e{N\u0004\u007f=\u00f1\u00db\u00be+R\u00df\u008b\u00f7@'>\u00fbL'\u0093P\u00a5\u00f6\u00dcn,";
                var8_6 = "\u00b7\u0007\u0086sZCq_E\u00c1\u0084\u00f5\u00853>\u00f38\u0094L\u00df\u00ca\u00fa'\u00d7B\u00ff\u0012\u0096\u00f4\u0017Ck\u00a4\u00d1~\u000bW\u0082K\u00aa\u0015\u00e0/\u001cP^\bV\u00ba]\u00af5\u00fc\u00e9\u00fe\u00fe0\u00fe(Y\u001fF\u00da\u0005V:I\n\u00e3h\u0006\u00f81\u0000^\u00cb\u009e\u0097\u00b6\u00a4=X\u00a2\u00ce\u00c4]\u00bc\u00d2jn\u00ef\u0085\u00f2\u00eeJ} $\u00c5\u00bd\u00cc \u0092\u00be\u0082\u00108\u0082\u00c1\u00af\u00b0\u00af\u0080\u00b2\u00f0\u0006\u0015r\u008ey,\u00c6@x\u00c6\u00a4\u0086\f\u00fb\u009d\\?\u00ef\u0006]\u0082\u00bb'$\u00cd\u001c*\u00f4\u00b8\u00bc\u00e4\u00fb3i\u00fc\u0085\u0095;H\u0087\u00ad\u0097\u00de\u00c6<nt\u00f3f\u008e\u00a5O\u0007\u00bd)\u00cc'6\u00e3\u00d8\u00cd\u00f1\u00f9\u0091\u00bf\u009d\u0017@\f`\u00a8\u00a88\u00bd\u0091b\u000f\u00fc\u001aF\u008dO\u00bbe\u0003OT-G\u009c\u00ea\b\u00d5\u009d\u0019\u00a6\u000e,\u00d7{\u00d5\u00b3\u00a7)\u007f\u00ad7\u00efJ\u00fdY\u00b5\u00d3\u00fe\u00f4B\u0012B\\8\u00c0t>\u00ec\u000b\u0019D\n\u00f38\u00f6&\u00e1\u00ae\bt\u00a7+0x\u0088\"\u00b8Ny\u009e\u00c6)\u00bf\u0097\u00c5@\u0098\u00ab\u0085\u008e:8\u00a7\u00e83\u00fd\u00fa\u00e3w\r\b\u0087\u008e8M<\u00b5\u00de.\u00a05\u00c9\u0085\u00e86i\u00df\u0004\u00a4\u00cc8\u00ee;L/\u001e%;>#\u00de\u0012\u0006\u00bf\u00d7\u00b4W\u00bb_O)\"\u001aI\u00f5\u00f2\u00e7\u0086\r]e{N\u0004\u007f=\u00f1\u00db\u00be+R\u00df\u008b\u00f7@'>\u00fbL'\u0093P\u00a5\u00f6\u00dcn,".length();
                var5_7 = 56;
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
                    var9_3[var7_4++] = IReferenceableUtil.calcString_837(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u000fv\u00812\u00ee\u00fcU\u00d7Pu!\u00d8\u00be\u00c4\u00d3\u0083\u00ec\u009e\u007f\u00ad\f\u000eE\u00e5\u009a<\u00c1\u00d3\u00f0>\u00ca\u0081B<u~~w\u009e@\u0016\u0018N\u0005\u009f\u001c\u00e1\u00d30o5t\u0006(MfW\u00fc\u000eW\u00c5\u0005\u008be\u0018\u0083\u008d@5\b\u00adF>:@\u0087\u00be\u00ff\u008b\u00fb\u00d2\u00de\u00e8\u001c.\u0006\u0084\u00aeZ\u00e1^\t,\u00ab8B,";
                    var8_6 = "\u000fv\u00812\u00ee\u00fcU\u00d7Pu!\u00d8\u00be\u00c4\u00d3\u0083\u00ec\u009e\u007f\u00ad\f\u000eE\u00e5\u009a<\u00c1\u00d3\u00f0>\u00ca\u0081B<u~~w\u009e@\u0016\u0018N\u0005\u009f\u001c\u00e1\u00d30o5t\u0006(MfW\u00fc\u000eW\u00c5\u0005\u008be\u0018\u0083\u008d@5\b\u00adF>:@\u0087\u00be\u00ff\u008b\u00fb\u00d2\u00de\u00e8\u001c.\u0006\u0084\u00aeZ\u00e1^\t,\u00ab8B,".length();
                    var5_7 = 48;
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
                    var9_3[var7_4++] = IReferenceableUtil.calcString_837(var10_9).intern();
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
        IReferenceableUtil.listOfString = var9_3;
        IReferenceableUtil.listOfString_1 = new String[9];
        IReferenceableUtil.listOfString_2[4] = "java/lang/Boolean";
        IReferenceableUtil.listOfString_2[8] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_403(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_837(byte[] byArray) {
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

    private static String calcString_838(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5DD0;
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
            IReferenceableUtil.listOfString_1[n2] = IReferenceableUtil.calcString_837(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1057(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = IReferenceableUtil.calcString_838(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1202(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1049(long l, long l2) {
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
            case 0 -> 3;
            case 1 -> 60;
            case 2 -> 53;
            case 3 -> 15;
            case 4 -> 47;
            case 5 -> 5;
            case 6 -> 25;
            case 7 -> 0;
            case 8 -> 2;
            case 9 -> 13;
            case 10 -> 17;
            case 11 -> 58;
            case 12 -> 34;
            case 13 -> 40;
            case 14 -> 42;
            case 15 -> 7;
            case 16 -> 41;
            case 17 -> 55;
            case 18 -> 38;
            case 19 -> 20;
            case 20 -> 23;
            case 21 -> 32;
            case 22 -> 43;
            case 23 -> 54;
            case 24 -> 57;
            case 25 -> 62;
            case 26 -> 52;
            case 27 -> 21;
            case 28 -> 63;
            case 29 -> 56;
            case 30 -> 6;
            case 31 -> 8;
            case 32 -> 28;
            case 33 -> 36;
            case 34 -> 12;
            case 35 -> 27;
            case 36 -> 48;
            case 37 -> 29;
            case 38 -> 4;
            case 39 -> 49;
            case 40 -> 59;
            case 41 -> 16;
            case 42 -> 61;
            case 43 -> 31;
            case 44 -> 10;
            case 45 -> 44;
            case 46 -> 51;
            case 47 -> 11;
            case 48 -> 26;
            case 49 -> 50;
            case 50 -> 37;
            case 51 -> 9;
            case 52 -> 45;
            case 53 -> 14;
            case 54 -> 24;
            case 55 -> 33;
            case 56 -> 39;
            case 57 -> 22;
            case 58 -> 19;
            case 59 -> 35;
            case 60 -> 30;
            case 61 -> 1;
            case 62 -> 46;
            default -> 18;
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
        IReferenceableUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_857() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "UQ1\u0003c@IK3_yTYHxN}\\_M\"\u0003xXJOx\u0271";
        objectArray[1] = ";5I\u0014\u0012H%=S[t\\\"<r\u0014L";
        objectArray[2] = "\u0010`7}zX\fz5!`L\u001cy~0dD\u001a|$}a@\u000f~~\u00a8";
        objectArray[3] = "\u000fx z\u0012\\\u0013b\"&\bH\u0003ai7\f@\u0005d3z\u0001Y\t$$;\u000eO\tmi\u0017\u000fG\u0006c !\u0012H\u0014c(:";
        objectArray[4] = Boolean.TYPE;
        IReferenceableUtil.listOfString_2[4] = "java/lang/Boolean";
        objectArray[5] = "'\u007f?1\ng;e=m\u0010s+fv|\u0014{-c,1\u0011\u007f8av\u03b6";
        objectArray[6] = "|~p1gOwqa~\u001aWdvh7";
        objectArray[7] = "SV2\\\u0003.OL0\u0000\u0019:_O{\u0011\u001d2YJ!\\\u042e";
        objectArray[8] = Void.TYPE;
        IReferenceableUtil.listOfString_2[8] = "java/lang/Void";
        objectArray[9] = "_I@|+nCSB 1zSP\t15rUUS|0v@W\t\u044c";
        objectArray[10] = "D\u0012tjStX\bv6I`H\u000b='NsNNz*UdY\u0006r'Dr\u0005)A!GdY\u0005}'D`I\fv";
        objectArray[11] = "@:FI?=\\ D\u0015%)L#\u000f\u0004!!J&UI,8FfT\u000ec?F&E\b:fL'O\u0013(0[fb\b#<J0U&.<F'O";
        objectArray[12] = "my\u001b`'\u0006my\f<+\tw2\f\"+\u001cpC^{{";
        objectArray[13] = "\u001fm#<cN\u0003w!`yZ\u0013tjq}R\u0015q0<xV\u0000sj\u024b";
        objectArray[14] = "oxi!Y,FAu;[p\\Ue8\u0010a[Fc}Mg@@o=Y,gQr'WlS\u000f";
        objectArray[15] = "N`D!)^Ph^nH[Ph].fG";
        objectArray[16] = "\rk\u000e0>k\u0011q\fl$\u007f\u0001rG}#l\u00077\u000f{-j\u0017k\f0\u0005X\u0007x\u001dk>{";
        objectArray[17] = "[J6P}\u0010PE'\u001f\u001c\u001e[N#E";
        objectArray[18] = ")Q^j/o5K\\65{%H\u0017'2h#\rJ!)n/M^j\u000e\u007f2WP*:";
        objectArray[19] = "\rE\u0014\fUAxe\u001f\u0003D\u000e\u0019k\u0014\b@Tm";
        objectArray[20] = "\u0001\u000e\u001fJAE\u001f\u0006\u0005\u0005<D\u0019\u0006\u0007L%_\u0002\u0001\fY";
        objectArray[21] = "\u0013g\u0012MlH\ro\b\u0002\u000bI\u001ct\u0005X-O";
        objectArray[22] = "\u0001]7^I[\u001fU-\u00114K\u001f";
        objectArray[23] = "l\u0018\u000f\u0000\n\u0005g\u0017\u001eOg\u0001g\u000b*\u0004U\u001cc\u0017\u001a\u0004";
        objectArray[24] = "N\to=\u0015Q\u000fQ=@\u047c>L\u0004m1NGJ\u00134;u\u0005L\u0014v9\u0019@\u000e\u000bv@";
        objectArray[25] = "\u0014Bg.g\u0018U\u001a5S\u02b7wT\\w>y\u001aDBuS";
        objectArray[26] = "4\u001dJN~\u0002uE\u00183\u013cm6\u0010HB%\u00140\u0007\u0011H\u001eV6\u0000SJr\u0013t\u001fS3";
        objectArray[27] = "*P7\u0018\u0006\fb\u0004 \u0003\u007f\u0013y\u00160/\u0018\u000e~\t2dE\u000fySd\u001a\u0004\u0019qR]_@\u0016k\u00111\u001a\u0002\tkh";
        objectArray[28] = "q*\u0006e=49~\u0011~D\u0270K/\u000f{90$nW)D";
        objectArray[29] = "\u001c(ImYzOw\u0015u :\u0016\u0011SqA \u001eJ\u00135\u00117@3A2L<q";
        objectArray[30] = "%h\u0019]&*h,\u001c_\\w\u001a.^\u0012-jc|YO&[&,QRm\"t+\fY\\";
        objectArray[31] = "\u0010(K5k0G2O#\r\u001d+i\ty|qR;\u000e$w@\u0017k\u00069<9El[2\r";
        objectArray[32] = "l\u001eJ\u001a.Rn\u0018O\u0018@GRWF\u00198\u0011,_@D..b\u000bL\u0007\u007fPj\r\u0011\u0011@";
        objectArray[33] = "RU%;CuY\u0013(5s\u02c7cX%zI8\u0013\u000b(-\u001aD";
        objectArray[34] = "\u0004\u0000\u0000\u0015 JU\u0018\u0013\u0013^W\u0004\u0002\rw5\u000e\u0007\u0014\u001bJ:WQ\u001bq";
        objectArray[35] = "z\u0016e-6+7_`s\u000f\u02efF\\<(s2\"\u0014h?hK";
        objectArray[36] = "BFoj\rH\u0013E-gaFPsjz\u001aJMW\u0010,^YPR|i\u001cFP+";
        objectArray[37] = "/\u0010$\u0017JA?\u000e&z_H?\u0004,z\n\u001c2P1\u0004TE(\u0013V";
        objectArray[38] = "\u000b\u0018\u0005i[d^BZ}2r\f\u0007;k\\p\u001b\u0016\u0007m_^\f\na:\f,\u0010J\u0018h\u000bq\u001b{";
        objectArray[39] = "(qDPC0yr\u0006]/0,`;F\u00101'v\u0006IIg(\u001c";
        objectArray[40] = "E\u0016\u0017' ,G\u0010\u0012%N\u0322{R\u0014 30\u0014\u0013Lr";
        objectArray[41] = "f\u0012D\u0007\u000f.c\u0007^\t5(`\u0012u\u0016[*w\u0003I\u0010X\u0004`\u001f/G\u000bv|_V\u0015\f+wn";
        objectArray[42] = "D_\u0005'70\u0015G\u0016!I+@V2(97)\u0016K;22ES\t$2K";
        objectArray[43] = ">&$;\u0000\raeg&qQ,2g?\rW*_p$\u0000R.$!<\u0013TP";
        objectArray[44] = "XC\u0011*/\u0000H]\u0013G2\u0000Te\u000e;Q\u0003\\\u0007\u000e6l\\\u001fD\u0013G";
        objectArray[45] = "}u%\r\u007fw/rx\u0006N`&1q\u00152\u000e}u%\r\u007fw/rx\u0006Nb%\",\u0019>i%,*|r0p:%\u0005 7-1\u0014";
        objectArray[46] = "D\u001f\u0003Y'\t\tV\u0006\u0007\u001e\u03a1xS\u0012WqP\u0018\u001e[R/";
        Object[] objectArray2 = objectArray;
        objectArray[47] = "\f\u0000[gW)__\u0007\u007f.|\r\u000e=n\u0013l\u0018\u001a\u0006|Hu\u0013bPcHs\u0018^\u0003<\u0014ka";
    }

    private static Class calcClass_761(long l, long l2) {
        Class<?> clazz = null;
        int n = IReferenceableUtil.calcInt_1049(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            IReferenceableUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2283(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2284(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2285(long l, long l2) {
        int n = IReferenceableUtil.calcInt_1049(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = IReferenceableUtil.calcClass_761(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IReferenceableUtil.calcClass_761(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = IReferenceableUtil.calcField_2283(clazz3, string2, clazz2)) != null) {
                    IReferenceableUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IReferenceableUtil.calcField_2284(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IReferenceableUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IReferenceableUtil.calcClass_761(1239693452363962L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2283(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2284(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2285(long l, long l2) {
        int n = IReferenceableUtil.calcInt_1049(l, l2);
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
                clazz3 = IReferenceableUtil.calcClass_761(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IReferenceableUtil.calcClass_761(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IReferenceableUtil.calcMethod_2283(clazz, string, clazz2, n2, classArray2)) != null) {
                        IReferenceableUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IReferenceableUtil.calcClass_761(1239693452363962L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IReferenceableUtil.calcMethod_2284(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IReferenceableUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IReferenceableUtil.calcClass_761(1239693452363962L, 0L);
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

    private static MethodHandle calcMethodHandle_761(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 't' || c == '\u00d2' || c == '\u00fe' || c == 'p') {
                field = IReferenceableUtil.calcField_2285(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 't' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = IReferenceableUtil.calcMethod_2285(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'k' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1058(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IReferenceableUtil.calcMethodHandle_761(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1203(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(IReferenceableUtil.class, "calcObject_1057", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(IReferenceableUtil.class, "calcObject_1058", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

