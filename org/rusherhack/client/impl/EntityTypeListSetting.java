/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.AbstractCommandUtil3;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting
extends org.rusherhack.client.api.setting.EntityTypeListSetting {
    private final HashMap<EntityType<?>, Integer> hashMap;
    public final /* synthetic */ Search search;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public void doclass_1299(EntityType<?> class_12992, int n) {
        EntityType<?> class_12993;
        EntityType<?> class_12994;
        long l = longValue ^ 0x44796566F058L;
        String string = Search.getString();
        EntityType<?> class_12995 = class_12996;
        EntityType<?> class_12996 = class_12992;
        Object object = class_12992 = class_12995;
        if (string != null && ((EntityTypeListSetting)(class_12994 = object)).calcBool_87(class_12993 = class_12996)) {
            object = class_12992.hashMap.put(class_12996, n);
        }
    }

    @Override
    public String[] getElementAttributes(EntityType<?> class_12992) {
        long l = longValue ^ 0x1961327AAA5CL;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        if (class_12994 == null) {
            String[] stringArray = new String[2];
            long cfr_ignored_0 = 0x630600F2CE4D5999L ^ l;
            stringArray[5 >> 3] = "Entity Type";
            long cfr_ignored_1 = 0x107313DA1BBF531AL ^ l;
            stringArray[5 >> 2] = "Color";
            return stringArray;
        }
        EntityType<?> class_12995 = class_12994;
        EntityType<?> class_12996 = class_12992;
        int n = ((EntityTypeListSetting)class_12996).calcInt_797(class_12995);
        String[] stringArray = new String[2];
        EntityType<?> class_12997 = class_12994;
        EntityType<?> class_12998 = class_12992;
        stringArray[2 & 5] = ((org.rusherhack.client.api.setting.EntityTypeListSetting)class_12998).getElementDisplayName(class_12997);
        stringArray[3 & 5] = Integer.toHexString(n);
        return stringArray;
    }

    public int calcInt_797(EntityType<?> class_12992) {
        long l = longValue ^ 0x6B7D2FBD08DDL;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        return class_12992.hashMap.getOrDefault(class_12994, class_12992.search.colorSetting.getValueRGB());
    }

    @Override
    public JsonElement serializeElement(EntityType<?> class_12992) {
        long l = longValue ^ 0x545A77CFAA2DL;
        EntityTypeListSetting entityTypeListSetting = entityTypeListSetting2;
        JsonElement jsonElement = super.serializeElement(class_12992);
        EntityTypeListSetting entityTypeListSetting2 = new JsonObject();
        long cfr_ignored_0 = 0x5AE7AFB777C5C785L ^ l;
        EntityTypeListSetting entityTypeListSetting3 = entityTypeListSetting2;
        long cfr_ignored_1 = 0x95EEA85A45D33F2L ^ l;
        entityTypeListSetting3.add("entity_type", jsonElement);
        EntityType<?> class_12993 = class_12992;
        EntityTypeListSetting entityTypeListSetting4 = entityTypeListSetting;
        entityTypeListSetting3.addProperty(StringCapture.calcString_1186(", # ="), entityTypeListSetting4.calcInt_797(class_12993));
        return entityTypeListSetting3;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x5B114321C2E8L;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long cfr_ignored_0 = 0x1EF82E4C2D731A06L ^ l;
        long cfr_ignored_1 = 0x242F4286DE1DB74CL ^ l;
        return new AbstractCommandUtil3((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds an entity type to the list");
    }

    @Override
    public EntityType<?> deserializeElement(JsonElement object) {
        JsonObject jsonObject;
        EntityType<?> class_12992;
        String string;
        long l;
        block8: {
            block7: {
                EntityType<?> class_12993;
                block6: {
                    l = longValue ^ 0x7804AE6A9A53L;
                    string = Search.getString();
                    EntityType<?> class_12994 = class_12992;
                    class_12992 = object;
                    object = class_12994;
                    class_12993 = class_12992;
                    if (string == null) break block6;
                    if (!(class_12993 instanceof JsonObject)) break block7;
                    class_12993 = class_12992;
                }
                jsonObject = (JsonObject)class_12993;
                long cfr_ignored_0 = 0x3BF685F5B5BBCDD9L ^ l;
                if (jsonObject.has("entity_type")) break block8;
            }
            return null;
        }
        long cfr_ignored_1 = 0x4AFD8ACC416CD432L ^ l;
        class_12992 = super.deserializeElement(jsonObject.get("entity_type"));
        if (class_12992 == null) {
            return null;
        }
        Object object2 = jsonObject;
        if (string != null) {
            long cfr_ignored_2 = 0x4ABE3839C7B20661L ^ l;
            if (object2.has("color")) {
                long cfr_ignored_3 = 0xCFD97619E2F16E2L ^ l;
                object2 = ((EntityTypeListSetting)object).hashMap.put(class_12992, jsonObject.get("color").getAsInt());
            }
        }
        return class_12992;
    }

    @Override
    public void reset(boolean bl) {
        EntityTypeListSetting entityTypeListSetting;
        long l = longValue ^ 0xF9FD6315ECCL;
        boolean bl2 = bl;
        EntityTypeListSetting entityTypeListSetting2 = entityTypeListSetting = this;
        super.reset(bl2);
        entityTypeListSetting2.hashMap.clear();
    }

    public EntityTypeListSetting(Search search, String string, String object) {
        EntityTypeListSetting entityTypeListSetting = object2;
        Object object2 = object;
        object = entityTypeListSetting;
        ((EntityTypeListSetting)object).search = search;
        ((org.rusherhack.client.api.setting.EntityTypeListSetting)object)(string, (String)object2, (2 ^ 3) != 0, new EntityType[3 ^ 3]);
        Object object3 = object;
        ((EntityTypeListSetting)object3).hashMap = new HashMap();
    }

    public boolean calcBool_87(EntityType<?> class_12992) {
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        return super.add(class_12994);
    }

    @Override
    public void clear() {
        long l = longValue ^ 0x6A3B9F514702L;
        EntityTypeListSetting entityTypeListSetting = this;
        entityTypeListSetting.hashMap.clear();
        super.clear();
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                EntityTypeListSetting.longValue = VectorUtil.calcUtil3_2(-561023924787137562L, -3778090873021931046L, MethodHandles.lookup().lookupClass()).calcLong_10(38771635111033L);
                EntityTypeListSetting.listOfObject = new Object[44];
                EntityTypeListSetting.listOfString_2 = new String[44];
                EntityTypeListSetting.doVoid_669();
                EntityTypeListSetting.map = new HashMap<K, V>(13);
                var0 = EntityTypeListSetting.longValue ^ 25635515780017L;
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
                var9_3 = new String[10];
                var7_4 = 0;
                var6_5 = "~\u00c2 \u00e6\u00db\u00c8\u0001\u008csm\n\\\u0018\u0086\u00d1PZ\u00e5\u0002\u00b5\u00a7\u00e7\u00c43 \u00b7\u00ff:-\u0016\u00e65J\\\u00e2 O\u00e5\u0085O+\u00adL\u00af\u00f4\u007f\u009aZ\u0088\u00bdO\u0015I+\u0085\u0080\u0010\u0010\u00a1\u00ec\u00a0\u0084H\u00cd\u000e\u00aao\u00d1E#\u009b\u001a\u00886 \u00abYK|\u009e\u009b\\\u001bz\\\u0097\u00fb\u008b\u00c3\u00bd[\u00d3\u0000\u0099l}\u00b9b\u0096B<J\u001bK\u00e489\u0010\u00ef\u001d\u00b9\u00c5yH*\u00c6\u00d3\fdH\u00ce\t\u0005.8\u00f7\u008e\u00c6K\u0018aUi\u000e\u00e7\u00e12\u00af2\u00bd\u00af[\u009bC.\u00e5\u001b4\u00c6\u009f\u0093^\u00e1e\u00f5\u00b9\u009d\u0090\u00ec\u009d\u000f\u009d\b\u00ec\u0097\u00dd~\u0010\u00da\u00adC\u00b8\u00b1\u00c2L\u00ba\u0005\u00ad\u00cd#\u0011\u0010#3N\u00a9zD>\u00de\u00a4\u000f\fo\u0014\u0083\u00f8\u0087\u0010\u00e4\u00e1f\u008d\u0014\u0096r\u00ect\u00f4h\u00d8\u00b2\u001e\u00efZ";
                var8_6 = "~\u00c2 \u00e6\u00db\u00c8\u0001\u008csm\n\\\u0018\u0086\u00d1PZ\u00e5\u0002\u00b5\u00a7\u00e7\u00c43 \u00b7\u00ff:-\u0016\u00e65J\\\u00e2 O\u00e5\u0085O+\u00adL\u00af\u00f4\u007f\u009aZ\u0088\u00bdO\u0015I+\u0085\u0080\u0010\u0010\u00a1\u00ec\u00a0\u0084H\u00cd\u000e\u00aao\u00d1E#\u009b\u001a\u00886 \u00abYK|\u009e\u009b\\\u001bz\\\u0097\u00fb\u008b\u00c3\u00bd[\u00d3\u0000\u0099l}\u00b9b\u0096B<J\u001bK\u00e489\u0010\u00ef\u001d\u00b9\u00c5yH*\u00c6\u00d3\fdH\u00ce\t\u0005.8\u00f7\u008e\u00c6K\u0018aUi\u000e\u00e7\u00e12\u00af2\u00bd\u00af[\u009bC.\u00e5\u001b4\u00c6\u009f\u0093^\u00e1e\u00f5\u00b9\u009d\u0090\u00ec\u009d\u000f\u009d\b\u00ec\u0097\u00dd~\u0010\u00da\u00adC\u00b8\u00b1\u00c2L\u00ba\u0005\u00ad\u00cd#\u0011\u0010#3N\u00a9zD>\u00de\u00a4\u000f\fo\u0014\u0083\u00f8\u0087\u0010\u00e4\u00e1f\u008d\u0014\u0096r\u00ect\u00f4h\u00d8\u00b2\u001e\u00efZ".length();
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
                    var9_3[var7_4++] = EntityTypeListSetting.calcString_596(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00e4\u00a9x\u00bb\u00d1\u00c9\u0082\u00ac\u0013\u00c0\u001d\u00eef\u00fd\u00afc\u0015\u00fce_\u00b7KG%\u00e1y'V\u00de\u00cc\u00e2\u0095\u0010\u00d7\u00ed)7\u00c1e\u00d6\u009bH\u0090X\u001f~c!\u0096";
                    var8_6 = "\u00e4\u00a9x\u00bb\u00d1\u00c9\u0082\u00ac\u0013\u00c0\u001d\u00eef\u00fd\u00afc\u0015\u00fce_\u00b7KG%\u00e1y'V\u00de\u00cc\u00e2\u0095\u0010\u00d7\u00ed)7\u00c1e\u00d6\u009bH\u0090X\u001f~c!\u0096".length();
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
                    var9_3[var7_4++] = EntityTypeListSetting.calcString_596(var10_9).intern();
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
        EntityTypeListSetting.listOfString = var9_3;
        EntityTypeListSetting.listOfString_1 = new String[10];
        EntityTypeListSetting.listOfString[0] = "Abm~6\u0091\u009a\u00f5\u00f1<\u009c7zv\u00c5\u00a3";
        EntityTypeListSetting.listOfString[6] = "\u00dd7`Z\u00ead#\u00cf";
        EntityTypeListSetting.listOfString[7] = "\u00d49\u00f2\u00ae\u00e3PN\u0083";
        EntityTypeListSetting.listOfString_2[3] = "java/lang/Void";
        EntityTypeListSetting.listOfString_2[5] = "java/lang/Integer";
        EntityTypeListSetting.listOfString_2[12] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_307(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_596(byte[] byArray) {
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

    private static String calcString_597(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6891;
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
            EntityTypeListSetting.listOfString_1[n2] = EntityTypeListSetting.calcString_596(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_798(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeListSetting.calcString_597(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_898(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_798(long l, long l2) {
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
            case 0 -> 47;
            case 1 -> 57;
            case 2 -> 63;
            case 3 -> 54;
            case 4 -> 60;
            case 5 -> 3;
            case 6 -> 31;
            case 7 -> 24;
            case 8 -> 56;
            case 9 -> 17;
            case 10 -> 40;
            case 11 -> 25;
            case 12 -> 36;
            case 13 -> 30;
            case 14 -> 41;
            case 15 -> 32;
            case 16 -> 15;
            case 17 -> 46;
            case 18 -> 44;
            case 19 -> 43;
            case 20 -> 38;
            case 21 -> 45;
            case 22 -> 62;
            case 23 -> 8;
            case 24 -> 42;
            case 25 -> 16;
            case 26 -> 49;
            case 27 -> 52;
            case 28 -> 55;
            case 29 -> 28;
            case 30 -> 18;
            case 31 -> 4;
            case 32 -> 11;
            case 33 -> 34;
            case 34 -> 48;
            case 35 -> 35;
            case 36 -> 51;
            case 37 -> 33;
            case 38 -> 19;
            case 39 -> 58;
            case 40 -> 29;
            case 41 -> 2;
            case 42 -> 53;
            case 43 -> 26;
            case 44 -> 14;
            case 45 -> 59;
            case 46 -> 37;
            case 47 -> 9;
            case 48 -> 27;
            case 49 -> 39;
            case 50 -> 22;
            case 51 -> 12;
            case 52 -> 23;
            case 53 -> 1;
            case 54 -> 5;
            case 55 -> 6;
            case 56 -> 50;
            case 57 -> 7;
            case 58 -> 20;
            case 59 -> 13;
            case 60 -> 0;
            case 61 -> 10;
            case 62 -> 21;
            default -> 61;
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
        EntityTypeListSetting.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_669() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u0014\"\u0010#\u0012i\u0018*\u0011h[a\u0004\"\u0013#?u\u0018#2o\u001fc\u00149";
        objectArray[1] = "8{.qx93t?>\u0005! s6w";
        objectArray[2] = "\u00108\u0018=\">\u001b7\trB'\u0017;\u000b.";
        objectArray[3] = Void.TYPE;
        EntityTypeListSetting.listOfString_2[3] = "java/lang/Void";
        objectArray[4] = "X!Az]tS.P5:vF%P~\u0001";
        objectArray[5] = Integer.TYPE;
        EntityTypeListSetting.listOfString_2[5] = "java/lang/Integer";
        objectArray[6] = ":+\u0019?h%&1\u001bcr162Prv907\n?{ <w\u000bes<&w7\u007fj%!\u001b\u000bxv40+";
        objectArray[7] = "\u0018:\u0001w\u001f\u0001\u0004 \u0003+\u0005\u0015\u0014#H:\u0001\u001d\u0012&\u0012w\u0004\u0019\u0007$H\u0238";
        objectArray[8] = "<\u0017C^%F<\u0017T\u0002)I&\\T\u001c)\\!-\u0006Bq\u0016";
        objectArray[9] = "`3\r\u0012%>l;\fYl6p3\u000e\u0012\b\"l2%P'<f2\u0014";
        objectArray[10] = "3{e\u001e)J/agB3^?b,S4M9'a_6R=gf\u001e:M;|oU5KrZvB2Q;Jc@/J.l";
        objectArray[11] = "P\u0007o^mRN\u000fu\u0011\u000bFI\u000eT^3";
        objectArray[12] = Boolean.TYPE;
        EntityTypeListSetting.listOfString_2[12] = "java/lang/Boolean";
        objectArray[13] = "\u001f~IJl\u0014\u0003dK\u0016v\u0000\u0013g\u0000\u0007r\b\u0015bZJw\f\u0000`\u0000\u0314";
        objectArray[14] = "\u000bT>\u0002\fN\u000bT)^\u0000A\u0011\u001f)@\u0000T\u0016n{\u0019P";
        objectArray[15] = "F2?1\u001bzM=.~ztF6*$";
        objectArray[16] = "/<\u0004xQ03&\u0006$K$#%M5O,% \u0017xB5)`\u00103W1) \u0004x`*,!\u0011\u0005F14'\r1";
        objectArray[17] = "\u0001NoE\"\u0006\u001dTm\u00198\u0012\rW&\b<\u001a\u000bR|E1\u0003\u0007\u0012{\u000e$\u0007\u0007RoE\u0015\u001d\u001aU|\u0012\u0004\n\u001eYD\u0002#\u0007=Y|\u001f9\u001d\t";
        objectArray[18] = "\u0001<\u0007C\u0015bt\u001c\fL\u0004-\t\u0004\u001fK\rda";
        objectArray[19] = "W_e*`\u0010W\u0019>$\u001a\u0019\u0005\\C=V\u001b\u0006Iy#fv\u0001O}&#\u001f\u0004\u001e8+\u001a\u001f\u0007Ye~s\u001aV\u001chGs\u0019\u0011A=.vHTL\u0004";
        objectArray[20] = "\rwLs'\u0012V-\nf\\Q_)\rq\u001bA6v\u0002xfAJ&Kp'/\rwLs'\u0012V-\nf\\";
        objectArray[21] = "\u001a'|w-JZos=Q\u0146&jil<\u000e@j/72";
        objectArray[22] = "\u0003@V\u0015\u0006!C\bY_z\u0275?\u000f^\f\u0010{\u000eBM\u0011\u000b\u001f\u000fN\fQ\u001ceMH\rRz";
        objectArray[23] = "*\u0001\n\"*A|I\u0003~S\r\u0016OP,.GfI\u001d+S_+]\u0010&#YfZm";
        objectArray[24] = "h\u0016^[\feoG\u001fFooo\u000b<R\u000b}o--qo;p\u0013XU\u0013k9\u001b\u0019;";
        objectArray[25] = "{F(Y;[;\u000e'\u0013G\u010bG\t @-\u0001vD3]6e|F&\u0019)\u0019,\u000f.XG";
        objectArray[26] = "t\u0004)\r\u00158tBr\u0003o5/\u0016!\u001aod!\u001b4\u0007V87\u0014&`";
        objectArray[27] = "\u000b8kp]tPb-e&(V~\tvB4]\u0002lmBs^~<$J20";
        objectArray[28] = "\u001e0/oQ2\u00140v\u0004\\c\u0011Ro9Yr\u001b\"it^\u000fC+{5TrB(-955\u00172mc\fi\u0001=\u007f\u0004";
        objectArray[29] = "\u000bmfoqXF7oj\u0011\u04c6:d`6qW_c1wl";
        objectArray[30] = "}Hq\u001eT@{\u0019aJj\u0014B\u000e.B\u0017^2\bcEjF\u007f\u001cnH\u001a@2\u001b\u0013";
        objectArray[31] = "\\\u007f)No\r\u001c7&\u0004\u0013\u0208`< SvS\fqzZs";
        objectArray[32] = "\u0011:\u0000} \u000fQr\u000f7\\]@3\u0007}=XI)\u0018j\u0011U@-\u0007a 1\u00131\u00006=L\u00122V:\\\fO+\u0000cmA\\6\u001b\u0007";
        objectArray[33] = "f)v\u0002j\u001b|=4A\u0015\u0014a%\u0002Xx\u001ea?3pt\u0000t=&MS\u0012i4O\u0001w\u0018f=~Ld\u0005}Y1\u0001y\u0006j)7L~{";
        objectArray[34] = "\th]yjT\u0003h\u0004\u0012g\u0005\u0006R\u0019uv\u0004\u0010v\u0012\u0012pT\u0006w\u0005bv\u0019\u0001\nZmv\u0000Z1\u000fqt\nj0\trr\u000eSl\u001f}`i";
        objectArray[35] = "25$\u0014ZSr}+^&\u0016c=/\u0007B\f|*\u0003\nK\bc!2n\u001b\u000fm-*_V\u001cp6NP_\u0007?&3Q\\Q3G";
        objectArray[36] = "%c\tE,\u0016$`_IM\u0004vf*\u000f\f\rg\u001aX\u0006)Quf\bO!\u0010\u001b";
        objectArray[37] = "fI}.Y9+\u0013t+9\u051aWT''D3'Rj 9";
        objectArray[38] = "6/U\u001a7\u0004</\fq<T)M\u0015L?D3=\u0013\u000189k4\u0001@2Dj7WLS";
        objectArray[39] = "i?r^\tb2e4Kr#5E#A)#(d(^rd at_\u000e4ii51\fb>x(A\n/9\u0005";
        objectArray[40] = "~w\u0013\\ 1twJ7$ef\u0015S\n(q{eUG/\f-i\u001d\t\"voo\u001c\nD";
        objectArray[41] = "\u0011\u0002\u000b\u000bk2QJ\u0004A\u0017c@\f,\u0015zi@\u0016\u001d8kpW\u0011\u000b\fkaVp\\\u0013tfIA\u0011\u0000i}-\u001b\u0018\u0018-~FKX\u001et\f";
        objectArray[42] = "xm\u0001%]:8%\u000eo!hDvZ!Ek{c\u000e=D\u0004-.\u0015;N;8z\t:!";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "\u0019We>\b(\u0019\u0011>0r6[T\u0004:\u001d7G\u0011m?LrJ(m<\u000b/\u001fAhmN\"&Ak*\u0013wOD:o\u001eN";
    }

    private static Class calcClass_592(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeListSetting.calcInt_798(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeListSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1776(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1777(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1778(long l, long l2) {
        int n = EntityTypeListSetting.calcInt_798(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting.calcClass_592(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting.calcClass_592(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting.calcField_1776(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting.calcField_1777(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting.calcClass_592(1062814053428797L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1776(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1777(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1778(long l, long l2) {
        int n = EntityTypeListSetting.calcInt_798(l, l2);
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
                clazz3 = EntityTypeListSetting.calcClass_592(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting.calcClass_592(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting.calcMethod_1776(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting.calcClass_592(1062814053428797L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting.calcMethod_1777(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting.calcClass_592(1062814053428797L, 0L);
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

    private static MethodHandle calcMethodHandle_592(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'l' || c == '\u00ee' || c == 'F' || c == 'o') {
                field = EntityTypeListSetting.calcField_1778(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ee' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'F' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting.calcMethod_1778(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'e' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_799(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeListSetting.calcMethodHandle_592(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_899(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting.class, "calcObject_798", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeListSetting.class, "calcObject_799", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

