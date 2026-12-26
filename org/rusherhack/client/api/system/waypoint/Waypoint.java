/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system.waypoint;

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
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec3;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.Vec3Util2;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Waypoint
implements INamed,
JsonSerializable {
    private Vec3 Vec3;
    private String string;
    private boolean boolValue;
    private String string_1;
    private Dimension dimension;
    private static Setting[] listOfSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public Waypoint(String string, String string2, Vec3 VanillaChestLoot, Dimension object) {
        block0: {
            long l = longValue ^ 0x63BBC99E4158L;
            Waypoint waypoint = object2;
            Object object2 = object;
            object = waypoint;
            Setting[] settingArray = Waypoint.getSettingArray_5();
            Object object3 = object;
            Object object4 = object;
            ((Waypoint)object).boolValue = 5 >> 2;
            ((Waypoint)object4).string = string;
            ((Waypoint)object4).string_1 = string2;
            ((Waypoint)object3).Vec3 = VanillaChestLoot;
            ((Waypoint)object3).dimension = object2;
            Setting[] settingArray2 = settingArray;
            if (!Setting.isEnabled_2549()) break block0;
            Waypoint.setSettingArray_5(new Setting[3]);
        }
    }

    public void setEnabled(boolean bl) {
        long l = longValue ^ 0x72057A321581L;
        boolean bl2 = bl;
        Waypoint waypoint = this;
        waypoint.boolValue = bl2;
    }

    public Vec3 getPos() {
        long l = longValue ^ 0x7137DB030160L;
        return this.Vec3;
    }

    @Override
    public String getName() {
        long l = longValue ^ 0x22110CD29BEEL;
        return this.string;
    }

    public String getServer() {
        long l = longValue ^ 0x6E4172CF5F8EL;
        return this.string_1;
    }

    public void setName(String object) {
        long l = longValue ^ 0x7BDC6537F2C1L;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).string = object2;
    }

    @Override
    public JsonElement serialize() {
        long l = longValue ^ 0x499D086AB206L;
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = new JsonObject();
        Setting[] settingArray = Waypoint.getSettingArray_5();
        long cfr_ignored_0 = 0x165D9426CE038E13L ^ l;
        Waypoint waypoint3 = waypoint2;
        long cfr_ignored_1 = 0x2376C649A56C5755L ^ l;
        Waypoint waypoint4 = waypoint2;
        Waypoint waypoint5 = waypoint2;
        long cfr_ignored_2 = 0x4F711965258091A4L ^ l;
        long cfr_ignored_3 = 0x3C8580F1FD8F66CL ^ l;
        waypoint2.addProperty("name", waypoint.string);
        waypoint5.addProperty(Vec3Util2.calcString_208("+P*C=G"), waypoint.string_1);
        waypoint5.addProperty(SubscriberBase.calcString_1213("?"), waypoint.Vec3.x);
        waypoint4.addProperty(Vec3Util2.calcString_208("L"), waypoint.Vec3.y);
        waypoint4.addProperty(SubscriberBase.calcString_1213("="), waypoint.Vec3.z);
        waypoint3.addProperty(Vec3Util2.calcString_208("Q1X=[+\\7["), waypoint.dimension.name());
        waypoint3.addProperty(SubscriberBase.calcString_1213("\"&&*+-#"), waypoint.boolValue);
        if (settingArray == null) {
            Setting.setBool_49(!Setting.isEnabled_2549());
        }
        return waypoint3;
    }

    public boolean isEnabled() {
        long l = longValue ^ 0x112406D59116L;
        return this.boolValue;
    }

    public void setServer(String object) {
        long l = longValue ^ 0x6E03668F92FAL;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).string_1 = object2;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = object;
        object = waypoint;
        return (3 ^ 3) != 0;
    }

    public void setPos(Vec3 object) {
        long l = longValue ^ 0x344415280CD5L;
        Waypoint waypoint = waypoint2;
        Waypoint waypoint2 = object;
        object = waypoint;
        object.Vec3 = waypoint2;
    }

    public Dimension getDimension() {
        long l = longValue ^ 0x6CF2EEF72A0DL;
        return this.dimension;
    }

    public void setDimension(Dimension object) {
        long l = longValue ^ 0x38DD38555C6L;
        Waypoint waypoint = object2;
        Object object2 = object;
        object = waypoint;
        ((Waypoint)object).dimension = object2;
    }

    public static void setSettingArray_5(Setting[] settingArray) {
        listOfSetting = settingArray;
    }

    public static Setting[] getSettingArray_5() {
        return listOfSetting;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                Waypoint.longValue = VectorUtil.calcUtil3_2(-6105773609729959815L, -1905455899911719613L, MethodHandles.lookup().lookupClass()).calcLong_10(245026340816825L);
                var9 = Waypoint.longValue ^ 67992426884988L;
                Waypoint.listOfObject = new Object[42];
                Waypoint.listOfString_2 = new String[42];
                Waypoint.doVoid_129();
                Waypoint.map = new HashMap<K, V>(13);
                Waypoint.setSettingArray_5(new Setting[2]);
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
                var7_3 = new String[4];
                var5_4 = 0;
                var4_5 = "\u008a\u0089\u00e4\u00f9\u00b2C\u00e6\u0003\u00b0\u0090\u00db\u00b3\u00f0Q\u008a\u00ee\u0010\u0013\u00d3\u001f\u00f6rj\u00e6\u00f3\u00d5\u00aa_1\u00ed\u00ae\u0094\u00cc";
                var6_6 = "\u008a\u0089\u00e4\u00f9\u00b2C\u00e6\u0003\u00b0\u0090\u00db\u00b3\u00f0Q\u008a\u00ee\u0010\u0013\u00d3\u001f\u00f6rj\u00e6\u00f3\u00d5\u00aa_1\u00ed\u00ae\u0094\u00cc".length();
                var3_7 = 16;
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
                    var7_3[var5_4++] = Waypoint.calcString_80(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "\u008d\u00e8&\u00cd\u008b\u009c+\u00aez\u00c7\u00eb\u0091\u00d43\u008f\u00ad\u00ef\u0086\u00e83\u00de\u00d6\u00b4\u00af\u0001\u00aa\u00b65qSl\u00af\u0010\u00c8\u00cd\u00c0G\u00a3q\u0002}\u00cf&\u00c8\u0085\u00ffxM\u008d";
                    var6_6 = "\u008d\u00e8&\u00cd\u008b\u009c+\u00aez\u00c7\u00eb\u0091\u00d43\u008f\u00ad\u00ef\u0086\u00e83\u00de\u00d6\u00b4\u00af\u0001\u00aa\u00b65qSl\u00af\u0010\u00c8\u00cd\u00c0G\u00a3q\u0002}\u00cf&\u00c8\u0085\u00ffxM\u008d".length();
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
                    var7_3[var5_4++] = Waypoint.calcString_80(var8_9).intern();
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
        Waypoint.listOfString = var7_3;
        Waypoint.listOfString_1 = new String[4];
        Waypoint.listOfString[1] = "\u0092\u00a4*D\u00cf\"\u00e7I";
        Waypoint.listOfString_2[3] = "java/lang/Boolean";
        Waypoint.listOfString_2[7] = "java/lang/Void";
        Waypoint.listOfString_2[9] = "java/lang/Double";
    }

    private static IdentifierException calcclass_151_64(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_80(byte[] byArray) {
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

    private static String calcString_81(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5D96;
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
            Waypoint.listOfString_1[n2] = Waypoint.calcString_80(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_158(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Waypoint.calcString_81(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_161(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_135(long l, long l2) {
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
            case 0 -> 46;
            case 1 -> 62;
            case 2 -> 40;
            case 3 -> 6;
            case 4 -> 37;
            case 5 -> 3;
            case 6 -> 21;
            case 7 -> 38;
            case 8 -> 61;
            case 9 -> 27;
            case 10 -> 23;
            case 11 -> 29;
            case 12 -> 33;
            case 13 -> 55;
            case 14 -> 58;
            case 15 -> 28;
            case 16 -> 59;
            case 17 -> 34;
            case 18 -> 44;
            case 19 -> 16;
            case 20 -> 60;
            case 21 -> 31;
            case 22 -> 63;
            case 23 -> 45;
            case 24 -> 53;
            case 25 -> 35;
            case 26 -> 0;
            case 27 -> 26;
            case 28 -> 18;
            case 29 -> 9;
            case 30 -> 15;
            case 31 -> 14;
            case 32 -> 52;
            case 33 -> 20;
            case 34 -> 48;
            case 35 -> 56;
            case 36 -> 50;
            case 37 -> 36;
            case 38 -> 32;
            case 39 -> 2;
            case 40 -> 39;
            case 41 -> 8;
            case 42 -> 13;
            case 43 -> 10;
            case 44 -> 12;
            case 45 -> 41;
            case 46 -> 49;
            case 47 -> 5;
            case 48 -> 43;
            case 49 -> 51;
            case 50 -> 47;
            case 51 -> 25;
            case 52 -> 1;
            case 53 -> 30;
            case 54 -> 22;
            case 55 -> 42;
            case 56 -> 24;
            case 57 -> 54;
            case 58 -> 17;
            case 59 -> 7;
            case 60 -> 57;
            case 61 -> 11;
            case 62 -> 19;
            default -> 4;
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
        Waypoint.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_129() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "/uX5XS3oZiBG#l\u0011xFO%iK5KV))LbYR%j\u0011lK_0hVu^\b\u0017fFkEO.s";
        objectArray[1] = "3\u001eB\u001f\u001763\u001eUC\u001b9)UU]\u001b,.$\u0004\u0005I";
        objectArray[2] = "s\u0016*\u0002:Yo\f(^ M\u007f\u000fcO'^yJ>I<Xu\n*\u0002\u001bIh\u0010$B/";
        objectArray[3] = Boolean.TYPE;
        Waypoint.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "\"Gc<Kv.Obw\u0002~2G`<fj.FApF|\"\\";
        objectArray[5] = "\u0004Rk5Ot\u000f]zz2l\u001cZs3";
        objectArray[6] = "#v|0\u000bv(ym\u007fko$uo#";
        objectArray[7] = Void.TYPE;
        Waypoint.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = ":\u0004UQ[#1\u000bD\u001e1 %\u0007OU";
        objectArray[9] = Double.TYPE;
        Waypoint.listOfString_2[9] = "java/lang/Double";
        objectArray[10] = "'Hf:La;RdfVu+Q/wR}-Tu:_d!\u0014t`Wx;\u0014nvTq+Nr:z}%_ogW{&";
        objectArray[11] = "\u0001N\u0013sXZ\nA\u0002<4Y\u0004C\u0000s\u0018";
        objectArray[12] = "?I#<D@#S!`^T3PjqZ\\5U0<_X Wj`S[4^6<\u0517";
        objectArray[13] = "\u0004\f3\u0016V\u0015-5/\fTI7!?\u000f\u001fX029JB^+45\nV\u0015\f%(\u0010XU8{";
        objectArray[14] = "KR#x\"hKR4$.gQ\u00194:.rVhfc~";
        objectArray[15] = "x':e\u001a d=89\u00004t>s(\u0007'r{8=\r;c{.>\n&t'4)\r{D ?8\u000b'~789*4d0";
        objectArray[16] = "\u0002\u0014]\u0003\u000bM+-A\u0019\t\u001119Q\u001aB\u00006*W_\u001f\u0006-,[\u001f\u000bM\n=F\u0005\u0005\r>c";
        objectArray[17] = "\t(\u000e3T=\u0005 \u000fx\u001d5\u0019(\r3y!\u0005)&qV?\u000f)\u0017";
        objectArray[18] = "H\u001ej?\u0014\u0000C\u0011{pu\u000eH\u001a\u007f*";
        objectArray[19] = "?IE\t&gi@MYI\u0519\u0006\b@\u000e-`cV\u0011Jv\u0018";
        objectArray[20] = "gT\u0013NC>n[\\%_+\u007fJGAE4h+E\u0014\u001475EOFJ)\u0005";
        objectArray[21] = "n\rSbV!g\u0002\u001c\t\u026cY5\u001e\u000bsU'w\u0000^u";
        objectArray[22] = "|(c\t m%4f\u0005A{*4Q\u0011&j+\"u\u001aA);)q\f1`9&wk}{w4b\r=i{=\tV,yzbg\t-r{X";
        objectArray[23] = "LM=ZZM@\u0004&\u001d<U\u0018Q)\b{Eq\u000b/\f\u0000ROJm\u001eR+LM=ZZM@\u0004&\u001d<";
        objectArray[24] = "\nQ\b/ 6HO])D&RP\t9\u0013q\b\u0000WUz3Z\u0001\u0014k;qHS";
        objectArray[25] = "\u00078zzUFZ?n2oMQ3sKTVI.y;\u001dTF(\u001e";
        objectArray[26] = "J|#\u0010`RIrh\u0012X\u0015\u001cd.\u0005\u001f\u0005u::P<\u0013\u0010dk\u0014gkJ|#\u0010`RIrh\u0012X";
        objectArray[27] = "?tH\bVr}|UBn\u01e3\u000f6S\u000b\u0016h\u007f\u007fQ\u0004\u0010\u000f4p_\u0002\t\u007f}rP\u0004n";
        objectArray[28] = "T*/z\u001cS]%`\u0011\u009b+\r(ci\u001c[D*lo";
        objectArray[29] = ">CrSY\u000fg_w_8\u0019h_@K_\biId@8KyB`VH\u0002{Mf1\u0003\ruK\u007fAJ\u000fzM\u0018\fU\u001b8\tvST\u001093";
        objectArray[30] = "6p\u001cC\u000f\u001c?\u007fS(\u04fcd>?QV\u0012\u00039kYLhY9d\u001d\u0012\u0006\u00068o\u001c(";
        objectArray[31] = "#T9|Cf*[v\u0017\u0155\u001ezVuoCn3Tzi";
        objectArray[32] = "lc\u0017\b7;elXc\u0214Cd,Z\u001d*$cxR\u0007P";
        objectArray[33] = "\u0014U?\u001b\nK\u001dZpp\u00043\u001f\u0012f\nQPOKg\u001amZNNxL\u000e\n\u0017Ohp";
        objectArray[34] = "\nj>B\\+\u0003eq)W>\u0013xyHR7\tgn)PbXd3GZ0\u0006z\u0003\u0013Rk\fmfM\u0003/W\u0015";
        objectArray[35] = "\u001e%<.\u0006>\u0017*sE\u0173FC4et[+\u001e3q<";
        objectArray[36] = "\u0019n\u0001\n:pOg\tZU\u01eb /\u0004\r1wEqUIj\u000f\u001dx\u0006\toaBy\r\bU";
        objectArray[37] = "JY4:{;\bGa<\u001f+\u0012X5,H|H\bh@!>\u001a\t(~`|\b[";
        objectArray[38] = "KO]9\"&\tQ\b?F6\u0013N\\/\u0011aI\u001e\u0000Cx#\u001b\u001fA}9a\tM";
        objectArray[39] = "\u000f\u001bxR\\\u000e\u0006\u001479avW\r}]C\u0013\t\\9\u0006";
        objectArray[40] = "ZIG*Jk\u0003UB&+}\fUu2Ll\rCQ9+/\u001dHU/[f\u001fGSH\u0014h\u0010A\u0015q\u0017f[C-uF\u007f\\\u0003C*Gt]9";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "Z%b\u0003E0L`h^,z0&~HT1@o|GRV\u000b`rAK&Bb}G,";
    }

    private static Class calcClass_129(long l, long l2) {
        Class<?> clazz = null;
        int n = Waypoint.calcInt_135(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            Waypoint.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_387(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_388(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_389(long l, long l2) {
        int n = Waypoint.calcInt_135(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = Waypoint.calcClass_129(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Waypoint.calcClass_129(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Waypoint.calcField_387(clazz3, string2, clazz2)) != null) {
                    Waypoint.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Waypoint.calcField_388(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Waypoint.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Waypoint.calcClass_129(1298661004287598L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_387(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_388(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_389(long l, long l2) {
        int n = Waypoint.calcInt_135(l, l2);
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
                clazz3 = Waypoint.calcClass_129(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Waypoint.calcClass_129(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Waypoint.calcMethod_387(clazz, string, clazz2, n2, classArray2)) != null) {
                        Waypoint.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Waypoint.calcClass_129(1298661004287598L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Waypoint.calcMethod_388(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Waypoint.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Waypoint.calcClass_129(1298661004287598L, 0L);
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

    private static MethodHandle calcMethodHandle_129(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'A' || c == 'K' || c == '\u00df' || c == 'S') {
                field = Waypoint.calcField_389(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'A' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'K' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00df' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = Waypoint.calcMethod_389(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'q' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_159(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Waypoint.calcMethodHandle_129(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_162(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(Waypoint.class, "calcObject_158", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Waypoint.class, "calcObject_159", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

