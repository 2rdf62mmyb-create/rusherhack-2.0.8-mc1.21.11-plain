/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ConfigsWindow;
import org.rusherhack.client.impl.ResizeableWindowUtil2;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.local.LocalAccess;

public final class ListItemContentUtil4
extends ListItemContent {
    public final /* synthetic */ ConfigsWindow configsWindow;
    private final File file;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public boolean isEnabled_1943() {
        long l = longValue ^ 0x7396B2C33EFBL;
        return this.getString().equalsIgnoreCase(JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().getString());
    }

    public ListItemContentUtil4(ConfigsWindow configsWindow, Window window, File object) {
        long l = longValue ^ 0x113F675276C8L;
        ListItemContentUtil4 listItemContentUtil4 = object2;
        Object object2 = object;
        object = listItemContentUtil4;
        ((ListItemContentUtil4)object).configsWindow = configsWindow;
        ((ListItemContent)object)(window, ((ListItemContentUtil4)object).configsWindow.listView);
        ((ListItemContentUtil4)object).file = object2;
    }

    public String getString() {
        long l = longValue ^ 0x1EFBB518BFDCL;
        long cfr_ignored_0 = 0x592B981C654A0CB2L ^ l;
        return this.file.getName().replace(".json", "");
    }

    @Override
    public void onDoubleClick() {
        long l = longValue ^ 0x502101C2C567L;
        ListItemContentUtil4 listItemContentUtil4 = string;
        String string = listItemContentUtil4.getString();
        JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().doString_4(string, (3 & 5) != 0);
    }

    @Override
    public String getAsString(ListView$Column object) {
        long l = longValue ^ 0xB2AA6D4918BL;
        ListItemContentUtil4 listItemContentUtil4 = object2;
        Object object2 = object;
        object = listItemContentUtil4;
        if (object2 == ((ListItemContentUtil4)object).configsWindow.listViewColumn) {
            return ((ListItemContentUtil4)object).getString();
        }
        long cfr_ignored_0 = 0x7B7D3BE3AE6203D5L ^ l;
        return "null";
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        long l = longValue ^ 0x737FA513BC51L;
        ListItemContentUtil4 listItemContentUtil4 = arrayList;
        ArrayList arrayList = new ArrayList();
        boolean bl = ResizeableWindowUtil2.isEnabled_1681();
        long cfr_ignored_0 = 0x14B51F641331ED37L ^ l;
        arrayList.add(new ContextAction("Load", () -> {
            long l = longValue ^ 0x3DF484C57D61L;
            ListItemContentUtil4 listItemContentUtil4 = string;
            String string = listItemContentUtil4.getString();
            JsonConfigurationUtil.jsonConfigurationUtil.getIModuleManager().doString_4(string, (3 & 5) != 0);
        }));
        boolean bl2 = bl;
        boolean bl3 = listItemContentUtil4.isEnabled_1943();
        if (!bl2 && !bl3) {
            long cfr_ignored_1 = 0x6FA29E79F4D39B42L ^ l;
            bl3 = arrayList.add(new ContextAction("Delete", () -> {
                long l = longValue ^ 0x5597EFB94ED6L;
                this.file.delete();
                this.configsWindow.doVoid_886();
            }));
        }
        return arrayList;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                ListItemContentUtil4.longValue = VectorUtil.calcUtil3_2(3002624420394852248L, -2990887576953059352L, MethodHandles.lookup().lookupClass()).calcLong_10(230501828165724L);
                ListItemContentUtil4.listOfObject = new Object[37];
                ListItemContentUtil4.listOfString_2 = new String[37];
                ListItemContentUtil4.doVoid_934();
                ListItemContentUtil4.map = new HashMap<K, V>(13);
                var0 = ListItemContentUtil4.longValue ^ 15720126815414L;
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
                var9_3 = new String[4];
                var7_4 = 0;
                var6_5 = "\u0019\u00ed(\u0016Ap\u009b80\u00faAD\u0091\u0087\u00bd\u00da\u0010y6\u0018jr\u00b7U\u0083\u00d9I\u00ee\b\u00b55\u00d66";
                var8_6 = "\u0019\u00ed(\u0016Ap\u009b80\u00faAD\u0091\u0087\u00bd\u00da\u0010y6\u0018jr\u00b7U\u0083\u00d9I\u00ee\b\u00b55\u00d66".length();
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
                    var9_3[var7_4++] = ListItemContentUtil4.calcString_937(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00fe(\u009d{<\u00d3\u001b\u001bH\u0015mdIXN\u0084\u0010\u00ba\u00d9\u00e9\u00e1!\u00f5X\u0016\u00d3\u0011\u008a\u008fC\u0088F\u0093";
                    var8_6 = "\u00fe(\u009d{<\u00d3\u001b\u001bH\u0015mdIXN\u0084\u0010\u00ba\u00d9\u00e9\u00e1!\u00f5X\u0016\u00d3\u0011\u008a\u008fC\u0088F\u0093".length();
                    var5_7 = 16;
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
                    var9_3[var7_4++] = ListItemContentUtil4.calcString_937(var10_9).intern();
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
        ListItemContentUtil4.listOfString = var9_3;
        ListItemContentUtil4.listOfString_1 = new String[4];
        ListItemContentUtil4.listOfString[0] = "\u00bbgXK\u00c2\u00d7\u00bb\u00f1";
        ListItemContentUtil4.listOfString_2[5] = "java/lang/Boolean";
        ListItemContentUtil4.listOfString_2[10] = "java/lang/Void";
    }

    private static IdentifierException calcclass_151_443(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_937(byte[] byArray) {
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

    private static String calcString_938(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x402C;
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
            ListItemContentUtil4.listOfString_1[n2] = ListItemContentUtil4.calcString_937(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1166(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListItemContentUtil4.calcString_938(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1328(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1156(long l, long l2) {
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
            case 0 -> 22;
            case 1 -> 8;
            case 2 -> 3;
            case 3 -> 52;
            case 4 -> 53;
            case 5 -> 30;
            case 6 -> 61;
            case 7 -> 1;
            case 8 -> 31;
            case 9 -> 21;
            case 10 -> 27;
            case 11 -> 59;
            case 12 -> 36;
            case 13 -> 9;
            case 14 -> 4;
            case 15 -> 25;
            case 16 -> 6;
            case 17 -> 50;
            case 18 -> 35;
            case 19 -> 55;
            case 20 -> 12;
            case 21 -> 33;
            case 22 -> 41;
            case 23 -> 44;
            case 24 -> 39;
            case 25 -> 47;
            case 26 -> 7;
            case 27 -> 5;
            case 28 -> 20;
            case 29 -> 37;
            case 30 -> 49;
            case 31 -> 29;
            case 32 -> 28;
            case 33 -> 58;
            case 34 -> 45;
            case 35 -> 40;
            case 36 -> 15;
            case 37 -> 13;
            case 38 -> 54;
            case 39 -> 16;
            case 40 -> 11;
            case 41 -> 14;
            case 42 -> 43;
            case 43 -> 38;
            case 44 -> 46;
            case 45 -> 18;
            case 46 -> 26;
            case 47 -> 62;
            case 48 -> 19;
            case 49 -> 56;
            case 50 -> 24;
            case 51 -> 32;
            case 52 -> 63;
            case 53 -> 10;
            case 54 -> 57;
            case 55 -> 17;
            case 56 -> 48;
            case 57 -> 0;
            case 58 -> 23;
            case 59 -> 34;
            case 60 -> 2;
            case 61 -> 42;
            case 62 -> 51;
            default -> 60;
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
        ListItemContentUtil4.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_934() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "~hyP\u000f\u0007{'IXM\u000b";
        objectArray[1] = "-V\u007f#`|&Ynl\u001dd5^g%";
        objectArray[2] = "?\fTlfV#\u0016V0|B3\u0015\u001d!xJ5\u0010GluS9PF6}O#P\\ ~F3\n@lDO1\u0007V0]M \u000bG";
        objectArray[3] = "+\u000b=kAE \u0004,$,A \u0018\u0018o\u001e\\$\u0004(o";
        objectArray[4] = " bUi)/<xW53;,{\u001c$73*~Fi27?|\u001c\u04cb";
        objectArray[5] = Boolean.TYPE;
        ListItemContentUtil4.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = "J\u0013<}~\u000bV\t>!d\u001fF\nu0`\u0017@\u000f/}\u0453";
        objectArray[7] = "RgOL\u0014\\N}M\u0010\u000eH^~\u0006\u0001\n@X{\\L\u000fDMy\u0006\u02e3";
        objectArray[8] = "\\?{LS\u0015@%y\u0010I\u0001P&2\u0001M\tV#hLH\rC!2\u0427";
        objectArray[9] = "p<\u001cp\u001c(l&\u001e,\u0006<|%U=\u00024z \u000fp\u000f-v`\u000e7@*v \u001f1\u0019si'\u001e)@\u0011v=\u000f\b\u00078h";
        objectArray[10] = Void.TYPE;
        ListItemContentUtil4.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "\u0003r\u0011)M\u0012\u001dz\u000bf/\u000e\u001ag";
        objectArray[12] = " 5W\u0006D,+:FI%\" 1B\u0013";
        objectArray[13] = "S8\u001c\u001d(;O\"\u001eA2/_!UP6'Y$\u000f\u001d;>Ud\u001dV;:I8\u001e\u001d9!Q'\u001a]>`]8\u001c\u001d\u0013:Y')V<+N/\u0015P?";
        objectArray[14] = "PfD,|'L|Fpf3\\\u007f\rab;ZzW,g?Ox\r\u03d1";
        objectArray[15] = "s\u0007||\u0012}s\u0007k \u001eriLk>\u001egn=9gN";
        objectArray[16] = "b\u0005f\fH\u001d~\u001fdPR\tn\u001c/AV\u0001h\u0019u\f[\u0018dYtK\u0014\u001fd\u0019eMMF{\u001edU\u0014$d\u0004utS\rzSBMV\u001d`\u0019";
        objectArray[17] = "p\u0010DmU24\\Hl-\u04d1K\u001bGx\\3&MMqTH";
        objectArray[18] = "3LEcyw.GI\fd|#1Lif\u0011f\u001c\u0015k1oe\u0019\u001f=\u000b";
        objectArray[19] = "\u0006yQgY0Dx\u0006a6\u0455;;_<\nb\u0007{\u001bpR\t";
        objectArray[20] = "\u000f3VF\n8\\|H\b5*So4\u0006V.\u000ehLTY!N\u0003\u000fSY2DnYYP:?";
        objectArray[21] = "9\u0018%J\u0015lb\\8\u0007n2\u0000^.G\t$~]+M_\u001e9\fu\u0010T`:\t\u007fFn";
        objectArray[22] = "w8`!H\u001ft=jwr\f7.9\"\t !57<\u001f*'(=FK\n~4j8H\u000ftbP}\u0017\r?(=+\u001d\u00047S";
        objectArray[23] = "JBy;yx\u000e\u000eu:\u0001\u0178qObsgmH\rc$a";
        objectArray[24] = "BG\u001ch&\"AB\u0016>\u001c&\u0016THfw1{\u0016Vvda\u0003N\u0017k%\\AVUw!$\u0019\u0017H6\u001ce\u0010\u001cK5bf\u0015\u0016\u001d\u000f";
        objectArray[25] = "[WGnN7[\u0007F#twjW\u0016#\u0013a\u0014T\u0013)E[S\u0005MtN%P\u0000G\"t";
        objectArray[26] = "JS6\u001d\t8\u001aJ4\u0000l\u01f8w\n&S\u000b<\t\t#Y]\u0006LV!\u0012\u0017k\u001a\\(\u001al9H\u000eq\bPy\fB)c";
        objectArray[27] = "k(\u001b\u0017^\u001942AB$\u010bWhJRZ\fi8SPGi";
        objectArray[28] = "\u0010\t%\u0018\u000f*\r\u0002)w\u0011!\u0018_9\u001a}w\u0019^4\f\u0010!\u0013W<w";
        objectArray[29] = "HZoO0\u0012\f\u0016cNH\u00b5s\u00062V'\u001a\u0015\u001b9Z";
        objectArray[30] = "\r0!\u001cH]R*{I2\u03e51qm\u0013\fWA.wIY";
        objectArray[31] = "\\qAme2\u001ep\u0016k\n\u047ca2\u0014wvd\u000f|Jna";
        objectArray[32] = "xYTJ\u00170t\u0018\b\u0014r\u014a\u0011]UH\u0003 |\u000b_A\u000b[";
        objectArray[33] = "v>x%s%2rt$\u000b5Mg|?l%2~!1`_$l};q =1s7\u000b";
        objectArray[34] = "\u00046\u001d\u0007\u0012kF7J\u0001}\u05199!\u0017\u0000\r>\u0004w@\u0011\u0014";
        objectArray[35] = "pv\b|i\u000b o\na\f\u0412M/\u00182k\u000f3,\u001d8=5";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "\u0004\u0006:#T/@J6\",\u0543?\u000f7jKoA\f2`\u001dU";
    }

    private static Class calcClass_836(long l, long l2) {
        Class<?> clazz = null;
        int n = ListItemContentUtil4.calcInt_1156(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            ListItemContentUtil4.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2508(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2509(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2510(long l, long l2) {
        int n = ListItemContentUtil4.calcInt_1156(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContentUtil4.calcClass_836(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContentUtil4.calcClass_836(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContentUtil4.calcField_2508(clazz3, string2, clazz2)) != null) {
                    ListItemContentUtil4.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContentUtil4.calcField_2509(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContentUtil4.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContentUtil4.calcClass_836(870019309323358L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2508(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2509(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2510(long l, long l2) {
        int n = ListItemContentUtil4.calcInt_1156(l, l2);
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
                clazz3 = ListItemContentUtil4.calcClass_836(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContentUtil4.calcClass_836(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContentUtil4.calcMethod_2508(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContentUtil4.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContentUtil4.calcClass_836(870019309323358L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContentUtil4.calcMethod_2509(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContentUtil4.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContentUtil4.calcClass_836(870019309323358L, 0L);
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

    private static MethodHandle calcMethodHandle_836(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e4' || c == '\u00fd' || c == 'Z' || c == '\u00da') {
                field = ListItemContentUtil4.calcField_2510(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e4' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fd' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Z' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = ListItemContentUtil4.calcMethod_2510(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00cc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1167(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ListItemContentUtil4.calcMethodHandle_836(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1329(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContentUtil4.class, "calcObject_1166", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListItemContentUtil4.class, "calcObject_1167", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

