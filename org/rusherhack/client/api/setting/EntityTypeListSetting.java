/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting$1;
import org.rusherhack.client.api.setting.EntityTypeListSetting$2;
import org.rusherhack.client.api.setting.EntityTypeListSetting$3;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public class EntityTypeListSetting
extends ListSetting<EntityType<?>> {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public EntityTypeListSetting(String string, String string2, EntityType<?> ... class_1299Array) {
        EntityType<?>[] class_1299Array2 = class_1299Array3;
        EntityType<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
        super(string, string2, new HashSet(List.of(class_1299Array3)));
    }

    @Override
    public Collection<EntityType<?>> getPossibleElements() {
        long l = longValue ^ 0x7F8A43D2FC42L;
        return EntityTypeRegistry.ENTITY_TYPES.values();
    }

    @Override
    public String[] getElementAttributes(EntityType<?> class_12992) {
        long l = longValue ^ 0x1914A593AA16L;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        if (class_12994 == null) {
            String[] stringArray = new String[3 & 5];
            long cfr_ignored_0 = 0x745669E86210EFD7L ^ l;
            stringArray[2 & 5] = "Entity Type";
            return stringArray;
        }
        String[] stringArray = new String[1];
        EntityType<?> class_12995 = class_12994;
        EntityType<?> class_12996 = class_12992;
        stringArray[3 >> 2] = ((EntityTypeListSetting)class_12996).getElementDisplayName(class_12995);
        return stringArray;
    }

    @Override
    public String getElementDisplayName(EntityType<?> class_12992) {
        long l = longValue ^ 0x3ED4F6734440L;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        EntityType<?> class_12995 = class_12994;
        return Component.method_43471((String)class_12995.method_5882()).getString();
    }

    public EntityTypeListSetting(String string, EntityType<?> ... class_1299Array) {
        EntityType<?>[] class_1299Array2 = class_1299Array3;
        EntityType<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
        super(string, "", new HashSet(List.of(class_1299Array3)));
    }

    @Override
    public JsonElement serializeElement(EntityType<?> class_12992) {
        long l = longValue ^ 0x542FE026AA67L;
        EntityType<?> class_12993 = class_12994;
        EntityType<?> class_12994 = class_12992;
        class_12992 = class_12993;
        EntityType<?> class_12995 = class_12994;
        return new JsonPrimitive(EntityTypeRegistry.getID(class_12995));
    }

    @Override
    public EntityType<?> parseElement(String object) {
        long l = longValue ^ 0x7EF96CF4C183L;
        String string = ColorSetting.getString();
        EntityTypeListSetting entityTypeListSetting = class_1299Array;
        EntityType<?>[] class_1299Array = object;
        object = entityTypeListSetting;
        EntityType<?>[] class_1299Array2 = class_1299Array;
        EntityType<?>[] class_1299Array3 = class_1299Array = EntityTypeRegistry.getEntityTypes((String)class_1299Array2);
        if (string != null) {
            if (class_1299Array3.length == 0) {
                return null;
            }
            class_1299Array3 = class_1299Array;
        }
        return class_1299Array3[2 & 5];
    }

    @Override
    public EntityType<?> deserializeElement(JsonElement jsonElement) {
        EntityTypeListSetting entityTypeListSetting;
        block4: {
            block3: {
                JsonElement jsonElement2;
                block2: {
                    long l = longValue ^ 0x787139839A19L;
                    String string = ColorSetting.getString();
                    entityTypeListSetting = this;
                    jsonElement2 = jsonElement;
                    if (string == null) break block2;
                    if (!(jsonElement2 instanceof JsonPrimitive)) break block3;
                    jsonElement2 = jsonElement;
                }
                if ((this = (JsonPrimitive)jsonElement2).isString()) break block4;
            }
            return null;
        }
        String string = this.getAsString();
        EntityTypeListSetting entityTypeListSetting2 = entityTypeListSetting;
        return entityTypeListSetting2.parseElement(string);
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x620CCE49B320L;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long cfr_ignored_0 = 0x2E8BFE2C7C827093L ^ l;
        long cfr_ignored_1 = 0x41BDF766D480BA27L ^ l;
        iFeature = new EntityTypeListSetting$2((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "remove", "Removes an entity type from the list");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x46C2CCF92E82D256L ^ l;
        stringArray[3 ^ 3] = "rm";
        long cfr_ignored_3 = 0x60EDEA6E696D0C7DL ^ l;
        stringArray[4 ^ 5] = "delete";
        long cfr_ignored_4 = 0x3E2B4EB69B5CA30DL ^ l;
        stringArray[2] = "del";
        ((AbstractCommand)iFeature).addAliases(stringArray);
        return iFeature;
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x52B6DDF2114EL;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long cfr_ignored_0 = 0x1453EE03FF38C7F4L ^ l;
        long cfr_ignored_1 = 0x7363F42326836A11L ^ l;
        return new EntityTypeListSetting$3((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "list", "List the entity types in the list");
    }

    public EntityTypeListSetting(String string, String string2, boolean bl, EntityType<?> ... class_1299Array) {
        EntityType<?>[] class_1299Array2 = class_1299Array3;
        EntityType<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
        super(string, string2, bl, new HashSet(List.of(class_1299Array3)));
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        long l = longValue ^ 0x5B64D4C8C2A2L;
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        long cfr_ignored_0 = 0x73599762D23E55F1L ^ l;
        long cfr_ignored_1 = 0x42D49B0189CC0D80L ^ l;
        return new EntityTypeListSetting$1((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, "add", "Adds an entity type to the list");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                EntityTypeListSetting.longValue = VectorUtil.calcUtil3_2(-5584787008216913159L, 4715938459021837669L, MethodHandles.lookup().lookupClass()).calcLong_10(139796958470010L);
                EntityTypeListSetting.listOfObject = new Object[40];
                EntityTypeListSetting.listOfString_2 = new String[40];
                EntityTypeListSetting.doVoid_114();
                EntityTypeListSetting.map = new HashMap<K, V>(13);
                var0 = EntityTypeListSetting.longValue ^ 61484033386921L;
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
                var6_5 = "\u009e\u008cS\u00d4\u00af6V\u00a6\u00d6q\u0005\u00ed\u00d7<-^\u0085\u00ec\u00ae]\u0095I\t\u00a5@'J\u0002+3\u0092\u00d6\u0006\u00e6(\u00d5\u008a\u00eam\u0097a'$\u00a7\u00ec\u00d2\u000f\u00b9x\u0018\u0085\u0090q8c\u0081\u00b3\u009aj9\u00ec\u0012\u00f4\u0019\u00e3\u00b7JP*yt\u007fhW\u00cc\u001a\u0083\u00ee(\\\u00a00\u00c9\u008f\u0098X\u00c9\u00c0\u00cc\u0010\u00a7d\u00a6x\u00d6w\u00a2\"\u0005\u00d4k{G\u00ea\u00b5x \u00dc]\u00b0FZ\u00dc\u00a69'M\u00bbYI[\u0087\u00fbix\u00b0\\F\u00c9|\u001c\u00baz\u00d16\u00aa(\u00f6\u0098\u00108\u00a6\u001bf\u00fb7\u00ba\u008b\r\u0087\u00bc\u00de\u0094\u00ca0~\u0010+\u0000\u007f%@ko\u00eb+(j\u00a8\u00b76\u00de\u00ae\u0010l\u00e1V\u00acn\t\u00ae\u00a6\u00f0|5\u00a0m\u009c\u00f0\f\u0010\u00f6\u00b0\\\u00dbQ^\u00c5\u0089\u00e1\u00d1\u00b7\u00c5!\u0097\u00aa\u007f";
                var8_6 = "\u009e\u008cS\u00d4\u00af6V\u00a6\u00d6q\u0005\u00ed\u00d7<-^\u0085\u00ec\u00ae]\u0095I\t\u00a5@'J\u0002+3\u0092\u00d6\u0006\u00e6(\u00d5\u008a\u00eam\u0097a'$\u00a7\u00ec\u00d2\u000f\u00b9x\u0018\u0085\u0090q8c\u0081\u00b3\u009aj9\u00ec\u0012\u00f4\u0019\u00e3\u00b7JP*yt\u007fhW\u00cc\u001a\u0083\u00ee(\\\u00a00\u00c9\u008f\u0098X\u00c9\u00c0\u00cc\u0010\u00a7d\u00a6x\u00d6w\u00a2\"\u0005\u00d4k{G\u00ea\u00b5x \u00dc]\u00b0FZ\u00dc\u00a69'M\u00bbYI[\u0087\u00fbix\u00b0\\F\u00c9|\u001c\u00baz\u00d16\u00aa(\u00f6\u0098\u00108\u00a6\u001bf\u00fb7\u00ba\u008b\r\u0087\u00bc\u00de\u0094\u00ca0~\u0010+\u0000\u007f%@ko\u00eb+(j\u00a8\u00b76\u00de\u00ae\u0010l\u00e1V\u00acn\t\u00ae\u00a6\u00f0|5\u00a0m\u009c\u00f0\f\u0010\u00f6\u00b0\\\u00dbQ^\u00c5\u0089\u00e1\u00d1\u00b7\u00c5!\u0097\u00aa\u007f".length();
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
                    var9_3[var7_4++] = EntityTypeListSetting.calcString_63(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00fc.\u0015\u00a5\u00dd\u001f\u0089\u00b9\u0082 \u00e2\u001c\u00bf\u0001\u0084syF\u0080\u00a0\u000e\u00f5\u0014~#h\u0099\u00d8\u0014e\u00bd\u00b0\u00ea\u00acP?\u00b3y\r\u00af\u00b0\u00de8\u00c7\u00f5\u008e\u00d33%\u0010\u000e\u00fa.\u0005\u0087kb\u00e8\u001e\u00a2\u00c9\u009f\u0092I0?\u00a3\u008c\u00e1\u00fau\u00b8\u00a4L)\u00fe\u0002o#\\\b\u00a1V\u00c1f\u0097\u00b8\u00af*n\u00e0f\u007f\u00a2\u00a0`\u0089F\u00c3Ap0n\u00bd\u0010b'\u00b3\u00ce\u00d3\r\u00a7\u00f5";
                    var8_6 = "\u00fc.\u0015\u00a5\u00dd\u001f\u0089\u00b9\u0082 \u00e2\u001c\u00bf\u0001\u0084syF\u0080\u00a0\u000e\u00f5\u0014~#h\u0099\u00d8\u0014e\u00bd\u00b0\u00ea\u00acP?\u00b3y\r\u00af\u00b0\u00de8\u00c7\u00f5\u008e\u00d33%\u0010\u000e\u00fa.\u0005\u0087kb\u00e8\u001e\u00a2\u00c9\u009f\u0092I0?\u00a3\u008c\u00e1\u00fau\u00b8\u00a4L)\u00fe\u0002o#\\\b\u00a1V\u00c1f\u0097\u00b8\u00af*n\u00e0f\u007f\u00a2\u00a0`\u0089F\u00c3Ap0n\u00bd\u0010b'\u00b3\u00ce\u00d3\r\u00a7\u00f5".length();
                    var5_7 = 64;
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
                    var9_3[var7_4++] = EntityTypeListSetting.calcString_63(var10_9).intern();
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
        EntityTypeListSetting.listOfString[0] = "\u008d\u0081\u00fa\u00b0\u00aa\u00ea\u009c\u008c";
        EntityTypeListSetting.listOfString[2] = ">L%\u00aeP\u009df\u0096";
        EntityTypeListSetting.listOfString[3] = "\u00ba\u0099\u0085\u009bE7y\u008fh\u00f4\u00b8\u0097\u00ea\u00af\u00ca\u00a8";
        EntityTypeListSetting.listOfString_2[15] = "java/lang/Boolean";
        EntityTypeListSetting.listOfString_2[19] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_54(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_63(byte[] byArray) {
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

    private static String calcString_64(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1D70;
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
            EntityTypeListSetting.listOfString_1[n2] = EntityTypeListSetting.calcString_63(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_136(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityTypeListSetting.calcString_64(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_139(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_120(long l, long l2) {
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
            case 0 -> 0;
            case 1 -> 28;
            case 2 -> 13;
            case 3 -> 3;
            case 4 -> 8;
            case 5 -> 29;
            case 6 -> 59;
            case 7 -> 57;
            case 8 -> 44;
            case 9 -> 18;
            case 10 -> 49;
            case 11 -> 35;
            case 12 -> 51;
            case 13 -> 30;
            case 14 -> 48;
            case 15 -> 25;
            case 16 -> 62;
            case 17 -> 37;
            case 18 -> 10;
            case 19 -> 19;
            case 20 -> 11;
            case 21 -> 16;
            case 22 -> 40;
            case 23 -> 42;
            case 24 -> 43;
            case 25 -> 36;
            case 26 -> 54;
            case 27 -> 20;
            case 28 -> 34;
            case 29 -> 26;
            case 30 -> 56;
            case 31 -> 33;
            case 32 -> 27;
            case 33 -> 21;
            case 34 -> 58;
            case 35 -> 24;
            case 36 -> 14;
            case 37 -> 4;
            case 38 -> 38;
            case 39 -> 52;
            case 40 -> 32;
            case 41 -> 5;
            case 42 -> 6;
            case 43 -> 46;
            case 44 -> 53;
            case 45 -> 47;
            case 46 -> 31;
            case 47 -> 45;
            case 48 -> 1;
            case 49 -> 41;
            case 50 -> 61;
            case 51 -> 39;
            case 52 -> 22;
            case 53 -> 55;
            case 54 -> 63;
            case 55 -> 15;
            case 56 -> 2;
            case 57 -> 60;
            case 58 -> 17;
            case 59 -> 12;
            case 60 -> 9;
            case 61 -> 50;
            case 62 -> 7;
            default -> 23;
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

    private static void doVoid_114() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "\u00187\u001c)\u0019D\u0006?\u0006fzP\u0002";
        objectArray[1] = "C^XNiY]VB\u0001\u0004CESKL3EFQ";
        objectArray[2] = "n~$\u001eGQrd&B]EbgmSYMdb7\u001eTTh\"6D\\Hr\"1URMrx1I\u001baox*DLpx|&bPCh\u007f7BL";
        objectArray[3] = "E\u007fqexqE\u007ff9t~_4f'tkXE4y,!";
        objectArray[4] = "\f`@J\u001e)\u0007oQ\u0005c1\u0014hXL";
        objectArray[5] = "7$\u001eg.A\u0001\u0001\u001eg9\u001d\r\u000e\u0004,9\u0003\r\u001b\u0003]k]UQK";
        objectArray[6] = "g\u000e.\u0018\u0001Q{\u0014,D\u001bEk\u0017gU\u001fMm\u0012=\u0018\u0012TaR:S\u0007Pa\u0012.\u00180Kd\u0013;e\u0016P|\u0015'Q";
        objectArray[7] = "[~HsU4GdJ/O Wg\u0001>K(Qb[sF1]\"\\8S5]bHsb/@e[$s8Dic4T5gi[)N/S";
        objectArray[8] = "(R}E*z(Rj\u0019&u2\u0019j\u0007&`5h8^v";
        objectArray[9] = "12}QPr=:|\u001a\u0019z!2~Q}n=3U\u0013Rp73d";
        objectArray[10] = "[X\u0003fOB[X\u0014:CMA\u0013\u0014$CXFbBz\u0017\u001b";
        objectArray[11] = "E\u0016lb[[E\u0016{>WT_]{ WAX,*y\u0000\u0003";
        objectArray[12] = "Vut\u001b\r(JovG\u0017<Zl=V\u0010/\\)pZ\u00120Xiw\u001b\u000f/VdvF\f4W`=v\u00100Tf}Q//VdvF\f4W`@\\\u00116";
        objectArray[13] = "1>ZGPq-$X\u001bJe='\u0013\nNm;\"IGCt7bO\fL`;>\u0013-Pe)\u0001R\rG";
        objectArray[14] = "X\u0006\u001c\u0013h\u001fT\u000e\u001dX!\u0017H\u0006\u001f\u0013E\u0003T\u0007!Of\u001dR\u001d\u0018Kj";
        objectArray[15] = Boolean.TYPE;
        EntityTypeListSetting.listOfString_2[15] = "java/lang/Boolean";
        objectArray[16] = "-7\u001fidHX\u0017\u0014fu\u0007%\u000f\u0007a|NM";
        objectArray[17] = "\u0014\u0001]cl\u0011\b\u001b_?v\u0005\u0018\u0018\u0014.q\u0016\u001e]Y\"s\t\u001a\u001d^c_\u0006\b\u0007H,}\u00108\u001cW \u007f\n\u001f";
        objectArray[18] = ";Ou|\u001btNo~s\n;3wmt\u0003r[";
        objectArray[19] = Void.TYPE;
        EntityTypeListSetting.listOfString_2[19] = "java/lang/Void";
        objectArray[20] = "]$!dKLV+0+*B] 4q";
        objectArray[21] = "-\u007fzw\tnrf9qldys\u0006{\u0010jh~\u0017l\u0014fo\u000fqb\u0005olw-,\u00131\u00143w,\u0002n\u007fs2!\u0013\u000b";
        objectArray[22] = "0\"\u0003\u0018PLjtZ\u0011(\t`3\u0000\u0018L\u0013\u007f$,\u0015E\u0017`/\u001dq\u0012\u00173#^\u0017\u0015\u0013f)aOC\u000bj%\u0002\u0018H\u000e6I";
        objectArray[23] = "M\u001d\u000b\u0017\u007f!IWNe|,D[Y\u001e\u0002|JWQ\u0015k*NJKe";
        objectArray[24] = "\u001e?!*(J\u001b9aqZ\u02e1\"}b|>\u000bZ!,j`s";
        objectArray[25] = "]\u0001tpT\u0016\u0002\u00187v1>\"-\u0004F`$8 \u001dWjs\tJzhL\u0017\r\u0000?";
        objectArray[26] = "\u001d@uI\u0005\u0000G\u0016,@}QMWZD\u0010[MMki\u0001BZJ}]\u0001S[+-ECT\u001fM*A\u0016^ @eQ\u0016@\u0010\u0011/\u001d\u0018>";
        objectArray[27] = "/!\b5zc'5\u001e#F6)686'6>7\nR--41\u000fb|gx?q>/'#(\u000bcw>7Z";
        objectArray[28] = "\u000fXO5\u0007)\b\\\u001a?8*XA\u00118T\u0018\b\rAe8uJT\u0015'@)\u0004BK_";
        objectArray[29] = ";:3%\u0003\u0010k<}rs\u001eq\u001c04\u0012\u0019eG%!\n\u0010h{7/\u0015\u0007\n";
        objectArray[30] = "q<Md):+j\u0014mQoLjIj7=,i\u0011=.\u0004q1Hkhdri\u001frQ";
        objectArray[31] = "j\u0013c&\u001b\t0\u0017c1`\u00008PG=\u001a\u000e3C\u001c{\u001f\u00061Td'Q\u0010o,";
        objectArray[32] = "r\u0012.'7j(Dw.O8\"\u0002!4.=+\u0018>#\u00020\"\u001c!(3Tq\u00125)#7&\u00190uOn*G&q)i.\u0012,N";
        objectArray[33] = "55`e\u001dSe3.2mSi4Vu6@~)yam\u0006{!{v\u0015Z57%\u000e";
        objectArray[34] = ":\u0000\u0001\u0013<~m\u0004Z\bMo\nAA\u0018);r\u001d\u000f\u000ewC0\u0004W\u00155;lJAKM";
        objectArray[35] = "!m\u0005\fe\u001b{;\\\u0005\u001dJqz*\u0001p@q`\u001b)|^db\u000e\u0014[Lykg_x\u001bv9\u0001X|N|\u0006]\u001atAd~\u0001Tb\u001f\u001c";
        objectArray[36] = "g+d)tM=,}w\u001dPVpi y\u0004.,'6'|l5\u007f-e\u00040{is\u001d";
        objectArray[37] = "\u0007F/4\u001ac]\u0010v=b%SW60/9WH ;\u001e]\u0000R$9\u001a%\\\u001c2gbg_\u0013'b\u0004`[F-]";
        objectArray[38] = "2G\\\u000e\u0016Em^\u001f\bsOfK,(s\u001an\t\u0007[\u0015\u001dj\\\rdI_bS\u0015\u001c\u0015\u0011t\rm";
        Object[] objectArray2 = objectArray;
        objectArray[39] = "B\u007fWcQ\b\u001a0F~-\u0017\u0010}[iA%A:\u00071\u0014rG~RjU\n\u001b0D4-MB~\\uK\u0017F~K\u000e";
    }

    private static Class calcClass_114(long l, long l2) {
        Class<?> clazz = null;
        int n = EntityTypeListSetting.calcInt_120(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            EntityTypeListSetting.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_342(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_343(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_344(long l, long l2) {
        int n = EntityTypeListSetting.calcInt_120(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting.calcClass_114(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting.calcClass_114(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting.calcField_342(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting.calcField_343(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting.calcClass_114(1432277884633405L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_342(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_343(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_344(long l, long l2) {
        int n = EntityTypeListSetting.calcInt_120(l, l2);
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
                clazz3 = EntityTypeListSetting.calcClass_114(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting.calcClass_114(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting.calcMethod_342(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting.calcClass_114(1432277884633405L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting.calcMethod_343(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting.calcClass_114(1432277884633405L, 0L);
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

    private static MethodHandle calcMethodHandle_114(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00d0' || c == '\u00d8' || c == '\u00e1' || c == '\u00c1') {
                field = EntityTypeListSetting.calcField_344(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d0' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00d8' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e1' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting.calcMethod_344(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_137(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityTypeListSetting.calcMethodHandle_114(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_140(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting.class, "calcObject_136", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityTypeListSetting.class, "calcObject_137", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

