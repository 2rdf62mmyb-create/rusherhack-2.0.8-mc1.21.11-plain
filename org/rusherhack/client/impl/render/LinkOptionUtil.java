/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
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
import net.minecraft.util.Util;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.render.FontPathData;
import org.rusherhack.client.impl.render.IllegalStateExceptionUtil2;
import org.rusherhack.client.impl.render.StringBufferUtil;
import org.rusherhack.client.impl.render.StringData;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.local.LocalAccess;

public final class LinkOptionUtil {
    private static final HashMap<String, FontPathData> CONST_822;
    private static boolean boolValue;
    private static final HashMap<String, StringData> CONST_824;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public static StringData calcStringData(String string) {
        long l = longValue ^ 0x6A6636FEE4D7L;
        return CONST_824.get(string.toLowerCase());
    }

    public static Iterable<StringData> getIterable() {
        long l = longValue ^ 0x55DB9617D19FL;
        return CONST_824.values();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static /* synthetic */ void lambda$loadFonts$2(Path var0) {
        block18: {
            block21: {
                block20: {
                    block19: {
                        block17: {
                            var1_1 = LinkOptionUtil.longValue ^ 34637415071115L;
                            var3_2 = IllegalStateExceptionUtil2.getStringArray_6();
                            var4_3 = var0;
                            var8_4 = Font.createFont(0, var4_3.toFile());
                            var5_6 = var8_4.getFontName().toLowerCase();
                            v0 = var8_4;
                            var6_8 = new FontPathData(v0, var4_3);
                            var7_9 = v0.getFamily().toLowerCase();
                            LinkOptionUtil.CONST_822.put(var5_6, var6_8);
                            var0 = LinkOptionUtil.CONST_824.getOrDefault(var7_9, new StringData(var8_4.getFamily(), null, null, null, null));
                            v1 = var5_6;
                            3138895922244930508L ^ var1_1;
                            var5_7 = v1.contains("bold");
                            7627340815290506267L ^ var1_1;
                            var9_10 = v1.contains("italic");
                            v2 = var5_7;
                            if (var3_2 == null) ** GOTO lbl47
                            if (!v2) ** GOTO lbl46
                            v2 = var9_10;
                            if (var3_2 == null) ** GOTO lbl47
                            if (!v2) ** GOTO lbl46
                            v3 /* !! */  = var0.getFontPathData_5();
                            if (var3_2 == null) break block17;
                            if (v3 /* !! */  != null) break block18;
                            v3 /* !! */  = LinkOptionUtil.CONST_824.put(var7_9, new StringData(var0.getName(), var0.getFontPathData_4(), var0.getFontPathData_2(), var0.getFontPathData_3(), var6_8));
                        }
                        return;
lbl46:
                        // 2 sources

                        v2 = var9_10;
lbl47:
                        // 3 sources

                        if (var3_2 == null) ** GOTO lbl62
                        if (!v2) ** GOTO lbl61
                        v4 /* !! */  = var0.getFontPathData_2();
                        if (var3_2 == null) break block19;
                        if (v4 /* !! */  != null) break block18;
                        v4 /* !! */  = LinkOptionUtil.CONST_824.put(var7_9, new StringData(var0.getName(), var0.getFontPathData_4(), var6_8, var0.getFontPathData_3(), var0.getFontPathData_5()));
                    }
                    return;
lbl61:
                    // 1 sources

                    v2 = var5_7;
lbl62:
                    // 2 sources

                    if (!v2) ** GOTO lbl74
                    v5 /* !! */  = var0.getFontPathData_3();
                    if (var3_2 == null) break block20;
                    if (v5 /* !! */  != null) break block18;
                    v5 /* !! */  = LinkOptionUtil.CONST_824.put(var7_9, new StringData(var0.getName(), var0.getFontPathData_4(), var0.getFontPathData_2(), var6_8, var0.getFontPathData_5()));
                }
                return;
lbl74:
                // 1 sources

                v6 /* !! */  = var0.getFontPathData_4();
                if (var3_2 == null) break block21;
                if (v6 /* !! */  != null) break block18;
                v6 /* !! */  = LinkOptionUtil.CONST_824.put(var7_9, new StringData(var0.getName(), var6_8, var0.getFontPathData_2(), var0.getFontPathData_3(), var0.getFontPathData_5()));
            }
            try {
                return;
            }
            catch (Exception var8_5) {
                2531949273449495557L ^ var1_1;
                v7 = new Object[2];
                v7[3 >> 2] = var4_3.toFile().getName();
                v7[4 ^ 5] = var8_5;
                JsonConfigurationUtil.CONST_4230.warn("Failed to load font: ", v7);
            }
        }
    }

    private static /* synthetic */ boolean lambda$loadFonts$0(Path path) {
        long l = longValue ^ 0x172E83D30ECAL;
        return Files.isRegularFile(path, new LinkOption[5 >> 3]);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block17: {
            block16: {
                LinkOptionUtil.longValue = VectorUtil.calcUtil3_2(-5809068996334938658L, -1514468010751142823L, MethodHandles.lookup().lookupClass()).calcLong_10(27527909862013L);
                var9 = LinkOptionUtil.longValue ^ 125303120172407L;
                LinkOptionUtil.listOfObject = new Object[96];
                LinkOptionUtil.listOfString_2 = new String[96];
                LinkOptionUtil.doVoid_306();
                LinkOptionUtil.map = new HashMap<K, V>(13);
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
                var4_5 = "\u0001\u00c2\u00e7\u000bv8C\u0010\u0097U\u00e4\u00d8U\u00b1\u00b5\u008d\u0010\u0089\u00aa\u00cck\u00be\u00acj&\u00f5ln\u0017L\u00bf)}\u0010<\u00d5cl\u009a\u009d4Yw\u00f8!\u00ae\u00e7%0\u00d1\u0010~\u00e7K\b!\u0099\u00ac\u00b7\u00b0\u00f3\u0011\u00f6u\u00c4\u00a4\u00c5(\u00e2\u00a7=K\u00fa\u0018\u0006\u00b0\\\u0085\u00e5`3\u00bb\u00c8\u00ac*\u00f9\u00f8F\u00feR\u000f?O\u0092\u00c5\u00b42m\u0083!:k\u00e9\u001b/\u009b\u00eb\u00e5 :VZ).\u008a\u00f1\u00fa\u00c1\u00a8\u00bd[\u00c7\u00be\u001b\u00e7'Cp*v:\u0089I\u00d8Q\u00c5\u0017Q\u00aa?\u00cb\u0010\u00b4\u0014|\u0014\u00d3\u0010\u00b7&\u00f3T\u00eb\u00edB\u00b2_\u00db0\u0093;\u0092\u00b7\u0012\u0006\u00a1\u0094\u00a3\u00be2\u007f\u00e7\u0000\u008b\u00c5T\u0016\u0007\"\u0003\u00ec1_,\u009fU\u0002\u00f6o\u0014\u00b3'\u00cc\u001f\u000f\u00db>\u0094\u0082\u00b1\u00afD\t\u008f\"\u00f5[0y\u00cc\"`p\u0083\u00be\u00f1j|2P\u00b4\u0013\u0001\u008a\n\u00b5|\u001dpM\u0083~\u0083\u00c4:\u0019I\u009d=I\u0006\u00a9\r\n\u009b\u0091\u00f5f\u00f3\u0092\u00d6\u008b\u00f4e\u00e7X(r\\I\u00c4\u00a7\t\u00d7\u0088\b)\u00cd\u009f\u00abR)\u00da\u0099\u0011\u0095`|`-X\u00be>\u0082\u00cc\u0010\u0015\u00d2h\u00faM\u0013/^\u00dd\u00d6 \u0010u\u00a5\u00f0\u0093\u00f5\u00dd\u0012\u00bd\u00cak*\u001a\u00abwa\u00b5\u0010\u00a3q\u009c\u00d9\u00f8\u0096g\u00b6\u0016\u0088\u00fcC#\u0002\u00da\u00a7\u0010Ns\u00bcc\u00ea\u00e4\u00c7\u00aci\u009e\u00bb\u0085\u00e4\u00fd0\u00e6 \u009c\u00a0\u0006\u00a1\u00fd\u00a7\u00ca\u00c9\u00e7C^\u00ac\u00bc\u00bb\u0011~ \u009a\u00f7\u00ebZ+g`QG\u000e\u0010{\u0014H7\u0010\u0098\u001f\u00d5\u00a5p\u00d1\u00e4\u00db\u0015#\u0087\u00c9\u00b0\u00cf\u000f\u001d\u0018\u00c2\"b<\u00a1\u007f\u000eI\u0085\u0096C\u00c7\u00ca(\u00a4(\u00ad\u00cbo\u00c8\u000fi\u00f7\"\u0010(\u0095S\u00a2\u007f\u0091\u00f2\u00fdy\u0018\u00d2\u00fd\u008f\u0016\u0086\u00cd\u0010\u0091\u00a4]0\u0090\u0089\u0096s\u00fe\u00ed\u00d7\u00df\u001f\u00b2\u001a\u0089\u0010\u00ea\u001ci\u00a2T\u001e2\u00ac\u00d9\u00a6\u00f8V\b\u00b3\u0001O\u0010Ujp\u00b2y\u0013\u0095\u001c\u00aa\\\b\"I\u00c4\u0083\u0086\u0010\u00bd\u001ehAk\u00e9\u0011\u00e3\u0092\u00e4\n\u001b\u00e5\u008e\u00eb\u0001\u0010)\u001c\u0006H\u00b0u\u00bc\u0003\u0005G\u00e9k\u00b6 \u00e0\u00c1\u0018eH\u0098\u00cdeP\u00dd\u0094\u00b2\u00f6\u00a2}\u00b6*s\u00fc\u00bdDb\u00c0Dy\u00b8\u0084\u0010\u0010\u008ch\u009b\u009e\u00f8z\u00fa\u00c0\u00b3\u00be\u00b8\u00ff\u00efV\u0096\u0010\u00c7\u0002Q\u00b3\u00bbm\u0080\u0017\u00af\u00b7\u000e\u00d2\u00ad\u00c4'\t !6\u00bf_\u00bd\u008d7B\ruW\u00df\u00c2\u00bcu\u009c<\u00ca\u00d8 \u00c7FF\u00a8 \u00cfo\u0006i\u00ea\u00b8\u00a7\u0018\u0002\"L\u00cf\u0006\u00c3\u0098%\u00f8\u00ae}\u00e8\u0092\u00b6\u009a\u009d\u0014\u0086\"\u00f6\t\u0091]}\u0018x\u008bX-\u00cc\u00d4\u00b5%6f\u00c8\u0018{W|?,t\u008d2-n%s\u0010\u00fa#\u00ea\u00a7\u00d8\u00fe\u0019\u00d8\u00c3\u00986\u00b2Q\b\u008c\u0090(y\u00e9\u00c7\u0093\u00e9\u00a6\u0083\u007fp\u00ee\u0019\u0082\u00dc\u00f8\u00ed*\u0007*\u009cK\r\u00f4\u00b2\u00ba-P\u00e3m,\u0005o\u00f6%\u00a0,tx\u001e\u00d2}\u0010{\u00b3g\u0094\u0001Ic\u00adK*\u000b\u00fc\u00f3\u00ac\u00ec\u0085\u0010\u00a0\u0011\u00f7\u0004\u00a6\u00ea\u000748\u009e\u00bdA8\u0007 \u00ca(\u00f8p\u0007\u00ec\u00fe\u0011\u007f\u00ef5\u0095\u00cfyw\u009e\u00ff\u001f\t\u00c0L\u00be\u0006\u00c9:\u00c2\u0017Nh\u000e \u0016\u0004CN\u00b7\u00b4o_\u0093v|";
                var6_6 = "\u0001\u00c2\u00e7\u000bv8C\u0010\u0097U\u00e4\u00d8U\u00b1\u00b5\u008d\u0010\u0089\u00aa\u00cck\u00be\u00acj&\u00f5ln\u0017L\u00bf)}\u0010<\u00d5cl\u009a\u009d4Yw\u00f8!\u00ae\u00e7%0\u00d1\u0010~\u00e7K\b!\u0099\u00ac\u00b7\u00b0\u00f3\u0011\u00f6u\u00c4\u00a4\u00c5(\u00e2\u00a7=K\u00fa\u0018\u0006\u00b0\\\u0085\u00e5`3\u00bb\u00c8\u00ac*\u00f9\u00f8F\u00feR\u000f?O\u0092\u00c5\u00b42m\u0083!:k\u00e9\u001b/\u009b\u00eb\u00e5 :VZ).\u008a\u00f1\u00fa\u00c1\u00a8\u00bd[\u00c7\u00be\u001b\u00e7'Cp*v:\u0089I\u00d8Q\u00c5\u0017Q\u00aa?\u00cb\u0010\u00b4\u0014|\u0014\u00d3\u0010\u00b7&\u00f3T\u00eb\u00edB\u00b2_\u00db0\u0093;\u0092\u00b7\u0012\u0006\u00a1\u0094\u00a3\u00be2\u007f\u00e7\u0000\u008b\u00c5T\u0016\u0007\"\u0003\u00ec1_,\u009fU\u0002\u00f6o\u0014\u00b3'\u00cc\u001f\u000f\u00db>\u0094\u0082\u00b1\u00afD\t\u008f\"\u00f5[0y\u00cc\"`p\u0083\u00be\u00f1j|2P\u00b4\u0013\u0001\u008a\n\u00b5|\u001dpM\u0083~\u0083\u00c4:\u0019I\u009d=I\u0006\u00a9\r\n\u009b\u0091\u00f5f\u00f3\u0092\u00d6\u008b\u00f4e\u00e7X(r\\I\u00c4\u00a7\t\u00d7\u0088\b)\u00cd\u009f\u00abR)\u00da\u0099\u0011\u0095`|`-X\u00be>\u0082\u00cc\u0010\u0015\u00d2h\u00faM\u0013/^\u00dd\u00d6 \u0010u\u00a5\u00f0\u0093\u00f5\u00dd\u0012\u00bd\u00cak*\u001a\u00abwa\u00b5\u0010\u00a3q\u009c\u00d9\u00f8\u0096g\u00b6\u0016\u0088\u00fcC#\u0002\u00da\u00a7\u0010Ns\u00bcc\u00ea\u00e4\u00c7\u00aci\u009e\u00bb\u0085\u00e4\u00fd0\u00e6 \u009c\u00a0\u0006\u00a1\u00fd\u00a7\u00ca\u00c9\u00e7C^\u00ac\u00bc\u00bb\u0011~ \u009a\u00f7\u00ebZ+g`QG\u000e\u0010{\u0014H7\u0010\u0098\u001f\u00d5\u00a5p\u00d1\u00e4\u00db\u0015#\u0087\u00c9\u00b0\u00cf\u000f\u001d\u0018\u00c2\"b<\u00a1\u007f\u000eI\u0085\u0096C\u00c7\u00ca(\u00a4(\u00ad\u00cbo\u00c8\u000fi\u00f7\"\u0010(\u0095S\u00a2\u007f\u0091\u00f2\u00fdy\u0018\u00d2\u00fd\u008f\u0016\u0086\u00cd\u0010\u0091\u00a4]0\u0090\u0089\u0096s\u00fe\u00ed\u00d7\u00df\u001f\u00b2\u001a\u0089\u0010\u00ea\u001ci\u00a2T\u001e2\u00ac\u00d9\u00a6\u00f8V\b\u00b3\u0001O\u0010Ujp\u00b2y\u0013\u0095\u001c\u00aa\\\b\"I\u00c4\u0083\u0086\u0010\u00bd\u001ehAk\u00e9\u0011\u00e3\u0092\u00e4\n\u001b\u00e5\u008e\u00eb\u0001\u0010)\u001c\u0006H\u00b0u\u00bc\u0003\u0005G\u00e9k\u00b6 \u00e0\u00c1\u0018eH\u0098\u00cdeP\u00dd\u0094\u00b2\u00f6\u00a2}\u00b6*s\u00fc\u00bdDb\u00c0Dy\u00b8\u0084\u0010\u0010\u008ch\u009b\u009e\u00f8z\u00fa\u00c0\u00b3\u00be\u00b8\u00ff\u00efV\u0096\u0010\u00c7\u0002Q\u00b3\u00bbm\u0080\u0017\u00af\u00b7\u000e\u00d2\u00ad\u00c4'\t !6\u00bf_\u00bd\u008d7B\ruW\u00df\u00c2\u00bcu\u009c<\u00ca\u00d8 \u00c7FF\u00a8 \u00cfo\u0006i\u00ea\u00b8\u00a7\u0018\u0002\"L\u00cf\u0006\u00c3\u0098%\u00f8\u00ae}\u00e8\u0092\u00b6\u009a\u009d\u0014\u0086\"\u00f6\t\u0091]}\u0018x\u008bX-\u00cc\u00d4\u00b5%6f\u00c8\u0018{W|?,t\u008d2-n%s\u0010\u00fa#\u00ea\u00a7\u00d8\u00fe\u0019\u00d8\u00c3\u00986\u00b2Q\b\u008c\u0090(y\u00e9\u00c7\u0093\u00e9\u00a6\u0083\u007fp\u00ee\u0019\u0082\u00dc\u00f8\u00ed*\u0007*\u009cK\r\u00f4\u00b2\u00ba-P\u00e3m,\u0005o\u00f6%\u00a0,tx\u001e\u00d2}\u0010{\u00b3g\u0094\u0001Ic\u00adK*\u000b\u00fc\u00f3\u00ac\u00ec\u0085\u0010\u00a0\u0011\u00f7\u0004\u00a6\u00ea\u000748\u009e\u00bdA8\u0007 \u00ca(\u00f8p\u0007\u00ec\u00fe\u0011\u007f\u00ef5\u0095\u00cfyw\u009e\u00ff\u001f\t\u00c0L\u00be\u0006\u00c9:\u00c2\u0017Nh\u000e \u0016\u0004CN\u00b7\u00b4o_\u0093v|".length();
                var3_7 = 16;
                var2_8 = -1;
lbl23:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block16;
                    break;
                }
lbl28:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = LinkOptionUtil.calcString_193(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "x\u00e2j\u0014T\u00e2\u00c4\u00b3\u00ed\u001b\u0082\u00f9\u00a1\u0097;\u00d4\u009c!\u008b2\u009bOh\u008bI\u00b7\u00b2Nw\u00bc<M\u0010\u0094\u00de\u00d2\u009b\u00c4\u00fd\"t\u009d\u00a4x\\\u00a0g\u001b\u0011";
                    var6_6 = "x\u00e2j\u0014T\u00e2\u00c4\u00b3\u00ed\u001b\u0082\u00f9\u00a1\u0097;\u00d4\u009c!\u008b2\u009bOh\u008bI\u00b7\u00b2Nw\u00bc<M\u0010\u0094\u00de\u00d2\u009b\u00c4\u00fd\"t\u009d\u00a4x\\\u00a0g\u001b\u0011".length();
                    var3_7 = 32;
                    var2_8 = -1;
lbl37:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block16;
                        break;
                    }
                    break;
                }
lbl42:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = LinkOptionUtil.calcString_193(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    break block17;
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
        LinkOptionUtil.listOfString = var7_3;
        LinkOptionUtil.listOfString_1 = new String[35];
        LinkOptionUtil.CONST_822 = new HashMap<K, V>();
        LinkOptionUtil.CONST_824 = new HashMap<K, V>();
        LinkOptionUtil.boolValue = 3 ^ 3;
        8721394847299640635L ^ var9;
        1534985312500317053L ^ var9;
        var11_10 = List.of("Verdana", "JetBrainsMono-Medium");
        6521788436686933370L ^ var9;
        var12_11 = new File(JsonConfigurationUtil.CONST_4224, "fonts");
        var12_11.mkdirs();
        var13_12 = var11_10.iterator();
        while (var13_12.hasNext()) {
            var14_13 = var13_12.next();
            7974860771555244136L ^ var9;
            var15_14 = new File(var12_11, var14_13 + ".ttf");
            9216470665393030840L ^ var9;
            8814509323106562083L ^ var9;
            var16_15 = LinkOptionUtil.class.getResourceAsStream("/rusherhack/fonts/" + var14_13 + ".ttf");
            try {
                IOUtils.writeToFile(var15_14, var16_15);
                if (var16_15 == null) continue;
            }
            catch (Throwable var17_17) {
                block18: {
                    if (var16_15 == null) break block18;
                    var16_15.close();
                    v7 = var17_17;
                    ** GOTO lbl104
                }
                try {
                    v7 = var17_17;
lbl104:
                    // 2 sources

                    throw v7;
                }
                catch (Throwable var16_16) {
                    941228420015908901L ^ var9;
                    v8 = new Object[3 & 5];
                    v8[3 >> 2] = var14_13;
                    JsonConfigurationUtil.CONST_4230.warn("Failed to load bundled font: ", v8);
                }
            }
            var16_15.close();
        }
        LinkOptionUtil.listOfString[0] = "\r\u00925\u00a1\u008aY\u00ecx";
        LinkOptionUtil.listOfString[6] = "\u0096\u00ca\u008e%\u00db\u0099\u009d\u008d";
        LinkOptionUtil.listOfString[16] = "S\u008b\u008dG(d\u00acr";
        LinkOptionUtil.listOfString[18] = "\u00c7\u00fe\u00d6$\u00a2\u00d7\u0081\u00ff";
        LinkOptionUtil.listOfString[19] = "-\u00b1S@sv\u00af}";
        LinkOptionUtil.listOfString[21] = "\u00b5\u00d3P\u008d$wP\u00c1";
        LinkOptionUtil.listOfString[24] = "\u00dca\u00d5h$\u00e4\u00b4\u0084";
        LinkOptionUtil.listOfString[27] = "\u0096\u00b1\u00a2\u00b8\u00c7\u00c2\u00de\u00f5";
        LinkOptionUtil.listOfString[29] = "\u00a6'0bsxOf\u00edu\u00c9\u00f1xn\u00f6\u00a9\u00f0\u00bb\u00f1\u00ed\u00b1*\u00db\u00c6";
        LinkOptionUtil.listOfString[34] = "l\u00a8\u00a2WO\u0080\u00ed\u008b";
        LinkOptionUtil.listOfString_2[6] = "java/lang/Void";
        LinkOptionUtil.listOfString_2[9] = "java/lang/Boolean";
        LinkOptionUtil.listOfString_2[29] = "java/lang/Integer";
    }

    public static FontPathData calcFontPathData(String string) {
        long l = longValue ^ 0x2C71031A9870L;
        return CONST_822.get(string.toLowerCase());
    }

    /*
     * Exception decompiling
     */
    public static void doVoid_305() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private static /* synthetic */ boolean lambda$loadFonts$1(Path path) {
        long l = longValue ^ 0x69382A85EF5BL;
        long cfr_ignored_0 = 0x69866758FEBA4E6L ^ l;
        return path.toString().toLowerCase().endsWith(".ttf");
    }

    private static List<Path> getList() {
        long l = longValue ^ 0xA05CE15D565L;
        String[] stringArray = IllegalStateExceptionUtil2.getStringArray_6();
        ArrayList<Path> arrayList = new ArrayList<Path>();
        String[] stringArray2 = new String[5 >> 2];
        long cfr_ignored_0 = 0x5973D90D060BDD50L ^ l;
        stringArray2[3 & 4] = "fonts";
        arrayList.add(Path.of(JsonConfigurationUtil.CONST_4224.getAbsolutePath(), stringArray2));
        String[] stringArray3 = stringArray;
        ArrayList<Path> arrayList2 = arrayList;
        if (stringArray3 != null) {
            long cfr_ignored_1 = 0x4BE246BB397F00DFL ^ l;
            long cfr_ignored_2 = 0x2110FF16A25EDDC4L ^ l;
            arrayList2.add(Path.of("/home/user/.doubao/agent_mode/workspace/tools/jdk-21.0.13.1+2" + "/lib/fonts", new String[5 >> 3]));
            switch (StringBufferUtil.CONST_825[Util.method_668().ordinal()]) {
                case 1: {
                    long cfr_ignored_3 = 0x74F0EAB67A19C47FL ^ l;
                    String[] stringArray4 = new String[3 & 5];
                    long cfr_ignored_4 = 0x71CEDE92A0766255L ^ l;
                    stringArray4[2 & 5] = "Fonts";
                    arrayList.add(Path.of(System.getenv("WINDIR"), stringArray4));
                    long cfr_ignored_5 = 0x6FDCF108CA684EFL ^ l;
                    String[] stringArray5 = new String[3];
                    long cfr_ignored_6 = 0x3A532D888D2A7477L ^ l;
                    stringArray5[3 ^ 3] = "Microsoft";
                    long cfr_ignored_7 = 0x190DE7ADBCC21817L ^ l;
                    stringArray5[3 >> 1] = "Windows";
                    long cfr_ignored_8 = 0x4BEE7C6CABE0FB16L ^ l;
                    stringArray5[2] = "Fonts";
                    arrayList.add(Path.of(System.getenv("APPDATA"), stringArray5));
                    return arrayList;
                }
                case 2: {
                    long cfr_ignored_9 = 0x786088D846DB418FL ^ l;
                    String[] stringArray6 = new String[3];
                    long cfr_ignored_10 = 0x12CD8AF05D2F1781L ^ l;
                    stringArray6[3 & 4] = ".local";
                    long cfr_ignored_11 = 0x1F36EBB485912991L ^ l;
                    stringArray6[3 >> 1] = "share";
                    long cfr_ignored_12 = 0x5F40AC034AFF4F52L ^ l;
                    stringArray6[2] = "fonts";
                    arrayList.add(Path.of("/home/user", stringArray6));
                    long cfr_ignored_13 = 0x359811514D2334DCL ^ l;
                    String[] stringArray7 = new String[2 ^ 3];
                    long cfr_ignored_14 = 0x7ADEC376843F9B62L ^ l;
                    stringArray7[3 ^ 3] = ".fonts";
                    arrayList.add(Path.of("/home/user", stringArray7));
                    long cfr_ignored_15 = 0x47F8958E5DB5F41FL ^ l;
                    arrayList.add(Path.of("/usr/share/fonts", new String[5 >> 3]));
                    long cfr_ignored_16 = 0x628C931C1E16270EL ^ l;
                    arrayList.add(Path.of("/usr/local/share/fonts", new String[3 & 4]));
                    return arrayList;
                }
                case 3: {
                    long cfr_ignored_17 = 0x359811514D2334DCL ^ l;
                    String[] stringArray8 = new String[2];
                    long cfr_ignored_18 = 0x2DA584E316E810DEL ^ l;
                    stringArray8[3 & 4] = "Library";
                    long cfr_ignored_19 = 0x510EB45CDB0E1526L ^ l;
                    stringArray8[3 & 5] = "Fonts";
                    arrayList.add(Path.of("/home/user", stringArray8));
                    long cfr_ignored_20 = 0x557F0DECE24FAD29L ^ l;
                    String[] stringArray9 = new String[2 ^ 3];
                    long cfr_ignored_21 = 0x29BDCFB6D089420DL ^ l;
                    stringArray9[2 & 5] = "Fonts";
                    arrayList.add(Path.of("/Library", stringArray9));
                    long cfr_ignored_22 = 0x11C9C04E2487C9FCL ^ l;
                    String[] stringArray10 = new String[2];
                    long cfr_ignored_23 = 0x24C1F2C2A38F8BDBL ^ l;
                    stringArray10[3 & 4] = "Library";
                    long cfr_ignored_24 = 0x4BEE7C6CABE0FB16L ^ l;
                    stringArray10[2 ^ 3] = "Fonts";
                    arrayList.add(Path.of("/System", stringArray10));
                }
            }
            arrayList2 = arrayList;
        }
        return arrayList2;
    }

    public static Iterable<FontPathData> getIterable_2() {
        long l = longValue ^ 0xB06A7CADCA9L;
        return CONST_822.values();
    }

    private static Throwable calcThrowable_11(Throwable throwable) {
        return throwable;
    }

    private static String calcString_193(byte[] byArray) {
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

    private static String calcString_194(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x434D;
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
            LinkOptionUtil.listOfString_1[n2] = LinkOptionUtil.calcString_193(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_344(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = LinkOptionUtil.calcString_194(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_364(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_319(long l, long l2) {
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
            case 0 -> 25;
            case 1 -> 34;
            case 2 -> 23;
            case 3 -> 37;
            case 4 -> 27;
            case 5 -> 43;
            case 6 -> 16;
            case 7 -> 0;
            case 8 -> 10;
            case 9 -> 30;
            case 10 -> 40;
            case 11 -> 59;
            case 12 -> 13;
            case 13 -> 1;
            case 14 -> 48;
            case 15 -> 44;
            case 16 -> 33;
            case 17 -> 57;
            case 18 -> 58;
            case 19 -> 35;
            case 20 -> 17;
            case 21 -> 41;
            case 22 -> 53;
            case 23 -> 42;
            case 24 -> 38;
            case 25 -> 5;
            case 26 -> 46;
            case 27 -> 31;
            case 28 -> 39;
            case 29 -> 52;
            case 30 -> 62;
            case 31 -> 15;
            case 32 -> 9;
            case 33 -> 20;
            case 34 -> 6;
            case 35 -> 2;
            case 36 -> 54;
            case 37 -> 51;
            case 38 -> 63;
            case 39 -> 24;
            case 40 -> 8;
            case 41 -> 28;
            case 42 -> 26;
            case 43 -> 4;
            case 44 -> 61;
            case 45 -> 50;
            case 46 -> 11;
            case 47 -> 18;
            case 48 -> 55;
            case 49 -> 3;
            case 50 -> 29;
            case 51 -> 21;
            case 52 -> 19;
            case 53 -> 12;
            case 54 -> 32;
            case 55 -> 60;
            case 56 -> 22;
            case 57 -> 49;
            case 58 -> 47;
            case 59 -> 56;
            case 60 -> 7;
            case 61 -> 45;
            case 62 -> 14;
            default -> 36;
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
        LinkOptionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_306() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "SbH_.4OxJ\u00034 _{\u0001\u00120(Y~[_5,L|\u0001\u00039/Xu]_\u01f0";
        objectArray[1] = "v\u001c\\\"8ih\u0014Fm^}o\u0015g\"f";
        objectArray[2] = "1L)\u007fl\u001f:C80\u0016\u001b)B(\u007f \u001f>";
        objectArray[3] = "#jH\u0004c,?pJXy8/s\u0001I~+)6CEv>%vH\u0004X\u0015#\u007f";
        objectArray[4] = "$5AL2\u0006/:P\u0003O\u001e<=YJ";
        objectArray[5] = "a\u0011DPip\u00141O_x?u?DT|e\u0001";
        objectArray[6] = Void.TYPE;
        LinkOptionUtil.listOfString_2[6] = "java/lang/Void";
        objectArray[7] = "@$$\u0001Y\u0006\\>&]C\u0012L=mLG\u001aJ87\u0001B\u001e_:m]N\u001dK31\u0001\u0231";
        objectArray[8] = "B\u0015zE?775qJ.xJ-bM'1\"";
        objectArray[9] = Boolean.TYPE;
        LinkOptionUtil.listOfString_2[9] = "java/lang/Boolean";
        objectArray[10] = "o:4?\u001aDq2.pGEw>#3\u001abq)'?Y";
        objectArray[11] = "\u0014\u001bW[]j\n\u0013M\u0014\u0015j\u0010\u0019US\u001cqP9NT\u0000j\u0013\u001fS";
        objectArray[12] = "Vdm_9:Hlw\u0010^;YwzJx=";
        objectArray[13] = "~yE\u0017ZbuvTX;l~}P\u0002";
        objectArray[14] = "\u001f\b4\u0007!A\u0003\u00126[;U\u0013\u0011}J?]\u0015\u0014'\u0007\u040c";
        objectArray[15] = "\u0006$L07!\u001a>Nl-5\n=\u0005}*&\fxGq\"3\u00008L0\t;\u000e1Nl";
        objectArray[16] = "w.\u007f\u0005J|i&eJ(`n;";
        objectArray[17] = "L}~d& Pg|8<4@d7);'F!w% <Efz+ <La7>-%F!W% <Efz+ <La";
        objectArray[18] = "&,W>\u001cI%\"\u000f9[K)cg6^B?";
        objectArray[19] = "f\";B~fe,cE9dim\u001dB$`";
        objectArray[20] = "\u007f\u000fp\u001cAO\n-s\u0012\u0019HM/\u007fSqGH&L\u0014DGP\fj\t^AJx";
        objectArray[21] = ",\u000b5CP52\u0003/\f\u00185(\t7K\u0011.h:1G\u001a)%\u000b7G";
        objectArray[22] = "B\t+\u0000\t\u00137+(\u000eQ\u0014p)$O3\u001bw.\u000e\u0011\u000b\u001bv+z";
        objectArray[23] = "\u0013o \u0000+U\rg:OFO\u0015b3\u0002qI\u0016`";
        objectArray[24] = "\u0016v,&\u00046cT/(\\1$V#i>>#Q\t7\u0006>\"T}";
        objectArray[25] = "toHbT\u001chuJ>N\bxv\u0001/J\u0000~s[bO\u0004kq\u0001>C\u0007\u007fx]b\u0534";
        objectArray[26] = "4\u0013\u0004y;\u001a(\t\u0006%!\u000e8\nM4%\u0006>\u000f\u0017y \u0002+\rM%,\u0001?\u0004\u0011y\u015a";
        objectArray[27] = "-;g\u0017\u0011K0.?0PD3";
        objectArray[28] = ";2\u0004#z\u0002>}4+8\u000e";
        objectArray[29] = Integer.TYPE;
        LinkOptionUtil.listOfString_2[29] = "java/lang/Integer";
        objectArray[30] = "W\tp0b=K\u0013rlx)[\u00109}\u007f:]Utq}%Y\u0015s0u0[\u001egjy'V\b9Zy;H\u001ac}x\r@\u0018rnd!W\u0015";
        objectArray[31] = "xA1\u001c\u001c$sN Sq sR\u0014\u0018C=wN$\u0018";
        objectArray[32] = "$@\u0004;\u0013%Q`\u000f4\u0002j0n\u0004?\u00060D";
        objectArray[33] = "`yNM'\u0016e6qBy\n~KL^l\u001eg";
        objectArray[34] = "P\u001d\u0014\u0006jvL\u0007\u0016Zpb\\\u0004]KwqZA\u0006\\qoLA:gMwV\u0003\u0000";
        objectArray[35] = "\u0017__P\u00004\u001cPN\u001fm4\u001cMZ";
        objectArray[36] = "XXB'\u0014<DB@{\u000e(TA\u000bj\n RDQ'\u000f$GF\u000b{\u0003'SOW'\u0191";
        objectArray[37] = ">C";
        objectArray[38] = "\u001fs\u001e+4.\u0014|\u000fdI;\u0006f\r'";
        objectArray[39] = ",?$hgw,?34kx6t3*km1\u0005as<:!615yAsoh";
        objectArray[40] = "\u001c\u001ak{y8\u001c\u001a|'u7\u0006Q|9u\"\u0001 .`\"";
        objectArray[41] = "\"\u0012(qz,W2#~kc**0yb*B";
        objectArray[42] = "$Cv.\u001bq*Ic\u0012\u04c9\u000b:\u001b.,\u0018r;\u0019o";
        objectArray[43] = "\u0000\u0007ii+k\u0001\u0005(W \u007f\u0000|/\u001b\"|\u0015F1+O#@P>/~/APeW~.\u0017P-fr/\u0017\u000bUfsy\u0017CdjryL;";
        objectArray[44] = "S5\\\u0001B\u0010\bn\u0018\u001d+\u0019R8A\u0016P|\u000f4K\u000eDCQ3G\u001c+";
        objectArray[45] = "\u0016w;NkN\u0018}.r\u038b4Js4\u0010c\u000b\u0014t8\u0002";
        objectArray[46] = "S'K\t\u001e3\b|\u000f\u0015w0\\:q\r\u001221|G\u001aL3\u0000{\bZH_";
        objectArray[47] = "4L`V\u001av,L4Y{$,\u00117@\u0016\u00011\u001a\"<\u0018\";\u0005?P\u0007>=\u000e^^\u001a3;\u00152\u0005Aw'|<\fE%7E$\f\u0011*V";
        objectArray[48] = "ove6:\noyq7_\u001f7cY`4\u0011P)+7n\ni\".ioql~.8n\u00176 kn_";
        objectArray[49] = "\u001dCTj\u0005~MG\u001cjnn\u0016nMv\u0003\u0012\u0013AP\u007f\u0007~H\u001a\u0014cn";
        objectArray[50] = "\u0013 \u000f(?\u0005\u0014oO,SYO<\nL2HIPKc-\u000fEaL,m\u000b)n\u0011x1[\u00160\u0016t#4";
        objectArray[51] = "<|-m5\u001b:(7g[\b+\u001c;x&\r9<\u0018v?\u0004P*5o#\u0002<z1'#i0\u007f$r\"\u0004>~&w[W0-4xd\t7!&\u0017";
        objectArray[52] = "\u0011Bg\u0018\u0004l\u0000\u0015<\b}s\u0011A6\u0010\u0014pkN:\u001b\u0004u\u0007Q&\u001d\u000f\u0014";
        objectArray[53] = "%\u0019\u001f!N\u0002$\u001b^\u001fA\u001f4LY\u001f\u0016\u001cc\u0014\u0012yLB&B#";
        objectArray[54] = "\u001d\u001a+aI$\u0005\u001a\u007fn(r\u0012V[lNa9Cpf('\u000fT.g\u0019 @\u0014*\u000b";
        objectArray[55] = "\u000em\t5c\u0001\u0002w\u001bx\n\u0005\u0018z\u001f v\u0003\u001e\u0017U\"f\\\u001bw\u0014 0\\d";
        objectArray[56] = "Q\u0007Hi3I\bQ\thJ\\\u0002B\u001e\u0005pS\u0015\u0003\u00144w\u001cU\u0007x`1G\u000fIA8rA[8Dbp\u0012Z^\u001e<5Dk";
        objectArray[57] = "\"-y\u001c/L*(gRE_(2E@>W84t@\fK\u001e2e@,UEtoS~\\ts \u0013z0#%dN/J8\u007fdPE";
        objectArray[58] = "!(\u000b^\u00155/\"\u001eb\u001bOz1\u0010\u001a\u0002,,4\b\u001erv>3\u0017\u0012\u0011 ;+\u0013b";
        objectArray[59] = "\u0007\u007fp\u0005MP_>/S(@\n\u007fY]MBg9oJ\u0013CV> \n\u0017/";
        objectArray[60] = "tc$M\u000ei,\"{\u001bk\u01c5\u0014~p\u0013\u0005i\u007fgt\u001fP\u0016";
        objectArray[61] = "O+\u000f^f/Tq\u000f@\f>M'\u000fP\fiNzE\fj3\u0010?\u0013=";
        objectArray[62] = "\u001f+#=*o\u0007t?<M\u056fgic4*c\u0006!dt1";
        objectArray[63] = "rs/\u0004!dsqn:*prO\"\u0006.vv~.\u0007.-\u000e~/Q.e?r.Qu\u001d";
        objectArray[64] = ":\u001fPy\r&=P\u0010}akg+I=\fmK\u0006U/a-p\u0011\u0015.P*?Q\u0011B";
        objectArray[65] = "1\u00176\u0011wka\u0013~\u0011\u001c`3tt\u0019b<1EsV\"8]\u000f,\u0011saf\r(\u0004,\u00071\u00176\u0011wka\u0013~\u0011\u001c";
        objectArray[66] = "\u0017j\u0011\u000f\u0005~Ao\t\u000butB{5\n\reTz\u0015\f\u0018q..\u0013\b\rmMx\u0016\u0010\t\u001d\u0012pTFD{H.\u0011\u0010u";
        objectArray[67] = "\u0012j\f\u001d\bgZ.\u0010\u0003ts\u0006l\u0004\u0006\n\u001cQ`\u0017[\u0018-V/W_t&\u001bnR\fE!T.V`";
        objectArray[68] = "#fN?\u001f\u0005#iZ>z\u0015xnDmzB{3\u000e1\u001c\u0018%vX\u0000";
        objectArray[69] = "u\u001e\u000b \rt-_Tvh\u0234\u0015\u0003_~\u0006t~\u001a[rS\u000b";
        objectArray[70] = "Y\u007f/kA\r\u000fz7o1\u0001\r~\u0015~J\u0015\tm=\u0013\u000b\u001e\u001e9<\"\fQ^=P";
        objectArray[71] = "q\u0016w\\G=p\u00146b[9q*z^H/u\u001bv_Ht\r\u001bw\tH<<\u0017v\t\u0013D<\u0016 \t[u0\u0017 R#";
        objectArray[72] = "\u0004 fZ#i\b:t\u0017Jk\u0000Z;\u001a!g\u0016k7\u001b!<nk6M!t_g7Mz\f\u0004 fZ#i\b:t\u0017J";
        objectArray[73] = "\u000eNy\u0019\u0015xO\u0018t\u0018%\u047b3\f}\u0005Jx\b\u000ey\u0010\u0015\u001e";
        objectArray[74] = "$\rr^\b |L-\bm\u0140D\u0010&\u0000\u0003 /\t\"\fV_";
        objectArray[75] = "to,m!(5mzm^.)t<Uot/o8dcu/4@";
        objectArray[76] = "X\nnJe\u001fE\u0006k\u0011\u0018S<\f!\b#\u0013\r\u000bnH'\u007f\u0006F/MtN\u0001\toI\u0018";
        objectArray[77] = "*U\"yI\u007fvX!?6\u053d\u001bM&=T,dM\"&Q";
        objectArray[78] = "aB\u0019|X@w]F\u007f7LvD\u001bf[~%\u0006K\u0001MF+V\u0002y\\\u0011pF{";
        objectArray[79] = "&h~U(\u0018(bki\u01d5b.vv\u0015&\u0007\"ldXO";
        objectArray[80] = "E-wZz\u000e\u0019 t\u001c\u0005\u0288t=+\u001ah\t\u0018fp^t";
        objectArray[81] = "\u0001-\u00139\u0015e\u000f'\u0006\u0005\u03cb\u001f\u001fuK;\u0016f\u001ew\n";
        objectArray[82] = "\u0002I\u001d5eiCKK5\u001ai[Y7`ju2\u001c\u0011fxf\rB\u0016jj\t";
        objectArray[83] = "F^.\u000e9v@\n4\u0004W{C\u00006t;gR\u001c>\u0018kc\u001a\u001cU\u0018&|W\t1\u001en?\u001bdj\u001b&;O\u001fj\u00142:*";
        objectArray[84] = "\u0012sM[CA\u0012|YZ&TLx@\t\\:@yL\u000eEY]%LY&\u0005Bm\u0003\u0001]\u0005My\u0002d";
        objectArray[85] = "\f?\u0017\u0015H\u001c\nk\r\u001f&\u000f\u001bI\r\u0015K\u0005\u001cb\u0016\u001e&\u0002\u0003}\u0014\u0004JR\u00075\u0014oFW\u0012`\u0015\u0002HV\u0010elQF\u0005\u0002jS\u000fA\t\u0010\u0005";
        objectArray[86] = "8Ll5tja\u001a-4\rmx\t;#\r:r\rg5<==McYh{f\u0017-`08`C\\ej:3B:?4\u007fes";
        objectArray[87] = "{$\u0003Wdgc$WX\u00051thsT`?}e=\u0007u \"x\f\u0000:`&\u0014";
        objectArray[88] = "uV%i2)nZo%T1iJ+9\b)]J39T,rW:=8w)\u0013&T2%hH=.)\u007fhVWh3t\"\u001a12m1t+";
        objectArray[89] = "\u0013\u0001\u0006[%\n\u001f\u001b\u0014\u0016L\u0006\u0015\u0017j\u0016p\u0004\u0012\u0003[\u001aq\u0004I{TG'\r\u0016D\n@+\u001fy";
        objectArray[90] = "g\u007f_QZ&/;CO&2sybVA%s\u007fF]&gn{\u0001@\u0017`!;\u0005,\u001c-`>V\u001d\u001bb ::";
        objectArray[91] = "\u0010%Af-\u0019Hd\u001e0H\u0252p8\u00158&\u0019\u001b!\u00114sf";
        objectArray[92] = "\r+\u000e^r\u0012VpJB\u001b\u0011\u00026;Y`\u0019\u000b7\u000e^C\u0017\u0013*r\tk\u0000T&C\u000e$@PJ";
        objectArray[93] = "\u0019\u0010\ti\r\u001e\u001e_ImaDD\u0006\u000b;\u0000IX`\u00130[M\\\u000bG#]U#^\u00179\u0003@\u001c\u0000\u00105\u0011/";
        objectArray[94] = "OL\u001a-Z-X_\\3 k%\u0007\u0015,\u001b+\u0014\u0000Zl\u001fG\u001fM\u001biLv\u0018\u0002[m ";
        Object[] objectArray2 = objectArray;
        objectArray[95] = "\u0010Ek\u0010Nv\u0011G*.Tf\b\u0004:U*`PBhG@7\u0016B1.";
    }

    private static Class calcClass_281(long l, long l2) {
        Class<?> clazz = null;
        int n = LinkOptionUtil.calcInt_319(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            LinkOptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_843(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_844(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_845(long l, long l2) {
        int n = LinkOptionUtil.calcInt_319(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = LinkOptionUtil.calcClass_281(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LinkOptionUtil.calcClass_281(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LinkOptionUtil.calcField_843(clazz3, string2, clazz2)) != null) {
                    LinkOptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LinkOptionUtil.calcField_844(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LinkOptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LinkOptionUtil.calcClass_281(926292068013896L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_843(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_844(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_845(long l, long l2) {
        int n = LinkOptionUtil.calcInt_319(l, l2);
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
                clazz3 = LinkOptionUtil.calcClass_281(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LinkOptionUtil.calcClass_281(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LinkOptionUtil.calcMethod_843(clazz, string, clazz2, n2, classArray2)) != null) {
                        LinkOptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LinkOptionUtil.calcClass_281(926292068013896L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LinkOptionUtil.calcMethod_844(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LinkOptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LinkOptionUtil.calcClass_281(926292068013896L, 0L);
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

    private static MethodHandle calcMethodHandle_281(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'f' || c == '\u00a2' || c == 'L' || c == '\u00ec') {
                field = LinkOptionUtil.calcField_845(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'L' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = LinkOptionUtil.calcMethod_845(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_345(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LinkOptionUtil.calcMethodHandle_281(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_365(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(LinkOptionUtil.class, "calcObject_344", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(LinkOptionUtil.class, "calcObject_345", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

