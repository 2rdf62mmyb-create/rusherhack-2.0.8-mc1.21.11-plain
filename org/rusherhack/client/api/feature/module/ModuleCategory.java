/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.module;

import com.google.common.collect.ImmutableList;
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
import java.util.Iterator;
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
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class ModuleCategory
implements INamed,
IReferenceable {
    public static final ModuleCategory MOVEMENT;
    public static final ModuleCategory EXTERNAL;
    public static final ModuleCategory COMBAT;
    private static final List<ModuleCategory> CONST_177;
    public static final ModuleCategory CHAT;
    public static final ModuleCategory MISC;
    public static final ModuleCategory PLAYER;
    public static final ModuleCategory WORLD;
    private String string;
    public static final ModuleCategory RENDER;
    public static final ModuleCategory CLIENT;
    private final String string_1;
    private static int intValue;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    @Deprecated
    public static ModuleCategory[] values() {
        long l = longValue ^ 0x1D74040632C5L;
        return CONST_177.toArray(new ModuleCategory[3 ^ 3]);
    }

    public static ModuleCategory getCategoryByName(String string) {
        long l = longValue ^ 0x59C4946FC712L;
        String string2 = string;
        Iterator<ModuleCategory> iterator = ModuleCategory.getCategories().iterator();
        Setting[] settingArray = Module.getSettingArray_2();
        block0: while (true) {
            boolean bl = iterator.hasNext();
            block1: while (bl) {
                ModuleCategory moduleCategory = iterator.next();
                String[] stringArray = moduleCategory.getAliases();
                int n = stringArray.length;
                int n2 = 3 >> 2;
                block2: while (true) {
                    int n3;
                    int n4 = n3 = n2;
                    while (true) {
                        if (n4 >= n) continue block0;
                        n2 = stringArray[n3].equalsIgnoreCase(string2) ? 1 : 0;
                        if (settingArray == null) continue block2;
                        if (settingArray == null) continue block1;
                        if (settingArray == null) continue;
                        if (n2 != 0) {
                            return moduleCategory;
                        }
                        n4 = ++n3;
                    }
                    break;
                }
            }
            break;
        }
        return null;
    }

    @Override
    public String getReferenceKey() {
        long l = longValue ^ 0x6E5DA8D503DBL;
        long cfr_ignored_0 = 0x7CFFC29429E13D3CL ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 ^ 3] = this.getName().replace(" ", "_").toLowerCase();
        return String.format("module.category.%s", objectArray);
    }

    public boolean isDefaultCategory() {
        block10: {
            block3: {
                ModuleCategory moduleCategory;
                ModuleCategory moduleCategory2;
                block9: {
                    Setting[] settingArray;
                    block8: {
                        block7: {
                            block6: {
                                block5: {
                                    block4: {
                                        block2: {
                                            long l = longValue ^ 0x24BEE1AEBF07L;
                                            settingArray = Module.getSettingArray_2();
                                            moduleCategory2 = this;
                                            moduleCategory = CHAT;
                                            if (settingArray == null) break block2;
                                            if (moduleCategory2 == moduleCategory) break block3;
                                            moduleCategory2 = this;
                                            moduleCategory = COMBAT;
                                        }
                                        if (settingArray == null) break block4;
                                        if (moduleCategory2 == moduleCategory) break block3;
                                        moduleCategory2 = this;
                                        moduleCategory = MISC;
                                    }
                                    if (settingArray == null) break block5;
                                    if (moduleCategory2 == moduleCategory) break block3;
                                    moduleCategory2 = this;
                                    moduleCategory = MOVEMENT;
                                }
                                if (settingArray == null) break block6;
                                if (moduleCategory2 == moduleCategory) break block3;
                                moduleCategory2 = this;
                                moduleCategory = PLAYER;
                            }
                            if (settingArray == null) break block7;
                            if (moduleCategory2 == moduleCategory) break block3;
                            moduleCategory2 = this;
                            moduleCategory = RENDER;
                        }
                        if (settingArray == null) break block8;
                        if (moduleCategory2 == moduleCategory) break block3;
                        moduleCategory2 = this;
                        moduleCategory = WORLD;
                    }
                    if (settingArray == null) break block9;
                    if (moduleCategory2 == moduleCategory) break block3;
                    moduleCategory2 = this;
                    moduleCategory = CLIENT;
                }
                if (moduleCategory2 != moduleCategory) break block10;
            }
            return true;
        }
        return false;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x1D9027041237L;
        return this.string_1;
    }

    public ModuleCategory(String object) {
        long l = longValue ^ 0x62BB7D6EC240L;
        ModuleCategory moduleCategory = object2;
        Object object2 = object;
        object = moduleCategory;
        object();
        ((ModuleCategory)object).string_1 = ((ModuleCategory)object).string = object2;
    }

    @Override
    public String getDisplayName() {
        long l = longValue ^ 0x611E331E7477L;
        return this.string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ModuleCategory.longValue = VectorUtil.calcUtil3_2(3564361054291446153L, 6032747102274515697L, MethodHandles.lookup().lookupClass()).calcLong_10(95611267001602L);
                var9 = ModuleCategory.longValue ^ 68146825952258L;
                ModuleCategory.listOfObject = new Object[61];
                ModuleCategory.listOfString_2 = new String[61];
                ModuleCategory.doVoid_89();
                ModuleCategory.map = new HashMap<K, V>(13);
                ModuleCategory.setInt_4(0);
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
                var7_3 = new String[10];
                var5_4 = 0;
                var4_5 = "B\u00f8\u0092\u00cdN5\u00d2.\u001a^i\"r\u001a\u00ef\u0018\u00f6\u00fa\u00cf \u00e9Yo\u00e8O\u00f0&\u00f8\u0016\u008f\u0003\u0011\u0010\u008729\u00aa^\u00cb\u00d3\u0000\u00c3\u00af\u00d0|\u008a\u0084\b|\u0010\u00da\u00bb\u0003\u007f\u00d9W\u0001\u00ce\u00e2\u0096\u007f*3e\u00d6\u00e5\u0018\u00e45\u00005\u00b1\u00bdc\u008eu\nLO\u00c2\u008d\u00ffS\u00c0\u00aby\u00a8,[)\u00b8(\u0018=X\u00dc\u00c3O\u008f\u00a9S2\u00a1\u00d6\u0095|\u00ae\u00a7j\u00d0\u00e4\u00c8\u0088Um\u0085I\u0084\u0088\u0001U\u000f\u00d2@\u00eal\u00f1\u00f6\u009c<\u00f9\u0084\u0010\u0006@\u00bdZ\u00f2 f\u0080u\u00d2\u00a2\u0083\u00e9\u00a0k\u009c\u0010\u00f8\u0090\u0096F\u00c5\u00a1\u00127zr\u009d\u00edQ\u001d\u00a6V G\u00d1\u00cf\u00af\u0001\u00e9\b\u00f2NU\u0004\u00eb\f\u008c\u00a0\u00b9\u00a0M,\u00d0\u00fc`\u0010\u00e0\u00a1D\u0011\u00849+7\u00ad";
                var6_6 = "B\u00f8\u0092\u00cdN5\u00d2.\u001a^i\"r\u001a\u00ef\u0018\u00f6\u00fa\u00cf \u00e9Yo\u00e8O\u00f0&\u00f8\u0016\u008f\u0003\u0011\u0010\u008729\u00aa^\u00cb\u00d3\u0000\u00c3\u00af\u00d0|\u008a\u0084\b|\u0010\u00da\u00bb\u0003\u007f\u00d9W\u0001\u00ce\u00e2\u0096\u007f*3e\u00d6\u00e5\u0018\u00e45\u00005\u00b1\u00bdc\u008eu\nLO\u00c2\u008d\u00ffS\u00c0\u00aby\u00a8,[)\u00b8(\u0018=X\u00dc\u00c3O\u008f\u00a9S2\u00a1\u00d6\u0095|\u00ae\u00a7j\u00d0\u00e4\u00c8\u0088Um\u0085I\u0084\u0088\u0001U\u000f\u00d2@\u00eal\u00f1\u00f6\u009c<\u00f9\u0084\u0010\u0006@\u00bdZ\u00f2 f\u0080u\u00d2\u00a2\u0083\u00e9\u00a0k\u009c\u0010\u00f8\u0090\u0096F\u00c5\u00a1\u00127zr\u009d\u00edQ\u001d\u00a6V G\u00d1\u00cf\u00af\u0001\u00e9\b\u00f2NU\u0004\u00eb\f\u008c\u00a0\u00b9\u00a0M,\u00d0\u00fc`\u0010\u00e0\u00a1D\u0011\u00849+7\u00ad".length();
                var3_7 = 32;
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
                    var7_3[var5_4++] = ModuleCategory.calcString_40(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u00ed\u00c2\u0083R\u00a5~\u0002\u00be2jz\u00bfX\u00aai\u00da\u0019\u008b\u008d\u00e9\u00eb$\u00b8Z\u00c4.h}<zM\u0099\u0010p\u00c3\u00d8\u00adUd\u0084+\u00d3\u00e6\u0082P\u00b1\u00ce\u00e1\u00d6";
                    var6_6 = "\u00ed\u00c2\u0083R\u00a5~\u0002\u00be2jz\u00bfX\u00aai\u00da\u0019\u008b\u008d\u00e9\u00eb$\u00b8Z\u00c4.h}<zM\u0099\u0010p\u00c3\u00d8\u00adUd\u0084+\u00d3\u00e6\u0082P\u00b1\u00ce\u00e1\u00d6".length();
                    var3_7 = 32;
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
                    var7_3[var5_4++] = ModuleCategory.calcString_40(var8_9).intern();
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
        ModuleCategory.listOfString = var7_3;
        ModuleCategory.listOfString_1 = new String[10];
        ModuleCategory.CONST_177 = new ArrayList<ModuleCategory>();
        4466828324640122195L ^ var9;
        ModuleCategory.CHAT = new ModuleCategory("Chat");
        7003711338109509323L ^ var9;
        ModuleCategory.COMBAT = new ModuleCategory("Combat");
        3249563770825540060L ^ var9;
        ModuleCategory.MISC = new ModuleCategory("Miscellaneous");
        7809095302323760476L ^ var9;
        ModuleCategory.MOVEMENT = new ModuleCategory("Movement");
        4674879776469026651L ^ var9;
        ModuleCategory.PLAYER = new ModuleCategory("Player");
        6928986135740054151L ^ var9;
        ModuleCategory.RENDER = new ModuleCategory("Render");
        5150815533043034207L ^ var9;
        ModuleCategory.WORLD = new ModuleCategory("World");
        8375813882745331933L ^ var9;
        ModuleCategory.CLIENT = new ModuleCategory("Client");
        8057051582813832524L ^ var9;
        ModuleCategory.EXTERNAL = new ModuleCategory("External");
        ModuleCategory.listOfString[1] = "\u00e1\u00ccs>\u00e8\u00e5R\u00a1";
        ModuleCategory.listOfString[2] = "\u009c\u00f00\u00c7\u00ec1\u00f1\u00a7";
        ModuleCategory.listOfString[3] = "\u00f4\u00bb\u00f5\u00fd\u00bf\u00c7\u00df\u00de";
        ModuleCategory.listOfString[8] = "\u00fa\u00d5V\u00abrm\u00f2\u00b9\u00a7X\u00b8\u00ba\u00dd#T\u00c4";
        ModuleCategory.listOfString[9] = "5\u00e6Q\th\u008f\u00ed<";
        ModuleCategory.listOfString_2[2] = "java/lang/Boolean";
        ModuleCategory.listOfString_2[5] = "java/lang/Void";
        ModuleCategory.listOfString_2[15] = "java/lang/Integer";
    }

    public static ModuleCategory register(String string) {
        long l = longValue ^ 0x6CBBAC8191F0L;
        ModuleCategory moduleCategory = new ModuleCategory(string);
        ModuleCategory.setModuleCategory(moduleCategory);
        return moduleCategory;
    }

    private static void setModuleCategory(ModuleCategory moduleCategory) {
        long l = longValue ^ 0x7818023A3377L;
        RusherHackAPI.getRegistry().register(moduleCategory);
        CONST_177.add(moduleCategory);
    }

    public static List<ModuleCategory> getCategories() {
        long l = longValue ^ 0x1D86A384C341L;
        return ImmutableList.copyOf(CONST_177);
    }

    public void setDisplayName(String object) {
        long l = longValue ^ 0x3D83B724DDAEL;
        ModuleCategory moduleCategory = object2;
        Object object2 = object;
        object = moduleCategory;
        ((ModuleCategory)object).string = object2;
    }

    public static void initializeCategories() {
        long l = longValue ^ 0x26A4BD590E17L;
        CONST_177.clear();
        ModuleCategory.setModuleCategory(CHAT);
        Setting[] settingArray = Module.getSettingArray_2();
        ModuleCategory.setModuleCategory(COMBAT);
        ModuleCategory.setModuleCategory(MISC);
        ModuleCategory.setModuleCategory(MOVEMENT);
        ModuleCategory.setModuleCategory(PLAYER);
        ModuleCategory.setModuleCategory(RENDER);
        ModuleCategory.setModuleCategory(WORLD);
        Setting[] settingArray2 = settingArray;
        ModuleCategory.setModuleCategory(CLIENT);
        boolean bl = RusherHackAPI.PLUGINS_ENABLED;
        if (settingArray2 != null && bl) {
            bl = CONST_177.add(EXTERNAL);
        }
    }

    public static ModuleCategory getOrRegister(String object) {
        long l = longValue ^ 0x191704446796L;
        Setting[] settingArray = Module.getSettingArray_2();
        String string = object;
        Object object2 = object = ModuleCategory.getCategoryByName(string);
        if (settingArray != null) {
            if (object2 != null) {
                return object;
            }
            object2 = ModuleCategory.register(string);
        }
        return object2;
    }

    public static void setInt_4(int n) {
        intValue = n;
    }

    public static int getInt_8() {
        return intValue;
    }

    public static int getInt_9() {
        boolean bl = false;
        return 17;
    }

    private static IdentifierException calcclass_151_38(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_40(byte[] byArray) {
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

    private static String calcString_41(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x67C8;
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
            ModuleCategory.listOfString_1[n2] = ModuleCategory.calcString_40(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_102(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCategory.calcString_41(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_105(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_95(long l, long l2) {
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
            case 0 -> 15;
            case 1 -> 51;
            case 2 -> 10;
            case 3 -> 9;
            case 4 -> 34;
            case 5 -> 29;
            case 6 -> 28;
            case 7 -> 14;
            case 8 -> 60;
            case 9 -> 47;
            case 10 -> 63;
            case 11 -> 39;
            case 12 -> 12;
            case 13 -> 44;
            case 14 -> 57;
            case 15 -> 30;
            case 16 -> 26;
            case 17 -> 17;
            case 18 -> 38;
            case 19 -> 21;
            case 20 -> 33;
            case 21 -> 1;
            case 22 -> 25;
            case 23 -> 48;
            case 24 -> 46;
            case 25 -> 52;
            case 26 -> 58;
            case 27 -> 62;
            case 28 -> 27;
            case 29 -> 59;
            case 30 -> 36;
            case 31 -> 53;
            case 32 -> 23;
            case 33 -> 13;
            case 34 -> 16;
            case 35 -> 11;
            case 36 -> 55;
            case 37 -> 54;
            case 38 -> 32;
            case 39 -> 40;
            case 40 -> 24;
            case 41 -> 19;
            case 42 -> 8;
            case 43 -> 7;
            case 44 -> 18;
            case 45 -> 42;
            case 46 -> 4;
            case 47 -> 61;
            case 48 -> 6;
            case 49 -> 35;
            case 50 -> 0;
            case 51 -> 41;
            case 52 -> 3;
            case 53 -> 22;
            case 54 -> 50;
            case 55 -> 43;
            case 56 -> 20;
            case 57 -> 56;
            case 58 -> 49;
            case 59 -> 45;
            case 60 -> 5;
            case 61 -> 2;
            case 62 -> 37;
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
        ModuleCategory.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_89() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7\u0015\tN\u0010\u001d)\u001d\u0013\u0001r\u0001.\u0000";
        objectArray[1] = "\u0002jA\u0013&6\teP\\G8\u0002nT\u0006";
        objectArray[2] = Boolean.TYPE;
        ModuleCategory.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "\u001eWbHW\u0013\u0002M`\u0014M\u0007\u0012N+\u0005I\u000f\u0014KqHD\u0016\u0018\u000bv\u001fV\u0012\u0014H+/w\u0013\u0002M`\u0014m\u0007\u0012NW\u0003B\u000f\u0002Qw\u001f";
        objectArray[4] = "U<K\u001fLiI&ICV}Y%\u0002RQn_`E_JyH(MR[o\u0014\u0007~TXyH+BR[}X\"I";
        objectArray[5] = Void.TYPE;
        ModuleCategory.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "\u0010~SM\u000f>\fdQ\u0011\u0015*\u001cg\u001a\u0000\u0011\"\u001ab@M\u001c;\u0016\"f\u0016\u000e#\u001a~|\u0002\u001e >\\}";
        objectArray[7] = ">Gf\u0003\u0010\u0002\"]d_\n\u00162^/N\u000e\u001e4[u\u0003\u0003\u00078\u001bgH\u0003\u0003$Gd\u0003\u000f\u00185@mHL:>QtA\u000740AdJ\r\u0005(";
        objectArray[8] = "5mT\f/A>bECRY-eL\n";
        objectArray[9] = "i\r{3Ufw\u0005a|2gf\u001el&\u0014a";
        objectArray[10] = "Y*\u00045\u001a}E0\u0006i\u0000iU3Mx\u0007zSv\nu\u001cmD>\u0002x\r{\u0018\u0011-z\u0005mR";
        objectArray[11] = "\u000eEINo\u0001{eBA~N\u0006}QFw\u0007n";
        objectArray[12] = "8\u0016Ue,\u0013$\fW96\u00074\u000f\u001c(2\u000f2\nFe?\u0016>JT.?\u0012\"\u0016We3\t3\u0011^.p+8\u0000G';";
        objectArray[13] = "D(X\u001fmom\u0011D\u0005o3w\u0005T\u0006$\"p\u0016RCy$k\u0010^\u0003moL\u0001C\u0019c/x_";
        objectArray[14] = "J\u0011(uqrJ\u0011?)}}PZ?7}hW+mn-";
        objectArray[15] = Integer.TYPE;
        ModuleCategory.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "J=Y5sWV'[iiCF$\u0010xmK@!J5`RLaX~`VP=[5bMH\"_ue\fD=Y5DLF'_uup@)[idLF*";
        objectArray[17] = "Bk\u001b7R=^q\u0019kH)NrRzO:H7\tmI$^7(pM-_";
        objectArray[18] = "d\u0003:\u0017\"\u0002o\f+XO\u0006o\u0010\u001f\u0013}\u001bk\f/\u0013";
        objectArray[19] = "=1Y7\u001c9H\u0011R8\rv)\u001fY3\t,]";
        objectArray[20] = "Tbq`^2Xjp+\u0017>X`q!WsTbp\"\\>C#U#T(Cl~\"\\\u0011^~h";
        objectArray[21] = "q;\u0012U\u0004(o3\b\u001ai2w6\u0001W^4t4";
        objectArray[22] = "k\u0012\u0018|PY\u001e2\u0013sA\u0016\u007f<\u0018xEL\u000b";
        objectArray[23] = "<1\u0007EVgI\u0011\fJG((\u001f\u0007ACr\\";
        objectArray[24] = "\u0004%F\u001a\u001bxWtAK'*\u000e1\tcIA\u0004-\b\u001aM.W(IM',\u0005wF\u0018\u001e\u007fTp\u0017$";
        objectArray[25] = "\u001a\u0011}A#aT['C\u001c\u0000b6SpZ\u0003q&ZxV\u001ck'\u001c\bm*M\u0012dAm1O";
        objectArray[26] = "$m?\")\u0017v06vIh^Q\u001e^\u0004kE\u000fny%\u0014y5<$,@";
        objectArray[27] = "G,\u000bhAi\u0015q\u0002<!\u0018=\u000b-\u0018}SG,\u000bhAi\u0015q\u0002<";
        objectArray[28] = "8\u001c\u0015MpevVOOO3i\u001a.P =\u007f\u001a\u000eLOfi]\u001eF\"=g\u001b\f=";
        objectArray[29] = "@\\\u0014\u0001;{\u0012\u0001\u001dU[\u0004<e38f#\u0011\u0007\u0018\u00024~\u0018S";
        objectArray[30] = "N]c\u0011/B\t\u001ctMP\u0017\nPpJ+;\u001cK~T=1\u001aVt.m\n\t\u0012f\u0016*K\u001eN\u0019\u0017!\b\u0018Ta^!\u0013\u001a-";
        objectArray[31] = "\u001aZR--m\u001cP\u00104N0IMRP4$\u0014@W630J=";
        objectArray[32] = "P\u0017\u0013K\u0010\u0018\u0017V\u0004\u0017oZ\u0000\u001f\r\u001d\u0004Mm\f\u0011\u0010\u001dG\u0000]U\u0014W \u0006\u001f\r\u0006\bMW[\tLo\u001d\u001d\u001dV\u000bWZ\\\n\nt";
        objectArray[33] = "N$\u001d\u0006\u0019SFb\u001bd\u0003JJ\"\t\u0018\u0005L'f\u0007\u0018\u001fU\u001c`\rZ\u00066";
        objectArray[34] = "n\b\t\u001b\rLh\u0002K\u0002n\u00179\u00143\u000b\u001e\u000bPV\u0004\u0014\u0005\u000e(\u001f\u0004\u000f\u0007w";
        objectArray[35] = "R\u001b\u001c\u00038yZ]\u001aa(xV\u000e\u001ba\u007f$Y\u0001\u0005\u0013<zP\u0016a";
        objectArray[36] = " pzBkUr-s\u0016\u000b\u04c4\u001d{j\u0006i\u0014xs,\u0000";
        objectArray[37] = "ot\u001a\u00004!=)\u0013TTt?j0P1vR+\u0006CkdjlGT7\u001b";
        objectArray[38] = "*.3\u001cAYxs:H!\n\u0017}-H\u001e\u0013.. \u001eOc&>2\u001aQZu3dK!";
        objectArray[39] = "9z^\u0012d\u00143j@C\u001a]S*HR%\u000ekm\tEyqngB\u0017eI)&UK\u001a";
        objectArray[40] = "\u0015\u0014.\nG\u0012GI'^'pl?\u0013~}(\u0015\u0014.\nG\u0012GI'^";
        objectArray[41] = "J\u0001n\u0012t=\u0018\\gF\u0014]:%NfN\u0007J\u0001n\u0012t=\u0018\\gF";
        objectArray[42] = "Li]`=P\u001e4T4]!1BmY`\b\u001d2Qc2U\u0014f";
        objectArray[43] = "j\"\u0000C_O8\u007f\t\u0017?>\u0013\u0001!<cuj\"\u0000C_O8\u007f\t\u0017";
        objectArray[44] = "9tUA\tmk)\\\u0015i\u04b3\u0004|\u0000\u0017T0:wK\u0002PW8.[\u001e\r%{pR\ti";
        objectArray[45] = "F=_\fpBN{YnbKCAX\u001c;ZV'_\be'\u00160P\u0005r__0K\u0007\u000b";
        objectArray[46] = "\u0002\u0012da.sY\u001c\"sUdU\u0010>p)sB\u007fev3eJ\u000291'%8Cgi3zJ\u00009`$\u001e";
        objectArray[47] = "0bWx2\u0012b?^,R\u0478\r=K;mW5z\n,1";
        objectArray[48] = "x\nu2Tj*W|f4?(\u0014RbH=*\u000fcz~!\u0003\u0001|f4m5\u0012&t\f*t\u0005z\u000b\t2)Qy1[o \u0005\u0019";
        objectArray[49] = "Zv\u0018(c*\u001d7\u000ft\u001cn\u0000B\u0005hqh,o\u0019z\u001c/\u0017|]h$hVk\u0001\u0017";
        objectArray[50] = "\u001cr\u001a\u0014b+N/\u0013@\u0002\u01c1!-\u0014A;q\u001b\u007fIHo\u0011\u001d(\u0014Kfc^v\u001d\\\u0002";
        objectArray[51] = "\u000fc_!mU]>Vu\r\u0015_nRcq\u0002H\u0001\u000ehwPM9I)`\f2<Qt4\u000f\bn\f}`o";
        objectArray[52] = "B32mdj\u0010n;9\u0004\u001d/\r\u0013\u000eB\u0019;Qc6hi\u001fk1ka=";
        objectArray[53] = "fdu\u0018^Q49|L>4\u001c\\]m>V9j A\u0004\u0004dct";
        objectArray[54] = "8G#+J\t:\u0001!/#_j\u0002\u0004wBY|\u00136\u0013\u001c@n\u0007t,^\ri\u0000M";
        objectArray[55] = "|\u0004:x{A.Y3,\u001b\u0014,\u001a\u001d(g\u0016.\u0001, v\u0000A\u000f*<y\u0000$\u0007l:\u001b";
        objectArray[56] = "\re}P{\tJ$j\f\u0004_Wob\u0006x1\re}P{\tJ$j\f\u0004^\u000f-{\f:J\\hdo9AJ*xW~\u0000]v\u0007";
        objectArray[57] = "BC\fCI=\u0010\u001e\u0005\u0017)\u04c4\u007f\u001c\u0010\u0000\u0016xG[Q\u0017J";
        objectArray[58] = "x/\u0004G}Wx5Z\u001f\f\u03daH|\\\u001ar[:'\u0000\u001fb4";
        objectArray[59] = "\u0001V\"\u0018\bY\b\u0000+\fw\u001fj\u00071\u0010HLR@p\u0007\u00143WJ;U\b\u000b\u0010\u000b,\tw";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "uVHL&c}\u0010N.!aUPOG,\u0006s\u0015\rR>8gFHM]i#\u0012IMc}pWV.";
    }

    private static Class calcClass_89(long l, long l2) {
        Class<?> clazz = null;
        int n = ModuleCategory.calcInt_95(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ModuleCategory.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_267(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_268(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_269(long l, long l2) {
        int n = ModuleCategory.calcInt_95(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCategory.calcClass_89(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCategory.calcClass_89(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCategory.calcField_267(clazz3, string2, clazz2)) != null) {
                    ModuleCategory.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCategory.calcField_268(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCategory.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCategory.calcClass_89(78931986271467L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_267(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_268(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_269(long l, long l2) {
        int n = ModuleCategory.calcInt_95(l, l2);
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
                clazz3 = ModuleCategory.calcClass_89(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCategory.calcClass_89(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCategory.calcMethod_267(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCategory.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCategory.calcClass_89(78931986271467L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCategory.calcMethod_268(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCategory.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCategory.calcClass_89(78931986271467L, 0L);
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

    private static MethodHandle calcMethodHandle_89(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'G' || c == '\u00cd' || c == '\u00d2' || c == '\u00d5') {
                field = ModuleCategory.calcField_269(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00cd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ModuleCategory.calcMethod_269(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'z' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_103(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCategory.calcMethodHandle_89(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_106(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCategory.class, "calcObject_102", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCategory.class, "calcObject_103", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

