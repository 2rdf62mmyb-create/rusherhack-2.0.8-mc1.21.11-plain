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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.JsonElementUtil;
import org.rusherhack.client.impl.MobEffectInstanceUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class CommandUtil
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @CommandExecutor(subCommand={"delete", "del"})
    @CommandExecutor.Argument(value={"macro"})
    private String calcString_555(JsonElementUtil iNamed) {
        long l = longValue ^ 0x17A833F89CABL;
        CommandUtil commandUtil = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = commandUtil;
        JsonConfigurationUtil.jsonConfigurationUtil.getIBindableUtil().calcBool_109((JsonElementUtil)iNamed2);
        long cfr_ignored_0 = 0x6E3DD34A16860A45L ^ l;
        return "Removed macro " + ((JsonElementUtil)iNamed2).getName();
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"macro"})
    private void setJsonElementUtil(JsonElementUtil iNamed) {
        long l = longValue ^ 0x7791FBDE9448L;
        CommandUtil commandUtil = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = commandUtil;
        ((JsonElementUtil)iNamed2).onKeybindEvent();
    }

    @CommandExecutor(subCommand={"create"})
    @CommandExecutor.Argument(value={"name", "key"})
    private String calcString_556(String object, Optional<IKey> optional) {
        long l = longValue ^ 0x1294E1A2B574L;
        CommandUtil commandUtil = object3;
        Object object3 = object;
        object = commandUtil;
        JsonElementUtil jsonElementUtil = JsonConfigurationUtil.jsonConfigurationUtil.getIBindableUtil().calcJsonElementUtil_1((String)object3);
        if (jsonElementUtil != null) {
            long cfr_ignored_0 = 0x556C63C09CD38DCCL ^ l;
            String string = "Created macro " + (String)object3;
            optional.ifPresent(object2 -> {
                long l = longValue ^ 0x67DC3899F056L;
                JsonElementUtil jsonElementUtil = jsonElementUtil;
                jsonElementUtil = object2;
                object2 = jsonElementUtil;
                JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().setBind((IBindable)object2, (IKey)((Object)jsonElementUtil));
            });
            return string + optional.map(iKey -> {
                long l = longValue ^ 0x23BFB90122L;
                long cfr_ignored_0 = 0x7F0E56222CEEFA64L ^ l;
                return " and bound to " + iKey.getLabel(5 >> 2);
            }).orElse("");
        }
        long cfr_ignored_1 = 0x18AC4809E9FA4C70L ^ l;
        long cfr_ignored_2 = 0x53EAFA2D5A2C488BL ^ l;
        return "Macro " + (String)object3 + " already exists";
    }

    public CommandUtil() {
        long l = longValue ^ 0x6D5D7ACBF172L;
        CommandUtil commandUtil = this;
        long cfr_ignored_0 = 0x17F9B3C6F94BFE73L ^ l;
        long cfr_ignored_1 = 0x62B99C42E2803A98L ^ l;
        super("macro", "Manage macros");
        String[] stringArray = new String[3 & 5];
        long cfr_ignored_2 = 0x457FC4735E645F39L ^ l;
        stringArray[2 & 5] = "macros";
        commandUtil.addAliases(stringArray);
    }

    @CommandExecutor(subCommand={"bind"})
    @CommandExecutor.Argument(value={"macro", "bind"})
    private String calcString_557(JsonElementUtil jsonElementUtil, IKey object) {
        long l = longValue ^ 0x2A1F75A89635L;
        CommandUtil commandUtil = object2;
        Object object2 = object;
        object = commandUtil;
        JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().setBind(jsonElementUtil, (IKey)object2);
        long cfr_ignored_0 = 0x563852E27EC7D1F2L ^ l;
        long cfr_ignored_1 = 0x59BCDC7B2A6DD593L ^ l;
        return "Bound macro " + jsonElementUtil.getName() + " to " + object2.getLabel(3 >> 1);
    }

    @CommandExecutor(subCommand={"remove", "rm"})
    @CommandExecutor.Argument(value={"macro", "command"})
    private String calcString_558(JsonElementUtil jsonElementUtil, String object) {
        long l = longValue ^ 0x2454D8174C6FL;
        CommandUtil commandUtil = object2;
        Object object2 = object;
        object = commandUtil;
        if (jsonElementUtil.getList().remove(object2)) {
            long cfr_ignored_0 = 0x1169698DCB38C5E0L ^ l;
            long cfr_ignored_1 = 0x49891C21A8FB88BDL ^ l;
            return "Removed command " + (String)object2 + " from macro " + jsonElementUtil.getName();
        }
        long cfr_ignored_2 = 0x128E2E582AA865FEL ^ l;
        long cfr_ignored_3 = 0x28CA45AD5EF6A17BL ^ l;
        return "Command " + (String)object2 + " does not exist in macro " + jsonElementUtil.getName();
    }

    /*
     * Unable to fully structure code
     */
    @CommandExecutor(subCommand={"list"})
    @CommandExecutor.Argument(value={"macro"})
    private String calcString_559(Optional<JsonElementUtil> var1_2) {
        block8: {
            var2_3 = CommandUtil.longValue ^ 137175964115295L;
            var6_4 = this;
            var5_5 = new StringBuilder();
            var4_6 = MobEffectInstanceUtil.getString();
            v0 = var1_2;
            if (var4_6 == null) ** GOTO lbl9
            if (v0.isPresent()) {
                v0 = var1_2.get();
lbl9:
                // 2 sources

                this = (JsonElementUtil)v0;
                6434973982957718029L ^ var2_3;
                var5_5.append(this.getName()).append(" commands:\n");
                var7_7 = 5 >> 3;
                v1 = var7_7;
                while (v1 < this.getList().size()) {
                    var1_2 = this.getList().get(var7_7);
                    v2 = var5_5;
                    if (var4_6 != null) {
                        v3 = var7_7;
                        v1 = v3;
                        6924329416976532121L ^ var2_3;
                        v2.append(v3 + (3 >> 1)).append(". ").append((String)var1_2);
                        if (var4_6 == null) continue;
                        if (v1 != this.getList().size() - (2 ^ 3)) {
                            var5_5.append("\n");
                        }
                        v1 = ++var7_7;
                        continue;
                    }
                    break block8;
                }
            } else {
                7741965454045961894L ^ var2_3;
                var5_5.append("Macros:\n");
                var0_1 = 3 >> 2;
                v4 = var0_1;
                while (v4 < JsonConfigurationUtil.jsonConfigurationUtil.getIBindableUtil().getList().size()) {
                    var7_8 = JsonConfigurationUtil.jsonConfigurationUtil.getIBindableUtil().getList().get(var0_1);
                    v2 = var5_5;
                    if (var4_6 != null) {
                        v5 = var0_1;
                        v4 = v5;
                        7717880448450429935L ^ var2_3;
                        621343965651739586L ^ var2_3;
                        7065041631657120793L ^ var2_3;
                        v2.append(v5 + (3 >> 1)).append(". ").append(var7_8.getName()).append(" (").append(var7_8.getList().size()).append(" commands)");
                        if (var4_6 == null) continue;
                        if (v4 != JsonConfigurationUtil.jsonConfigurationUtil.getIBindableUtil().getList().size() - (4 ^ 5)) {
                            var5_5.append("\n");
                        }
                        v4 = ++var0_1;
                        continue;
                    }
                    break block8;
                }
            }
            v2 = var5_5;
        }
        return v2.toString();
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor.Argument(value={"macro", "command"})
    private String calcString_560(JsonElementUtil iNamed, StringCapture stringCapture) {
        long l = longValue ^ 0x40121B0E25B0L;
        CommandUtil commandUtil = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = commandUtil;
        StringCapture stringCapture2 = stringCapture;
        ((JsonElementUtil)iNamed2).getList().add(stringCapture2.string());
        long cfr_ignored_0 = 0x5D2E208C8087EB14L ^ l;
        long cfr_ignored_1 = 0x548EA91A2BAB656AL ^ l;
        return "Added command \"" + stringCapture2.string() + "\" to macro " + ((JsonElementUtil)iNamed2).getName();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                CommandUtil.longValue = VectorUtil.calcUtil3_2(-804656349709293317L, 2167881179786301673L, MethodHandles.lookup().lookupClass()).calcLong_10(250327268222994L);
                CommandUtil.listOfObject = new Object[54];
                CommandUtil.listOfString_2 = new String[54];
                CommandUtil.doVoid_645();
                CommandUtil.map = new HashMap<K, V>(13);
                var0 = CommandUtil.longValue ^ 87733947354927L;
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
                var9_3 = new String[22];
                var7_4 = 0;
                var6_5 = "\u0085\u00b6\u008c\u001b\u00f5\u0005\u00a0T\u00c1VZ0e^\u0001\u00ff\u00f5\u00c1\u0083:\u00e3\u00a9\u001aU\u0018\u00d1\u00ba\u00d5\u00ce~n^qE\u001a\u008e\u00ce\u00a4%\u00eb\u0007\u00ae\u007f\u00c7?YJ\bC \u00b1\u00d5YX\u00acS\u00da\u0087g9\u00dc\u00ac\u00bb,}\u0097b\\\u00db\u00a3\u0095\u00fd\u001bG:glP\u00a3\u00e6\u009a' \u000bR.\u00b8\u00d0\u00e1\u00d4\u00fdS\u00bb\u00da,\u0093\u00de\u0089\u00b7\u009fw\u00b1f\u00cb\u0087\u00f9\u00a4\u00f6QP\u00d1\u00a9,\u0080\u0090\u0018\u00b6\u0089x\u0087\"\u0089\"\u00f1\u00f4\\:\u00d5W\u008e\u00fbk0\u0016Q\r)\u00b2!0\u0010ML_\u00ebP\u0013O\u001cP\u00d7j\u00f33\u00e9\u00c7\u00c9\u0010\t\u001bX\u00aeC3\u0088\u00a5\u00e4\u0003\u0012Y\u00b1$\u00cd\u00e7\u00188\rG\u00f2\u00e9\u0011\u00a3\u00ccT\u00ad\u001d\u00ff6>\u00cb\u0013\u0005\u008a\u008b]H\u00d7\u00f0q\u0018\u00a4\u00d5\u0019w\u00b1n\u00c7U\u00fd\u00d3\u0087\u00e29\u00a9\u0000\u00ac\u008a>(\u0012n\u0019\u00af\t\u0010\u00b3\u00a2\u00be\u00dd\u00d7\u0017\u00ceKI7r\u00e0\u00b6\u0088`\u00f5 \u007f_m\u0085.\u00c2#\u00af\u00f5]\u00f6\u0097H\u0015Y\u00bc-\f\u00e1w\u0094h\u001d1\u007f\u0013>\u00d3\\\u00ce\u00f4\u007f\u0018\u00cb\u00a8\u00f2\u00d9\u0091\u00cd'o1\u00e7P]\u00aa\u00dc3\u0097\u0095\u00e6$'\u00d4k\u0088\u00bb\u0010\u00c5X:\u00f7\u0014\"6\u0001\u0005Y\u0000\u00d0\u00aaWn\u00a9\u0010\u00bae:<\u00e2\u00da\u00c9\u00bf\u0099\u00a9z>\u00c4\u00f9\u00c7\u00e3 \u00c2\u00cd\u009e\u00b1\u00b77\u0019I\u00f1\u00935\u00c4{=|\u0002\u00f4\u00fa\u0085\u0089[*\u00ae\u0083\u00bb\u00dfh-Y\u0089\u0002c\u0010\u0013\u009d\u00a6\u00f0\u00c1\u0091\u00ae\u0087vVd\u0012n\u0085\u00f8K 3X\u00df\u009f\u008d\u00d3\u0081f\u00eb\u0094f*\u0014~mw\\\u00a4$\u00a8\u00b6K\u009fe\u00e1\u00aev\u00bcF\u0087\u00d3\u00e68\u00c6k|A=V\u00b4\u0098\u00e2\n\u00e8\u00d4\u0090\u00d6>%QJ/nbE\u000028o\u0018Q\u00f2\u00cd=v8\u00afC\u0088x\u00a0\f\u00f4\u00cd>]\u00a7\u00d2'\u00a3Es-\u00ea\u00a5%o\u00e9b\u0010\u00bf\u00ed\u008c\u00adr\u008d\u00e8D\u0099\u00a9:\u00c3\"\u00f1\u00ec\u000f(Y\u001b\u00f8\u001f\u00b7\u009b\u00dd<p\u007f\u00c1Z\u001b\u0082_\u0004\u00fa\u00d7\u001eN\u00f3'D\u00b8\u009c5\u0088\u00d3n\b*:\u00f1K\u00e8k\u00e7ND\u00d0";
                var8_6 = "\u0085\u00b6\u008c\u001b\u00f5\u0005\u00a0T\u00c1VZ0e^\u0001\u00ff\u00f5\u00c1\u0083:\u00e3\u00a9\u001aU\u0018\u00d1\u00ba\u00d5\u00ce~n^qE\u001a\u008e\u00ce\u00a4%\u00eb\u0007\u00ae\u007f\u00c7?YJ\bC \u00b1\u00d5YX\u00acS\u00da\u0087g9\u00dc\u00ac\u00bb,}\u0097b\\\u00db\u00a3\u0095\u00fd\u001bG:glP\u00a3\u00e6\u009a' \u000bR.\u00b8\u00d0\u00e1\u00d4\u00fdS\u00bb\u00da,\u0093\u00de\u0089\u00b7\u009fw\u00b1f\u00cb\u0087\u00f9\u00a4\u00f6QP\u00d1\u00a9,\u0080\u0090\u0018\u00b6\u0089x\u0087\"\u0089\"\u00f1\u00f4\\:\u00d5W\u008e\u00fbk0\u0016Q\r)\u00b2!0\u0010ML_\u00ebP\u0013O\u001cP\u00d7j\u00f33\u00e9\u00c7\u00c9\u0010\t\u001bX\u00aeC3\u0088\u00a5\u00e4\u0003\u0012Y\u00b1$\u00cd\u00e7\u00188\rG\u00f2\u00e9\u0011\u00a3\u00ccT\u00ad\u001d\u00ff6>\u00cb\u0013\u0005\u008a\u008b]H\u00d7\u00f0q\u0018\u00a4\u00d5\u0019w\u00b1n\u00c7U\u00fd\u00d3\u0087\u00e29\u00a9\u0000\u00ac\u008a>(\u0012n\u0019\u00af\t\u0010\u00b3\u00a2\u00be\u00dd\u00d7\u0017\u00ceKI7r\u00e0\u00b6\u0088`\u00f5 \u007f_m\u0085.\u00c2#\u00af\u00f5]\u00f6\u0097H\u0015Y\u00bc-\f\u00e1w\u0094h\u001d1\u007f\u0013>\u00d3\\\u00ce\u00f4\u007f\u0018\u00cb\u00a8\u00f2\u00d9\u0091\u00cd'o1\u00e7P]\u00aa\u00dc3\u0097\u0095\u00e6$'\u00d4k\u0088\u00bb\u0010\u00c5X:\u00f7\u0014\"6\u0001\u0005Y\u0000\u00d0\u00aaWn\u00a9\u0010\u00bae:<\u00e2\u00da\u00c9\u00bf\u0099\u00a9z>\u00c4\u00f9\u00c7\u00e3 \u00c2\u00cd\u009e\u00b1\u00b77\u0019I\u00f1\u00935\u00c4{=|\u0002\u00f4\u00fa\u0085\u0089[*\u00ae\u0083\u00bb\u00dfh-Y\u0089\u0002c\u0010\u0013\u009d\u00a6\u00f0\u00c1\u0091\u00ae\u0087vVd\u0012n\u0085\u00f8K 3X\u00df\u009f\u008d\u00d3\u0081f\u00eb\u0094f*\u0014~mw\\\u00a4$\u00a8\u00b6K\u009fe\u00e1\u00aev\u00bcF\u0087\u00d3\u00e68\u00c6k|A=V\u00b4\u0098\u00e2\n\u00e8\u00d4\u0090\u00d6>%QJ/nbE\u000028o\u0018Q\u00f2\u00cd=v8\u00afC\u0088x\u00a0\f\u00f4\u00cd>]\u00a7\u00d2'\u00a3Es-\u00ea\u00a5%o\u00e9b\u0010\u00bf\u00ed\u008c\u00adr\u008d\u00e8D\u0099\u00a9:\u00c3\"\u00f1\u00ec\u000f(Y\u001b\u00f8\u001f\u00b7\u009b\u00dd<p\u007f\u00c1Z\u001b\u0082_\u0004\u00fa\u00d7\u001eN\u00f3'D\u00b8\u009c5\u0088\u00d3n\b*:\u00f1K\u00e8k\u00e7ND\u00d0".length();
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
                    var9_3[var7_4++] = CommandUtil.calcString_561(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00d9.i\u00e6\u00c9\u0018\u00d5\u00b4\u00fe\u0094\u0006\u00b7X\u00a2jF]\u001bU\u00cb\u00d3\u00f3As\u00ca\u00e2L\u00cb\u009d\u007fP\u001b \u0007\u00d9\u00a9\u0092&\fZ\u00f1\u0099\u00c3\u00e2\u001bK\u00dd@l\u00f8\u009e\u00b5\u0018;\u000b\u0092\u0007L\u0095\u00f6Jq\u00a8\u00ceJ";
                    var8_6 = "\u00d9.i\u00e6\u00c9\u0018\u00d5\u00b4\u00fe\u0094\u0006\u00b7X\u00a2jF]\u001bU\u00cb\u00d3\u00f3As\u00ca\u00e2L\u00cb\u009d\u007fP\u001b \u0007\u00d9\u00a9\u0092&\fZ\u00f1\u0099\u00c3\u00e2\u001bK\u00dd@l\u00f8\u009e\u00b5\u0018;\u000b\u0092\u0007L\u0095\u00f6Jq\u00a8\u00ceJ".length();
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
                    var9_3[var7_4++] = CommandUtil.calcString_561(var10_9).intern();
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
        CommandUtil.listOfString = var9_3;
        CommandUtil.listOfString_1 = new String[22];
        CommandUtil.listOfString[1] = "\\Uq*\u00fe\u00d0\u00b3\u00eetzn!\u00cdH\u00a2\u0097";
        CommandUtil.listOfString[2] = "\u00c54\u008e:\u0090FH,O\u00964\u00c8\u00d3\u00c32\u00ae";
        CommandUtil.listOfString[9] = "v:Q\u008a\u00a9H\u0097#";
        CommandUtil.listOfString[12] = "usyL\u00b1>mB";
        CommandUtil.listOfString[16] = "\u0092\u00f8\u00ba\u00fa\u00c5\u00b1\u00f0\u0084\u00b5\u00a7m+\u00e3`B\u00e1";
        CommandUtil.listOfString[21] = ".\u00bd-\u00e6\u0081q\u0086\u00c84\u00da<\u00fb\u00fb!\u0096\u0084";
        CommandUtil.listOfString_2[10] = "java/lang/Integer";
        CommandUtil.listOfString_2[13] = "java/lang/Boolean";
        CommandUtil.listOfString_2[16] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_295(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_561(byte[] byArray) {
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

    private static String calcString_562(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6531;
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
            CommandUtil.listOfString_1[n2] = CommandUtil.calcString_561(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_764(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandUtil.calcString_562(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_861(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_769(long l, long l2) {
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
            case 0 -> 23;
            case 1 -> 57;
            case 2 -> 46;
            case 3 -> 36;
            case 4 -> 55;
            case 5 -> 7;
            case 6 -> 10;
            case 7 -> 24;
            case 8 -> 31;
            case 9 -> 29;
            case 10 -> 50;
            case 11 -> 45;
            case 12 -> 33;
            case 13 -> 41;
            case 14 -> 4;
            case 15 -> 51;
            case 16 -> 40;
            case 17 -> 27;
            case 18 -> 16;
            case 19 -> 20;
            case 20 -> 44;
            case 21 -> 14;
            case 22 -> 54;
            case 23 -> 25;
            case 24 -> 1;
            case 25 -> 12;
            case 26 -> 9;
            case 27 -> 17;
            case 28 -> 39;
            case 29 -> 32;
            case 30 -> 56;
            case 31 -> 34;
            case 32 -> 63;
            case 33 -> 19;
            case 34 -> 11;
            case 35 -> 42;
            case 36 -> 48;
            case 37 -> 53;
            case 38 -> 22;
            case 39 -> 49;
            case 40 -> 28;
            case 41 -> 6;
            case 42 -> 38;
            case 43 -> 2;
            case 44 -> 18;
            case 45 -> 26;
            case 46 -> 13;
            case 47 -> 43;
            case 48 -> 30;
            case 49 -> 8;
            case 50 -> 3;
            case 51 -> 21;
            case 52 -> 0;
            case 53 -> 62;
            case 54 -> 59;
            case 55 -> 60;
            case 56 -> 37;
            case 57 -> 61;
            case 58 -> 5;
            case 59 -> 58;
            case 60 -> 35;
            case 61 -> 52;
            case 62 -> 15;
            default -> 47;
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
        CommandUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_645() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "[B\u0014eywGX\u00169ccW[](gkQ^\u0007eboD\\]9nlPU\u0001e\u0266";
        objectArray[1] = "\u000e$w}5\b\u0005+f2H\u0010\u0016,o{";
        objectArray[2] = "e\u0005QzE\by\u001fS&_\u001ci\u001c\u00187[\u0014o\u0019Bz^\u0010z\u001b\u0018\u0210";
        objectArray[3] = "}G0\u0013\u0002}}G'O\u000erg\f'Q\u000eg`}u\b^";
        objectArray[4] = "]x\u0013\u001d\u0004eAb\u0011A\u001eqQaZP\u001ayWd\u0000\u001d\u001f}BfZ\u039a";
        objectArray[5] = "I\u0017<[MGW\u001f&\u0014/[P\u0002";
        objectArray[6] = "\u0012\nVn\\N\u000e\u0010T2FZ\u001e\u0013\u001f#BR\u0018\u0016En\u0471";
        objectArray[7] = "6 \f\u00117>*:\u000eM-*:9E\\)\"<<\u001f\u0011,&)>E\u01c4";
        objectArray[8] = ":\u001c@\u0004,z1\u0013QKQb\"\u0014X\u0002@c9\u0011R\u0000p";
        objectArray[9] = "\u000fH)@(\u0010\u0013R+\u001c2\u0004\u0003Q`\r6\f\u0005T:@3\b\u0010V`\u00d4";
        objectArray[10] = Integer.TYPE;
        CommandUtil.listOfString_2[10] = "java/lang/Integer";
        objectArray[11] = "gyZ]\u0014\rlvK\u0012u\u0003g}OH";
        objectArray[12] = "A/#{!x_'94@}_':tna";
        objectArray[13] = Boolean.TYPE;
        CommandUtil.listOfString_2[13] = "java/lang/Boolean";
        objectArray[14] = "\u0000v\u0014`\"(\u001cl\u0016<8<\fo]-<4\nj\u0007`90\u001fh]\u008f";
        objectArray[15] = "<h3u\u0003\u0000 r1)\u0019\u00140qz8\u001e\u00076462\u001f\u0011}q1\"_<\u0018\u007f-";
        objectArray[16] = Void.TYPE;
        CommandUtil.listOfString_2[16] = "java/lang/Void";
        objectArray[17] = "\u001d\u0019RipV\u0001\u0003P5jB\u0011\u0000\u001b$mQ\u0017EV(oN\u0013\u0005QicQ\u0015\u001eX\"lW\\8A5kM\u0015(T7vV\u0000\u000e";
        objectArray[18] = "_NO[GbCTM\u0007]vSW\u0006\u0016ZeU\u0012J\u001c[s\u001e~A\u001bQZQRI\u0012Per][\u0010";
        objectArray[19] = "1J<CqO-P>\u001fk[=Su\u000elH;\u00169\u0004m^pq\u0019\u0004m^?Z7\b";
        objectArray[20] = "\u0011J.U:q\rP,\t e\u001dSg\u0018$m\u001bV=U!i\u000eTg\u017b";
        objectArray[21] = "0JRB)~,PP\u001e3j<S\u001b\u000f4y:\u0016V\u00036f>VQB\u001ai,LG\r8\u007f\u001cWX\u0001:e;";
        objectArray[22] = "3\u001bgR\u0013[F;l]\u0002\u0014;#\u007fZ\u000b]S";
        objectArray[23] = "s{c{\\amsy4\u0014awyas\u001dz7\\`t\u0011`pu{";
        objectArray[24] = "C\u007f7@,b]w-\u000fdbG}5Hmy\u0007].OqbD{3";
        objectArray[25] = "I\u001e#E^\rHG%Ce\u0104r\u001c!\u001b\\P\u000fU7\u0016\u0007`";
        objectArray[26] = "AB\bq\u000b\u0011\u001cX\u0002{`\u0474}\u0003U~X\u0017\u0010\u0002\fx^,";
        objectArray[27] = "3DQ4kH7FBl\u000e\u048d\u000e\u0012Pk7\ns[Ffl:";
        objectArray[28] = "aV\u0018WJc5_\u0014Gw{gI.K\u0011l\nY\nN\u0015ceV\u001fZ\u0017\u0000cZ\u0018R\u0019\u007fcZ\rNwjnH\b\u0010\u001cbv\u0005\u001d*";
        objectArray[29] = "?1k[\u001c]~$9Ap\u0261\u000139Z\rXop}Ep";
        objectArray[30] = "]t\"z5\u000f\tav I\u0003\u0017F#a$dRs?# \u001aVr.aI[\u0015s~s7_\u0014b<\u001a";
        objectArray[31] = "P|\tk`RQ%\u000fm[\u00e2k=L7&X\u0005~\b([\u0002\u00068N6)\u0006\u0004+\u0016S";
        objectArray[32] = "\u0018*\u0004;\u00074Q<\t`72B$\u000f\u0002\b\"D<\u000e\u007fKpA7b";
        objectArray[33] = "$\u0010@\u0010_%p\u0005\u0014J#/o7_\u001dX#r\u0013%A\u001dw{\u0013C\u001aA,mo";
        objectArray[34] = "6\u0004@\u0003h;b\u0011\u0014Y\u0014?k\u0007%\\l(?\u0012[Xm9}{";
        objectArray[35] = "%q5-J\u0000*-43q\u04c6L1o.\fW\"r+1qHw-)-\u001f\u000b32T";
        objectArray[36] = "\f\u0011\">#E\b\u00131fFX\\\u0000\u0019n#Z1\u0004dc;P_G |F";
        objectArray[37] = "!\u0017,\u0018t\u0002|\r&\u0012\u001f\u04d6\u001d\u00019\u000bu\u0001y]&Pb?";
        objectArray[38] = "X4Tj<i\\6G2Y|\u0003\u001aD\"3z\u00035d-4}\u0019YC7$w_2K/ibe";
        objectArray[39] = "\nPv\u001b$\u001bXQpz\u023a\"\u001d\u0016{\u0007xL^Rdzg\u0019\u0001Px\u0014$]\u001e-";
        objectArray[40] = "#WXl\u001aH|]\u001c,w@\u001a\u0003Mb\u000f\u0014\"_\\n\u000b) WQhJ\u0011|F]lw";
        objectArray[41] = ";+4=dbz<pl\u001eea\u0017w*\u007f\u007fiLskzda\"0/e\u0019";
        objectArray[42] = "t\u0005]#\u000evsTV~bcc\u0015\u0006}\r\u0018gT\u0003f\u0005v$\u0010\u001c\u001b";
        objectArray[43] = "\u007fC\u0012\u0012/06U\u001fI\u001f$(St\u0014g5}V\n\u0010f$??E\u0015&\"8Y\u001eI}4D";
        objectArray[44] = "9@f\\J\u0004k\u00178I1T;\u0016KDPT,\u0017y _B;\u0018{OL\u0005&\u0006\u0002JU@;@iBM\r.z";
        objectArray[45] = "\u0003/sqK\u0006J9~*{\u0014U/\u0015w\u0010\u001cR?h4B\u0019YS*0\u0003BQ-.1\u0012\u00008";
        objectArray[46] = "3\u001f,|D^r\bh->Lv\u0000~wR%vCwlYK5\u0007h\u0011\u0003B1\u0015ijBUuD\u0013";
        objectArray[47] = "\u0005'<({q\u0004~:.@\u018f>#/myyL'-~!\u001c\u000f {\u007f<zT| i@";
        objectArray[48] = "6f\u001f_\u0002:bsK\u0005~4oazPO7|u\u0003M\u0005l}\u0019J@\u001b1zr\u001eUOk\u0006";
        objectArray[49] = "i|PR\u0003\u0015(k\u0014\u0003y\u0007,c\u0002Y\u0015nkp\bU\u0015\u0013(\"\r^yS3$\u0002E\u0002\u0012$`S?";
        objectArray[50] = "\u0000[\u0003)\u0005<\u0000[\u00165k,\u0004H;8\u0001.\r4NoR,\u0015R\u00153\t:iLD5\u0016$\u0007\u000f\u0000*k";
        objectArray[51] = "Su Xo\u0005\u0007`t\u0002\u0013\u000f\rR?Uh\u0003\u0005vEX-_\f0yT\u007f\u000f\u001c\n/\\n\u0002Ya'D#\u0017c";
        objectArray[52] = "h\rnG-\u00045\u0017dMF\u03f1TKpR7Ri\u0016jX=";
        Object[] objectArray2 = objectArray;
        objectArray[53] = "7\u001d/i{g~\u000b\"2K`a\u0004..&\u001a3\u00191i\"d7\u0018 +K+2X&,-pn\u00030P";
    }

    private static Class calcClass_570(long l, long l2) {
        Class<?> clazz = null;
        int n = CommandUtil.calcInt_769(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CommandUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1710(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1711(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1712(long l, long l2) {
        int n = CommandUtil.calcInt_769(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandUtil.calcClass_570(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandUtil.calcClass_570(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandUtil.calcField_1710(clazz3, string2, clazz2)) != null) {
                    CommandUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandUtil.calcField_1711(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandUtil.calcClass_570(783409382153956L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1710(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1711(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1712(long l, long l2) {
        int n = CommandUtil.calcInt_769(l, l2);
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
                clazz3 = CommandUtil.calcClass_570(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandUtil.calcClass_570(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandUtil.calcMethod_1710(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandUtil.calcClass_570(783409382153956L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandUtil.calcMethod_1711(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandUtil.calcClass_570(783409382153956L, 0L);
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

    private static MethodHandle calcMethodHandle_570(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'f' || c == '\u00e8' || c == '\u00da') {
                field = CommandUtil.calcField_1712(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'f' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e8' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CommandUtil.calcMethod_1712(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_765(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CommandUtil.calcMethodHandle_570(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_862(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CommandUtil.class, "calcObject_764", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandUtil.class, "calcObject_765", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

