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
import java.net.URI;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.JsonObjectUtil;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class pluginCommand
extends Command {
    private static final Component CONST_1715;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    private Component calcclass_2561_2(JsonObjectUtil object, boolean bl) {
        StringBuilder stringBuilder;
        block29: {
            String[] stringArray;
            long l;
            block28: {
                Object object2;
                String string;
                block26: {
                    block27: {
                        block25: {
                            Object object3;
                            block24: {
                                boolean bl2;
                                block23: {
                                    String string2;
                                    block22: {
                                        String string3;
                                        block21: {
                                            block20: {
                                                l = longValue ^ 0x2C142672FF43L;
                                                pluginCommand pluginCommand2 = object4;
                                                Object object4 = object;
                                                object = pluginCommand2;
                                                bl2 = JsonConfigurationUtil.jsonConfigurationUtil.getStringUtil().getCollection_3().contains(object4);
                                                string = MobEffectInstanceUtil.getString();
                                                stringBuilder = new StringBuilder(((JsonObjectUtil)object4).getString());
                                                if (bl) break block20;
                                                string3 = ((JsonObjectUtil)object4).getString_2();
                                                if (string == null) break block21;
                                                if (string3 != null) {
                                                    stringBuilder.append(" ").append(((JsonObjectUtil)object4).getString_2());
                                                }
                                            }
                                            string3 = stringBuilder.toString();
                                        }
                                        stringBuilder = Component.method_43470((String)string3);
                                        string2 = ((JsonObjectUtil)object4).getString_4();
                                        if (string == null) break block22;
                                        if (string2 == null) break block23;
                                        string2 = ((JsonObjectUtil)object4).getString_4();
                                    }
                                    if (!string2.isBlank()) {
                                        ClickEvent.class_10608 class_106082 = new ClickEvent.class_10608(URI.create(((JsonObjectUtil)object4).getString_4()));
                                        Style class_25832 = Style.EMPTY;
                                        stringBuilder.method_27696(class_25832.method_10958((ClickEvent)class_106082));
                                    }
                                }
                                object3 = stringBuilder.method_27692(bl2 ? ChatFormatting.RED : ChatFormatting.GREEN);
                                if (string == null) break block24;
                                if (!bl) break block25;
                                object3 = stringBuilder;
                            }
                            return object3;
                        }
                        object2 = object4;
                        if (string == null) break block26;
                        if (((JsonObjectUtil)object2).getString_5() == null) break block27;
                        object2 = object4;
                        if (string == null) break block26;
                        if (!((JsonObjectUtil)object2).getString_5().isBlank()) {
                            long cfr_ignored_0 = 0x4AC66E2A31C7BCEDL ^ l;
                            stringBuilder.method_27693("\n  Description: " + ((JsonObjectUtil)object4).getString_5());
                        }
                    }
                    object2 = object4;
                }
                stringArray = ((JsonObjectUtil)object2).getStringArray_16();
                if (string == null) break block28;
                if (stringArray == null) break block29;
                stringArray = ((JsonObjectUtil)object4).getStringArray_16();
            }
            if (stringArray.length > 0) {
                long cfr_ignored_1 = 0x6FC2189B6756B354L ^ l;
                long cfr_ignored_2 = 0x57EB328BFA5C89BEL ^ l;
                stringBuilder.method_27693("\n  Authors: " + String.join((CharSequence)", ", ((JsonObjectUtil)object4).getStringArray_16()));
            }
        }
        return stringBuilder;
    }

    public pluginCommand() {
        long l = longValue ^ 0x7CE6E0EA0000L;
        pluginCommand pluginCommand2 = this;
        long cfr_ignored_0 = 0x7FFDABF6E102BDABL ^ l;
        long cfr_ignored_1 = 0x6399581F399FE52FL ^ l;
        super("plugin", "Manage rusherhack plugins");
        String[] stringArray = new String[2];
        long cfr_ignored_2 = 0x4038B2A27932C86FL ^ l;
        stringArray[5 >> 3] = "plugins";
        long cfr_ignored_3 = 0x1EE13E0083A09C71L ^ l;
        stringArray[2 ^ 3] = "pl";
        pluginCommand2.addAliases(stringArray);
    }

    @CommandExecutor
    private Component getclass_2561() {
        int n;
        JsonObjectUtil jsonObjectUtil2;
        Iterator<JsonObjectUtil> iterator;
        MutableComponent class_52502;
        int n2;
        MutableComponent class_52503;
        String string;
        pluginCommand pluginCommand2;
        long l;
        block11: {
            l = longValue ^ 0x672FEB7F6DC7L;
            pluginCommand2 = iterator;
            Collection<JsonObjectUtil> collection = JsonConfigurationUtil.jsonConfigurationUtil.getStringUtil().getCollection();
            string = MobEffectInstanceUtil.getString();
            Collection<JsonObjectUtil> collection2 = JsonConfigurationUtil.jsonConfigurationUtil.getStringUtil().getCollection_2();
            class_52503 = Component.method_43470((String)"\n");
            n2 = 5 >> 2;
            if (!collection2.isEmpty()) {
                long cfr_ignored_0 = 0x3356E499A7C8EF38L ^ l;
                Object[] objectArray = new Object[3 & 5];
                objectArray[3 >> 2] = collection2.size();
                class_52502 = Component.method_43470((String)String.format("Core Plugins (%d): \n", objectArray)).method_27692(ChatFormatting.BLUE);
                class_52503.method_10852((Component)class_52502);
                iterator = collection2.iterator();
                Iterator<JsonObjectUtil> iterator2 = iterator;
                while (iterator2.hasNext()) {
                    jsonObjectUtil2 = iterator.next();
                    if (string != null) {
                        if (n2 == 0) {
                            long cfr_ignored_1 = 0x71A2FA8BB721EAA1L ^ l;
                            class_52503.method_27693(", ");
                        }
                        class_52503.method_10852(pluginCommand2.calcclass_2561_2(jsonObjectUtil2, (3 & 5) != 0));
                        n2 = 2 & 5;
                    }
                    iterator2 = iterator;
                }
            }
            class_52502 = new ArrayList();
            for (JsonObjectUtil jsonObjectUtil2 : collection) {
                n = collection2.contains(jsonObjectUtil2) ? 1 : 0;
                if (string != null) {
                    if (string != null) {
                        if (n != 0) continue;
                        class_52502.add(jsonObjectUtil2);
                    }
                    if (string != null) continue;
                }
                break block11;
            }
            n = n2;
        }
        if (n == 0) {
            class_52503.method_27693("\n");
        }
        long cfr_ignored_2 = 0x5DEA141C957F25D7L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[2 & 5] = class_52502.size();
        class_52503.method_10852((Component)Component.method_43470((String)String.format("Plugins (%d): \n", objectArray)).method_27692(ChatFormatting.AQUA));
        n2 = 5 >> 2;
        iterator = class_52502.iterator();
        Iterator<JsonObjectUtil> iterator3 = iterator;
        while (iterator3.hasNext()) {
            jsonObjectUtil2 = iterator.next();
            if (string != null) {
                if (n2 == 0) {
                    long cfr_ignored_3 = 0x369C28731E475200L ^ l;
                    class_52503.method_27693(", ");
                }
                class_52503.method_10852(pluginCommand2.calcclass_2561_2(jsonObjectUtil2, 5 >> 2));
                n2 = 3 >> 2;
            }
            iterator3 = iterator;
        }
        return class_52503;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                pluginCommand.longValue = VectorUtil.calcUtil3_2(-5713999872349479252L, -6189005911263428194L, MethodHandles.lookup().lookupClass()).calcLong_10(37523578426287L);
                var9 = pluginCommand.longValue ^ 88576246032747L;
                pluginCommand.listOfObject = new Object[75];
                pluginCommand.listOfString_2 = new String[75];
                pluginCommand.doVoid_502();
                pluginCommand.map = new HashMap<K, V>(13);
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
                var7_3 = new String[13];
                var5_4 = 0;
                var4_5 = "\u001dS\u008a\u000b8\u00cd\u00c8\u00ed\u00ca\u00fc\u00cc1_U\u009da\u0010\u00a7Q/\u00ac\u008b\u0017\u0082\u00cf\u00a6\u00a4\u001a\u008cJ\u00f4\u00f3\u008d\u0010|\u00a9\u0005g\u00a1y\u00de\u00fe\u00aa\u00ec\u001e\u009as\u00bd\u00dfz \u008d\u0017\u00de\u008e\u00aa\u00e2\u0000\u0094\u00d2S\u00aa\u00d2\u001a`\u0002\u0083Y\u00e5w)\u0006&\u0003wB\u00cb\u00cd\u009e5\u00e0\u00ad\u00b3(3?hw\u00d3\u009e.\u0097\u00c0\u0015\u00dc\u00c7\u00b0\u00f2k-B.\u0011\u0088\u0094\u00174\u00f5\u00fe\u0018\u00c8\u00b8;\u00af\u00a3\u0087\u0092\u008e\u00c6\u00ec\u00d5\u001b\u00cf\u0097\u0010G}|f\u00e6\u00a9\u0007g)\u00f9\b-[J\r\u00fa \u00d0~\u00e0u0\u0085\u009aZzX9\\\u0090I\u00ac4\u00d5\u00d4\u0007\u00c7\u00c6\u00af9\u0091\u0081\u009a\u009b\u0082Wt\u00ac\u00b1(\u00ea8\u00a9\u00dd\u0086s\u0080\u008f\u00e9\u00c3\u00e6\u00a3\u00f6\\m\u00d6\u00ab\u00f4kE\u00b9@+8\u00e4V\u00baM\u00c7\u008f\u0094\u00d0\u00d6\u0087v\u0097\u00fc\u00d8\u001f\u0000\u0010\u001d\u0011\u00a8\u00ce\u00cf\u008b\u00dc\\\u0090\u0013q\u000f_B\u0004L(\r\u00cds|\u0017-\u0083\u00c6!\u00c1\u00c3<\u009du%\u0012\u00d4\u00a8\u00df\u0087\u00abiJz\u00fd\u0090\u00e7\u00b2\u00dd\u00e9t\u009e\u000e\u0001hCvH\u00ba\u00a4\u0010\u00f3x\u0085\u00eb\u00ddE\u00fe\u00e8\u00f8\u00ec\u00bf\u00dd\u00f1\u009f\u00f7g";
                var6_6 = "\u001dS\u008a\u000b8\u00cd\u00c8\u00ed\u00ca\u00fc\u00cc1_U\u009da\u0010\u00a7Q/\u00ac\u008b\u0017\u0082\u00cf\u00a6\u00a4\u001a\u008cJ\u00f4\u00f3\u008d\u0010|\u00a9\u0005g\u00a1y\u00de\u00fe\u00aa\u00ec\u001e\u009as\u00bd\u00dfz \u008d\u0017\u00de\u008e\u00aa\u00e2\u0000\u0094\u00d2S\u00aa\u00d2\u001a`\u0002\u0083Y\u00e5w)\u0006&\u0003wB\u00cb\u00cd\u009e5\u00e0\u00ad\u00b3(3?hw\u00d3\u009e.\u0097\u00c0\u0015\u00dc\u00c7\u00b0\u00f2k-B.\u0011\u0088\u0094\u00174\u00f5\u00fe\u0018\u00c8\u00b8;\u00af\u00a3\u0087\u0092\u008e\u00c6\u00ec\u00d5\u001b\u00cf\u0097\u0010G}|f\u00e6\u00a9\u0007g)\u00f9\b-[J\r\u00fa \u00d0~\u00e0u0\u0085\u009aZzX9\\\u0090I\u00ac4\u00d5\u00d4\u0007\u00c7\u00c6\u00af9\u0091\u0081\u009a\u009b\u0082Wt\u00ac\u00b1(\u00ea8\u00a9\u00dd\u0086s\u0080\u008f\u00e9\u00c3\u00e6\u00a3\u00f6\\m\u00d6\u00ab\u00f4kE\u00b9@+8\u00e4V\u00baM\u00c7\u008f\u0094\u00d0\u00d6\u0087v\u0097\u00fc\u00d8\u001f\u0000\u0010\u001d\u0011\u00a8\u00ce\u00cf\u008b\u00dc\\\u0090\u0013q\u000f_B\u0004L(\r\u00cds|\u0017-\u0083\u00c6!\u00c1\u00c3<\u009du%\u0012\u00d4\u00a8\u00df\u0087\u00abiJz\u00fd\u0090\u00e7\u00b2\u00dd\u00e9t\u009e\u000e\u0001hCvH\u00ba\u00a4\u0010\u00f3x\u0085\u00eb\u00ddE\u00fe\u00e8\u00f8\u00ec\u00bf\u00dd\u00f1\u009f\u00f7g".length();
                var3_7 = 16;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = pluginCommand.calcString_373(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00f33\u001c\u00b9\u00a4\u00e6\u0004\u008bk\u00db\u0094&1\u00b8rN8\u008c.\u00c4\u008d\u0097\t\u00dc\u00ad\u0085\u00e0\u000e@\u0085\u00f0\u00a0\u00b8o\u009f\f\u00bc8\u00d2t\u0004_\u00bc\"\u00fa\u00d8\u00f2\u00ce\u00a7\u0005?:3<\u00f3\u00b6\u00c7T\u0013q-\u008e\u00cdW\u0015\u0087\u00da\u00d1i\u0099P \u00bd";
                    var6_6 = "\u00f33\u001c\u00b9\u00a4\u00e6\u0004\u008bk\u00db\u0094&1\u00b8rN8\u008c.\u00c4\u008d\u0097\t\u00dc\u00ad\u0085\u00e0\u000e@\u0085\u00f0\u00a0\u00b8o\u009f\f\u00bc8\u00d2t\u0004_\u00bc\"\u00fa\u00d8\u00f2\u00ce\u00a7\u0005?:3<\u00f3\u00b6\u00c7T\u0013q-\u008e\u00cdW\u0015\u0087\u00da\u00d1i\u0099P \u00bd".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl37:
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
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = pluginCommand.calcString_373(var8_9).intern();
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
lbl54:
                // 1 sources

                ** continue;
            }
        }
        pluginCommand.listOfString = var7_3;
        pluginCommand.listOfString_1 = new String[13];
        7610890988292758974L ^ var9;
        pluginCommand.CONST_1715 = Component.method_43470((String)" - ").method_27692(ChatFormatting.DARK_GRAY);
        pluginCommand.listOfString[1] = "/A\u00c3\u00e5!\u00f6\u0083\u00e8";
        pluginCommand.listOfString[3] = "\u00f9>\u00b5\r\u00ac0\u00c9\u00bcgJ\u00ca\u00aa\u00db\u00c2\u00e2\u009e";
        pluginCommand.listOfString_2[11] = "java/lang/Boolean";
        pluginCommand.listOfString_2[25] = "java/lang/Void";
        pluginCommand.listOfString_2[28] = "java/lang/Integer";
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"plugin"})
    private Component calcclass_2561_3(String string) {
        long l = longValue ^ 0x477E1E632476L;
        pluginCommand pluginCommand2 = iterator;
        Iterator<JsonObjectUtil> iterator = JsonConfigurationUtil.jsonConfigurationUtil.getStringUtil().getCollection().iterator();
        String string2 = MobEffectInstanceUtil.getString();
        while (iterator.hasNext()) {
            JsonObjectUtil jsonObjectUtil;
            Object object = iterator.next();
            while ((jsonObjectUtil = (JsonObjectUtil)object).getString().equalsIgnoreCase(string)) {
                object = pluginCommand2.calcclass_2561_2(jsonObjectUtil, 3 >> 2);
                if (string2 == null) continue;
                return object;
            }
        }
        long cfr_ignored_0 = 0x158E98FE8E8A578EL ^ l;
        return Component.method_43470((String)"Plugin not found.");
    }

    private static IdentifierException calcclass_151_235(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_373(byte[] byArray) {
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

    private static String calcString_374(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x490B;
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
            pluginCommand.listOfString_1[n2] = pluginCommand.calcString_373(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_570(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = pluginCommand.calcString_374(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_634(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_569(long l, long l2) {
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
            case 1 -> 40;
            case 2 -> 16;
            case 3 -> 47;
            case 4 -> 28;
            case 5 -> 51;
            case 6 -> 32;
            case 7 -> 53;
            case 8 -> 29;
            case 9 -> 60;
            case 10 -> 6;
            case 11 -> 25;
            case 12 -> 26;
            case 13 -> 15;
            case 14 -> 14;
            case 15 -> 62;
            case 16 -> 24;
            case 17 -> 23;
            case 18 -> 36;
            case 19 -> 37;
            case 20 -> 59;
            case 21 -> 18;
            case 22 -> 52;
            case 23 -> 7;
            case 24 -> 33;
            case 25 -> 43;
            case 26 -> 41;
            case 27 -> 17;
            case 28 -> 42;
            case 29 -> 4;
            case 30 -> 58;
            case 31 -> 38;
            case 32 -> 27;
            case 33 -> 22;
            case 34 -> 21;
            case 35 -> 0;
            case 36 -> 3;
            case 37 -> 54;
            case 38 -> 19;
            case 39 -> 31;
            case 40 -> 10;
            case 41 -> 61;
            case 42 -> 46;
            case 43 -> 9;
            case 44 -> 5;
            case 45 -> 20;
            case 46 -> 39;
            case 47 -> 56;
            case 48 -> 11;
            case 49 -> 48;
            case 50 -> 45;
            case 51 -> 63;
            case 52 -> 35;
            case 53 -> 44;
            case 54 -> 12;
            case 55 -> 13;
            case 56 -> 50;
            case 57 -> 8;
            case 58 -> 57;
            case 59 -> 1;
            case 60 -> 30;
            case 61 -> 55;
            case 62 -> 2;
            default -> 34;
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
        pluginCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_502() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u001arN$Uq\u0015g\u0016\u0010)V";
        objectArray[1] = "\u0004RTT\u001f`\u000f]E\u001bbx\u001cZLR";
        objectArray[2] = "<`LY,\"<`[\u0005 -&+[\u001b 8!Z\rEt{";
        objectArray[3] = "Ig \\hUU}\"\u0000rAE~i\u0011vIC{3\\sMVyi\u00c8";
        objectArray[4] = "\u0012<\u000fsRQ\u000e&\r/HE\u001e%F>LM\u0018 \u001csAT\u0014`\u001d)IH\u000e`!)EI(:\u00011S";
        objectArray[5] = "I\u0019O\u0010>\nI\u0019XL2\u0005SRXR2\u0010T#\t\u000bkP";
        objectArray[6] = "8\u0002\u001d\u000fx$8\u0002\nSt+\"I\nMt>%8[\u0014 u";
        objectArray[7] = "$J7U%$/E&\u001aH /Y\u0012Qz=+E\"Q";
        objectArray[8] = "\fpc?y\u000eyPh0hA\u0014Th,\\\n&Il0l\nl";
        objectArray[9] = "\u0011\u0017;\u0004\u0007U\u000f\u001f!KjO\u0017\u001a(\u0006]I\u0014\u0018";
        objectArray[10] = "\"[V;\u001cS)TGt}]\"_C.";
        objectArray[11] = Boolean.TYPE;
        pluginCommand.listOfString_2[11] = "java/lang/Boolean";
        objectArray[12] = "}&{Ba?}&l\u001em0gml\u0000m%`\u001c=Y:g";
        objectArray[13] = "g6_V\u0019B{,]\n\u0003Vk/\u0016\u001b\u0007^m*LV\u0002Zx(\u0016\u0218";
        objectArray[14] = "p\u000f\u0011I\u0019[l\u0015\u0013\u0015\u0003O|\u0016X\u0004\u0007Gz\u0013\u0002I\u0002Co\u0011X\u03ef";
        objectArray[15] = "edbH-\u0018edu\u0014!\u0017\u007f/u\n!\u0002x^'Tt";
        objectArray[16] = "\u007f\u0010\f}\u0000Xt\u001f\u001d2}@g\u0018\u0014{lA|\u001d\u001ey\\";
        objectArray[17] = "1l\u0000?ui-v\u0002co}=uIrku;p\u0013?\u0458";
        objectArray[18] = ";K<!Y\u0003Nk7.HL3s$)A\u0005[";
        objectArray[19] = "Qkp)ZWMqru@C]r9dDK[wc)AONu9\u0170";
        objectArray[20] = "{I0';<{I'{73a\u0002'e7&fsu<g";
        objectArray[21] = "Qs)nC4Mi+2Y ]j`#]([o:nP1W/;)\u001f\u0004Rd#%_5|`=%";
        objectArray[22] = "5\u001f+C[q+\u00171\f<p:\f<V\u001av";
        objectArray[23] = "9Gc1;+%]am!?5^*|&,3\u001bgp$37[`1\b<%Av~**\u0015Zir(02";
        objectArray[24] = "w\u0016.z\u0000E\u00026%u\u0011\n\u007f.6r\u0018C\u0017";
        objectArray[25] = Void.TYPE;
        pluginCommand.listOfString_2[25] = "java/lang/Void";
        objectArray[26] = "\u0019\u0010>\u0016x4\u0007\u0018$Y\u00173\u0001\u00101;?2\u0007";
        objectArray[27] = "\f S@#'\u0007/B\u000fD%\u0012$BD\u007f";
        objectArray[28] = Integer.TYPE;
        pluginCommand.listOfString_2[28] = "java/lang/Integer";
        objectArray[29] = " \u0019/\u0019FKU9$\u0016W\u000447/\u001dS^@";
        objectArray[30] = "TgqP:\bMocR\u0007[Yl\u001eUvTXz{\u0016jRP\u0000.R:@Pb\u007f\u0011cI5";
        objectArray[31] = "\t9vR0mGd=00,U2z][o\u0004'bJ?6@<;0j4H9m\u000b$i\u0003[";
        objectArray[32] = "\u0000K>~D\u001a\rI?$<\u052d1N$m[QW\r-{Sj";
        objectArray[33] = "Q=&]\u0003[\u000f1=RqNY''B6^0!9EOU^& R\t0Q=&]\u0003[\u000f1=Rq";
        objectArray[34] = "Wr~0PSP}~o.M\u0003q#gB\u007fT2}1\u0015(W1?dTL\u000eu$=.\u0011\u00110s~U\u0016\u001e0,\u0000";
        objectArray[35] = "I}$\u0002Y]\u001c}i\u001e+\u0269s#(\u001cOM\u0017zl\u0007\u00167";
        objectArray[36] = "2\u001cL\u0012W0y\\IH7d\t\u001e\u0019\tS2mG]\u0012\nH0\u001bY\u0011M,i_BH7";
        objectArray[37] = "9&WG90d&\u001e@K$hg\u000eC'\u0016<#_\u0019{A9w\n_;(odSJK}8\"\rV: 8k\n$";
        objectArray[38] = "\n^\u0005@tBS\u001a\u001e\u0019\u000eKJ\u001f\u0010@ug\\\u0004\u001e^cmZ\u0019\u0014$7\u001aO\u0006\u0003@n^T_y\u00147\u001bA\u0007\u001bEtBHb";
        objectArray[39] = "iJm!0Z0\u000evxJ\\7\u0017wEw\u0003jHk!4C`\u0015\u0011x7RhN/(7P2v(y6Z*\u0012q=-\u0003P";
        objectArray[40] = "\u0000tVUW;\u0007{V\n)%Tw\u000b\u0002E\u0017\u00034UT\u0017@\u00056R\u0006[1X6\u001b\u0001)yF6[\u001bR~I6\u0004e";
        objectArray[41] = "\u0010`Ue\u00062F7\u0007wv6\u0013y\u0019\u0015H!\u0018d\u001fp\u000b=\u001ele";
        objectArray[42] = "a\u0003nnA<\"\nxfz18\u000f``\u001b<$i\"x\u001c7%\fad\u001a?_Y%4\b?=\bfm\u0001Z";
        objectArray[43] = "F\\tKo\u0000\u001cG$\u0018\u0013\u0015\u001bA)\u0016\u007f'J\u0006uN+pO\u00015\u0015i\u0014\u0016E.L\u0013I\t\u0000y\u000fhN\u0006\u0000&q";
        objectArray[44] = "'tRUsi*vS\u000f\u000b\u01b2\u0016qHFl\"p2APd\u0019";
        objectArray[45] = "v\u007fcj3^\u007f({iJ\u015f\u001f*9l.O{s}ww5";
        objectArray[46] = "l}M,$~/t[$\u001fy.zE\"c\u007f(\u0017Q\"/h\"u\u0007u}zR";
        objectArray[47] = "YyR\u00033=@q@\u0001\u000e|YlP8ldR XVk}Ef=";
        objectArray[48] = "m\"o \fJ;u=2|Hj0\u0019=\fT\u0003{fm\u000eMa*%4\u0007(";
        objectArray[49] = "=\u0017\u0010rM-0\u0015\u0011(5\u010d\f\u0012\naRfjQ\u0003wZ]";
        objectArray[50] = "B3G;Ig\u0001:Q3rz\u001d+X\\\u0010b\u0016gP2\u0017{\u0001!5";
        objectArray[51] = "\u0016#Hv:\u0002\u0002\"Ul\u0002\u0016\u001e4@zUAGf\u0014\u0016k\u0002\u00139\u001cl\u007f\u0003\u000e#";
        objectArray[52] = "2 bTS`&!\u007fNkt:7jX<#ce34\u0002`7:6N\u0016a* ";
        objectArray[53] = "\u0000E:'=P\u0019M(%\u0000\u000b\u001dO/u|\r\u001b\";u0\u001a\u0011@m\"b\ba";
        objectArray[54] = "q\n\u001f\u0016p\u001ee\u000b\u0002\fH\ny\u001d\u0017\u001a\u001f] NHv!\u001et\u0010K\f5\u001fi\n";
        objectArray[55] = "\u001bF\tbwk\u001cI\t=\tuOET5eG\u0018\u0006\nc3\u0010KCX21j_BE(\t)]\u0004\u0004,r.R\u0004[R";
        objectArray[56] = "\u0000 :y\u0016N\u0014!'c.Z\b72uy\rQdo\u0019GN\u0005:ncSO\u0018 ";
        objectArray[57] = "Y>\u0004\u0007\u0004YPi\u001c\u0004}\u01470k^\u0001\u0019HT2\u001a\u001a@2";
        objectArray[58] = "w\u0007 \t&mc]{\u001cMqz=`\u0019,krf%_1ig\u0002|\u001b*0\u001d";
        objectArray[59] = "K''l?\u0016\u0014{\"8G\u001aHv\f5&\u001a_w>Q'LB&;#!\u001fJ%E1:I_b: ?\u001dT\u001a";
        objectArray[60] = "fD\u0006g\u0003:l\u0010\tg:\u048d\r\u0018\u0003-[|}\u0015\u0001,\u0001\u0004";
        objectArray[61] = "L\u0010]\u001d\b\u0005K\u001f]Bv\u001b\u0018\u0013\u0000J\u001a)LWP\u0010L~E\u000e]\u0017\n\u000e\u001f\u0015\rDvG\nRPS\r@\u0005R\u000f-";
        objectArray[62] = "la\b\u0005rnx;S\u0010\u0019g~xY\tu\u000e?<H\u000bcjfxSR\u0019dg<^\u0004yp=gKo";
        objectArray[63] = "\u001dZ_OzBAD\u0015\bC\u0237qVA\u00149G\u001a_\u0016\f:>A\u0006\u0010\u0000&\\\u0010EI\tC\u000e\u0010\u0002\u0017\u000e3T\u000bRDr";
        objectArray[64] = "\\\"\tl6rUu\u0011oO\u01885.PpsgG(\u0003xp\u0019";
        objectArray[65] = "B\u0004W\u001e%eKSO\u001d\\\u0125+Q\r\u00188tO\bI\u0003a\u000e";
        objectArray[66] = "t\u001e/^C\u001d`\u001f2D{\t|\t'R,^%Z{>\u0012\u001dq\u0004{D\u0006\u001cl\u001e";
        objectArray[67] = "@p5\n\u0006\u0014I'-\t\u007f\u04ba)%o\f\u001b\u0005M|+\u0017B\u007f";
        objectArray[68] = "8td\\\u001akdj.\u001b#~T|{\\Zh*ms\u0010\u001c\u00179|+\u0018\\i(tg^#";
        objectArray[69] = "m\u0005\u00040qP4A\u001fi\u000bZ3C\u001d=w4m\u0005\u00040qP4A\u001fi\u000bW;\u0007\u0004/a^7@\nT2\b(]\u00020kL3\u0004x";
        objectArray[70] = "\u001bh--\u001cMFhd*nRF8p\"9\u0006\u001bn*vn\u0000\u001alw<\u001f]\u001a%p";
        objectArray[71] = "\u001c:\u0016hOQ\u0016n\u0019hv\u03a7w<ElLVI6\u0011cL";
        objectArray[72] = "\u0010l6(E>I(-q?;R\u001a.%Y9)`sqM?K10(DZ";
        objectArray[73] = "3L\u0007L\u0003\u00047W\u001bM3K^\u0010VNW\u001d:I\u0012U\u000egg\u0015\u0016VI\u0003>Q\r\u000f3";
        Object[] objectArray2 = objectArray;
        objectArray[74] = "\u0004T-S02G];[\u000b5As:Lw%:\u000ef\ty1X_%PpT";
    }

    private static Class calcClass_440(long l, long l2) {
        Class<?> clazz = null;
        int n = pluginCommand.calcInt_569(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            pluginCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1320(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1321(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1322(long l, long l2) {
        int n = pluginCommand.calcInt_569(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = pluginCommand.calcClass_440(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = pluginCommand.calcClass_440(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = pluginCommand.calcField_1320(clazz3, string2, clazz2)) != null) {
                    pluginCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = pluginCommand.calcField_1321(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        pluginCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = pluginCommand.calcClass_440(707111998547674L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1320(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1321(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1322(long l, long l2) {
        int n = pluginCommand.calcInt_569(l, l2);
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
                clazz3 = pluginCommand.calcClass_440(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = pluginCommand.calcClass_440(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = pluginCommand.calcMethod_1320(clazz, string, clazz2, n2, classArray2)) != null) {
                        pluginCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = pluginCommand.calcClass_440(707111998547674L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = pluginCommand.calcMethod_1321(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        pluginCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = pluginCommand.calcClass_440(707111998547674L, 0L);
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

    private static MethodHandle calcMethodHandle_440(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ea' || c == 'P' || c == '\u00ff' || c == 'Y') {
                field = pluginCommand.calcField_1322(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'P' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = pluginCommand.calcMethod_1322(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_571(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = pluginCommand.calcMethodHandle_440(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_635(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(pluginCommand.class, "calcObject_570", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(pluginCommand.class, "calcObject_571", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

