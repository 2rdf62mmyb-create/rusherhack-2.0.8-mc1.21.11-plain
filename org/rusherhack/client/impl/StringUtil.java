/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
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
import java.util.Iterator;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.FileData;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.NameFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.client.impl.BigIntegerUtil;
import org.rusherhack.client.impl.JsonObjectUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class StringUtil {
    private final HashSet<JsonObjectUtil> hashSet;
    private final HashSet<JsonObjectUtil> hashSet_1;
    private static final File CONST_2422;
    private final HashSet<JsonObjectUtil> hashSet_2;
    public static final boolean CONST_2424;
    private final HashMap<IPlugin, JsonObjectUtil> hashMap;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static JsonObjectUtil calcJsonObjectUtil(JsonObject object) {
        block14: {
            JsonObject jsonObject;
            long l = longValue ^ 0x21509E70C00EL;
            int n = JsonObjectUtil.getInt_80();
            JsonObject jsonObject2 = jsonObject = object;
            long cfr_ignored_0 = 0x735E03BF599EA7BCL ^ l;
            object = jsonObject2.getAsJsonPrimitive("Plugin-Class").getAsString();
            object = new JsonObjectUtil((String)object);
            long cfr_ignored_1 = 0x74FA320F5FD48DE2L ^ l;
            boolean bl = jsonObject2.has("Name");
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_2 = 0x6BD3F8A245F40DE6L ^ l;
                    ((JsonObjectUtil)object).setString_4(jsonObject.getAsJsonPrimitive("Name").getAsString());
                }
                long cfr_ignored_3 = 0x277D092C4E6647B5L ^ l;
                bl = jsonObject.has("Version");
            }
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_4 = 0x35FDB50FAF7A66CFL ^ l;
                    ((JsonObjectUtil)object).setString_2(jsonObject.getAsJsonPrimitive("Version").getAsString());
                }
                long cfr_ignored_5 = 0x79C6ACADD209E172L ^ l;
                bl = jsonObject.has("Description");
            }
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_6 = 0x4DF60F7441DE1331L ^ l;
                    ((JsonObjectUtil)object).setString_3(jsonObject.getAsJsonPrimitive("Description").getAsString());
                }
                long cfr_ignored_7 = 0x4F58EA364674D969L ^ l;
                bl = jsonObject.has("URL");
            }
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_8 = 0x30C8EC15C036BB2BL ^ l;
                    ((JsonObjectUtil)object).setString(jsonObject.getAsJsonPrimitive("URL").getAsString());
                }
                long cfr_ignored_9 = 0x7864582C10232B6DL ^ l;
                bl = jsonObject.has("Authors");
            }
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_10 = 0x73782E5B0FEA59CCL ^ l;
                    ((JsonObjectUtil)object).setStringArray_17((String[])JsonConfiguration.GSON.fromJson((JsonElement)jsonObject.getAsJsonArray("Authors"), String[].class));
                }
                long cfr_ignored_11 = 0x7C959E352B1D8E93L ^ l;
                bl = jsonObject.has("Minecraft-Versions");
            }
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_12 = 0x497BF67DE6726297L ^ l;
                    ((JsonObjectUtil)object).setStringArray_16((String[])JsonConfiguration.GSON.fromJson((JsonElement)jsonObject.getAsJsonArray("Minecraft-Versions"), String[].class));
                }
                long cfr_ignored_13 = 0x24CA3C1EDA5FD8ADL ^ l;
                bl = jsonObject.has("Mixin-Configs");
            }
            if (n != 0) {
                if (bl) {
                    long cfr_ignored_14 = 0xC6355EFC648E35L ^ l;
                    ((JsonObjectUtil)object).setStringArray_15((String[])JsonConfiguration.GSON.fromJson((JsonElement)jsonObject.getAsJsonArray("Mixin-Configs"), String[].class));
                }
                long cfr_ignored_15 = 0x7C0350C8C7D986E6L ^ l;
                bl = jsonObject.has("Access-Wideners");
            }
            if (!bl) break block14;
            long cfr_ignored_16 = 0x4B0BAB8202FD737CL ^ l;
            ((JsonObjectUtil)object).setStringArray_18((String[])JsonConfiguration.GSON.fromJson((JsonElement)jsonObject.getAsJsonArray("Access-Wideners"), String[].class));
        }
        return object;
    }

    public Collection<JsonObjectUtil> getCollection() {
        long l = longValue ^ 0x464DC6F0D4EBL;
        return this.hashSet;
    }

    public Collection<JsonObjectUtil> getCollection_2() {
        long l = longValue ^ 0x47555096297L;
        return this.hashSet_2;
    }

    private /* synthetic */ void lambda$load$0(HashMap hashMap, FileData object, ClassLoader object2) {
        long l = longValue ^ 0xF555BE0A924L;
        StringUtil stringUtil = object3;
        Object object3 = object;
        object = stringUtil;
        object3 = ((FileData)object3).getJsonObjectUtil();
        ((StringUtil)object).hashSet.add((JsonObjectUtil)object3);
        ((StringUtil)object).hashSet_2.add((JsonObjectUtil)object3);
        try {
            String string = ((JsonObjectUtil)object3).getString_3();
            object2 = (IPlugin)((ClassLoader)object2).loadClass(NameFix.fix(BigIntegerUtil.calcString_158(string))).getDeclaredConstructor(new Class[3 >> 2]).newInstance(new Object[3 & 4]);
            hashMap.put(object2, object3);
            return;
        }
        catch (Exception exception) {
            ((StringUtil)object).hashSet_1.add((JsonObjectUtil)object3);
            long cfr_ignored_0 = 0x4F9770041756EF71L ^ l;
            Object[] objectArray = new Object[2];
            objectArray[3 ^ 3] = ((JsonObjectUtil)object3).getString();
            objectArray[3 & 5] = exception;
            JsonConfigurationUtil.CONST_4230.error("Error starting core plugin: {0}", objectArray);
            return;
        }
    }

    public Collection<JsonObjectUtil> getCollection_3() {
        long l = longValue ^ 0x76F741CFCA4L;
        return this.hashSet_1;
    }

    private /* synthetic */ void lambda$load$1(IPlugin iPlugin, JsonObjectUtil object) {
        Object object2;
        long l = longValue ^ 0x21D14F8F663L;
        StringUtil stringUtil = object3;
        Object object3 = object;
        object = stringUtil;
        String string = ((JsonObjectUtil)object3).getString();
        String string2 = ((JsonObjectUtil)object3).getString_2();
        if (((JsonObjectUtil)object3).getStringArray_16() == null) {
            object2 = "";
        } else {
            long cfr_ignored_0 = 0x3854FC2AEA49D4CCL ^ l;
            long cfr_ignored_1 = 0x12B9EE31767CF0A4L ^ l;
            object2 = " by " + String.join((CharSequence)", ", ((JsonObjectUtil)object3).getStringArray_16());
        }
        String string3 = object2;
        String string4 = string2;
        String string5 = string;
        long cfr_ignored_2 = 0x4B3E7D9699CE4A47L ^ l;
        JsonConfigurationUtil.CONST_4230.info("Loading plugin " + string5 + " " + string4 + string3);
        try {
            iPlugin.onLoad();
            ((StringUtil)object).hashMap.put(iPlugin, (JsonObjectUtil)object3);
            return;
        }
        catch (Throwable throwable) {
            ((StringUtil)object).hashSet_1.add((JsonObjectUtil)object3);
            long cfr_ignored_3 = 0x408846C4E83E9021L ^ l;
            Object[] objectArray = new Object[3];
            objectArray[2 & 5] = ((JsonObjectUtil)object3).getString();
            objectArray[3 >> 1] = ((JsonObjectUtil)object3).getString_2();
            objectArray[2] = throwable;
            JsonConfigurationUtil.CONST_4230.error("Failed to load plugin {0} {1}", objectArray);
            return;
        }
    }

    public HashMap<IPlugin, JsonObjectUtil> getHashMap() {
        long l = longValue ^ 0x283F6842248L;
        return this.hashMap;
    }

    private boolean calcBool_86(File object) {
        long l = longValue ^ 0x17E73874F743L;
        StringUtil stringUtil = object2;
        Object object2 = object;
        object = stringUtil;
        long cfr_ignored_0 = 0x2A26FD05CA378DAAL ^ l;
        return ((File)object2).getName().endsWith(".jar");
    }

    @Subscribe
    public void setEventRusherHackUnload(EventRusherHack$Unload object) {
        block2: {
            long l = longValue ^ 0x2F53082D7611L;
            int n = JsonObjectUtil.getInt_81();
            StringUtil stringUtil = iterator;
            Iterator<IPlugin> iterator = object;
            object = stringUtil;
            Iterator<IPlugin> iterator2 = iterator = ((StringUtil)object).hashMap.keySet().iterator();
            while (iterator2.hasNext()) {
                iterator.next().onUnload();
                if (n == 0) {
                    iterator2 = iterator;
                    continue;
                }
                break block2;
            }
            Object object2 = object;
            ((StringUtil)object2).hashMap.clear();
            ((StringUtil)object2).hashSet.clear();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JsonObjectUtil calcJsonObjectUtil_1(File object) {
        JsonObjectUtil jsonObjectUtil;
        ZipFile zipFile;
        block5: {
            long l = longValue ^ 0x67B6648BE30BL;
            Object object2 = object;
            zipFile = new ZipFile((File)object2);
            int n = JsonObjectUtil.getInt_80();
            long cfr_ignored_0 = 0x4EEBC79B7DA7ADDL ^ l;
            ZipEntry zipEntry = zipFile.getEntry("rusherhack-plugin.json");
            if (zipEntry == null) {
                long cfr_ignored_1 = 0x4752EF3655DF0252L ^ l;
                throw new Exception("Plugin metadata not found");
            }
            object = zipFile.getInputStream(zipEntry);
            try {
                JsonReader jsonReader = new JsonReader((Reader)new InputStreamReader((InputStream)object));
                JsonObject jsonObject = (JsonObject)JsonConfiguration.GSON.fromJson(jsonReader, JsonObject.class);
                jsonObjectUtil = StringUtil.calcJsonObjectUtil(jsonObject);
                if (n == 0) return jsonObjectUtil;
                if (object == null) break block5;
            }
            catch (Throwable throwable) {
                Throwable throwable2;
                Object object3 = object;
                if (n != 0) {
                    if (object3 == null) {
                        throwable2 = throwable;
                        throw throwable2;
                    }
                    object3 = object;
                }
                ((InputStream)object3).close();
                throwable2 = throwable;
                throw throwable2;
            }
            ((InputStream)object).close();
        }
        zipFile.close();
        return jsonObjectUtil;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                StringUtil.longValue = VectorUtil.calcUtil3_2(-2788768709290949207L, -2886102193629264979L, MethodHandles.lookup().lookupClass()).calcLong_10(142445980280620L);
                var9 = StringUtil.longValue ^ 44043258463553L;
                StringUtil.listOfObject = new Object[132];
                StringUtil.listOfString_2 = new String[132];
                StringUtil.doVoid_668();
                StringUtil.map = new HashMap<K, V>(13);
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
                var7_3 = new String[35];
                var5_4 = 0;
                var4_5 = "6\u0001h\u0015\u00c5\u00ce\u00c3\u00dbu\u0013\u001a($\u0014\u00b9Y0\u00f1%\u00e3\u00b62\u00c4\u00e73Q\u0091\u009d\u001f\u00d5\u009cF\u00eb\u0094\u00deHu\u0093\u00e3\u00c3\u008bA=\u00c8\u0080u~R1=2B\u009cDI\u0098\u0005\u0090\u007f\u0099o(p\u0082\u00c6\u0010C\u008f8\u0098L(A\u0016\u0006\u00ad\u00b1\u00db\u00f5D\u00fa\t \u00fb\u00b3P\u000bR\u00dba\u0019\u00b7\u0012\u00af\u00f8\u00b3\u00b0\u00a5!>V\u0095pD-\u00b3W\u00f9\u00be\u00e1G\br\u00af\u00dd(\u0083\u000fZ\\4\u0017Y?\u00cem\u00d4\u00bf\u00b03\u00d1\u0097@~Dz\u0084x@\u00f4W\u00c8\u0096\u0080\u00db\u00d0\u00c8~\u0004{\u009bmO:\u00a0\u008e0\u0084\u00ebH\u0003\u00fb\u00f0pq\u001eV\u00d4o\u007f\u00abO\u00eb\u00c8\u00ba-\u000fq\u00ab\u0005\u00cd62\u00f1\u009d\u00b5P\u0007\u00d8\u00ce-\u00d8K\u00d4\u0010\u00a9\u00ea\u001c\u00ad\u0086\u000bwY\u0099i\u0010M@\u00d1#\u001em\u00c5\u0018\u001d6\u0007\u00b6bJ1\u00ba0|g7\u00c5P\u00e9x\u00aalj\u009b[4\u00a35\u0080|\u00ebD\u00e4l\u00bc\u00ba\u00a8\u00b2\u008b]\u00fb\u000e\u000fyP\u00d1m\u0084\u008dA}\u00eede\u00a8\u0000\u00c1`\u0086\u00c4\u00ae\u0010x\u00bb\u00053c\u009e\u0097\u00d4V\u0088\u009a^\u008d\u0012\u00f9j \u0089\u0084Y1cE\u00bb\"\u00bfY\u00b1\u00b4\n\u0089\u00bau\u0093\u00a2\u00c5:\u0015|M\u008e=,\u00d4\u0007\u00e7\u00c8\u0006\u0080H\u00a2\u00066\u00ca\u00e6\u00ff(\u00c0Q\u00b5\u001dD\u00cf>\u0011xq\u00ff\u00ccL#\u0018\u00d4\u00b0\u009ax\u0088\u0001\u0090\u00a6\u0005\u0095\u00b6A\u0011\u009d)\u00fe\u00c7\u00b4\u00a1\u00ba\u00dd\u0089p\u00e8\u00a7f\u009b\u00e2hg\u00df\u0086\u00fc<\u00e8\u0018\u007f\u00a3W\u00f8\u0081G\u00cf\u00ef%N'/T\u0018(\u00ae\u00f6\u00efd\u0088\u0094x\u00ce\u00dcN8\u009d\u00c7\u00fa\u0086o*\u0011E\u00ff\u0098\u00b6\u007f\u0097=b\u00b1Aa\t.Ju\f(\u00f4G<\f\u00c1\u0010/\r|\u00ee\r\u00df\u00007\u009d\u00d5\u00c7\u00ba\u00b9T\u00d8\u00a2\u0010\u00c3\u008f\rJS| ?h\u0099\u00a9\u00da\u0099\u009a\u00adC8\u00fb\u00be\u009fgL\u0003'\bk\u00cbo\u00eebo\u0099\u00b9Rk\u00111\u0097\u00b7\u00dd\u00adE\u0006\u00cb\u00ee>vY\u00e0\u0096\u0006\u00bc\u00f6J\u009f'\u00a6\u0099\u00f4\u00cc\u0098ye\u00f2\u0003e\u00f3\u0011\u00ac\u00dd\u0091\u0012\u00a7 \u00c0\u00c8\u0013\u00dd\u009d7x\u00b5\u0010\u00cd\u00a7\u00f6S\u0087\u0016\u0089[\u00e9\u00f5n\u0096<\u00e8O\u0001b5+\u00f9\b\u008b\u00a5(\u00ab[\u00ff\u00e3y\\\u0083\tx\u009d\u001b\u0003\u00c4!fTj\u00bbV\u0086\u0016\u00d1\u0087kHh\u00f5\u00ed\u00e1\u00d9)\u00f3\u00a0\u00b7\u00e3\u00f9$_\u00f5\u000b\u0010[\u00a0\u00ddnQ%\u00e9f4\u00e3\u0012|~\u0012\u00d7&\u0010Q\u00e2p\u00c1\u00e5\u0096oj\u009aeUpp\u00125\u008b8\u00ec\u00f3\u00ca\u00e4?K\u00d7\u00b6\u009fj\u0000\u0011\"\u0003R\u009e\u000e\u00a6\u00bd\u0000\u0088-N \u00bc\u00bbC\u00c3\u00a8\u00cfFp\u00d6\u00a6\u00f54\u00eb\u00bafB\u00ba\u00b7\u00a3\u00b8\u0015\u0000\u007f6\u00dc\u00ba\u0087\u001c\u0001\u0097J8\u0018!\u000f\u009c\u0098Xt\u008a\u00da@\u00c89\u0015\u00d1\u00b3'\u0002+S\u0017\u0087\u00d8#S[\u0010\u001c\u00cdd\u00b9\u00e56\\\u00fb\u00fe;\u0082\u00f5S%\u0098\u001f\u0010\u009f\u00a7\u00ed@e\u00ea-\u0099S-\u009d&\u0098V\u00dd\u0094 \u0094\u00ab\u00a8\"\u00c0e\u00f0\u001b\u00a0\u0086\u00db\f\t\u00fdL\u00fdw3p\u00fa\u00f7n\u0080o\u00bb\u00fe\u00c7{\u00bf\u00d8\u0014\u008c\u0018\u00dcH\u007f\u0085*b\u00cf*\u00df\u00ab\u00cb\u00d7\u00ce7V\u00a5\u00b4v\u00b1\u0089\u00c0\u00e3YO\u0010\u008e\u0082+\u007f\u0000\u0094I,\u00cb\u00bd&\u00b8\u0013\u0097 \u00b6 \u009e\u0001\u001d\u00be\u0004_\u0083i\u00ee\u00da\u00ad\u00baD3r\u00ca\u00e2\u00a9y4\u0014\u00dd\u00b5\u00a6P\u00a2F%\b(\u00a7\b\u0010\u00f0F\u00c2X\u008b\u001cy\u0080\u00a8\u00c4\u00aa\u00d54\u00ae\u00ca\u00bf \u00a6h\u0010\u00aeS\u00a5m\u00bfk\b\u00fc\u001c`\u00eb\u0091\u0097\u001b\u001b\u00ac\u00d9\u008c\u00c4\u00c1S<\u0095\u00b0\u0012\u009f%\u0004\u0084\u0010u\u00de\u00d3\u00b8\u007f.j\u00a0\u00aa\u00f2G\u00d5q>\u00d8`\u0010k\u00f2\u009fM\u00dd@x\u00e0\u0082\u00db\u00b2O\u00a6\u00a7\u0003\u00a40\u00ce\u00c1\u0015\u00c4\nd>\u00ceH\u00d9d?@|\u00a0\u00c6!G \u00da\u0096\u00b8\u0013\u00cc\u00d3\u00c1\u00da\u00d4h\u00f3\u009a'8\u0000S\u00c7\t\u00ec\u00aa\u00be\u00dc&\u0018\u00aeQ\"i\u00f50j=\\\u00e5\u00bcF\u0082\u0000(Oi\u00df\u0099\u00cca\u00e6\u00d9sX\"aG\u00bd#\u00b4q>s\\[\u00de(\u00f3+\u009d\u000b_\u0082\u00cb/H\u00d64\u00ddq\u00c6\u00af\u00bc";
                var6_6 = "6\u0001h\u0015\u00c5\u00ce\u00c3\u00dbu\u0013\u001a($\u0014\u00b9Y0\u00f1%\u00e3\u00b62\u00c4\u00e73Q\u0091\u009d\u001f\u00d5\u009cF\u00eb\u0094\u00deHu\u0093\u00e3\u00c3\u008bA=\u00c8\u0080u~R1=2B\u009cDI\u0098\u0005\u0090\u007f\u0099o(p\u0082\u00c6\u0010C\u008f8\u0098L(A\u0016\u0006\u00ad\u00b1\u00db\u00f5D\u00fa\t \u00fb\u00b3P\u000bR\u00dba\u0019\u00b7\u0012\u00af\u00f8\u00b3\u00b0\u00a5!>V\u0095pD-\u00b3W\u00f9\u00be\u00e1G\br\u00af\u00dd(\u0083\u000fZ\\4\u0017Y?\u00cem\u00d4\u00bf\u00b03\u00d1\u0097@~Dz\u0084x@\u00f4W\u00c8\u0096\u0080\u00db\u00d0\u00c8~\u0004{\u009bmO:\u00a0\u008e0\u0084\u00ebH\u0003\u00fb\u00f0pq\u001eV\u00d4o\u007f\u00abO\u00eb\u00c8\u00ba-\u000fq\u00ab\u0005\u00cd62\u00f1\u009d\u00b5P\u0007\u00d8\u00ce-\u00d8K\u00d4\u0010\u00a9\u00ea\u001c\u00ad\u0086\u000bwY\u0099i\u0010M@\u00d1#\u001em\u00c5\u0018\u001d6\u0007\u00b6bJ1\u00ba0|g7\u00c5P\u00e9x\u00aalj\u009b[4\u00a35\u0080|\u00ebD\u00e4l\u00bc\u00ba\u00a8\u00b2\u008b]\u00fb\u000e\u000fyP\u00d1m\u0084\u008dA}\u00eede\u00a8\u0000\u00c1`\u0086\u00c4\u00ae\u0010x\u00bb\u00053c\u009e\u0097\u00d4V\u0088\u009a^\u008d\u0012\u00f9j \u0089\u0084Y1cE\u00bb\"\u00bfY\u00b1\u00b4\n\u0089\u00bau\u0093\u00a2\u00c5:\u0015|M\u008e=,\u00d4\u0007\u00e7\u00c8\u0006\u0080H\u00a2\u00066\u00ca\u00e6\u00ff(\u00c0Q\u00b5\u001dD\u00cf>\u0011xq\u00ff\u00ccL#\u0018\u00d4\u00b0\u009ax\u0088\u0001\u0090\u00a6\u0005\u0095\u00b6A\u0011\u009d)\u00fe\u00c7\u00b4\u00a1\u00ba\u00dd\u0089p\u00e8\u00a7f\u009b\u00e2hg\u00df\u0086\u00fc<\u00e8\u0018\u007f\u00a3W\u00f8\u0081G\u00cf\u00ef%N'/T\u0018(\u00ae\u00f6\u00efd\u0088\u0094x\u00ce\u00dcN8\u009d\u00c7\u00fa\u0086o*\u0011E\u00ff\u0098\u00b6\u007f\u0097=b\u00b1Aa\t.Ju\f(\u00f4G<\f\u00c1\u0010/\r|\u00ee\r\u00df\u00007\u009d\u00d5\u00c7\u00ba\u00b9T\u00d8\u00a2\u0010\u00c3\u008f\rJS| ?h\u0099\u00a9\u00da\u0099\u009a\u00adC8\u00fb\u00be\u009fgL\u0003'\bk\u00cbo\u00eebo\u0099\u00b9Rk\u00111\u0097\u00b7\u00dd\u00adE\u0006\u00cb\u00ee>vY\u00e0\u0096\u0006\u00bc\u00f6J\u009f'\u00a6\u0099\u00f4\u00cc\u0098ye\u00f2\u0003e\u00f3\u0011\u00ac\u00dd\u0091\u0012\u00a7 \u00c0\u00c8\u0013\u00dd\u009d7x\u00b5\u0010\u00cd\u00a7\u00f6S\u0087\u0016\u0089[\u00e9\u00f5n\u0096<\u00e8O\u0001b5+\u00f9\b\u008b\u00a5(\u00ab[\u00ff\u00e3y\\\u0083\tx\u009d\u001b\u0003\u00c4!fTj\u00bbV\u0086\u0016\u00d1\u0087kHh\u00f5\u00ed\u00e1\u00d9)\u00f3\u00a0\u00b7\u00e3\u00f9$_\u00f5\u000b\u0010[\u00a0\u00ddnQ%\u00e9f4\u00e3\u0012|~\u0012\u00d7&\u0010Q\u00e2p\u00c1\u00e5\u0096oj\u009aeUpp\u00125\u008b8\u00ec\u00f3\u00ca\u00e4?K\u00d7\u00b6\u009fj\u0000\u0011\"\u0003R\u009e\u000e\u00a6\u00bd\u0000\u0088-N \u00bc\u00bbC\u00c3\u00a8\u00cfFp\u00d6\u00a6\u00f54\u00eb\u00bafB\u00ba\u00b7\u00a3\u00b8\u0015\u0000\u007f6\u00dc\u00ba\u0087\u001c\u0001\u0097J8\u0018!\u000f\u009c\u0098Xt\u008a\u00da@\u00c89\u0015\u00d1\u00b3'\u0002+S\u0017\u0087\u00d8#S[\u0010\u001c\u00cdd\u00b9\u00e56\\\u00fb\u00fe;\u0082\u00f5S%\u0098\u001f\u0010\u009f\u00a7\u00ed@e\u00ea-\u0099S-\u009d&\u0098V\u00dd\u0094 \u0094\u00ab\u00a8\"\u00c0e\u00f0\u001b\u00a0\u0086\u00db\f\t\u00fdL\u00fdw3p\u00fa\u00f7n\u0080o\u00bb\u00fe\u00c7{\u00bf\u00d8\u0014\u008c\u0018\u00dcH\u007f\u0085*b\u00cf*\u00df\u00ab\u00cb\u00d7\u00ce7V\u00a5\u00b4v\u00b1\u0089\u00c0\u00e3YO\u0010\u008e\u0082+\u007f\u0000\u0094I,\u00cb\u00bd&\u00b8\u0013\u0097 \u00b6 \u009e\u0001\u001d\u00be\u0004_\u0083i\u00ee\u00da\u00ad\u00baD3r\u00ca\u00e2\u00a9y4\u0014\u00dd\u00b5\u00a6P\u00a2F%\b(\u00a7\b\u0010\u00f0F\u00c2X\u008b\u001cy\u0080\u00a8\u00c4\u00aa\u00d54\u00ae\u00ca\u00bf \u00a6h\u0010\u00aeS\u00a5m\u00bfk\b\u00fc\u001c`\u00eb\u0091\u0097\u001b\u001b\u00ac\u00d9\u008c\u00c4\u00c1S<\u0095\u00b0\u0012\u009f%\u0004\u0084\u0010u\u00de\u00d3\u00b8\u007f.j\u00a0\u00aa\u00f2G\u00d5q>\u00d8`\u0010k\u00f2\u009fM\u00dd@x\u00e0\u0082\u00db\u00b2O\u00a6\u00a7\u0003\u00a40\u00ce\u00c1\u0015\u00c4\nd>\u00ceH\u00d9d?@|\u00a0\u00c6!G \u00da\u0096\u00b8\u0013\u00cc\u00d3\u00c1\u00da\u00d4h\u00f3\u009a'8\u0000S\u00c7\t\u00ec\u00aa\u00be\u00dc&\u0018\u00aeQ\"i\u00f50j=\\\u00e5\u00bcF\u0082\u0000(Oi\u00df\u0099\u00cca\u00e6\u00d9sX\"aG\u00bd#\u00b4q>s\\[\u00de(\u00f3+\u009d\u000b_\u0082\u00cb/H\u00d64\u00ddq\u00c6\u00af\u00bc".length();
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
                    var7_3[var5_4++] = StringUtil.calcString_594(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u009b\u0015\u009d\u00a7[\u0087\u00ed\u0017.\u00e8\u0095\u009e\u001b\u00f1\u00b6B(\u0015\u00a1f\u008c\u0088z\u00e0N\u00ccoi\u00ec4\u00b0\u00ea\u000e\u008a\u00bf\u00b0\u00bcA\u0019`9^\u00d4\u00b5\u0099\u00b0o\u00c0\t\u00c5zA\u00f5\u0014y\u00ea\u00c4";
                    var6_6 = "\u009b\u0015\u009d\u00a7[\u0087\u00ed\u0017.\u00e8\u0095\u009e\u001b\u00f1\u00b6B(\u0015\u00a1f\u008c\u0088z\u00e0N\u00ccoi\u00ec4\u00b0\u00ea\u000e\u008a\u00bf\u00b0\u00bcA\u0019`9^\u00d4\u00b5\u0099\u00b0o\u00c0\t\u00c5zA\u00f5\u0014y\u00ea\u00c4".length();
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
                    var7_3[var5_4++] = StringUtil.calcString_594(var8_9).intern();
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
        StringUtil.listOfString = var7_3;
        StringUtil.listOfString_1 = new String[35];
        7671300684256494103L ^ var9;
        7846348749926953400L ^ var9;
        8418104766748650464L ^ var9;
        StringUtil.CONST_2424 = System.getProperty("rusherhack.enablePlugins", "false").equals("true");
        3891760111506255960L ^ var9;
        StringUtil.CONST_2422 = new File(JsonConfigurationUtil.CONST_4224, "plugins");
        StringUtil.listOfString[6] = "'YH\u00f0%N\u007f\u00a4";
        StringUtil.listOfString[11] = "\u00a7\u00e65\u00ae\u00d2-{*2\u0082\u009e&\u00ca!T\u00dc\u00cc\u00b0V\u0095HF\u00b7A";
        StringUtil.listOfString[12] = "t!\u00de\u00c2`\u00c7\u00b2\u00a3";
        StringUtil.listOfString[13] = "\u0090]\u00caA$\u0083\u00b1x";
        StringUtil.listOfString[15] = "&\u00b3\u00a6\u00d3\u00fbv1\u00e2\u00fe\u00df\u0084\u00aaG\u00d3\u00e7\u00dd";
        StringUtil.listOfString[17] = "\u00ff\r\u00f5\u00c0\u00d2 \u008bg";
        StringUtil.listOfString[18] = "\u0085\u0093>\u00ab\u00ee\u00ce:\u0090";
        StringUtil.listOfString[21] = "GFZ\u00f5\u0092\u008d\t\u00de";
        StringUtil.listOfString[22] = "\u00ad\u00d6|\u00f5\u0084k_z";
        StringUtil.listOfString[25] = "(H\u00ef\u00b0\u00c6\u00e5[\u00a8";
        StringUtil.listOfString[27] = "\u00bd\u00e8{\u00c8 z\u00abB";
        StringUtil.listOfString[33] = "\u00cdzZ*\u00f2#\u009f^";
        StringUtil.listOfString_2[2] = "java/lang/Boolean";
        StringUtil.listOfString_2[6] = "java/lang/Void";
        StringUtil.listOfString_2[20] = "java/lang/Integer";
    }

    /*
     * Exception decompiling
     */
    public void doVoid_667() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Statement already marked as first in another block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.markFirstStatementInBlock(Op03SimpleStatement.java:461)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Misc.markWholeBlock(Misc.java:251)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.considerAsSimpleIf(ConditionalRewriter.java:673)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.ConditionalRewriter.identifyNonjumpingConditionals(ConditionalRewriter.java:56)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:722)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public StringUtil() {
        long l = longValue ^ 0x45C804978EL;
        StringUtil stringUtil = this;
        this.hashMap = new HashMap();
        StringUtil stringUtil2 = this;
        stringUtil.hashSet = new HashSet();
        StringUtil stringUtil3 = this;
        this.hashSet_2 = new HashSet();
        StringUtil stringUtil4 = this;
        this.hashSet_1 = new HashSet();
        if (CONST_2424) {
            JsonConfigurationUtil.CONST_4221.subscribe(this);
        }
    }

    private static Throwable calcThrowable_26(Throwable throwable) {
        return throwable;
    }

    private static String calcString_594(byte[] byArray) {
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

    private static String calcString_595(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1C52;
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
            StringUtil.listOfString_1[n2] = StringUtil.calcString_594(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_796(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringUtil.calcString_595(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_896(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_796(long l, long l2) {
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
            case 0 -> 63;
            case 1 -> 10;
            case 2 -> 5;
            case 3 -> 1;
            case 4 -> 4;
            case 5 -> 36;
            case 6 -> 30;
            case 7 -> 42;
            case 8 -> 55;
            case 9 -> 7;
            case 10 -> 62;
            case 11 -> 49;
            case 12 -> 44;
            case 13 -> 32;
            case 14 -> 8;
            case 15 -> 19;
            case 16 -> 16;
            case 17 -> 28;
            case 18 -> 53;
            case 19 -> 51;
            case 20 -> 50;
            case 21 -> 22;
            case 22 -> 26;
            case 23 -> 11;
            case 24 -> 60;
            case 25 -> 47;
            case 26 -> 0;
            case 27 -> 17;
            case 28 -> 45;
            case 29 -> 21;
            case 30 -> 34;
            case 31 -> 14;
            case 32 -> 35;
            case 33 -> 13;
            case 34 -> 24;
            case 35 -> 31;
            case 36 -> 52;
            case 37 -> 41;
            case 38 -> 23;
            case 39 -> 18;
            case 40 -> 12;
            case 41 -> 27;
            case 42 -> 54;
            case 43 -> 25;
            case 44 -> 15;
            case 45 -> 38;
            case 46 -> 56;
            case 47 -> 33;
            case 48 -> 39;
            case 49 -> 43;
            case 50 -> 57;
            case 51 -> 58;
            case 52 -> 3;
            case 53 -> 40;
            case 54 -> 9;
            case 55 -> 61;
            case 56 -> 59;
            case 57 -> 48;
            case 58 -> 37;
            case 59 -> 6;
            case 60 -> 46;
            case 61 -> 20;
            case 62 -> 2;
            default -> 29;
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
        StringUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_668() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "S\u001e0I~eM\u0016*\u0006\u0018qJ\u0017\u0015M$";
        objectArray[1] = "\u0016O\u0017\u000f\u0006T\u001d@\u0006@gZ\u0016K\u0002\u001a";
        objectArray[2] = Boolean.TYPE;
        StringUtil.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "mDZA\r\u0017q^X\u001d\u0017\u0003a]\u0013\f\u0010\u0010g\u0018Q\u0000\u0018\u0005kXZA6.mQ";
        objectArray[4] = "`GS,3'kHBcN?xOK*";
        objectArray[5] = "n_F\u0004e7\u001b\u007fM\u000btxzqF\u0000p\"\u000e";
        objectArray[6] = Void.TYPE;
        StringUtil.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "X\r\u001b\r\f[D\u0017\u0019Q\u0016OT\u0014R@\u0012GR\u0011\b\r\u0017CG\u0013R\u03ab";
        objectArray[8] = "d !]7)x:#\u0001-=h9h\u0010)5n<2],1{>h\u0213";
        objectArray[9] = ".D\u0011qy;2^\u0013-c/\"]X<g'$X\u0002qj>(\u0018\u0003+b\"2\u0018?1{;5t\u00036g*$D";
        objectArray[10] = "u\u0005U\u0006\u001bvi\u001fWZ\u0001by\u001c\u001cK\u0006q\u007fY^G\u000eds\u0019U\u0006%l}\u0010WZ";
        objectArray[11] = "E*\u0011_IYN%\u0000\u0010$]N94[\u0016@J%\u0004[";
        objectArray[12] = "{@\u00067jZ\u000e`\r8{\u0015cd\r$O^Qy\t8\u007f^\u001b";
        objectArray[13] = "G,*\bDJ[6(T^^K5cEZVM09\b\u0469";
        objectArray[14] = "e\u001cJg\u0017jn\u0013[(mn}\u0012Kg[jj";
        objectArray[15] = "\u0012}\u0016\u001e\u0005=g]\u001d\u0011\u0014r\u001aE\u000e\u0016\u001d;r";
        objectArray[16] = "@_Vr\u001d^\\ET.\u0007JLF\u001f?\u0003BJCEr\u000e[F\u0003A0\u001aLFC\u001f\u0015?GZJX2";
        objectArray[17] = "\u0013{=6\u000b#\u000fa?j\u00117\u001fbt{\u0015?\u0019g.6\u0018&\u0015'(}\u00172\u0019{t\\\u000b7\u000bD5|\u001c";
        objectArray[18] = "\u000e';Zs|\u0010/!\u0015\u0015h\u0017.\u0000Z-";
        objectArray[19] = "l-y^Akr%c\u0011&jc>nK\u0000l";
        objectArray[20] = Integer.TYPE;
        StringUtil.listOfString_2[20] = "java/lang/Integer";
        objectArray[21] = "\u000bk?p)\"\u0015c%?T2\u0015";
        objectArray[22] = "_q{mH\u0015*QpbYZWIceP\u0013?";
        objectArray[23] = "R\t\u0002\t|\u0007^\u0001\u0003B5\u000fB\t\u0001\tQ\u001b^\b Eq\rR\u0012";
        objectArray[24] = "w-n+`v{%o`)~g-m+Mj{,Bwuxm";
        objectArray[25] = "\n&\u0010\u000b\u001c4\u0016<\u0012W\u0006 \u0006?YF\u0002(\u0000:\u0003\u000b\u000f1\fz\u0014J\u0000'\f3Yo\u001d.\u000b\u0017\u0018K\b(\u0002!\u0005D\u001a(\n:";
        objectArray[26] = "U'r \u0011OY/skXGE'q 1SY&";
        objectArray[27] = "O\u00109\u0010dqC\u00188[-y_\u0010:\u0010ImC\u0011\u0004LjsE\u000b=Hf";
        objectArray[28] = "(SXuy\u0005]sSzhJ k@}a\u0003H";
        objectArray[29] = "!0\u001b\\P\u0012-8\u001a\u0017\u0019\u001a10\u0018\\}\u000e-13\u001eR\u0010'1\u0002";
        objectArray[30] = "lCe#azgLtl\fzgQ`";
        objectArray[31] = "1\u000f\u0019p16D/\u0012\u007f y97\u0001x)0Q";
        objectArray[32] = "/.G4}\u0006Z\u000eL;lI'\u0016_<e\u0000O";
        objectArray[33] = "hd\u0010fCgm+ n\u0001k";
        objectArray[34] = "$Jx\u007f~[8Pz#dO(S12`G.Vk\u007feC;T1\u0129";
        objectArray[35] = "#v\b{il=~\u00124!l't\ns(wgU\u0017Y(w:b\u0013\u007f5";
        objectArray[36] = "\u000e0OfPf{\u0015J)`n9\u0019\u001e";
        objectArray[37] = "3Mq\u0014QYFmz\u001b@\u0016;ui\u001cI_S";
        objectArray[38] = "\"\\a.FtW|j!W;*dy&^rB";
        objectArray[39] = "(\tHv 9(\t_*,62B_4,#53\nlui";
        objectArray[40] = "*^\u0001\u001bI$_~\n\u0014Xk\"f\u0019\u0013Q\"J";
        objectArray[41] = "eS*dd\u001byI(8~\u000fiJc)z\u0007oO9dQ";
        objectArray[42] = "B\"y]PuB\"n\u0001\\zXin\u001f\\o_\u0018<F\b";
        objectArray[43] = "i) T' u3\"\b=4e0i\u00199<c53T\u0328";
        objectArray[44] = ">\u0001\r\ted5\u000e\u001cF\bd5\u0013\b$$i0\u0005\t";
        objectArray[45] = "zU\u0001Qy\u0007\u000fu\n^hHbu\nC|]";
        objectArray[46] = "LkJed\fGd[*8\u0005@fYg>NeeRw>\u0012SiHk8";
        objectArray[47] = "o\u001f[:qq\u001a?P5`>{1[>dd\u000f";
        objectArray[48] = "\u0013\u0018k\u0016r]\u001f\u0010j];U\u0003\u0018h\u0016fF\u0002\u0012gU;x\u0003\u0018hjpS\u0014\u0012t";
        objectArray[49] = "z^9U\u0015.qQ(\u001aI'vS*WOlDF?Q";
        objectArray[50] = "g66V}rby\tY#ny\u00044E6z`";
        objectArray[51] = "e`i/3i{hs`gu\u007f/E'mZfmz";
        objectArray[52] = "R\f\u001e;z:L\u0004\u0004t.&HC23$\nV\u0019\u001a#";
        objectArray[53] = "V\"_g\"3]-N(_&O7Lk";
        objectArray[54] = "\u0005\u0014\u001c:\u0017\u0019\u0019\u000e\u001ef\r\r\t\rUw\n\u001e\u000fH\u001eb\u0000\u0002\u001eH>b\u0000\u0002\u001e$\u000eg";
        objectArray[55] = "E7o\rUvG.<Z2\u02d3x&9\u0004I'\u0017p4\u0003\tNE)o\u0005K*\u0019,5\u00072";
        objectArray[56] = "^Io<+(\u0002L5>R\u0273c\u00129`8(\u0003V* ,L_\u0019i7c(\nQ?>R";
        objectArray[57] = "/u\bH\bDg \u0011NB&m1\u0003\b\u0011\\w&\u0004s\u000bEr0\r\u0003\u0000\u0017kLUC@L'(\u0000\u000b\u0016E\u0016";
        objectArray[58] = "-\t \u0007\\Oq\fz\u0005%\u03e1\u0010Rv[OOp\u0016e\u001b[+,Y&\f\u0014Oy\u0011p\u0005%";
        objectArray[59] = "a{m//mli~}TijjE/1k\u0007-i{>bgiz;*\u0006";
        objectArray[60] = "k,U\u00049\bi5\u0006S^\u0409V;\u0004\u001f<U/*\u0015\u0004";
        objectArray[61] = "]CVM\u0003FCO@\u0011m\u0137:CO\u0011\fE^\u001fJK\u000e<P\u0004FO\u000f]\\\u0017\u0011\u0013m";
        objectArray[62] = "\u001e5|P~2D$y\tD6H.z0\u007f#\u001c>xP;0\\*\u001c\ftsKexY<%BT";
        objectArray[63] = "Ro\u0004h\u007f\u0000\u0016|D|\u001b\r\u000fiB]z\u001c\t\u0005\u0002h&\n\reF{f\u001ei<E<z[\u0016hPg `";
        objectArray[64] = "1GT\u001bK!$\u001d\n\u001c%09\u0016S\u001f%gmAPTA2%\u0017Ye";
        objectArray[65] = "I\u0001(~sx\u0010\u001d}?KXr*V\u000e*|C\u001fqg!sL\u0004";
        objectArray[66] = "\u001d\u0011+q#C\u0011\u0002|-AE\u0011/%z-\"K[xypF\u001e\u0013.pA";
        objectArray[67] = " #\u0018g8\n-1\u000b5C\u0005'5\n@\"\u0005+5vv*\u0005*(HurX/N";
        objectArray[68] = "P!b\u001fz\fR81H\u001d\u0464m63\u0004\u007fQ\u0014'\"\u001f";
        objectArray[69] = "G\u001e]/2\u0015RD\u0003(\\\fFSh< oF]\n6=PPF\f4\\";
        objectArray[70] = "`bH\u0006v\u0014<g\u0012\u0004\u000f\u0399]y\u0018^w\u00127iE\u001a2p";
        objectArray[71] = "$D0/\u007fFh\u0000+0\u001b\u0563\u0015Ah6 Ww\t=/&\u001d";
        objectArray[72] = "\u0012\u0003.rs\u0001\u0010\u001a}%\u0014\u01c1/\u0014\u007fiv\\V\u0005nr";
        objectArray[73] = "^\u001cF<|jO\r]^p\u007f[qE=}oS\u0001Nod\u0013\u000e\r\n?\"lZ\u0018Qe\u0019";
        objectArray[74] = "\u001exM\u0006%H\u001ca\u001eQB\u02dd#`\u001c\u0001+\u000bHm\u000e\u0012yp\u001azO\u000ey\u000fNo\u0014TB";
        objectArray[75] = "\u001eD;>R\u0007\u001c\u0010v?\"\u000e\b\u0012=0\"Y\\O,lF\f\u0014\u0019%]";
        objectArray[76] = "\u0017-bHF\u007f\u0017ft]9b\u0006+sVUPRi-\u000e\u0002\u0007\u0011hcK\u0001:\u0014m#S9";
        objectArray[77] = "z\u000e\u001eT\u0007ew\u001c\r\u0006|cl\u0002\u000bA\u0007\u000e%\u001fN\\Gqq\n\u0015\u0006|";
        objectArray[78] = "\u0010\u0006Y11!\b\u001f\u0007;\nv\u000f\u001bw'vc\u0013g\u0001+7s\u0006\u0007E8wgb^\u0002'm~\u0002\u0003C=2&b";
        objectArray[79] = "\u0013\u0001\u000eJ\u001dIE\f\t\ntI\u0011\u0017'J6]\u001b\r'K\u000eO\rkU[IL\u0018\u000b\u0011H\tX|\u000bU\u0001\u0014@\u000eQ\u001e\b\u0006&";
        objectArray[80] = "?Vz)\f\u001dcS +u\u0575\u0002\r,u\u001f\u001dbI?5\u000by>\u0006|\"D\u001dkN*+u";
        objectArray[81] = "+Tm$\u0019%>\u001553!q\"\u0010F,Jz&\u0016g-jy)\u0017v;\\u3\u000bpA_.5\u0015vxPpw\r\n?^w3\u0011;=\u001fr!l";
        objectArray[82] = "Mw\u0012\u007f@F\u0013p\u00024<GAw'tgTVj\b`<\u0013F6\u0004k\\WUv\u0010\u000f";
        objectArray[83] = "\u001c\t\u000bDgX]\u001cTF]IA\u001fl\u0000%XW\u001eL\u00060L-BMAd\u001aU\u0003X\u001ef \u0011C\r\u0017lDD\u000b[\u001e]";
        objectArray[84] = "Y\u0006\u0005(_fBA_{=p2\u0004\b-W8R@\u001bmC\\\tU_zY<MF\u001fn=";
        objectArray[85] = "WID\u0007n\u0001OP\u001a\rUVHTf\u0011-DYs[\r8P@(\u001eO3^BHC\u000e)\u0001\u001a(UF(ZUJW\u0012e[%";
        objectArray[86] = "\u0007{\u0006\r3\u0010\u0012!X\n]\u0012\u0016;h\u0002>\u000e\u0017#\u0018\tl\u0017k6\u000b\u0017!\u000e\u001b=Y\u000e]\u001b\b#\u0014\u0017-\u0010Z:h";
        objectArray[87] = "^aU\by\u001c\\x\u0006_\u001edcsU\u000f`J\u0019f\u000fQg";
        objectArray[88] = ")kF\u0015\u0000 un\u001c\u0017y\u043d\u0014g\bE\u001e?~qA\t\u0012D";
        objectArray[89] = "oO\u001b\u007fX6d@\u0014d91tC\u0014OB8h$\u0001mRd4JLrF:\u000eU\u001fv^17U\u00177C_\u007fG\u0015q]/t\u0015\f\r";
        objectArray[90] = "L9\"2\u0001\u0004\ba1`?\\V47\u0012[QJ&[bU\u0005[9;&FEO]?aX]\tf* \u0000J1";
        objectArray[91] = "\u0016q?[],Sv?W=f(5(\tW.Hq;ICJ\u0013d\u007f^Y*Ww?J=";
        objectArray[92] = " 9*F\"Gz(/\u001f\u0018]y6-&#V\"2.FgEb&J\u001a(\u0006ui.O`P|X";
        objectArray[93] = "k-~{\u0003\ri4-,d\u0519Vj>,\u0005\u000e)>+w_";
        objectArray[94] = "?|D\u0015.\u0005{o\u0004\u0001J\b}k\u0010\u001b1$kp\u001e\u0005'.mm\u0014\u007fq\u000f9|\u001d\u001f5\u001cyhyF6[e-\u0006\u0012#\u0000?\u0016";
        objectArray[95] = "cZshD='I3| ??Q(\u0002\u001f\"6\u0001/dO1?]N2_17J/3@0:0uh\u001d7<P1{]#X";
        objectArray[96] = "u\u00191gyAiQ<qCLt\u0010,\u001c2I}\u001c4l9\u001bd`";
        objectArray[97] = "%\u0013C\\\u0007==\n\u001dV<n3\u0015[A<9gHJ\u001dXl/\u001eC,";
        objectArray[98] = ")\u0005Q\u000b<zeAJ\u0014X\u0535\u0018\u0006Q\u00138#c\\@\u0016a";
        objectArray[99] = ":5lv\u0016\u0004f06to\u03ff\u00079\"&\b\u001bm/kj\u0004`";
        objectArray[100] = "S\u0010#F\u0007\u001d\u001fT8Yc\u0296bJ/P\n\u0005\tG=CX";
        objectArray[101] = "\u0015G>F\u00196\u0000\u001d`Aw\"\u001e\u0001\u001dQ\u001c,y\u001c?\u0006\t>\u0006Jh\u0006KLEKjRF(\u0010\u0003<[w";
        objectArray[102] = "2#.V-}0b+DP*!#\u0006L+0%:,GP<q=zQ>,5a(*!/( #Z*}1\\";
        objectArray[103] = "\u0006Kk\u0012 \u000f\u001a\u0003f\u0004\u001a\u0004\u0003IL\u0004j\u0018j\u000bvW{_\u0015_c\f!d";
        objectArray[104] = "X\u0002\\:EgN\u0019Z8$9I\u0010\u001f4X?O}\t$E#\u000f\u0016\u0015lH55";
        objectArray[105] = "F?+F6.M0$]W)]3$v, AT\"N.(I?\"_j!'0yS2\u007f\u001c%8\u000b%GV7%H37]e<4";
        objectArray[106] = "\u0014\u001b7&\u007feH\u001em$\u0006\u0512)\u0000g~~cC\u0010::;\u0001\u0015K1-7e@\u0003g$\u0006";
        objectArray[107] = "%e^+X'y`\u0004)!\u01c7\u0018>\bwK'xz\u001b7_C$5X \u0010'q}\u000e)!";
        objectArray[108] = "?3^F>\u0013!?H\u001aP\u0002<i\\KPUh4M\u00174\u0000 bD&";
        objectArray[109] = "lyy\u001cPp0|#\u001e)\u040dQb)DQv;rt\u0000\u0014\u0014";
        objectArray[110] = "Ty\u0000u\u001c(Q|@m$~I#\bX\u0018-\u0014{p4N(D\"\u0010p]hPF";
        objectArray[111] = "<6_(9\\\";\u001dw\u0007<@z\u0006%f\u001f$&\u0003\u007fdf";
        objectArray[112] = "M)\u0012\u001d#&\u00178\u0017D\u00190\b2\u0015\u0007\u0019f\u0018u\u0018\u0019y\"\u000b5\f}%mH\"C\u0019p%\u001e+r";
        objectArray[113] = "\b\u0017I|U3\n\u000e\u001a+2\u02935\u000f\u0018{[p^\u0002\nh\t";
        objectArray[114] = "E#\u0001o\u0018UN|Eh\"\u0000\u0005>\u001eq\"V\u0015y\u0013oB\u0012\u00069\u0007\u000bRP\u001ey\u0002eB\u0014B+y7\u0012W\u0015u\u001dbZ\u0001\u001cD";
        objectArray[115] = "6E/NUY:Vx\u00127_:b HPQ0?z\u001c\rRm[/T[[\\";
        objectArray[116] = "Y\u0011(;FX\u0005\u0014r9?\u007fd\nxcG^\u000e\u001a%'\u0002<XA.0\u000eX\r\tx9?";
        objectArray[117] = "1W\u001b\u0000<:3NHW[\u0421\fOJ\u00072ygBX\u0014`\u00021I\u001b\b\"fmLA\n[";
        objectArray[118] = "\u0002\u001cU\\!P^\u0019\u000f^X\u0141?G\u0003\u00002P_\u0003\u0010@&4";
        objectArray[119] = "L\u0019zssR\u0010\u001c q\n\u04ccq\u0002*+rT\u001b\u0012wo76";
        objectArray[120] = "NVh\u0002\u001ed\u000e[m\u000b/\u04515Kn\u000bQ5O^4UV[";
        objectArray[121] = "H\u0017X\u0012\u0014\n\u0001W\u0001\u001d\u001ax\u001eC\u001f;\u000e\u001f\tC\u0019\u001f\u0005xJD^\t\u0010\u0018\u000eW\u001e\u001dtC\u001b\u0013\t\u0007\u0014\u0007\bS\u001dcO\u0012LD\u0007\u0003\u000b\u0001\fPc";
        objectArray[122] = "wPNKy\u0015fAU)w\bsTF) \\$W\rMu\u0014r^<";
        objectArray[123] = "V w\u001f}TT9$H\u001a\u0005ko1J#V\u0013.$\u0015!lZ$wO \u0014\u001b1(M\u001a";
        objectArray[124] = "0sjSBat`*G&lrd>]]\u0001zz3EBqq(*9\u001f}5xlFKhn\"W";
        objectArray[125] = "\u0004XY\u0018L\u001dX]\u0003\u001a5\u01e89C\t@M\u001bSST\u0004\by";
        objectArray[126] = "^_\bZ\u0006\u0007\u0002ZRX\u007f\u0210c\u0004^\u0006\u0015\u0007\u0003@MF\u0001c";
        objectArray[127] = "}eKwUd!`\u0011u,\u012b@>\u001d+Fd z\u000ekR\u0000";
        objectArray[128] = "I[-\u0011m]\u001fV*Q\u0004ROJMQn\u000fLU-\u0015}OX1t\u0016:S\u001dN \u0003a\t&";
        objectArray[129] = "ETjcP\u0000\u0013Ym#9\u0000GBCc{\u0014MXRbX\nKBkfTo\u0011T7r]\u000fUGwf9\u000eVBzdWPQR1\u0018";
        objectArray[130] = "4Ql:>~hT68G\u01ef\tJ<b?xcZa&z\u001a5\u0001j1v~`I<8G";
        Object[] objectArray2 = objectArray;
        objectArray[131] = "O\u00010*&\u001b\u0013\u0004j(_\u023er\u001a`r'\u001d\u0018\n=6b\u007fNQ6!n\u001b\u001b\u0019`(_";
    }

    private static Class calcClass_591(long l, long l2) {
        Class<?> clazz = null;
        int n = StringUtil.calcInt_796(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1773(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1774(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1775(long l, long l2) {
        int n = StringUtil.calcInt_796(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringUtil.calcClass_591(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringUtil.calcClass_591(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringUtil.calcField_1773(clazz3, string2, clazz2)) != null) {
                    StringUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringUtil.calcField_1774(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringUtil.calcClass_591(97532522930514L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1773(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1774(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1775(long l, long l2) {
        int n = StringUtil.calcInt_796(l, l2);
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
                clazz3 = StringUtil.calcClass_591(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringUtil.calcClass_591(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringUtil.calcMethod_1773(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringUtil.calcClass_591(97532522930514L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringUtil.calcMethod_1774(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringUtil.calcClass_591(97532522930514L, 0L);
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

    private static MethodHandle calcMethodHandle_591(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'h' || c == '\u00fd' || c == 'k' || c == 'D') {
                field = StringUtil.calcField_1775(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'h' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'k' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringUtil.calcMethod_1775(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_797(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringUtil.calcMethodHandle_591(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_897(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringUtil.class, "calcObject_796", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringUtil.class, "calcObject_797", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

