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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.ListArgParser6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.setting.Setting$ValueHolder;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class ListArgParser
implements IArg<Setting$ValueHolder> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Override
    public List<String> getSuggestions(CommandProcessingSink object, CommandData$ArgumentData object2, String string) {
        block11: {
            boolean bl;
            boolean bl2;
            block12: {
                block13: {
                    block9: {
                        block10: {
                            int n;
                            long l = longValue ^ 0x4F5A280ACDBDL;
                            ListArgParser listArgParser = enumArray;
                            object2 = new ArrayList();
                            bl2 = ListArgParser6.isEnabled_1989();
                            Object object3 = object = listArgParser.calcSetting((CommandProcessingSink)object);
                            if (bl2) {
                                if (object3 == null) {
                                    return object2;
                                }
                                object3 = object;
                            }
                            bl = object3 instanceof BooleanSetting;
                            if (bl2) {
                                if (bl) {
                                    long cfr_ignored_0 = 0x4BCB5F5B34D294E5L ^ l;
                                    Object object4 = object2;
                                    object2.add("true");
                                    long cfr_ignored_1 = 0x43FC814D7E5A3D8EL ^ l;
                                    object4.add("false");
                                    return object4;
                                }
                                bl = object instanceof EnumSetting;
                            }
                            if (!bl2) break block9;
                            if (!bl) break block10;
                            Enum[] enumArray = (Enum[])((Enum)((EnumSetting)object).getValue()).getClass().getEnumConstants();
                            int n2 = enumArray.length;
                            int n3 = n = 5 >> 3;
                            while (n3 < n2) {
                                String string2 = StringUtils.toTitleCase(enumArray[n].name());
                                n3 = string2.toLowerCase().contains(string.toLowerCase()) ? 1 : 0;
                                if (!bl2) continue;
                                if (n3 != 0) {
                                    object2.add(string2);
                                }
                                n3 = ++n;
                            }
                            break block11;
                        }
                        bl = object instanceof StringSetting;
                    }
                    if (!bl2) break block12;
                    if (!bl) break block13;
                    for (String string3 : ((StringSetting)object).getOptions()) {
                        boolean bl3 = string3.toLowerCase().contains(string.toLowerCase());
                        if (!bl2) continue;
                        if (!bl3) continue;
                        bl3 = object2.add(string3);
                    }
                    break block11;
                }
                bl = object instanceof ColorSetting;
            }
            if (!bl) break block11;
            for (String[] stringArray : ColorUtils.COLOR_MAP.keySet()) {
                boolean bl4 = stringArray[2 & 5].toLowerCase().contains(string.toLowerCase());
                if (bl2) {
                    if (!bl4) continue;
                    bl4 = object2.add(stringArray[3 & 4]);
                }
                if (bl2) continue;
            }
        }
        return object2;
    }

    public Setting$ValueHolder calcSettingValueHolder(CommandProcessingSink object, String string) {
        Object object2;
        Object object3;
        long l;
        block16: {
            block19: {
                Boolean bl;
                block27: {
                    boolean bl2;
                    block21: {
                        int n;
                        String[] stringArray;
                        EnumSetting enumSetting;
                        block26: {
                            int n2;
                            block25: {
                                block11: {
                                    int n3;
                                    String string2;
                                    String string3;
                                    block22: {
                                        Setting<?> setting;
                                        block20: {
                                            boolean bl3;
                                            block12: {
                                                block13: {
                                                    block18: {
                                                        Setting<?> setting2;
                                                        block17: {
                                                            boolean bl4;
                                                            block14: {
                                                                block15: {
                                                                    l = longValue ^ 0x150325E8C92CL;
                                                                    ListArgParser listArgParser = setting3;
                                                                    Setting<?> setting3 = object;
                                                                    object = listArgParser;
                                                                    setting3 = super.calcSetting((CommandProcessingSink)((Object)setting3));
                                                                    object3 = null;
                                                                    bl2 = ListArgParser6.isEnabled_1988();
                                                                    if (setting3 == null) {
                                                                        long cfr_ignored_0 = 0x176C13A8934F8491L ^ l;
                                                                        throw new ArgumentException("No setting found");
                                                                    }
                                                                    bl3 = string.isEmpty();
                                                                    if (bl2) break block12;
                                                                    if (!bl3) break block13;
                                                                    bl4 = setting3 instanceof BooleanSetting;
                                                                    if (bl2) break block14;
                                                                    if (!bl4) break block15;
                                                                    BooleanSetting booleanSetting = (BooleanSetting)setting3;
                                                                    int n4 = ((Boolean)booleanSetting.getValue()).booleanValue();
                                                                    if (!bl2) {
                                                                        n4 = n4 == 0 ? 4 ^ 5 : 0;
                                                                    }
                                                                    object2 = object3 = Boolean.valueOf(n4 != 0);
                                                                    break block16;
                                                                }
                                                                setting2 = setting3;
                                                                if (bl2) break block17;
                                                                bl4 = setting2 instanceof EnumSetting;
                                                            }
                                                            if (!bl4) break block18;
                                                            setting2 = setting3;
                                                        }
                                                        EnumSetting enumSetting2 = (EnumSetting)setting2;
                                                        Enum[] enumArray = (Enum[])((Enum)enumSetting2.getValue()).getClass().getEnumConstants();
                                                        int n5 = ((Enum)enumSetting2.getValue()).ordinal() + (3 >> 1);
                                                        object3 = n5 > enumArray.length - (4 ^ 5) ? enumArray[5 >> 3] : enumArray[n5];
                                                        break block19;
                                                    }
                                                    long cfr_ignored_1 = 0x5CA11119532D49F1L ^ l;
                                                    throw new ArgumentException("No setting value was provided");
                                                }
                                                setting = setting3;
                                                if (bl2) break block20;
                                                bl3 = setting instanceof EnumSetting;
                                            }
                                            if (!bl3) break block21;
                                            setting = setting3;
                                        }
                                        enumSetting = (EnumSetting)setting;
                                        string3 = string;
                                        string2 = ",";
                                        if (bl2) break block22;
                                        if (!string3.contains(string2)) break block21;
                                        string3 = string;
                                        string2 = ",";
                                    }
                                    stringArray = string3.split(string2);
                                    n = 3 ^ 3;
                                    int n6 = n3 = 2 & 5;
                                    while (n6 < stringArray.length) {
                                        block24: {
                                            block23: {
                                                n2 = ((Enum)enumSetting.getValue()).name().equalsIgnoreCase(stringArray[n3]) ? 1 : 0;
                                                if (bl2 || bl2) break block11;
                                                if (n2 != 0) break block23;
                                                n6 = enumSetting.getDisplayValue().equalsIgnoreCase(stringArray[n3]) ? 1 : 0;
                                                if (bl2) continue;
                                                if (n6 == 0) break block24;
                                            }
                                            n2 = n = n3 + (3 & 5);
                                            break block11;
                                        }
                                        n6 = ++n3;
                                    }
                                    n2 = n;
                                }
                                int n7 = stringArray.length;
                                if (bl2) break block25;
                                if (n2 < n7) break block26;
                                n2 = 5 >> 3;
                                n7 = 1;
                            }
                            n = n2;
                        }
                        object3 = enumSetting.parseValue(stringArray[n], 5 >> 3);
                    }
                    bl = object3;
                    if (bl2) break block27;
                    if (bl != null) break block19;
                    bl = (Boolean)setting3.parseValue(string, 3 >> 2);
                }
                object3 = bl;
            }
            object2 = object3;
        }
        if (object2 != null) {
            return new Setting$ValueHolder(setting3, object3);
        }
        long cfr_ignored_2 = 0x62098333B23FCF83L ^ l;
        long cfr_ignored_3 = 0x238CAE7C376D6C31L ^ l;
        throw new ArgumentException("Failed to set " + setting3.getName() + " to " + string);
    }

    private Setting<?> calcSetting(CommandProcessingSink commandProcessingSink) {
        Setting setting;
        block6: {
            AbstractCommand abstractCommand;
            Object object;
            block5: {
                Object object2;
                long l = longValue ^ 0x3FC68D5CEB3AL;
                ListArgParser listArgParser = object;
                setting = null;
                object = commandProcessingSink.getCurrentEntry().getParsedArguments().values().iterator();
                boolean bl = ListArgParser6.isEnabled_1989();
                while (object.hasNext()) {
                    Object e = object.next();
                    if (bl) {
                        if (!(e instanceof Setting)) continue;
                        e = object2;
                    }
                    setting = (Setting)e;
                    if (bl) continue;
                }
                object2 = commandProcessingSink.getCommandData().getCommand();
                abstractCommand = object2;
                if (!bl) break block5;
                if (!(abstractCommand instanceof Setting$SettingCommand)) break block6;
                abstractCommand = object2;
            }
            object = (Setting$SettingCommand)abstractCommand;
            return ((Setting$SettingCommand)object).getSetting();
        }
        return setting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ListArgParser.longValue = VectorUtil.calcUtil3_2(7167926783822405808L, 5616147927788822510L, MethodHandles.lookup().lookupClass()).calcLong_10(247713602026180L);
                ListArgParser.listOfObject = new Object[71];
                ListArgParser.listOfString_2 = new String[71];
                ListArgParser.doVoid_528();
                ListArgParser.map = new HashMap<K, V>(13);
                var0 = ListArgParser.longValue ^ 61525314967459L;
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
                var9_3 = new String[6];
                var7_4 = 0;
                var6_5 = "]pw\u00fcg\u00f4d\u00eb\u0001\u001d\u00bc7\u00ca\u00e4\u0007\u00db(-OH\u00bc\u00de\u00b1x\u00b2\u008cv\u00ed\u00f0\u00a1\u00dd\u001d\u0086R\u00e3\u00f7\u00d6J$\u0004*)I\u00e2jif\u00f6\u0014K\u00b9%C\u0006\u00e3\u00cbs8\u00a0\u009d\u00a5Z\u00ad\u009e\u0017,`R\u00cb\u00ac\"\u00cb\u00c9\u00aa\u00f9\u00cbl\u001eW7\u00e4\u00d6u'\u00cc\u008b\u00ac\u0082\u0084pL#\u00ca\u00e9\u00c6\u0015\u00e8b=\u00c9\u00daB\u00d5jeZu\u00f1\u00a1$K\u00f9\u008d\u0094\u0010x\u00ff1\u00c9\u00b3\u0013\u00f8\u00ab\u00b5W\u0014D#P\u00e5q";
                var8_6 = "]pw\u00fcg\u00f4d\u00eb\u0001\u001d\u00bc7\u00ca\u00e4\u0007\u00db(-OH\u00bc\u00de\u00b1x\u00b2\u008cv\u00ed\u00f0\u00a1\u00dd\u001d\u0086R\u00e3\u00f7\u00d6J$\u0004*)I\u00e2jif\u00f6\u0014K\u00b9%C\u0006\u00e3\u00cbs8\u00a0\u009d\u00a5Z\u00ad\u009e\u0017,`R\u00cb\u00ac\"\u00cb\u00c9\u00aa\u00f9\u00cbl\u001eW7\u00e4\u00d6u'\u00cc\u008b\u00ac\u0082\u0084pL#\u00ca\u00e9\u00c6\u0015\u00e8b=\u00c9\u00daB\u00d5jeZu\u00f1\u00a1$K\u00f9\u008d\u0094\u0010x\u00ff1\u00c9\u00b3\u0013\u00f8\u00ab\u00b5W\u0014D#P\u00e5q".length();
                var5_7 = 16;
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
                    var9_3[var7_4++] = ListArgParser.calcString_409(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\\\u00a87\u0081\u0014\u0005\u0098uv1\u00bd\u008b_\u00d2/\"\u00b7F\u00ab\u009b\u001b\u0003\u009b\u00d2\u0010\u00ae%<\u008c\u0004\u00cf\u00cbV_^\u00bf\u0007A\u00c4\u00b5\u00ed";
                    var8_6 = "\\\u00a87\u0081\u0014\u0005\u0098uv1\u00bd\u008b_\u00d2/\"\u00b7F\u00ab\u009b\u001b\u0003\u009b\u00d2\u0010\u00ae%<\u008c\u0004\u00cf\u00cbV_^\u00bf\u0007A\u00c4\u00b5\u00ed".length();
                    var5_7 = 24;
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
                    var9_3[var7_4++] = ListArgParser.calcString_409(var10_9).intern();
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
        ListArgParser.listOfString = var9_3;
        ListArgParser.listOfString_1 = new String[6];
        ListArgParser.listOfString_2[6] = "java/lang/Boolean";
        ListArgParser.listOfString_2[17] = "java/lang/Integer";
    }

    private static IdentifierException calcclass_151_245(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_409(byte[] byArray) {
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

    private static String calcString_410(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1E37;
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
            ListArgParser.listOfString_1[n2] = ListArgParser.calcString_409(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_607(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListArgParser.calcString_410(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_678(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_608(long l, long l2) {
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
            case 0 -> 33;
            case 1 -> 49;
            case 2 -> 50;
            case 3 -> 35;
            case 4 -> 1;
            case 5 -> 6;
            case 6 -> 26;
            case 7 -> 58;
            case 8 -> 7;
            case 9 -> 30;
            case 10 -> 40;
            case 11 -> 54;
            case 12 -> 25;
            case 13 -> 22;
            case 14 -> 28;
            case 15 -> 41;
            case 16 -> 47;
            case 17 -> 11;
            case 18 -> 32;
            case 19 -> 9;
            case 20 -> 5;
            case 21 -> 0;
            case 22 -> 45;
            case 23 -> 55;
            case 24 -> 27;
            case 25 -> 34;
            case 26 -> 56;
            case 27 -> 20;
            case 28 -> 43;
            case 29 -> 63;
            case 30 -> 60;
            case 31 -> 15;
            case 32 -> 44;
            case 33 -> 23;
            case 34 -> 31;
            case 35 -> 21;
            case 36 -> 52;
            case 37 -> 3;
            case 38 -> 48;
            case 39 -> 42;
            case 40 -> 39;
            case 41 -> 12;
            case 42 -> 2;
            case 43 -> 10;
            case 44 -> 46;
            case 45 -> 57;
            case 46 -> 59;
            case 47 -> 19;
            case 48 -> 37;
            case 49 -> 16;
            case 50 -> 29;
            case 51 -> 38;
            case 52 -> 8;
            case 53 -> 17;
            case 54 -> 14;
            case 55 -> 4;
            case 56 -> 36;
            case 57 -> 18;
            case 58 -> 51;
            case 59 -> 13;
            case 60 -> 24;
            case 61 -> 53;
            case 62 -> 61;
            default -> 62;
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
        ListArgParser.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_528() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0003e52\u0014E\bj$}i]\u001bm-4";
        objectArray[1] = "\u0019)\u0003\u0010Rhl\t\b\u001fC'\u0011\u0011\u001b\u0018Jny";
        objectArray[2] = "x\u0011H(~ed\u000bJtdqt\b\u0001ecbrM\\cxd~\rH(_uc\u0017Fhk";
        objectArray[3] = ")+5h>k\"$$'_e)/ }";
        objectArray[4] = "DN\u001fL8\u0007XT\u001d\u0010\"\u0013HWV\u0001%\u0000N\u0012\u000b\u0007>\u0006BR\u001fL\u000f\u001c^Q+\u0007>\u0006BR\u001f";
        objectArray[5] = "TNkfZ\r_Az)6\u000eQCxf\u001a";
        objectArray[6] = Boolean.TYPE;
        ListArgParser.listOfString_2[6] = "java/lang/Boolean";
        objectArray[7] = "vX\u001b\u0013\u001e\u000ejB\u0019O\u0004\u001azAR^\u0000\u0012|D\b\u0013\u0005\u0016iFR\u01a8";
        objectArray[8] = "C+)\u0012\u0018~_1+N\u0002jO2`_\u0005yIw-S\u0007fM7*\u0012\u001ayC:+O\u0019bB>`\u007f\u0005fA8 X:yC:+O\u0019bB>\u001dU\u0004`";
        objectArray[9] = "G\u0005\u000eUK\u001bL\n\u001f\u001a&\u001bL\u0017\u000b";
        objectArray[10] = "0W;#luEw0,}:$y;'y`P";
        objectArray[11] = "\u007f^\u0004F?\u000e\u007f^\u0013\u001a3\u0001e\u0015\u0013\u00043\u0014bdA]c";
        objectArray[12] = "w\ra_~pk\u0017c\u0003dd{\u0014(\u0012`l}\u0011r_ehh\u0013(\u00b0";
        objectArray[13] = "MCW\u0017 \u0017FLFXM\u0013FPr\u0013\u007f\u000eBLB\u0013";
        objectArray[14] = "F\u000ff\u0012&MZ\u0015dN<YJ\u0016/_;JLSoS QO\u0014b] QF\u0013/H-HLSOS QO\u0014b] QF\u0013";
        objectArray[15] = "\u00180- Tq\u0013?<o?s\u0007<";
        objectArray[16] = "7\r\u000b\r^=+\u0017\tQD);\u0014B@@!=\u0011\u0018\rE%(\u0013B\u0487";
        objectArray[17] = Integer.TYPE;
        ListArgParser.listOfString_2[17] = "java/lang/Integer";
        objectArray[18] = "G\u0011fqg$[\u000bd-}0K\b/<z#MMb0x<I\reqe#G\u0000d,f8F\u0004/\u001cz<E\u0002o;E#G\u0000d,f8F\u0004R6{:\f.d+}>L3s0v4[\u0010n-";
        objectArray[19] = "cMB\u0016mr}EXY\u000fngGQ\u0013\u000bfzDy\u00163";
        objectArray[20] = "V\bh\u001cE\rH\u0000rS(\u0017P\u0005{\u001e\u001f\u0011S\u0007";
        objectArray[21] = "%X\u0002Wm\u0011;P\u0018\u0018\n\u0010*K\u0015B,\u0016";
        objectArray[22] = "Jc\u0015\u0018.\u0006Vy\u0017D4\u0012Fz\\U3\u0001@?\u0011Y1\u001eD\u007f\u0016\u0018\u001f\u001cH|\u0013X87De\u0013";
        objectArray[23] = "cO\u0016#\u0001m\u007fU\u0014\u007f\u001byoV_n\u001cji\u0013\u0002h\u0007leS\u0016# }xI\u0018c\u0014<_X\u0005y\u001avk~\u001e`\u001eybY";
        objectArray[24] = "CH@\u000ec!_RBRy5OQ\tC~&I\u0014DO|9MTC\u000eP6_NUAr oUJMp:H";
        objectArray[25] = "Y,x\u00000FE6z\\*RU51M-ASpjZ+_Ep\\A.\\D\u000bkG.@";
        objectArray[26] = "\u0002\n\u000fe'n\u001c\u0002\u0015*Az\u001b\u00034ey";
        objectArray[27] = "a]\u0002\u0017TB\u007fU\u0018X6^xH";
        objectArray[28] = "}\u0015f0Pnc\u001d|\u007f2ry\u001fu56zd\u001cC4\n";
        objectArray[29] = "?/f\u000b?\u000f#5dW%\u001b36/F\"\b5stQ$\u0016#sRQ?\u0013>:TQ$\u0016#";
        objectArray[30] = "\u001c\u001fm\u00180J\u0002\u0017wWMZ\u0002";
        objectArray[31] = "u&\u001b\u0002I8i<\u0019^S,y?ROT?\u007fz\u000fIO9s:\u001b\u0002h9h=\u0012Kh(n \u0015B\\";
        objectArray[32] = "FlGoS[ZvE3IOJu\u000e\"N\\L0S$UZ@pGorK]jI/F\n\u007f\u007fL4DfFrD$S";
        objectArray[33] = "\n\u001fVry\u0004[D79k\u0010W\u00027~r\u0015\u0006\u0014G/)tF\u001cI-a\u0017\b\u0007\u000eB";
        objectArray[34] = "t\r#\u0013t\u001e.V|\u0006\u0012\f \u0016F\u0004v\u001e j\"\rm\u00072\u0001\u007f\fiRM";
        objectArray[35] = "\tG\u0018\u0015u\u0005\tCLA\nP_Q>\u001bqGVD\u0003$c[O@rFk^\u0002G\u0002\u00170?";
        objectArray[36] = "*Fd\u000e3+3\u0018|GJz4N}\u00176|2#j\u000e.&rDm\u000e3$H";
        objectArray[37] = "Wff)5J_lv-D\u0005Rar ?{V:?px\u001e\u0007ic D";
        objectArray[38] = "KWN\u001bi\u0017\u001a\f/Fz\u001a\u001eRTjl\u0001\u0010LB`j\u001c\u001a6\u0013JbW\u001dFB\u0011\u0003[\u0019N\u0015W\u007fY\u0016U\u0010+";
        objectArray[39] = "\n0;tg!\r0&v] \n0#Ig&\u0018$ \":'\u001cq_";
        objectArray[40] = "agSAf\t#%UV\u001b\u00142'}A~\u001e6=Zjr\u00076[X\u0017a@c`T[{\u0001_";
        objectArray[41] = "fcPoqM,|\u0006?\u0018\u001d:x\u000enq\u0011\u0003v\u000e~uwaq\u00129d\u000bc~\t<\u0018";
        objectArray[42] = "}'=\u000f+|*/7UU\u04ebMa$Tew=0\u007f5i|,m/E8'M";
        objectArray[43] = "l\b:B\u0011\u0006=[f\u0012-\u0002}Zp\u0016Q\u0004{7g\u000fI^;P`\u000fT\\\u0001";
        objectArray[44] = "jz`u0c?phyHmhgAd4~d}u\tqe>e|t+>ap\u001a";
        objectArray[45] = "q59P+\u0003v5$R\u0011\u0004u>\u001b\u0000a\u0018\u001cy3\u0015+\u0018`{<\u000e.d";
        objectArray[46] = "#\u001c\u0019\u0013wp5\u0010_\f\u001e|;\u001c\u001a\u0018bz=q\r\u0001z }\u0016\n\u0001g\"G";
        objectArray[47] = "6dS\u0018{.;zP\u001b\u0015|:wi\u001ai\u001f3kK\u0015|r%g\r\n\u0015";
        objectArray[48] = "\u001dpQ0YS\b$\u00199)\u0113w'\u0006$\u0013K\u000b%\t?\u00167";
        objectArray[49] = "f\u001ev\"\u0006->\bi-kqu\u001cn;\u0002r\u000f\u001b4e\u001bgdA`>S\u0016";
        objectArray[50] = "\u0002ctDYs\u0015=6Oaa\u0003'UT\u001bu\u00037DG\u000es\u000b6kA\u001a\u000e\u00028dY\u0010?\n2t]a";
        objectArray[51] = "?p1\u0019\u001a0>t(Mv\u001e\u0018J\u0016)!\u0010\u0016VQ\u0012\u001440``\u001f\n73";
        objectArray[52] = ":[\u00024l9x\u0019\u0004#\u0011$i\u001b,.k1i\u0001\u001b\u001ew7~\u0016g?)2}_\u001a(wpvg";
        objectArray[53] = "9*>\u001f$Ttta\u0000\u001c\u0272\u0004tb\u001e{\u0016v6 \u0018lk8+?Kv\u001bip^\u001ew\u001a?q9\u0001c\u000bnJ";
        objectArray[54] = "#j\u00153c\u0007~i\u00164\u0011\u0011-<w5q\u0007%/\u001chp\u0003pPKaiB=,InrGA";
        objectArray[55] = "\u0000o\r9K&Jp[i\"bRwJ8er;/Y-\u0018`G-V6\u001d\u001c\u0000o\r9K&Jp[i\"";
        objectArray[56] = "s2UFo\u0018)i\nS\t\n')(Ql\bJi\u000fY9\u000f:8T8";
        objectArray[57] = "e@W9fZ(\u001e\b&^\u0476X\u001e\u000b89\u0018*\\I>.eaG\f#8\u0018;\u001cS6^";
        objectArray[58] = "wy\u001aY\tP }\f\bhB$j*Q\u0015H\u0002q\u0001L\u0014D/j\u001c7WH\"g\u001f]V\u0015'|g";
        objectArray[59] = "\t\u0019?;\u000f?XB^w\u0002\u000bR\u00073q.&N\u0015^7\u0004.\u0005\u0012.f_O";
        objectArray[60] = "`Y@\"\tS-\u0007\u001f=1\u0005]\t\u001b9_\u0010;ZJ\u007fNlm\u0002_(M\n>S\u001991";
        objectArray[61] = "H\u0014?A]#\u0012O`T;&\u0018\t\u007fRe7\u0015\u000ei?\u0007?\u0010CnOVdqOjG\u0001\"\rMe\\\u0004^K\u0013{[D5\u0016\u0012\u007f\u000e;";
        objectArray[62] = "\u0015$HnOcD\u007f)?^^L=U/%/G=\u0013\"Y-H&\u0016^";
        objectArray[63] = "V$o?C\u0019Cp'63\u0090<s8+\t\u0001@q70\f}";
        objectArray[64] = "\u0000Lnd#y\tJzxZ{\u0004qt\u007f>j(DnnZ;\u0002L%i*jY-)b;7\t]x9Z";
        objectArray[65] = "TI}a\u0015\u0011\u0005\u0012\u001c:\u0018\u0007\u0014A}7\u0004aY\u0011v5\u000e\u0001\nFxo\u007f]\u0006P&-\u0003_\tK#Q";
        objectArray[66] = "_\u0014X\u0002\u0007a\u0015[\u0000X=-nX[\u0002\rk\u001e\t\u0000c\u0001`\u000fTP\u0013P;n";
        objectArray[67] = "l\u001e*|Z\u00144\b5s7Il\u0015>\u0003\u000bNd@9sZ\u0015\u0005";
        objectArray[68] = "K`\u001aY+KG,\u0000\u0018\u0017\u001fH-+\u0005r\u0015L7\fbx\tUm\u0011[kKYk`";
        objectArray[69] = "SfX(0a^%I3UjZdc-)dP~_U7`Th]e.>L!$";
        Object[] objectArray2 = objectArray;
        objectArray[70] = "h\u007fB\u0013\u0007[h{\u0016Gx\u0019:oS\u0011&\b7hE|D\u00002%B\f\u0015[S)F\u0004B\u001d/+I\u001fGa:{Q\u0003\u0015ZbmN\fx";
    }

    private static Class calcClass_463(long l, long l2) {
        Class<?> clazz = null;
        int n = ListArgParser.calcInt_608(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListArgParser.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1389(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1390(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1391(long l, long l2) {
        int n = ListArgParser.calcInt_608(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListArgParser.calcClass_463(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListArgParser.calcClass_463(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListArgParser.calcField_1389(clazz3, string2, clazz2)) != null) {
                    ListArgParser.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListArgParser.calcField_1390(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListArgParser.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListArgParser.calcClass_463(253634103660825L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1389(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1390(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1391(long l, long l2) {
        int n = ListArgParser.calcInt_608(l, l2);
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
                clazz3 = ListArgParser.calcClass_463(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListArgParser.calcClass_463(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListArgParser.calcMethod_1389(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListArgParser.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListArgParser.calcClass_463(253634103660825L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListArgParser.calcMethod_1390(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListArgParser.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListArgParser.calcClass_463(253634103660825L, 0L);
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

    private static MethodHandle calcMethodHandle_463(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'i' || c == 'p' || c == 'K' || c == '\u00c5') {
                field = ListArgParser.calcField_1391(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'p' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListArgParser.calcMethod_1391(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'c' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'T' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_608(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListArgParser.calcMethodHandle_463(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_679(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListArgParser.class, "calcObject_607", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListArgParser.class, "calcObject_608", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

