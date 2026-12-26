/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.FeaturelistHudElement;
import org.rusherhack.client.impl.JsonElementUtil;
import org.rusherhack.client.impl.ListHudElementUtil5;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class MacrolistHudElement
extends ListHudElement {
    private final BooleanSetting booleanSetting;
    private static final long longValue = VectorUtil.calcUtil3_2(-8268448113110257608L, -2780312466763885149L, MethodHandles.lookup().lookupClass()).calcLong_10(67870277876373L);
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public MacrolistHudElement() {
        long l = longValue ^ 0x30C54A2CB65CL;
        MacrolistHudElement macrolistHudElement = this;
        long cfr_ignored_0 = 0x2EE970B89614B1ADL ^ l;
        long cfr_ignored_1 = 0x58DEC0F4DA95D9DBL ^ l;
        super("MacroList");
        MacrolistHudElement macrolistHudElement2 = this;
        long cfr_ignored_2 = 0x572C261A52D96124L ^ l;
        macrolistHudElement2.booleanSetting = new BooleanSetting("Commands", (2 ^ 3) != 0);
        macrolistHudElement.setDescription(Scrollbar.calcString_118("p'O:On]\"PnS(\u001c7S;NnQ/_<S=\u001c/R*\u001c:T+U<\u001c%Y7^'R*O"));
        Setting[] settingArray = new Setting[2 ^ 3];
        settingArray[5 >> 3] = this.booleanSetting;
        macrolistHudElement.registerSettings(settingArray);
    }

    private boolean calcBool_97(JsonElementUtil jsonSerializable) {
        block5: {
            Object object;
            block4: {
                long l = longValue ^ 0x1EE7BAD375B4L;
                boolean bl = FeaturelistHudElement.isEnabled_790();
                MacrolistHudElement macrolistHudElement = object2;
                Object object2 = jsonSerializable;
                jsonSerializable = macrolistHudElement;
                object = object2 = (IKey)RusherHackAPI.getBindManager().getBindRegistry().get(object2);
                if (!bl) break block4;
                if (object == null) break block5;
                object = object2;
            }
            if (object != NullKey.INSTANCE) {
                return (4 ^ 5) != 0;
            }
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void tick() {
        var1_1 = MacrolistHudElement.longValue ^ 41347362060353L;
        var5_2 = this;
        v0 = FeaturelistHudElement.isEnabled_790();
        super.tick();
        var3_3 = v0;
        var4_4 = new ArrayList<JsonElementUtil>(JsonConfigurationUtil.jsonConfigurationUtil.getIBindableUtil().getList());
        var4_4.removeIf((Predicate<JsonElementUtil>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$tick$0(org.rusherhack.client.impl.JsonElementUtil ), (Lorg/rusherhack/client/impl/JsonElementUtil;)Z)((MacrolistHudElement)var5_2));
        this = var5_2.getMembers().iterator();
        while (this.hasNext()) {
            block4: {
                v1 = (ListHudElement$ListItem)this.next();
                if (!var3_3) break block4;
                v2 = v1 instanceof ListHudElementUtil5;
                if (!var3_3) ** GOTO lbl26
                if (!v2) continue;
                v1 = var6_5;
            }
            var7_6 = (ListHudElementUtil5)v1;
            var4_4.remove(var7_6.jsonElementUtil);
            if (var3_3) continue;
        }
        v3 = this = var4_4.iterator();
        while (true) {
            v2 = v3.hasNext();
lbl26:
            // 2 sources

            if (!v2) break;
            var6_5 = (JsonElementUtil)this.next();
            v3 = this;
            v4 = var5_2;
            v5 = var5_2;
            v5.add(new ListHudElementUtil5(v5, var5_2, var6_5));
        }
    }

    private /* synthetic */ boolean lambda$tick$0(JsonElementUtil jsonSerializable) {
        long l = longValue ^ 0x65DFEBA1C5C4L;
        boolean bl = FeaturelistHudElement.isEnabled_790();
        MacrolistHudElement macrolistHudElement = iNamed;
        INamed iNamed = jsonSerializable;
        jsonSerializable = macrolistHudElement;
        boolean bl2 = super.calcBool_97((JsonElementUtil)iNamed);
        if (bl) {
            if (!bl2) {
                return (2 ^ 3) != 0;
            }
            bl2 = false;
        }
        return bl2;
    }

    @Override
    public HudElement$Alignment getAlignment() {
        return super.getAlignment();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        listOfObject = new Object[51];
        listOfString_2 = new String[51];
        MacrolistHudElement.doVoid_726();
        map = new HashMap(13);
        long l = longValue ^ 0x16298DB28F98L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u00cb\u00aa\u0016.\u00a1\u00b8m\u00ce\u00aboN\u00eb\u0017\u0014\u008fF\u0015<\u008c\u009c\u00b2\u00bcC(\u0090\u00dbD-r_*7\u00d3\u00c5\u000f\u00c0`\u00a0\u00b7\u0015\u0001\u00a0\u0086uOO\u00cd\u00bat\u0095h\u009a\u00d6\u00db\u008b\u00be\u00b7\u009f*Z\u00ba\u00c9\u0093\u00c3\u008aL\u0099t\u00dd\u00d4H\u00b1\u0002\u001cg.\u00f3\u0018,\u00bb\u0018^w\u0011!\u001e\u00ca\u00aa\u008a\u00b8)\n\u00dc_a\u00e4v\u00cd\u00fe|\u009eu\u00bb\u0005\u00c1 \u00025\u00ad\u00d2\u00f2\u00df\u0003\u00b8\u00d2\u0015\u00c54B\u0091\u00dbL\u00b1cp\u00cb\u0085\u0092\u00bbfMk\u0007Fs\u00feL\u0018";
        int n2 = "\u00cb\u00aa\u0016.\u00a1\u00b8m\u00ce\u00aboN\u00eb\u0017\u0014\u008fF\u0015<\u008c\u009c\u00b2\u00bcC(\u0090\u00dbD-r_*7\u00d3\u00c5\u000f\u00c0`\u00a0\u00b7\u0015\u0001\u00a0\u0086uOO\u00cd\u00bat\u0095h\u009a\u00d6\u00db\u008b\u00be\u00b7\u009f*Z\u00ba\u00c9\u0093\u00c3\u008aL\u0099t\u00dd\u00d4H\u00b1\u0002\u001cg.\u00f3\u0018,\u00bb\u0018^w\u0011!\u001e\u00ca\u00aa\u008a\u00b8)\n\u00dc_a\u00e4v\u00cd\u00fe|\u009eu\u00bb\u0005\u00c1 \u00025\u00ad\u00d2\u00f2\u00df\u0003\u00b8\u00d2\u0015\u00c54B\u0091\u00dbL\u00b1cp\u00cb\u0085\u0092\u00bbfMk\u0007Fs\u00feL\u0018".length();
        int n3 = 80;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = MacrolistHudElement.calcString_661(byArray3).intern();
            if ((n4 += n3) >= n2) {
                listOfString = stringArray;
                listOfString_1 = new String[3];
                MacrolistHudElement.listOfString[1] = "\u00a1d^v\u009a\u00f7\u00b2<\u00e0\"?a\n\u00c7\u00d6-";
                MacrolistHudElement.listOfString_2[2] = "java/lang/Boolean";
                MacrolistHudElement.listOfString_2[7] = "java/lang/Void";
                return;
            }
            n3 = string.charAt(n4);
        }
    }

    private static IdentifierException calcclass_151_337(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_661(byte[] byArray) {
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

    private static String calcString_662(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x54F8;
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
            MacrolistHudElement.listOfString_1[n2] = MacrolistHudElement.calcString_661(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_873(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MacrolistHudElement.calcString_662(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_987(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_873(long l, long l2) {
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
            case 0 -> 56;
            case 1 -> 12;
            case 2 -> 14;
            case 3 -> 10;
            case 4 -> 61;
            case 5 -> 49;
            case 6 -> 33;
            case 7 -> 39;
            case 8 -> 28;
            case 9 -> 44;
            case 10 -> 3;
            case 11 -> 7;
            case 12 -> 46;
            case 13 -> 27;
            case 14 -> 51;
            case 15 -> 35;
            case 16 -> 34;
            case 17 -> 57;
            case 18 -> 41;
            case 19 -> 16;
            case 20 -> 45;
            case 21 -> 42;
            case 22 -> 9;
            case 23 -> 19;
            case 24 -> 17;
            case 25 -> 31;
            case 26 -> 47;
            case 27 -> 25;
            case 28 -> 6;
            case 29 -> 43;
            case 30 -> 26;
            case 31 -> 8;
            case 32 -> 5;
            case 33 -> 32;
            case 34 -> 4;
            case 35 -> 50;
            case 36 -> 20;
            case 37 -> 2;
            case 38 -> 58;
            case 39 -> 24;
            case 40 -> 1;
            case 41 -> 60;
            case 42 -> 54;
            case 43 -> 63;
            case 44 -> 55;
            case 45 -> 53;
            case 46 -> 37;
            case 47 -> 23;
            case 48 -> 38;
            case 49 -> 18;
            case 50 -> 59;
            case 51 -> 15;
            case 52 -> 36;
            case 53 -> 21;
            case 54 -> 11;
            case 55 -> 48;
            case 56 -> 0;
            case 57 -> 29;
            case 58 -> 30;
            case 59 -> 13;
            case 60 -> 40;
            case 61 -> 52;
            case 62 -> 62;
            default -> 22;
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
        MacrolistHudElement.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_726() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "*\u0018V\u0007lX6\u0002T[vL&\u0001\u001fJrD \u0004E\u0007w@5\u0006\u001f\u028f";
        objectArray[1] = "\u0015\u001aD\u0002@?\t\u0000F^Z+\u0019\u0003\rO^#\u001f\u0006W\u0002['\n\u0004\r\u01d7";
        objectArray[2] = Boolean.TYPE;
        MacrolistHudElement.listOfString_2[2] = "java/lang/Boolean";
        objectArray[3] = "$\u001aD e\u00068\u0000F|\u007f\u0012(\u0003\rm{\u001a.\u0006W ~\u001e;\u0004\r\u0100";
        objectArray[4] = "|UssRa|Ud/^nf\u001ed1^{ao6h\u000e";
        objectArray[5] = "2i\u0014CS9.s\u0016\u001fI->p]\u000eM%8u\u0007C@<45\u0015\b@8(i\u0016CI995?\u0004R8\u0015n\u0017(M)0~\u001d\u0019";
        objectArray[6] = "%\u0019x\u001f\\\u007f9\u0003zCFk)\u00001RBc/\u0005k\u001fOz#EyTO~?\u0019z\u001fF\u007f.ESX]~\u0002\u001e{tBo'\u000eqE\nF#\u0018kxZo'";
        objectArray[7] = Void.TYPE;
        MacrolistHudElement.listOfString_2[7] = "java/lang/Void";
        objectArray[8] = "\u001b\u00166C|[\u0007\f4\u001ffO\u0017\u000f\u007f\u000ebG\u0011\n%CgC\u0004\b\u007f\u0514";
        objectArray[9] = ";K)'i\"'Q+{s67R`jw>1W:'r:$U`\u03a0";
        objectArray[10] = "X$ES\u0015xF,_\u001cwdA1";
        objectArray[11] = "\u001d\u0013:5~-\u0003\u001b z6-\u0019\u00118=?6Y\">141\u0014\u001381";
        objectArray[12] = "\u001d:\u00115\u001a$\u0001 \u0013i\u00000\u0011#Xx\u00048\u0017&\u00025\u0437";
        objectArray[13] = "h\u0000.!\u001eIv\b4nyHg\u001394_N";
        objectArray[14] = "Hygg\u0016\u0012Cvv(w\u001cH}rr";
        objectArray[15] = "u%,)*'i?.u03y<ed7 \u007fy8b,&s9,)\u001a=u;.f6\u0001\u007f#?n65";
        objectArray[16] = "} [G9\\v/J\bU_x-HGy";
        objectArray[17] = "&ShZ.D:Ij\u00064P*J!\u00170X,O{Z=A \u000fi\u0011=E<SjZ4D-\u000fG\u00018t%Db\u00112E";
        objectArray[18] = "\u0003ww)>*\bxffC2\u001b\u007fo/";
        objectArray[19] = "^7\u0006DgQB-\u0004\u0018}ER.O\tzVTk\u0007\u000ftPD7\u0004D\\bT$\u0015\u001fgAr*\u000f\f|CD7\u0000\byA";
        objectArray[20] = ":xnvdu\u0013Arlf)\tUbo-8\u000eFd*p>\u0015@hjdu2Qupj5\u0006\u000f";
        objectArray[21] = "#\f8G%\u0002?\u0016:\u001b?\u0016/\u0015q\n;\u001e)\u0010+G6\u0007%P*\u0000y2 \u001b2\f9\u0003\u000e\u001f,\f";
        objectArray[22] = "h\u001a\u001az\u001a\u000bt\u0000\u0018&\u0000\u001fd\u0003S7\u0004\u0017b\u0006\tz\t\u000enF\b \u0001\u0012tF\u00126\u0002\u001bd\u001c\u000ez;\u001du\u0007\u00118\n\u001fu";
        objectArray[23] = "i|@\u001a @ufBF:Tee\tW>\\c`S\u001a3Eo uA!]c|oU1^G^n";
        objectArray[24] = "\u001a/\"q $\u00065 -:0\u00166k<>8\u001031q3!\u001cs'6<5[\u0014\u00076<58<+>54\u0007";
        objectArray[25] = "\u0017dT'zM\u0013yT6gMPv\u001b!`Q\ny\u0016|{F\u0014u\u0019&g\n1r\u00107wPL_\u00188qG\n]\u001b\"";
        objectArray[26] = "\u0019B|\nb1\u0005X~Vx%\u0015[5G\u007f6\u0013\u001eyM~ X[~]>\n\u0003\\wou=";
        objectArray[27] = "9^Fd/\u0014\u007fX\u00005CGi\u000b}g>\u001e:\u0001\u0005!{_}gA*/\\=Y\u0002g,@\u0005";
        objectArray[28] = "3W\u001av0\u001d7C\u0013|\u0000\u01d0\u000eI\u0002zoMgS\u001fe";
        objectArray[29] = "8xWGZo7w\u0002y\u0151\u0002`,\u0005\u001fPl`'CG";
        objectArray[30] = "h!+\u000b4R<s{\u000f[\u015aVs'E$\u0003(|}O*>";
        objectArray[31] = "\u0007\u000emI,5\bTgG\u00111U\n{H|\nVo,\u000e{{X\u0000zJz,8V{_l*Q\u0006#W\u007fK";
        objectArray[32] = "\u0000\u0000#M\u0014v\u001e\u0006#\u0018\u007fx\u0002\u001d\u000eH\u0019{*\b\"@\u0010z\u0015a$\u0014\u0004)U^.H\u0015uo";
        objectArray[33] = "'z;\u0012W\u0006|'a\t.\u0439\u0017%j\u0005\u0011\u000e{q8U\u0015a";
        objectArray[34] = "SUuBR\bR\u0000(E8HP^7\u0010\u007fX9\u0003-\u0014EWPSu\u001cV6SUuBR\bR\u0000(E8";
        objectArray[35] = "\u0005LaR5\u007f\nC4l\u01c0\u0012O\u001ck\u0003\"{U\u0001tltu]\u0001o\u0005$-U\u0012\u000e";
        objectArray[36] = "S\u001a/#u\u0011X@x&\n\fUZY0q\u001cBGm!k\u0010^&~#jLQ[|21\u00128\u001ad1xO\u0006Y)2dw";
        objectArray[37] = "\u0004JUp\u0011\u0010J\u0019Pc/\u000fXUF\u001d\u001e\u0014E\u001c@fBP\tJ:";
        objectArray[38] = "\u001a\u0019\"v.\u0002A\u0006?2\u0015\u052a Z(fh]I\npn{<";
        objectArray[39] = "\u000b\u0001{\u0014\u0016\u001c\u0004[q\u001a+\u0003H\rp\u0002W\u0005N`;\u0004D\u000f\n\u0019uWA\u001c4";
        objectArray[40] = "8<@\\\u0004\u0013 =\\D8A5/.\u0012E^a)UN\u0001\u00127S\u001f^H\u0017\"(C\u001a\u0004AX";
        objectArray[41] = "DN,-[\u0006\u0019O)2'DED-0[SRp!7[_ND7KJTOL+:VP\u0016NLwVRZ\u0013r4\u001bQF+";
        objectArray[42] = "0s\u0017\u001e\u0003#~ \u0012\r=:hg>\u001eM&\u0001%\u001f\u001a@;huG\u0012SZ";
        objectArray[43] = "\u0010`[tPo\u000f#L~>\\7\u0001kTxV<ZV'Rt\u001f(IdE~";
        objectArray[44] = "zAq3dXuN$\ru5pJs4wDu\u001co2\u001c\u000ep\u001c'fm\u000b&\u0000!\r";
        objectArray[45] = "3Q%V\u001f\u0018<\u000b/X\"\u001caU3WOf=M$\u0010X\u001da\thF\"_kY)HK\u000f3Q:)";
        objectArray[46] = "68zd^Yme \u007f'\u03f6\u0006i'\"]Ga2zxF";
        objectArray[47] = "\u0015afx8\u001e\u001f=w$\u0002N\u0018 W'dM/1r'y]\u000f-\u001d&mO\n` >lS\u0012\\";
        objectArray[48] = "\u001b\u0019,#f#K@|p_0uHm\u007fdu\bJ|$:\u001c\u001e]s$6a\u001cL(z_";
        objectArray[49] = "\u0007-b\u001f\fmA+$N`8Vh\u001cM\u0005=Vn\" _6Jkd^Pl@eY";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "#\u0012Xd\u0003\u0018#\u0015C\u007f}\fM\u0018Y|FI0\u001aH'\u0018 &\rG'\u0014]$\u001c\u001cy}";
    }

    private static Class calcClass_643(long l, long l2) {
        Class<?> clazz = null;
        int n = MacrolistHudElement.calcInt_873(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            MacrolistHudElement.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1929(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1930(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1931(long l, long l2) {
        int n = MacrolistHudElement.calcInt_873(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = MacrolistHudElement.calcClass_643(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MacrolistHudElement.calcClass_643(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MacrolistHudElement.calcField_1929(clazz3, string2, clazz2)) != null) {
                    MacrolistHudElement.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MacrolistHudElement.calcField_1930(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MacrolistHudElement.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MacrolistHudElement.calcClass_643(1001262781707568L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1929(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1930(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1931(long l, long l2) {
        int n = MacrolistHudElement.calcInt_873(l, l2);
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
                clazz3 = MacrolistHudElement.calcClass_643(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MacrolistHudElement.calcClass_643(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MacrolistHudElement.calcMethod_1929(clazz, string, clazz2, n2, classArray2)) != null) {
                        MacrolistHudElement.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MacrolistHudElement.calcClass_643(1001262781707568L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MacrolistHudElement.calcMethod_1930(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MacrolistHudElement.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MacrolistHudElement.calcClass_643(1001262781707568L, 0L);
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

    private static MethodHandle calcMethodHandle_643(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00f1' || c == '\u00eb' || c == '\u00d2' || c == '\u00d5') {
                field = MacrolistHudElement.calcField_1931(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f1' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00eb' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00d2' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MacrolistHudElement.calcMethod_1931(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_874(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MacrolistHudElement.calcMethodHandle_643(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_988(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MacrolistHudElement.class, "calcObject_873", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MacrolistHudElement.class, "calcObject_874", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

