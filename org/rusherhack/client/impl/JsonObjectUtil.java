/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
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
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import net.minecraft.SharedConstants;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.CharacterUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class JsonObjectUtil {
    private String[] listOfString;
    private String string;
    private String string_1;
    private String[] listOfString_1;
    private String string_2;
    private String[] listOfString_2;
    private String[] listOfString_3;
    private String string_3;
    private final String string_4;
    private static int intValue;
    private static final long longValue;
    private static final String[] listOfString_4;
    private static final String[] listOfString_5;
    private static final Map map;
    private static final long longValue_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_6;

    public void setStringArray_15(String[] stringArray) {
        long l = longValue ^ 0x11A8A8C854F0L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.listOfString_3 = stringArray3;
    }

    public String toString() {
        long l = longValue ^ 0xA78B75EF9CDL;
        JsonObjectUtil jsonObjectUtil = this;
        JsonObjectUtil jsonObjectUtil2 = this;
        JsonObjectUtil jsonObjectUtil3 = this;
        String string = Arrays.toString(this.listOfString_3);
        String string2 = Arrays.toString(this.listOfString);
        String string3 = jsonObjectUtil3.string_3;
        String string4 = jsonObjectUtil3.string_1;
        String string5 = Arrays.toString(jsonObjectUtil2.listOfString_1);
        String string6 = jsonObjectUtil2.string;
        String string7 = jsonObjectUtil.string_2;
        String string8 = jsonObjectUtil.string_4;
        long cfr_ignored_0 = 0x23ECF233DCBC997AL ^ l;
        long cfr_ignored_1 = 0x67E52E4AF4268286L ^ l;
        long cfr_ignored_2 = 0x42F066D48AB3E139L ^ l;
        long cfr_ignored_3 = 0x7BC79D9C7CC7CA9EL ^ l;
        long cfr_ignored_4 = 0x457D95D66EB7F90FL ^ l;
        long cfr_ignored_5 = 0x67434512EA01FCC5L ^ l;
        long cfr_ignored_6 = 0x39A10BCF950CB012L ^ l;
        long cfr_ignored_7 = 0x31004FE2CBF81C4EL ^ l;
        return "CorePluginMetadata[pluginClass=" + string8 + ", name=" + string7 + ", version=" + string6 + ", supportedMinecraftVersions=" + string5 + ", description=" + string4 + ", url=" + string3 + ", authors=" + string2 + ", mixinConfigs=" + string + "]";
    }

    public String[] getStringArray_15() {
        long l = longValue ^ 0x58C26EE65354L;
        return this.listOfString_2;
    }

    public String getString() {
        long l = longValue ^ 0x498A10C714B5L;
        return this.string_2;
    }

    public void setStringArray_16(String[] stringArray) {
        long l = longValue ^ 0x70B6CB9030F9L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.listOfString_1 = stringArray3;
    }

    public JsonObjectUtil(String object) {
        long l = longValue ^ 0x125845114238L;
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        Object object3 = object = jsonObjectUtil;
        Object object4 = object;
        Object object5 = object;
        object();
        ((JsonObjectUtil)object5).string_2 = null;
        ((JsonObjectUtil)object5).string = null;
        ((JsonObjectUtil)object4).string_1 = null;
        ((JsonObjectUtil)object4).string_3 = null;
        ((JsonObjectUtil)object3).listOfString = null;
        String[] stringArray = new String[3 >> 1];
        stringArray[3 ^ 3] = SharedConstants.method_16673().name();
        ((JsonObjectUtil)object3).listOfString_1 = stringArray;
        Object object6 = object;
        ((JsonObjectUtil)object).listOfString_3 = null;
        ((JsonObjectUtil)object6).listOfString_2 = null;
        ((JsonObjectUtil)object6).string_4 = object2;
    }

    public void setStringArray_17(String[] stringArray) {
        long l = longValue ^ 0x17E52C10DE71L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.listOfString = stringArray3;
    }

    public void setString(String object) {
        long l = longValue ^ 0xD1D2E2CBD66L;
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        object = jsonObjectUtil;
        ((JsonObjectUtil)object).string_3 = object2;
    }

    public String[] getStringArray_16() {
        long l = longValue ^ 0x2F30A7DC4528L;
        return this.listOfString;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        long l = longValue ^ 0x15FA44FEEAA0L;
        int n = JsonObjectUtil.getInt_80();
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        object = jsonObjectUtil;
        Object object3 = object2;
        if (n != 0) {
            if (object3 == object) {
                return (2 ^ 3) != 0;
            }
            object3 = object2;
        }
        if (n != 0) {
            if (object3 == null) return false;
            object3 = object2;
        }
        Object object4 = object3.getClass();
        if (n != 0) {
            if (object4 != object.getClass()) {
                return false;
            }
            object4 = object2;
        }
        object2 = (JsonObjectUtil)object4;
        boolean bl = Objects.equals(((JsonObjectUtil)object).string_4, ((JsonObjectUtil)object2).string_4);
        if (n == 0) return bl;
        if (!bl) return false;
        bl = Objects.equals(((JsonObjectUtil)object).string_2, ((JsonObjectUtil)object2).string_2);
        if (n == 0) return bl;
        if (!bl) return false;
        bl = Objects.equals(((JsonObjectUtil)object).string, ((JsonObjectUtil)object2).string);
        if (n == 0) return bl;
        if (!bl) return false;
        bl = Arrays.equals(((JsonObjectUtil)object).listOfString_1, ((JsonObjectUtil)object2).listOfString_1);
        if (n == 0) return bl;
        if (!bl) return false;
        bl = Objects.equals(((JsonObjectUtil)object).string_1, ((JsonObjectUtil)object2).string_1);
        if (n == 0) return bl;
        if (!bl) return false;
        bl = Arrays.equals(((JsonObjectUtil)object).listOfString, ((JsonObjectUtil)object2).listOfString);
        if (n == 0) return bl;
        if (!bl) return false;
        return 5 >> 2;
    }

    public String getString_2() {
        long l = longValue ^ 0x738BC790EB59L;
        return this.string;
    }

    public String getString_3() {
        long l = longValue ^ 0x192EFADFE73CL;
        return this.string_4;
    }

    public String[] getStringArray_17() {
        long l = longValue ^ 0x974E3BE8FE3L;
        return this.listOfString_1;
    }

    public String[] getStringArray_18() {
        long l = longValue ^ 0xB8E473686EFL;
        return this.listOfString_3;
    }

    public void setString_2(String object) {
        long l = longValue ^ 0x2E4CBB63506DL;
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        object = jsonObjectUtil;
        ((JsonObjectUtil)object).string = object2;
    }

    public String getString_4() {
        long l = longValue ^ 0xE99AB7B7399L;
        return this.string_3;
    }

    public void setString_3(String object) {
        long l = longValue ^ 0x78953E74CDF0L;
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        object = jsonObjectUtil;
        ((JsonObjectUtil)object).string_1 = object2;
    }

    public void setString_4(String object) {
        long l = longValue ^ 0x5A44FE578EA1L;
        JsonObjectUtil jsonObjectUtil = object2;
        Object object2 = object;
        object = jsonObjectUtil;
        ((JsonObjectUtil)object).string_2 = object2;
    }

    public JsonObject getJsonObject() {
        int n;
        JsonObject jsonObject;
        block24: {
            int n2;
            int n3;
            JsonArray jsonArray;
            Object object;
            JsonObjectUtil jsonObjectUtil;
            long l;
            block23: {
                String[] stringArray;
                block27: {
                    block25: {
                        block26: {
                            int n4;
                            Object object2;
                            block22: {
                                l = longValue ^ 0x5F0643CD8F5DL;
                                jsonObjectUtil = object2;
                                jsonObject = new JsonObject();
                                n = JsonObjectUtil.getInt_80();
                                long cfr_ignored_0 = 0x6C525A14E4AA7FD2L ^ l;
                                JsonObject jsonObject2 = jsonObject;
                                long cfr_ignored_1 = 0x471301DE4DB90D1BL ^ l;
                                jsonObject2.addProperty("Plugin-Class", jsonObjectUtil.string_4);
                                JsonObjectUtil jsonObjectUtil2 = jsonObjectUtil;
                                jsonObject2.addProperty(CharacterUtil.calcString_379("\u001bf8b"), jsonObjectUtil2.string_2);
                                String string = jsonObjectUtil2.string;
                                if (n != 0) {
                                    if (string != null) {
                                        long cfr_ignored_2 = 0x5F85D5B159BCBAD4L ^ l;
                                        jsonObject.addProperty("Version", jsonObjectUtil.string);
                                    }
                                    string = jsonObjectUtil.string_1;
                                }
                                if (n != 0) {
                                    if (string != null) {
                                        long cfr_ignored_3 = 0x36322D8BF6AC369FL ^ l;
                                        jsonObject.addProperty("Description", jsonObjectUtil.string_1);
                                    }
                                    string = jsonObjectUtil.string_3;
                                }
                                if (string != null) {
                                    long cfr_ignored_4 = 0x4225A667E3B362F5L ^ l;
                                    jsonObject.addProperty("URL", jsonObjectUtil.string_3);
                                }
                                object2 = new JsonArray();
                                object = jsonObjectUtil.listOfString;
                                int n5 = ((String[])object).length;
                                int n6 = n4 = 5 >> 3;
                                while (n6 < n5) {
                                    String string2 = object[n4];
                                    ++n4;
                                    object2.add(string2);
                                    if (n != 0) {
                                        n6 = n4;
                                        continue;
                                    }
                                    break block22;
                                }
                                long cfr_ignored_5 = 0x6175D27EAF1E2AE6L ^ l;
                                jsonObject.add("Authors", (JsonElement)object2);
                            }
                            object = new JsonArray();
                            jsonArray = jsonObjectUtil.listOfString_1;
                            n4 = ((String[])jsonArray).length;
                            n2 = n3 = 3 >> 2;
                            while (n2 < n4) {
                                object2 = jsonArray[n3];
                                object.add((String)object2);
                                n2 = ++n3;
                                if (n != 0) {
                                    continue;
                                }
                                break block23;
                            }
                            long cfr_ignored_6 = 0x1D9E7102F69F7835L ^ l;
                            jsonObject.add("Minecraft-Versions", (JsonElement)object);
                            stringArray = jsonObjectUtil.listOfString_3;
                            if (n == 0) break block25;
                            if (stringArray == null) break block26;
                            stringArray = jsonObjectUtil.listOfString_3;
                            if (n == 0) break block25;
                            if (stringArray.length > 0) {
                                int n7;
                                jsonArray = new JsonArray();
                                String[] stringArray2 = jsonObjectUtil.listOfString_3;
                                n3 = jsonObjectUtil.listOfString_3.length;
                                int n8 = n7 = 2 & 5;
                                while (n8 < n3) {
                                    object = stringArray2[n7];
                                    jsonArray.add((String)object);
                                    n2 = ++n7;
                                    if (n != 0) {
                                        continue;
                                    }
                                    break block23;
                                }
                                long cfr_ignored_7 = 0x164749655325DB9AL ^ l;
                                jsonObject.add("Mixin-Configs", (JsonElement)jsonArray);
                            }
                        }
                        stringArray = jsonObjectUtil.listOfString_2;
                    }
                    if (n == 0) break block27;
                    if (stringArray == null) break block24;
                    stringArray = jsonObjectUtil.listOfString_2;
                }
                n2 = stringArray.length;
            }
            if (n2 > 0) {
                int n9;
                jsonArray = new JsonArray();
                String[] stringArray = jsonObjectUtil.listOfString_2;
                n3 = jsonObjectUtil.listOfString_2.length;
                int n10 = n9 = 3 & 4;
                while (n10 < n3) {
                    object = stringArray[n9];
                    ++n9;
                    jsonArray.add((String)object);
                    if (n != 0) {
                        n10 = n9;
                        continue;
                    }
                    break block24;
                }
                long cfr_ignored_8 = 0x436DD50F617C11F4L ^ l;
                jsonObject.add("Access-Wideners", (JsonElement)jsonArray);
            }
        }
        if (n == 0) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return jsonObject;
    }

    public int hashCode() {
        int n;
        block0: {
            long l = longValue ^ 0x119515D53E37L;
            int n2 = JsonObjectUtil.getInt_81();
            Object[] objectArray = new Object[(int)longValue_1];
            objectArray[2 & 5] = this.string_4;
            objectArray[5 >> 2] = this.string_2;
            objectArray[2] = this.string;
            objectArray[3] = Arrays.hashCode(this.listOfString_1);
            objectArray[4] = this.string_1;
            objectArray[5] = Arrays.hashCode(this.listOfString);
            n = Objects.hash(objectArray);
            if (Setting.isEnabled_2550()) break block0;
            JsonObjectUtil.setInt_28(++n2);
        }
        return n;
    }

    public String getString_5() {
        long l = longValue ^ 0x6A987F8D2D30L;
        return this.string_1;
    }

    public void setStringArray_18(String[] stringArray) {
        long l = longValue ^ 0x4E2D86478AC8L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.listOfString_2 = stringArray3;
    }

    public static String calcString_705(String string) {
        long l = longValue ^ 0x1650FAECE004L;
        String string2 = string;
        int n = 3 & 5;
        int n2 = string2.length();
        int n3 = n2 - (5 >> 2);
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 5 << (2 ^ 3);
        int cfr_ignored_0 = 5 << 4 ^ (3 << 2 ^ 3);
        int n5 = n3;
        int n6 = 4 << 4 ^ n << n;
        while (n5 >= 0) {
            int n7 = n3--;
            cArray[n7] = (char)(string2.charAt(n7) ^ n6);
            if (n3 < 0) break;
            int n8 = n3--;
            cArray[n8] = (char)(string2.charAt(n8) ^ n4);
            n5 = n3;
        }
        return new String(cArray);
    }

    public static void setInt_28(int n) {
        intValue = n;
    }

    public static int getInt_80() {
        return intValue;
    }

    public static int getInt_81() {
        int n = JsonObjectUtil.getInt_80();
        if (n == 0) {
            return 13;
        }
        return 0;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block14: {
            block13: {
                block12: {
                    JsonObjectUtil.longValue = VectorUtil.calcUtil3_2(7252113423384323637L, 4738689311163821735L, MethodHandles.lookup().lookupClass()).calcLong_10(147701781294249L);
                    var14 = JsonObjectUtil.longValue ^ 25105421390560L;
                    JsonObjectUtil.listOfObject = new Object[58];
                    JsonObjectUtil.listOfString_6 = new String[58];
                    JsonObjectUtil.doVoid_756();
                    JsonObjectUtil.map = new HashMap<K, V>(13);
                    JsonObjectUtil.setInt_28(92);
                    var5_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var14 >>> 56);
                    for (var6_2 = 1; var6_2 < 8; ++var6_2) {
                        v2 = v2;
                        v2[var6_2] = (byte)(var14 << var6_2 * 8 >>> 56);
                    }
                    var5_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                    var12_3 = new String[17];
                    var10_4 = 0;
                    var9_5 = "\u00a9\u0090\u009b\u0085k\u0017I\u00a58\u0085a\u00a0\u00cc7\u00e1\u0010rB\u00f9\u00f4\u00fb\u009c\u001b\u0091D\u00f6\u0094;B\u00a9\u0016\u00d6 ^\u00bb\u00da\u0091x\u0092\\y\u00fb\u00e1b\u00c1\u00f5\u0001xp\u00b5\u00c8\u00a3\u0003Y\u0096\u0016\u00bd\u00fax\u00fd\u00bd\u0013:\u00d8\u008e \u0004\u00fc>X\u00c2D\u00f3\u00ba\u00f4<Y\t\u00e4\u001a\u0087\u00c2\u00fe\u001dh\u00db\u00e4\u00c0O\u000f\u00e6e\u0091\u001e{\u00a1\u00e58\u0010i\u00ba\u00de@\u00b1\u001br\u00dbd\u001e\u008a\u00d7Y\u0094\u00f6\u00d90}\u00b8\u00f8\u001b\u00d7\u009c\u0081\u00fd\u00d6\u0089\"c\u0095y\u00b7&\u00ac\u00c0R\u007f\u0011V\u0094\t\u00e1\u0005*\u0097\u00b9\u00b0\f\u00ea\u008a<Py\u00bf<l\u00e3\u00a0\u00ab&\u00b0h\u009d\u0013\u00e3\u0018\u000f\u0084\u00ea\u00c4\t\u00f1B\u0099\u00b7\u00db\u0082xc\u00bc\u00ddYf\u00d1m\u0095\u00c7\u00c5\u00f7\u009d\u0018:{\u00fb\u00cb\u000b\u00e0vp\u00d0P\u00aa\u00d4`U\u0092\u008bB1\u00e0$\u00ec\u00da\u0091l\u0010\u00c3\u00e0y\u00a7\u00eb\u0012\u0098/\u0003\u00c1M\u00d7\u001b\u0086\u0089\u000f\u0010\u00b0PGz`$\u0089k\u00c5k\u00110~\u0088\u00be/ v\u00a4\u00ffK\u00d2\u00e1(\u0096B\u0014\u00f0#yi\u0001DB\u0001D&\u00d2\u00fa\u00b1\u00e1\u008a\u00b5\u00c41XO\u00d3\u00f0\u0010X\u000b\u000e:\u00f1}r\u00fa\u00e3\u00e0\u00b2}5n(B \u00b0\u0087\u00e4\u00ae\u00a0\u00bc\u00ec\u00d2\u00b3JK\u00eaW\u0098\u00a5\u00d9)EgC+6\u00e8Tf\u00d1\u00f3\u00df}\u00be\u00dao8E\u0019\u00e3\b\u00a2Wp \u00fb\u001ciW\u008b~\u00f7U]\u00b2\u00d5Vx\u00ea\u00e01\u00f1\u00bb\u0006 \u00cbo\u00cd\u00f1V9iO\u00c8\u00e8\u0096\u00e9g\u00b1*\u00de\u001fPa\u00c5\r\u0081N\u001e\u0005E\f?\u0010\u00da~i;\u00a7\u0007\u00c9?\u00bd!\u0014e\u00bb\u00f9\u0091\u00d0 <V\u0014n\u008e\u0083+\u000f\u00a1\u0091\u00e2ot\u00df,z\u0018\u00ads\u00e8\u008fIf@x\u0005\u0012*\u0019Qn\u001e";
                    var11_6 = "\u00a9\u0090\u009b\u0085k\u0017I\u00a58\u0085a\u00a0\u00cc7\u00e1\u0010rB\u00f9\u00f4\u00fb\u009c\u001b\u0091D\u00f6\u0094;B\u00a9\u0016\u00d6 ^\u00bb\u00da\u0091x\u0092\\y\u00fb\u00e1b\u00c1\u00f5\u0001xp\u00b5\u00c8\u00a3\u0003Y\u0096\u0016\u00bd\u00fax\u00fd\u00bd\u0013:\u00d8\u008e \u0004\u00fc>X\u00c2D\u00f3\u00ba\u00f4<Y\t\u00e4\u001a\u0087\u00c2\u00fe\u001dh\u00db\u00e4\u00c0O\u000f\u00e6e\u0091\u001e{\u00a1\u00e58\u0010i\u00ba\u00de@\u00b1\u001br\u00dbd\u001e\u008a\u00d7Y\u0094\u00f6\u00d90}\u00b8\u00f8\u001b\u00d7\u009c\u0081\u00fd\u00d6\u0089\"c\u0095y\u00b7&\u00ac\u00c0R\u007f\u0011V\u0094\t\u00e1\u0005*\u0097\u00b9\u00b0\f\u00ea\u008a<Py\u00bf<l\u00e3\u00a0\u00ab&\u00b0h\u009d\u0013\u00e3\u0018\u000f\u0084\u00ea\u00c4\t\u00f1B\u0099\u00b7\u00db\u0082xc\u00bc\u00ddYf\u00d1m\u0095\u00c7\u00c5\u00f7\u009d\u0018:{\u00fb\u00cb\u000b\u00e0vp\u00d0P\u00aa\u00d4`U\u0092\u008bB1\u00e0$\u00ec\u00da\u0091l\u0010\u00c3\u00e0y\u00a7\u00eb\u0012\u0098/\u0003\u00c1M\u00d7\u001b\u0086\u0089\u000f\u0010\u00b0PGz`$\u0089k\u00c5k\u00110~\u0088\u00be/ v\u00a4\u00ffK\u00d2\u00e1(\u0096B\u0014\u00f0#yi\u0001DB\u0001D&\u00d2\u00fa\u00b1\u00e1\u008a\u00b5\u00c41XO\u00d3\u00f0\u0010X\u000b\u000e:\u00f1}r\u00fa\u00e3\u00e0\u00b2}5n(B \u00b0\u0087\u00e4\u00ae\u00a0\u00bc\u00ec\u00d2\u00b3JK\u00eaW\u0098\u00a5\u00d9)EgC+6\u00e8Tf\u00d1\u00f3\u00df}\u00be\u00dao8E\u0019\u00e3\b\u00a2Wp \u00fb\u001ciW\u008b~\u00f7U]\u00b2\u00d5Vx\u00ea\u00e01\u00f1\u00bb\u0006 \u00cbo\u00cd\u00f1V9iO\u00c8\u00e8\u0096\u00e9g\u00b1*\u00de\u001fPa\u00c5\r\u0081N\u001e\u0005E\f?\u0010\u00da~i;\u00a7\u0007\u00c9?\u00bd!\u0014e\u00bb\u00f9\u0091\u00d0 <V\u0014n\u008e\u0083+\u000f\u00a1\u0091\u00e2ot\u00df,z\u0018\u00ads\u00e8\u008fIf@x\u0005\u0012*\u0019Qn\u001e".length();
                    var8_7 = 32;
                    var7_8 = -1;
lbl24:
                    // 2 sources

                    while (true) {
                        v3 = ++var7_8;
                        v4 = var9_5.substring(v3, v3 + var8_7);
                        v5 = -1;
                        break block12;
                        break;
                    }
lbl29:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = JsonObjectUtil.calcString_706(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        var9_5 = "\u00de\u00e1;\u00c3\u00fb\u00b6\u00a3\u0004sd\u0082:gN\ro\u000bd\u0083\u00e20\u008d\u00d24\u00f9m5\u00b5\u0011\u00cep\u00c3(\u00c9\u0018\u0098\u0015\u00fak\u00c0\u009a\u00a0\u00a29\u00cdD\u0005h\u0010G?\u00af\u00ad\u0002\u00f7\u00b4\u0095\u00ee\u00bal\u00d4\u00ccc;\u0092";
                        var11_6 = "\u00de\u00e1;\u00c3\u00fb\u00b6\u00a3\u0004sd\u0082:gN\ro\u000bd\u0083\u00e20\u008d\u00d24\u00f9m5\u00b5\u0011\u00cep\u00c3(\u00c9\u0018\u0098\u0015\u00fak\u00c0\u009a\u00a0\u00a29\u00cdD\u0005h\u0010G?\u00af\u00ad\u0002\u00f7\u00b4\u0095\u00ee\u00bal\u00d4\u00ccc;\u0092".length();
                        var8_7 = 48;
                        var7_8 = -1;
lbl38:
                        // 2 sources

                        while (true) {
                            v6 = ++var7_8;
                            v4 = var9_5.substring(v6, v6 + var8_7);
                            v5 = 0;
                            break block12;
                            break;
                        }
                        break;
                    }
lbl43:
                    // 1 sources

                    while (true) {
                        var12_3[var10_4++] = JsonObjectUtil.calcString_706(var13_9).intern();
                        if ((var7_8 += var8_7) < var11_6) {
                            var8_7 = var9_5.charAt(var7_8);
                            ** continue;
                        }
                        break block13;
                        break;
                    }
                }
                var13_9 = var5_1.doFinal(v4.getBytes("ISO-8859-1"));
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
            JsonObjectUtil.listOfString_4 = var12_3;
            JsonObjectUtil.listOfString_5 = new String[17];
            var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
            v7 = SecretKeyFactory.getInstance("DES");
            v8 = new byte[8];
            v9 = v8;
            v8[0] = (byte)(var14 >>> 56);
            for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                v9 = v9;
                v9[var1_11] = (byte)(var14 << var1_11 * 8 >>> 56);
            }
            break block14;
lbl69:
            // 1 sources

            while (true) {
                continue;
                break;
            }
        }
        var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
        var2_12 = 7353216529842639606L;
        var4_13 = var0_10.doFinal(new byte[]{(byte)(var2_12 >>> 56), (byte)(var2_12 >>> 48), (byte)(var2_12 >>> 40), (byte)(var2_12 >>> 32), (byte)(var2_12 >>> 24), (byte)(var2_12 >>> 16), (byte)(var2_12 >>> 8), (byte)var2_12});
        ** while (true)
        JsonObjectUtil.longValue_1 = ((long)var4_13[0] & 255L) << 56 | ((long)var4_13[1] & 255L) << 48 | ((long)var4_13[2] & 255L) << 40 | ((long)var4_13[3] & 255L) << 32 | ((long)var4_13[4] & 255L) << 24 | ((long)var4_13[5] & 255L) << 16 | ((long)var4_13[6] & 255L) << 8 | (long)var4_13[7] & 255L;
        JsonObjectUtil.listOfString_4[2] = "I\u0081T\u0098\u00c5\u00ec\u00b0,\u008d\u00bb\u00e9!\u009e\u00ed\u00f7\u00e3";
        JsonObjectUtil.listOfString_4[8] = "~Zz\u00c2\u00ad7\u0094_";
        JsonObjectUtil.listOfString_4[10] = "\u00abs2\u0095\u00a7It:";
        JsonObjectUtil.listOfString_4[11] = "*\u00aa|~\u008c\u0091(\u00ae\u00f4\u00a5F\u0097\u0099|\u00e5\u00a9";
        JsonObjectUtil.listOfString_4[15] = "\u0091}\u009fH\u00aeV\u00f5\u00b9l6/_\u00d4@Q\u00c8\u00bf]!\u00c6a\u00c9\u009d\u00c4\u0097#y\u00eao\u0089fM";
        JsonObjectUtil.listOfString_6[1] = "java/lang/Integer";
        JsonObjectUtil.listOfString_6[6] = "java/lang/Boolean";
        JsonObjectUtil.listOfString_6[18] = "java/lang/Void";
        JsonObjectUtil.listOfString_6[26] = "java/lang/Character";
    }

    private static IdentifierException calcclass_151_358(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_706(byte[] byArray) {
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

    private static String calcString_707(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x17AA;
        if (listOfString_5[n2] == null) {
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
            byte[] byArray2 = listOfString_4[n2].getBytes("ISO-8859-1");
            JsonObjectUtil.listOfString_5[n2] = JsonObjectUtil.calcString_706(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_5[n2];
    }

    private static Object calcObject_918(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonObjectUtil.calcString_707(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1040(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_916(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (listOfString_6[n3] != null) {
            return n3;
        }
        Object object = listOfObject[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 12;
            case 2 -> 40;
            case 3 -> 33;
            case 4 -> 58;
            case 5 -> 37;
            case 6 -> 28;
            case 7 -> 39;
            case 8 -> 1;
            case 9 -> 30;
            case 10 -> 27;
            case 11 -> 2;
            case 12 -> 10;
            case 13 -> 51;
            case 14 -> 43;
            case 15 -> 53;
            case 16 -> 5;
            case 17 -> 61;
            case 18 -> 6;
            case 19 -> 7;
            case 20 -> 50;
            case 21 -> 55;
            case 22 -> 22;
            case 23 -> 59;
            case 24 -> 57;
            case 25 -> 54;
            case 26 -> 52;
            case 27 -> 45;
            case 28 -> 18;
            case 29 -> 16;
            case 30 -> 26;
            case 31 -> 48;
            case 32 -> 46;
            case 33 -> 41;
            case 34 -> 38;
            case 35 -> 56;
            case 36 -> 29;
            case 37 -> 0;
            case 38 -> 47;
            case 39 -> 21;
            case 40 -> 44;
            case 41 -> 17;
            case 42 -> 11;
            case 43 -> 63;
            case 44 -> 4;
            case 45 -> 32;
            case 46 -> 49;
            case 47 -> 25;
            case 48 -> 3;
            case 49 -> 60;
            case 50 -> 8;
            case 51 -> 9;
            case 52 -> 62;
            case 53 -> 31;
            case 54 -> 20;
            case 55 -> 14;
            case 56 -> 36;
            case 57 -> 19;
            case 58 -> 15;
            case 59 -> 34;
            case 60 -> 24;
            case 61 -> 42;
            case 62 -> 13;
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
        JsonObjectUtil.listOfString_6[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_756() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "z+J|tgf1H nsv2\u00031j{p7Y|o\u007fe5\u0003\u03da";
        objectArray[1] = Integer.TYPE;
        JsonObjectUtil.listOfString_6[1] = "java/lang/Integer";
        objectArray[2] = "\u000bJ\n`g\u0011\u0000E\u001b/\u001a\t\u0013B\u0012f";
        objectArray[3] = "\u0000'\"2s?\u001e/8}\u001c8\u0018'- ";
        objectArray[4] = "H~\u0000_hA=^\u000bPy\u000e\\P\u0000[}T(";
        objectArray[5] = ")m\u001fK\u0014'\\M\u0014D\u0005h=C\u001fO\u00012I";
        objectArray[6] = Boolean.TYPE;
        JsonObjectUtil.listOfString_6[6] = "java/lang/Boolean";
        objectArray[7] = "\u001a=\u0000R_no\u001d\u000b]N!\u0012\u0005\u0018ZGhz";
        objectArray[8] = "G\u0006XuHkY\u000eB:)|G\u0002M`\u0015";
        objectArray[9] = "kO'\u001ds\u0006`@6R\u0012\bkK2\b";
        objectArray[10] = "Z\u0012Yn\u00124Z\u0012N2\u001e;@YN,\u001e.G(\u001cuN";
        objectArray[11] = "\u0015m\u0018BlK`M\u0013M}\u0004\u001dU\u0000JtMu";
        objectArray[12] = "p\u0007\u000fV\u001a\u001a\u0005'\u0004Y\u000bUx?\u0017^\u0002\u001c\u0010";
        objectArray[13] = "?<WQ\u0002\nJ\u001c\\^\u0013E7\u0004OY\u001a\f_";
        objectArray[14] = "$\u001d$#=\u001d$\u001d3\u007f1\u0012>V3a1\u00079'a8e";
        objectArray[15] = "'d\\pGs'dK,K|=/K2Ki:^\u001ej\u0012#";
        objectArray[16] = "\u001b\bY#Y\u0010\u0007\u0012[\u007fC\u0004\u0017\u0011\u0010nD\u0017\u0011TMh_\u0011\u001d\u0014Y#x\u0000\u0000\u000eWcL";
        objectArray[17] = "\u000elFk\u0016\t\u0002dG _\u0001\u001elEk;\u0015\u0002mj7\u0003\u0007\u0014";
        objectArray[18] = Void.TYPE;
        JsonObjectUtil.listOfString_6[18] = "java/lang/Void";
        objectArray[19] = "GH]%M\u001bK@\\n\u0004\u0013WH^%`\u0007KI\u007fi@\u0011GS";
        objectArray[20] = "A\f^vnTM\u0004_='\\Q\f]vCHM\rv4lVG\rG";
        objectArray[21] = "Uvi\u0000\u00074Ilk\\\u001d Yo M\u0019(_jz\u0000\u001c,Jh \u0152";
        objectArray[22] = "EI)g}\u001fYS+;g\u000bIP`*c\u0003OU:g\u03cb";
        objectArray[23] = "!I\u0011Xa}*F\u0000\u0017\u0006\u007f?M\u0000\\=";
        objectArray[24] = "K\u0007'S\u007f9>',\\nv_)'Wj,+";
        objectArray[25] = ".)J@lf[\tAO}):\u0007JDysN";
        objectArray[26] = Character.TYPE;
        JsonObjectUtil.listOfString_6[26] = "java/lang/Character";
        objectArray[27] = "\t@M#\u0012>|`F,\u0003q\u001dnM'\u0007+i";
        objectArray[28] = "s)Xu\u0004n':\u001e;fy.\u001e]0\u0007c&ECv\u001f}5$P%];I|Lp\u001a}pz\u001bw\u0000\u0005";
        objectArray[29] = "\t\u0000Ik@\u0002Z\u0016Q\t\u044bkG\u0017EoM\u0010@\u001eW\t";
        objectArray[30] = "FC\u0013O\u000eG@\u0014\u0014Uv\u0015\u001fGSz\n~\u0000H@U\t\u0005\u0007AR3\u0017F\u0006\u0013I\t\u0014\u0015\u001cB)";
        objectArray[31] = "L5\fOIT\u001dk\u0011\u001d-ZJ`\tOjJ#{\u0012KK[X|\u001bY-K\u0012|\u0019F]\u001aLaK\"";
        objectArray[32] = "\u001a\u0004\u0015\u0014\u0017wI\u0012\rv\u0144\u001e\u0012\u0018J\n\u001d'\u0014OM\u0010";
        objectArray[33] = "\u0005E\u000ft;)VS\u0017\u0016\u03d6@KR\u0003p6;L[\u0011\u0016";
        objectArray[34] = "a{\u0006yYag!\u001277yauoqZ*qaVw\r-k\u0019\u0002tEk6(U3Or\rr\u00115Yoqi\u0012pI\u0010";
        objectArray[35] = "v\u000bwv-lcRbuF\u01fa\u001cWeqy&w\u0006zq8\u001ew\u0015a}9bl\u0016$mF";
        objectArray[36] = "\u001dYfHXp\u001dE>U4.IX?*VrY[#KE!\u001b\u001d_UR'F\\$R[5 ";
        objectArray[37] = "#OY|m\u0007pYA\u001e\u01ffn#ZM%\"\b)G\u0003`";
        objectArray[38] = ":qQrOOigI\u0010\u00fb&2m\u000elE\u001f4:\tv";
        objectArray[39] = "aS\u007f[eH5@9\u0015\u0007C2Df/`O6?dX~['^w\u000b<\u001d[@`\ra\\ Gi\u001f\u0007";
        objectArray[40] = "pY5\u0000_IpEm\u001d3\u001a4^e\u0006HwsYb\u0018K\u001aq]4\t3I7Mv\u001a^K3\u001bgb\u000f\u000e/\u001c4\t^\u0011/]\f";
        objectArray[41] = "W\u0001d\u007f?2\u0004\u0017|\u001d\u012f[_\u001d;a5bYJ<{";
        objectArray[42] = "m_S;p\b>IKYkab_S%9\f<KU#\u0002_-KJbo\u00019MLY";
        objectArray[43] = "\fPfL#3\bQlNR=\u0002Ootnn_\u0017\u0017\u001a?l\u0019R.\u001chk\u0003*";
        objectArray[44] = "tGW!^.'QOC\u04dfGtRCx\u0011!~O\r=";
        objectArray[45] = "H\f |**]U5\u007fA\u0383\"P2{~`I\u0001-{?X";
        objectArray[46] = "^+\u000e> R\r=\u0016\\\u01df;V7Q *\u0002P`V:";
        objectArray[47] = "u\u0001c\u0016\\8&\u0017{t\u041bQu\u0014wO\u00137\u007f\t9\n";
        objectArray[48] = "U!\u000eIF\u000b\u0019:I\r6\u000e\t!\u0016\u0017Z<]cHO\rk\r'\u0007\u001fG\u000e\t&\r\u001d6";
        objectArray[49] = "R\u0005Kgw\u0018_\u0010\u0011?\u0017\bT\u0016(az[D\u0002\u0011g-\\^zC&j\u000fG\u0006X%/\u001f8";
        objectArray[50] = "\u001e\u0004L~eVM\u0012T\u001c\u01fb?\u0016\u0018\u0013`o\u0006\u0010O\u0014z";
        objectArray[51] = "{\u001dOQ[G}G[\u001f5_{\u0013~\u001aRNz\u0005Z\u00115\u000fzEZ\u0018\f\t-B@`\f[-\u0003^Y\n\f*\u0019&\u000bKKy\u0000Z\u0010H\u000ei\u007f";
        objectArray[52] = "\u001dmR\u0015/\u0010N{Jw:ySz^\u0011\"\u0002TsLw6\u0007QrH\u000b-\u0004\u0014b7";
        objectArray[53] = "8~\u000f\u0014\u001d\rlmIZ\u007f\u000b{o\u001fO\u0004f`.\u000fS\u0003\u0007s}M\u0015\u007f\u0004>k\u000eW\u001e\u0017m)H+C\u001f`-N@\u0012\u0000`lv";
        objectArray[54] = ":[\u0018K \u0014<\f\u001fQXInPMK8-|PKQ'V{YY7";
        objectArray[55] = "\u0017w91hE\u00004 {X\u0107z5&q$VC3qv>.Caq7 \u0017E6v-X";
        objectArray[56] = "G\u001d[~\u0013b\u0017]\u001asc\u02e9)ZN/\u001f}\u0010\\\u0019(\u0005\u0005\u0010\u000e\u0019i\u001b<\u0016Y\u001esc";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "\u001e\u0010z\u0014\u001fGM\u0006bv\u055c.\u001e\u0005nMPH\u0014\u0018 \b";
    }

    private static Class calcClass_670(long l, long l2) {
        Class<?> clazz = null;
        int n = JsonObjectUtil.calcInt_916(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            JsonObjectUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_6[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2010(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2011(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2012(long l, long l2) {
        int n = JsonObjectUtil.calcInt_916(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_6[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonObjectUtil.calcClass_670(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonObjectUtil.calcClass_670(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonObjectUtil.calcField_2010(clazz3, string2, clazz2)) != null) {
                    JsonObjectUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonObjectUtil.calcField_2011(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonObjectUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonObjectUtil.calcClass_670(686765478492156L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2010(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2011(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2012(long l, long l2) {
        int n = JsonObjectUtil.calcInt_916(l, l2);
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
                String string2 = listOfString_6[n];
                int n3 = string2.indexOf(8);
                clazz3 = JsonObjectUtil.calcClass_670(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonObjectUtil.calcClass_670(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonObjectUtil.calcMethod_2010(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonObjectUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonObjectUtil.calcClass_670(686765478492156L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonObjectUtil.calcMethod_2011(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonObjectUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonObjectUtil.calcClass_670(686765478492156L, 0L);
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

    private static MethodHandle calcMethodHandle_670(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ff' || c == '\u00c5' || c == 'W' || c == '\u00ca') {
                field = JsonObjectUtil.calcField_2012(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c5' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'W' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = JsonObjectUtil.calcMethod_2012(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_919(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonObjectUtil.calcMethodHandle_670(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1041(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(JsonObjectUtil.class, "calcObject_918", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonObjectUtil.class, "calcObject_919", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

