/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.datatransfer.Transferable;
import java.awt.image.BufferedImage;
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
import com.mojang.blaze3d.platform.NativeImage;
import org.rusherhack.client.CipherUtil2;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.ExtraScreenshotMode;
import org.rusherhack.client.impl.UnsupportedFlavorExceptionUtil;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.events.game.EventNativeImage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class WindowViewHandlerBaseUtil3
extends ToggleableModule {
    private final BooleanSetting booleanSetting;
    private final EnumSetting<ExtraScreenshotMode> enumSetting;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public WindowViewHandlerBaseUtil3() {
        long l = longValue ^ 0x5F395559E166L;
        long cfr_ignored_0 = 0x2A1725E41B32A098L ^ l;
        long cfr_ignored_1 = 0x4E22BD73B6FDB37BL ^ l;
        super("ExtraScreenshot", "Upload your screenshots to the web automatically", ModuleCategory.MISC);
        WindowViewHandlerBaseUtil3 windowViewHandlerBaseUtil3 = this;
        long cfr_ignored_2 = 0x7D651FA16BEAE3CEL ^ l;
        this.enumSetting = new EnumSetting<ExtraScreenshotMode>("Mode", ExtraScreenshotMode.UPLOAD);
        WindowViewHandlerBaseUtil3 windowViewHandlerBaseUtil32 = this;
        long cfr_ignored_3 = 0x5019B411875C8C6EL ^ l;
        this.booleanSetting = new BooleanSetting("Save", 5 >> 2);
        Setting[] settingArray = new Setting[2];
        settingArray[2 & 5] = this.enumSetting;
        settingArray[2 ^ 3] = this.booleanSetting;
        this.registerSettings(settingArray);
    }

    private static Transferable calcTransferable(BufferedImage bufferedImage) {
        return new UnsupportedFlavorExceptionUtil(bufferedImage);
    }

    @Subscribe
    private void setEventNativeImage(EventNativeImage eventNativeImage) {
        block0: {
            long l = longValue ^ 0x5B5F87B3BF26L;
            WindowViewHandlerBaseUtil3 windowViewHandlerBaseUtil3 = windowViewHandlerBaseUtil32;
            WindowViewHandlerBaseUtil3 windowViewHandlerBaseUtil32 = eventNativeImage.getclass_1011();
            CipherUtil2.calcFuture_2(() -> windowViewHandlerBaseUtil3.lambda$onScreenshot$0((NativeImage)windowViewHandlerBaseUtil32));
            if (((Boolean)windowViewHandlerBaseUtil3.booleanSetting.getValue()).booleanValue()) break block0;
            eventNativeImage.setCancelled((3 & 5) != 0);
        }
    }

    /*
     * Exception decompiling
     */
    private /* synthetic */ void lambda$onScreenshot$0(NativeImage var1_1) {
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
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                WindowViewHandlerBaseUtil3.longValue = VectorUtil.calcUtil3_2(-4443424185520141515L, 1884191639966046364L, MethodHandles.lookup().lookupClass()).calcLong_10(21618331673107L);
                WindowViewHandlerBaseUtil3.listOfObject = new Object[107];
                WindowViewHandlerBaseUtil3.listOfString_2 = new String[107];
                WindowViewHandlerBaseUtil3.doVoid_1053();
                WindowViewHandlerBaseUtil3.map = new HashMap<K, V>(13);
                var0 = WindowViewHandlerBaseUtil3.longValue ^ 44607288314872L;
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
                var9_3 = new String[19];
                var7_4 = 0;
                var6_5 = "\u00d9N\u0082\u0092M\u00e9S\u0093&\u0097C\u00b2\u008c\u0088y\u0099B\u00c9\u00b4\u00b4\u00aeBO\u00f5\u009c\u001e\u00ce\u00c8V\u00fc-\u00e4\u0010\u0090\u00a0\u00d8\u00b6\u00d3\u00fa\u008b\u00fbm~\u00d8\u00c2\u00d0i\u00ebP\u0010~-\u00b0\u009b\u00da|\t><\u00a7\u000f\u0093\u00ef\u008d\u00bb;\u0010y\u00cf\u0097\u00ec\t\u00f8[\u00d6\u00ab;K\u0002J\u00f9\u00b4\u009b\u0018\u00cf\\\u0096\u0099|\u00e8JqB\u00c1\u00b8\u00e5\u0080B\u00f8\u0014\u00b1Z\u00fe\u0082T\f\u009b\u0018XF&\u0004b\u00a5\b\f\u00e9\u00e4\u00eby\u00a7\u00cf\u00b8\u0000\u00be;\u00f3{\u00e4\u00d3F\u00c8\u00bf\u0017\u00b8,\u00c9\u0098\u00c2x<xt\u0097\u00d0pS\u00d8 [\\\u008c\u0097X\u00a1\u009c\u0088\u00cc\u00dc`\u00ffw?\u00e6\u00f9$\u001cC\u00855)*\n\u0084\u0096\u0005\u00f2bM\n\u00c7Iq\u00fd\u0015\u001f}\u0018?S\u0003\u00b2\n\u0010\u0091\u00c0t\u0010\u0097}\u00b4\u00a2\u00d2\u00ec\u0089&\u00b4\u00ac\u00a5a\u00caNT\u00f98\u009a\" \u0011\u00d8\u0016\u00a8\u00aea\u00fd3\u0091\u00af8\u00c8u\u00aeJ\u00c2\u00e3\u001a\u00d7X[U2\u00b6\u0000\u00acqw\u00a2\u0011(\u0099\u00f8H\u001e\u00a7\u00d8\u00b1S\u00fa\u001e\u0083!\u00d5\f.X\"!\r\u008c~\u00bc \u0001\u009a\u00f7\u00dd_\u00bd)\u00d7\u00b2\u0013\u00ff\u00c5\u008b\u0085C\u00b3\u008f\u00f5\u0016\u00fb\u0097\u00c6\u00bb\u0003\u00ae\u009cB\u00fad\u0011\u00f9\u0094@\u00ad\u00ba\u00a7]|[D}\"\u00a4n\u007f\u0015)F\u00f9\u00fe\u00e3\u00aa0\u00bb\u00b3\u00cb\u0088\u00dbM\u0093\u00fd\u00b3\u00f4\u00a1\u00c9\u00e4\u00fe\u00ab\u00ab\u0017\u00fc[V\u00d7G\u001d-\u00eaqo\u0089\u008e\u0013q|\u0095\u00ab@\u00ffU\u00cdF0\u00fb\u0090]<(,\u00ec@\u001c\u0001\u00b3\u00b1=\u00bdt\u0081\u00d0\u0007\u009e\u00d1\u00d8\u009d\u0091b\u00e2\"\u001e\u00bbh\u0087\u000e\u0081\u0002\u00ae<$\u00ef\u00d6GF\f\u00bd<-\u0095P\u00eeg\u00b4\u0095\u0011s\u00cd4\u00e2\u00a0L\u00f0\u009f\u00bf?\u00f85\b\u001fV\u00d9u\u00bc\u0007\u00f9m\u00bcC\u00a5\u00c4WF\u00a9\u00e0h\u00d6S\u001e\u00d9\u00ee\u008e\u009f\u00f8-s9\u00f9\u0002\u008b\u0015+\u00a1\u00a8\u00ce\u00ef\u000f{^:\u000e\u0005.\u00d7}\u00c4\u0088\u00e0\u00ed[@\u00eb\t+\u00c4~\u00bdW\u007fC\u00fa@\u00adGK!M\u00de\u0098\u001d\u00a3\u00bc\u0003~\u008f\u0093?\u00a5\u00d1\u009a,\u008a&QNVb\u00e6\u00ac-\u00b0\u00cc\u0002\u00d7\u00d0`\u00ef\u0003B\u00e3\u0098\u00db\u00e0\u00c4y\u00a0\u00f1\u008c\u00c3AsW\u00c4\u000b\u00c0)\u00e3\u001f?\u0096\u0015\u008a\rL\u00e8\u00e8\u0010j\u00efl\u00f2J\u00ea\u0087\u00b3\f\u0082\f^\u00f5\u008e\u00d9W\u0010\u008e\u00f4u\u00b4\u00ccX\u001eR\u0000pU\u008e\u009c?\u008b\u00a0\u0010\u00f5\u00ee\u0001D\u00d9\u0000\u00f5\u0006\u00c2\u0086\u00f6\f\u00c1nHn8I\u00e3fy\u00ecZ\u00029 k\u00dc\u00f3\u0019la6\u0092\u00d7[\u00fb\u0001lW\u00c72*z\u00ca\\\u00a8x\u000e\u00bf\u00ed\u00f5\u0019\u00d2\u009e\u00cff:u`\u00f6\u00fcE<\u00f1Z\u0089\\\u00c10\u00dc\u0010u";
                var8_6 = "\u00d9N\u0082\u0092M\u00e9S\u0093&\u0097C\u00b2\u008c\u0088y\u0099B\u00c9\u00b4\u00b4\u00aeBO\u00f5\u009c\u001e\u00ce\u00c8V\u00fc-\u00e4\u0010\u0090\u00a0\u00d8\u00b6\u00d3\u00fa\u008b\u00fbm~\u00d8\u00c2\u00d0i\u00ebP\u0010~-\u00b0\u009b\u00da|\t><\u00a7\u000f\u0093\u00ef\u008d\u00bb;\u0010y\u00cf\u0097\u00ec\t\u00f8[\u00d6\u00ab;K\u0002J\u00f9\u00b4\u009b\u0018\u00cf\\\u0096\u0099|\u00e8JqB\u00c1\u00b8\u00e5\u0080B\u00f8\u0014\u00b1Z\u00fe\u0082T\f\u009b\u0018XF&\u0004b\u00a5\b\f\u00e9\u00e4\u00eby\u00a7\u00cf\u00b8\u0000\u00be;\u00f3{\u00e4\u00d3F\u00c8\u00bf\u0017\u00b8,\u00c9\u0098\u00c2x<xt\u0097\u00d0pS\u00d8 [\\\u008c\u0097X\u00a1\u009c\u0088\u00cc\u00dc`\u00ffw?\u00e6\u00f9$\u001cC\u00855)*\n\u0084\u0096\u0005\u00f2bM\n\u00c7Iq\u00fd\u0015\u001f}\u0018?S\u0003\u00b2\n\u0010\u0091\u00c0t\u0010\u0097}\u00b4\u00a2\u00d2\u00ec\u0089&\u00b4\u00ac\u00a5a\u00caNT\u00f98\u009a\" \u0011\u00d8\u0016\u00a8\u00aea\u00fd3\u0091\u00af8\u00c8u\u00aeJ\u00c2\u00e3\u001a\u00d7X[U2\u00b6\u0000\u00acqw\u00a2\u0011(\u0099\u00f8H\u001e\u00a7\u00d8\u00b1S\u00fa\u001e\u0083!\u00d5\f.X\"!\r\u008c~\u00bc \u0001\u009a\u00f7\u00dd_\u00bd)\u00d7\u00b2\u0013\u00ff\u00c5\u008b\u0085C\u00b3\u008f\u00f5\u0016\u00fb\u0097\u00c6\u00bb\u0003\u00ae\u009cB\u00fad\u0011\u00f9\u0094@\u00ad\u00ba\u00a7]|[D}\"\u00a4n\u007f\u0015)F\u00f9\u00fe\u00e3\u00aa0\u00bb\u00b3\u00cb\u0088\u00dbM\u0093\u00fd\u00b3\u00f4\u00a1\u00c9\u00e4\u00fe\u00ab\u00ab\u0017\u00fc[V\u00d7G\u001d-\u00eaqo\u0089\u008e\u0013q|\u0095\u00ab@\u00ffU\u00cdF0\u00fb\u0090]<(,\u00ec@\u001c\u0001\u00b3\u00b1=\u00bdt\u0081\u00d0\u0007\u009e\u00d1\u00d8\u009d\u0091b\u00e2\"\u001e\u00bbh\u0087\u000e\u0081\u0002\u00ae<$\u00ef\u00d6GF\f\u00bd<-\u0095P\u00eeg\u00b4\u0095\u0011s\u00cd4\u00e2\u00a0L\u00f0\u009f\u00bf?\u00f85\b\u001fV\u00d9u\u00bc\u0007\u00f9m\u00bcC\u00a5\u00c4WF\u00a9\u00e0h\u00d6S\u001e\u00d9\u00ee\u008e\u009f\u00f8-s9\u00f9\u0002\u008b\u0015+\u00a1\u00a8\u00ce\u00ef\u000f{^:\u000e\u0005.\u00d7}\u00c4\u0088\u00e0\u00ed[@\u00eb\t+\u00c4~\u00bdW\u007fC\u00fa@\u00adGK!M\u00de\u0098\u001d\u00a3\u00bc\u0003~\u008f\u0093?\u00a5\u00d1\u009a,\u008a&QNVb\u00e6\u00ac-\u00b0\u00cc\u0002\u00d7\u00d0`\u00ef\u0003B\u00e3\u0098\u00db\u00e0\u00c4y\u00a0\u00f1\u008c\u00c3AsW\u00c4\u000b\u00c0)\u00e3\u001f?\u0096\u0015\u008a\rL\u00e8\u00e8\u0010j\u00efl\u00f2J\u00ea\u0087\u00b3\f\u0082\f^\u00f5\u008e\u00d9W\u0010\u008e\u00f4u\u00b4\u00ccX\u001eR\u0000pU\u008e\u009c?\u008b\u00a0\u0010\u00f5\u00ee\u0001D\u00d9\u0000\u00f5\u0006\u00c2\u0086\u00f6\f\u00c1nHn8I\u00e3fy\u00ecZ\u00029 k\u00dc\u00f3\u0019la6\u0092\u00d7[\u00fb\u0001lW\u00c72*z\u00ca\\\u00a8x\u000e\u00bf\u00ed\u00f5\u0019\u00d2\u009e\u00cff:u`\u00f6\u00fcE<\u00f1Z\u0089\\\u00c10\u00dc\u0010u".length();
                var5_7 = 32;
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
                    var9_3[var7_4++] = WindowViewHandlerBaseUtil3.calcString_1079(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u0090W$)\u00d5\u0017wv\u008d\u00e1\u00fdR\u00bc\u00fd\u008f\u00a9\u00b1\u00b6\u009ew|\u00ea\rP\u00d8\u00d8\u00d6\u00c4\u008c\u000b\u0087,\u00dd\u00f7\u0090\u0001\u00bc\u001f\u000b\u00950}\u00b0\u0081\u00c6O\u00d7\u00f4\u00ed$\u0090\u0083\u00ea\u00f8\u00f3\u00cd\f|h\u00d8\u0010MC\u0099\u0083*\u008040q(\u00dd\u001a\u001c\u00b8\u0080,\u00a5\u009a6\u0098\u00f4F\u00ba4\u0019\u00e1\u00b4\u0094";
                    var8_6 = "\u0090W$)\u00d5\u0017wv\u008d\u00e1\u00fdR\u00bc\u00fd\u008f\u00a9\u00b1\u00b6\u009ew|\u00ea\rP\u00d8\u00d8\u00d6\u00c4\u008c\u000b\u0087,\u00dd\u00f7\u0090\u0001\u00bc\u001f\u000b\u00950}\u00b0\u0081\u00c6O\u00d7\u00f4\u00ed$\u0090\u0083\u00ea\u00f8\u00f3\u00cd\f|h\u00d8\u0010MC\u0099\u0083*\u008040q(\u00dd\u001a\u001c\u00b8\u0080,\u00a5\u009a6\u0098\u00f4F\u00ba4\u0019\u00e1\u00b4\u0094".length();
                    var5_7 = 40;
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
                    var9_3[var7_4++] = WindowViewHandlerBaseUtil3.calcString_1079(var10_9).intern();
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
        WindowViewHandlerBaseUtil3.listOfString = var9_3;
        WindowViewHandlerBaseUtil3.listOfString_1 = new String[19];
        WindowViewHandlerBaseUtil3.listOfString_2[3] = "java/lang/Boolean";
        WindowViewHandlerBaseUtil3.listOfString_2[11] = "java/lang/Void";
        WindowViewHandlerBaseUtil3.listOfString_2[15] = "java/lang/Integer";
    }

    private static Throwable calcThrowable_42(Throwable throwable) {
        return throwable;
    }

    private static String calcString_1079(byte[] byArray) {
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

    private static String calcString_1080(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4403;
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
            WindowViewHandlerBaseUtil3.listOfString_1[n2] = WindowViewHandlerBaseUtil3.calcString_1079(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1320(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = WindowViewHandlerBaseUtil3.calcString_1080(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1509(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1315(long l, long l2) {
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
            case 0 -> 5;
            case 1 -> 3;
            case 2 -> 27;
            case 3 -> 10;
            case 4 -> 61;
            case 5 -> 49;
            case 6 -> 62;
            case 7 -> 63;
            case 8 -> 45;
            case 9 -> 1;
            case 10 -> 11;
            case 11 -> 14;
            case 12 -> 41;
            case 13 -> 9;
            case 14 -> 36;
            case 15 -> 13;
            case 16 -> 56;
            case 17 -> 44;
            case 18 -> 7;
            case 19 -> 30;
            case 20 -> 23;
            case 21 -> 38;
            case 22 -> 55;
            case 23 -> 48;
            case 24 -> 54;
            case 25 -> 40;
            case 26 -> 52;
            case 27 -> 25;
            case 28 -> 16;
            case 29 -> 35;
            case 30 -> 15;
            case 31 -> 57;
            case 32 -> 6;
            case 33 -> 46;
            case 34 -> 20;
            case 35 -> 33;
            case 36 -> 34;
            case 37 -> 50;
            case 38 -> 47;
            case 39 -> 22;
            case 40 -> 59;
            case 41 -> 42;
            case 42 -> 39;
            case 43 -> 24;
            case 44 -> 37;
            case 45 -> 12;
            case 46 -> 17;
            case 47 -> 29;
            case 48 -> 31;
            case 49 -> 32;
            case 50 -> 2;
            case 51 -> 8;
            case 52 -> 21;
            case 53 -> 18;
            case 54 -> 51;
            case 55 -> 58;
            case 56 -> 60;
            case 57 -> 53;
            case 58 -> 0;
            case 59 -> 43;
            case 60 -> 26;
            case 61 -> 4;
            case 62 -> 28;
            default -> 19;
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
        WindowViewHandlerBaseUtil3.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1053() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "E\bf\u0017q-Y\u0012dKk9I\u0011/Zo1O\u0014u\u0017j5Z\u0016/\u0505";
        objectArray[1] = "m\u0017\u001f\nsqq\r\u001dViea\u000eVGnvgK\u000bAupk\u000b\u001f\nDjw\b+Aupk\u000b\u001f";
        objectArray[2] = "<\u0001g\u0019[Z!\u0014??\u0007Z&\bx\u001b\u0006~8\u0016x\n\u001aU;\u0005\u007f\f";
        objectArray[3] = Boolean.TYPE;
        WindowViewHandlerBaseUtil3.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = "HTb.3\bGA:\u001aO/";
        objectArray[5] = "F]\b{T\fMR\u00194)\u0014^U\u0010}";
        objectArray[6] = "\f>,u\u00194\u00006->P<\u001c>/u4(\u0000?\u00047\u001b6\n?5";
        objectArray[7] = "\u0006wQ!\t\u0019\u001amS}\u0013\r\nn\u0018l\u0017\u0005\fkB!\u0012\u0001\u0019i\u0018\u028d";
        objectArray[8] = "H6a a\u000bC9po\u0000\u0005H2t5";
        objectArray[9] = "Q<G\u00050}M&EY*i]%\u000eH-z[`SN6|W G\u0005\u0011mJ:IE%";
        objectArray[10] = "\u000f|ag\u001b=\n3U\u007fA1$oegL\u001b\u0010igsA\u0007\u0011orgX";
        objectArray[11] = Void.TYPE;
        WindowViewHandlerBaseUtil3.listOfString_2[11] = "java/lang/Void";
        objectArray[12] = "|\u0010f;p8`\ndgj,p\t/vn$v\fu;c=zLt|,:z\fezucD\u000boqm:E\u000bdbJ,}\u0006mpp\u000fr\u0011d";
        objectArray[13] = "m\u0010";
        objectArray[14] = "vl!\u0002\u000f<jv#^\u0015(zuhO\u0011 |p2\u0002\u0014$irh\u0350";
        objectArray[15] = Integer.TYPE;
        WindowViewHandlerBaseUtil3.listOfString_2[15] = "java/lang/Integer";
        objectArray[16] = "9m=%m_5e<n$W)m>%@C5l\u001fi`U9v";
        objectArray[17] = ")J\"J\\`,\u0005\u0012B\u001el";
        objectArray[18] = ">\u001b|'78\"\u0001~{-,2\u00025j)$4\u0007o', !\u00055\u00c8";
        objectArray[19] = "\u0014\u007f&\u0001iV\be$]sB\u0018foLwJ\u001ec5\u0001zS\u0012#4[rO\b#\u0016Jyv\u000fd-\\";
        objectArray[20] = " \u001bVmLW+\u0014G\"!W+\tS";
        objectArray[21] = "m\bD!;\u0014b\u001d\u001c(a\u000ewGz4a\nU\fA0z\u0014t\f\u0016\u0002z\u001e~!S.q\u0016b\u001b";
        objectArray[22] = "t\u000boqT~{\u001e7x\u000ednDQd\u000e`L\u000fj`\u0015~m\u000f";
        objectArray[23] = ".A2TF\\!Tj`:~\u0001N'Z\fW6";
        objectArray[24] = "I\u0005\u0005K\nLJ\u000b]ILCQ\u0017\u0016^\naK\u0005\u0001YAV";
        objectArray[25] = "f}k2zZes30<Ubrx?'\u001aOt|=:Q`o";
        objectArray[26] = "*Ug\u0018@\u001c/\u001a^\f\u001a\u00055@B\r\u001c\u0010!Y";
        objectArray[27] = "'37gT\u0010$=oe\u0012\u001f#<$j\tP\u001a (r\u001b\u001c!7\u0003\u007f\u000e\u001b\u000e: h\u0014\u001b!";
        objectArray[28] = "U(\u0005\u001b\u0006AV$\u0012\u001d\u001b\u0006Pg:\u0017\u001f\bZ\u0000<";
        objectArray[29] = "\u001d\n\u001d4a1\u0000\u001fE<\"1\u0010\u000eE\u0017:6\u0011\u000e\u00190+\u0019\u001a\n\f0";
        objectArray[30] = "\tv0w-4\tv'+!;\u0013='5!.\u0014Lwiy";
        objectArray[31] = "u\u0019=?>\u000fh\fe\n\u007f\u0001s\u0013\"*";
        objectArray[32] = "~\u001b(*]p~\u001b?vQ\u007fdP?hQjc!o5\u0000";
        objectArray[33] = ",Kw<<\u001b0Qu`&\u000f R>q\"\u0007&Wd</\u001e*\u0017ef'\u00020\u0017Gw,;7P|aj(,K}P;\u0007/]u`";
        objectArray[34] = "\u000bJ\r\f56\u000bJ\u001aP99\u0011\u0001\u001aN9,\u0016pH\u0012in";
        objectArray[35] = "M~>\u000f\u001d/Fq/@g+Up?\u000fQ/B";
        objectArray[36] = "g8WP\u001e h-\u000fYD:}wiED>_<PDU=y}cDY\"i<S";
        objectArray[37] = "r\u000b|k3\u0017}\u001e$bi\rhDB~i\tJ\u000f{\u007fx\nl";
        objectArray[38] = "\u0000\fK[7\u001b\u000e\u001dD\u0010x\b\u0000\u0013A\u001a8\u0018A\u001dC\u00113\bA\u001cE\u001b7\u0019\u0016Pn\u0014%\u000eYJ";
        objectArray[39] = "f!";
        objectArray[40] = "Vn'X\u0018VU`\u007fZ^YN|4M\u0018kHn?]WJXL9XDKY{\"";
        objectArray[41] = "w%\u001agO\u0017j0Bb\u0000\u0002|0\u001eg\u000f\u0005{!\u001e(5\u0004|*\u001f`\u0004\u0004|&\u0000c";
        objectArray[42] = "ptp\u001f\u000eyma(\u001aAl{at\u001fNk|ptPctsed\u0011Aj~";
        objectArray[43] = "WPNrD0KJL.^$[I\u0007?Z,]L]rW5Q\f\\(_)K\fj4W1mV@0E";
        objectArray[44] = "]`\u000fC\\/Az\r\u001fF;QyF\u000eB3W|\u001cCO*[</\u0001A8S~\u001b";
        objectArray[45] = ",(S\u001bj\u001f1=\u000b\u001e%\n'=W\u001b*\r ,WT\u0007\u0012/9G\u0015%\f\"\u0006R\u0014!\f";
        objectArray[46] = ";Z,\u00133!0U=\\_\">W?\u0013s";
        objectArray[47] = "\u000b[\u0010JX\u0013\u0017A\u0012\u0016B\u0007\u0007BY\u0007F\u000f\u0001G\u0003JK\u0016\r\u0007\u0011\u0001K\u0012\u0011[\u0012JG\t\u0000\\\u001b\u0001\u0004+\u000bM\u0002\bO%\u0005]\u0012\u0003E\u0014\u001d";
        objectArray[48] = "\n9\u001c)La\u0016#\u001euVu\u0006 UdQf\u0000e\bbJ`\f%\u001c)|{\n'\u001efPG\u0000?\u000fnPs";
        objectArray[49] = "g-#\"t8{7!~n,k4joj$m10\"g=aq\"ig9}-!\"k\"l*(i(\u0000g;1`c";
        objectArray[50] = ";@\"\u0006\u0010'\u0012y>\u001c\u0012{\bm.\u001fYj\u000f~(Z\u0004l\u0014x$\u001a\u0010'3i9\u0000\u001eg\u00077";
        objectArray[51] = "pP49@\u0015lJ6eZ\u0001|I}t^\tzL'9\u0166";
        objectArray[52] = "\u00077m\nY\r\f8|E%\u0014\u00038z\t\u001b\u0004";
        objectArray[53] = "\u000bY\u0017F[~\u0015Q\r\t\u0016d\u000f[\u0014U\u0007n\u000fLOa\u0000\u007f\u0014J\u0004";
        objectArray[54] = "\u0012\u0014Q\u0015h\u0014\u000e\u000eSIr\u0000\u001e\r\u0018Xu\u0013\u0018HSM\u007f\u000f\tHBBj\u0004S#@^t\u0015>\u0007XX\u007f\r\u0011\u0007TW\u007f";
        objectArray[55] = "/VKT\u0000c3LI\b\u001aw#O\u0002\u0019\u001e\u007f%JXT\u001b{0H\u0002\u001f\u0004s.P_T\u0015w-A\u0002\u041b";
        objectArray[56] = " \t+[Y\n\u007fPI\u0422;\tuV5[U\f/\u0001;";
        objectArray[57] = "\bs'71SX=|3\u0001XHlp%l3\tcr)=\\\bgwa\u0001\t@?wiaY\u000edsY";
        objectArray[58] = "LV\u007fpjp\u001b\u000edy\t.\u001fI[(m<\u001f5;}b#\r^x}5>r";
        objectArray[59] = "pn6/*{c%+d\u0013RND\u0005\u0016lfw&wz\u007f-jm";
        objectArray[60] = "o-\u000bc[?$~\u001e\u007f)m_|\fiY}0}\bl\u0011Ad%\u0005r\u0015.e!\u0000:)";
        objectArray[61] = "]&_I\\|\u0011.T\u001cls\f>t\u000e.g\u0006$z\u001f\u000eq\n>=\u001f\b}\u0003;\u0006\t\bv\u0010B";
        objectArray[62] = ".s\u0011\u0019#\u000e=c\u000e\u001aR\\?t\u0002\u0006?k(|\u001343S(\u0019P\u00189GyvQ\u001c<\u000fE\"\t\u0011\"\u000b*#\r\u0014j7.s\u0011\u0019#\u000e=c\u000e\u001aR";
        objectArray[63] = ">\u001fHIU\u0019~F\n\u0019-\r&\u001b\u0011\u001dD\u0001\u001f\u0015\u0011\r@g{\u0017\b\rUZ8\u0011\u000e\f-";
        objectArray[64] = "r?W5t\t&p\b3NQpC\u001dj(6s9\u0005h3Zl8\u000faN[e<\u001db0\u000bpf\t\r";
        objectArray[65] = "h\u0006H\u0016\f$#\u0004\\E\fC*RP>\u0007%:RH\u0011\u0003/Q\u0005G\b\u0013;lFA\u000e\u0012CnMON^>:GB\u0018n";
        objectArray[66] = "#+hA\u001c$26e\\{ *-3M\u0016Mw$?QG\"v :\u0019{-t}:H\u001a,=(6!@/'6hNA+\"~T";
        objectArray[67] = "7\u001a\b;\u001e\u001e:]\u000f~/\u0003:\u0019|bF\u00031\u000bS\u0002N\u000b)[T9A\u0004n\u001c7`\u0015_h[E3\u0015\tif";
        objectArray[68] = "\\C%$67ZH#sO2RO~}#\u0000\u0006\u000f#'Ol]Xn& mY]&\u001ap%\\\b.g$/Q^\u001e";
        objectArray[69] = "9\u007f$J-\r`#:GF\u0011=#=\u0017\u0011Fcqe{%\u000fgp \u001b#\u0004a'";
        objectArray[70] = "\\)3T\u001e\u0014\u0003pQ[|IUyjR\u001e^E,+2\u001bCQ+1P\fS\u0004jQ";
        objectArray[71] = "`;\u0011\u0017xy bSG\u0000yv<QCGi\u001fbGS}\u007f\"!AU|\u0007`;\u0011\u0017xy bSG\u0000";
        objectArray[72] = "\u0018\u0003:=\nz\u001d\n;<r}\u0013\u00067'\u001eOBAm}rs\u0014\u000041K`\u0004\u001f7@Mj\u001dAg=\u0019`\u0010\u0017W";
        objectArray[73] = "r}k\u001ca\u0003l{n\u001aX5U\u000bXGX\b1~a\u001e9\tx+m";
        objectArray[74] = "e\u0003\tc\u007f\u0018`\n\bb\u0007\u0011g\u001d\u001fs\u0007Eq\u0019_.z\u0011{\u0014\t\u001e";
        objectArray[75] = "9R]8\\mm\u001d\u0002>f)8\n\u0000Z\u000b+(\u0001\u0017|f+?\u0005\u0001{W=.WR\u0000\u000b)h\u0017\u0003~[<2\u0003ln\u001f18\u0003]z_=2l";
        objectArray[76] = "p{\\Ax\u0011gk\t\u0000\u0018\u001a{zn\u0007`\u000bm{N\u0001u\u001f\u0017qX\u0013#\u0013ufHFbs(dVA(\u000e|n[\u0017\u0018";
        objectArray[77] = "@V\u001dg\t\u000f]\u0005\u001b\u007f5\u0004QDj}S\u0003Q^]a5\u0004CY\u001c`I@L\b_\u001aK\u0011X\u0001G!RN]S!%G\u001c\u0007\b\\qM\u0011Q8";
        objectArray[78] = "|^`W\u000e+)HoUsz>aaN\u001f\u007f(Zw'Ip8\\t\u001a\nv>]\f";
        objectArray[79] = "M]\u0012pMz\u0001U\u0019%}u\u001cE97&f\u000bX\u0016#}!\u0013R\u0000p\u0012 \u0017WHL";
        objectArray[80] = "?\u001c\n\u000bg\fc\tE@_\u0010{\u000e\\_$}<O^Y \u0016\u007fO\tD_Gi\u000eHCb\u0004o\bI;";
        objectArray[81] = "js()e\u001b.<f\"Z\u001e0fc*ZJ&b#w'\u001e,ouG";
        objectArray[82] = "i&$Am06\u007fF\u0139\u000fzms/Cko4&&";
        objectArray[83] = "5\u0000\u0015XaZqO[S^Hl8TJ3}q\bLG^NdB\u001cU\"Sw\u000fO6";
        objectArray[84] = "|\u0003Md\f\u0004~\u0001\u0016dn\u01b2\u0015WX1\u0000\u0001m\u0003Nh\u000fb";
        objectArray[85] = "pa\u001bo Rc8\u001f2\\\u049b\u001cg\u0001g,Qsf\u0005bdm'>\b|`\u0002&:\r4\\";
        objectArray[86] = "\f\u001drk\u0015~\f\u001516l5\u0010Cn)\u0010\"\u0007wb.\u0010.\u001bCtR\u001d1B\u001dt \f&\fN\u000fm\u001e,F\u001cr9\u0014!\u0010,";
        objectArray[87] = "<m\u0013H?M(-\u001fBP\u00165x\u0001%n@9v\u000fN-@nkp";
        objectArray[88] = "y=\u0019$:7%(Vo\u0002\u001b\u001c\u0016a]NFy=\u0019$:7%(Vo";
        objectArray[89] = "-tCe%Y>d\\fT\f+zTz9`|uD{,]?sBzT";
        objectArray[90] = "A(\u001bOqg\u0001l\u0001J/\u000e\u0418\u0012\u001fZ s\u0000p\u001aS!rx";
        objectArray[91] = "P#p7H9\b (=+-_+z\u0007@=H!g>S-W\"\u0016dH/P#jdGk\u0003B";
        objectArray[92] = "\u000ew&\u0013\"L\u0006r-XBI\u0007h\u0011N,O\u0017p!\u007f%A\u000ew<_BB\tomC(J\fd&#";
        objectArray[93] = "B\u0014&mwUY\raq\u0018T^\u001avwu?B\u0014&mwUY\raq\u0018";
        objectArray[94] = "\u00148\u001fc[\u0001\u00111\u001eb#\u0006\u001f=\u0012yO4H}J%\u0019c\u0010{H!\u001e\u0011C{\u001e #Y\u0019<\u000ff\u001e\u001a\u001f:\u000e\u001e";
        objectArray[95] = "-h\u0019f\u001a i4\u0005|hp(3\rshc?;\u0004dYu.iW\u001f";
        objectArray[96] = "\u0018@\u000bt,\"\u000bR_9G?\u0007HV%*\u0018\bX\\w{\t\u001dYP/(R\u001bL\u0001p$.\u0006_L#Gi\u0003HAu(h\u0007M\tI";
        objectArray[97] = "\u0018L\u001bG0iL\u0003DA\n0\u0019\rd\u0018p3,\u0015Q\u0003P;\r\u000fG\u0004vVN\u0000\u0014\u0011:6\u001eNO\u0015\n0\u0017KL\u0010`+\u000e\fP\u007frl\u0004\u000bXE60\u0018\u0011*";
        objectArray[98] = "G$g\u0018AG\u0018}\u0005\u0498#\u001e@eg\u001f_\u001eO!4~X\u0002B \u007f\u0002\u001c\r\u0013c\u0005";
        objectArray[99] = "H;^%vk^;U6\u000f?O#?|m;RcP}i>\u001a_\u0003#ml\u0012?O+f9\"";
        objectArray[100] = ",WKvzsa^\u00153\u0006\u010c^\r\u00121oo%\nO`c6^\r\u0012w\u007fo:\r\u00165d`^";
        objectArray[101] = "\u001b-\u001aa\u0002W\u00004]}mT\u0011\"#<\u000fV\rrL=\u000bSEN\u0018e\u0006MA!\u0019a\u0003\u0005}(@>\u000bR\u00173Yy\u0017=";
        objectArray[102] = "DJ\u007f\u00066}LOtMVxMU_G-kMLOR7oJNmL:\u0017\\G8KjgA\u0014>SV";
        objectArray[103] = "Q8\u007fDIe\u00028)Et|We>\u0016t(Aa~K\t|Kl({";
        objectArray[104] = "3\u0015U:8$v\u0014\u0019\"R64KC7Ru,AUw=t(D\u001dKm<-\u0011\u0015696 G%";
        objectArray[105] = "A\u0000a\u00031)S\u0003hY\u000b.Wrk\u0003vzW\u00002_hw";
        Object[] objectArray2 = objectArray;
        objectArray[106] = "C'XU1g\u0007{DOC=VtDA9]\u0000\u007fC\\\u007f2\u0001{F\u0014CfYvX\u0010,g]s\u0010,;gKdZ\u0016\u007f;W~(";
    }

    private static Class calcClass_941(long l, long l2) {
        Class<?> clazz = null;
        int n = WindowViewHandlerBaseUtil3.calcInt_1315(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            WindowViewHandlerBaseUtil3.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_2823(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2824(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_2825(long l, long l2) {
        int n = WindowViewHandlerBaseUtil3.calcInt_1315(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = WindowViewHandlerBaseUtil3.calcClass_941(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = WindowViewHandlerBaseUtil3.calcClass_941(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = WindowViewHandlerBaseUtil3.calcField_2823(clazz3, string2, clazz2)) != null) {
                    WindowViewHandlerBaseUtil3.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = WindowViewHandlerBaseUtil3.calcField_2824(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        WindowViewHandlerBaseUtil3.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = WindowViewHandlerBaseUtil3.calcClass_941(621627864951920L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_2823(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2824(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_2825(long l, long l2) {
        int n = WindowViewHandlerBaseUtil3.calcInt_1315(l, l2);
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
                clazz3 = WindowViewHandlerBaseUtil3.calcClass_941(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = WindowViewHandlerBaseUtil3.calcClass_941(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = WindowViewHandlerBaseUtil3.calcMethod_2823(clazz, string, clazz2, n2, classArray2)) != null) {
                        WindowViewHandlerBaseUtil3.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = WindowViewHandlerBaseUtil3.calcClass_941(621627864951920L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = WindowViewHandlerBaseUtil3.calcMethod_2824(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        WindowViewHandlerBaseUtil3.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = WindowViewHandlerBaseUtil3.calcClass_941(621627864951920L, 0L);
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

    private static MethodHandle calcMethodHandle_941(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00db' || c == 'U' || c == '\u00dd' || c == 'D') {
                field = WindowViewHandlerBaseUtil3.calcField_2825(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'U' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00dd' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = WindowViewHandlerBaseUtil3.calcMethod_2825(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fe' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1321(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = WindowViewHandlerBaseUtil3.calcMethodHandle_941(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1510(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(WindowViewHandlerBaseUtil3.class, "calcObject_1320", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(WindowViewHandlerBaseUtil3.class, "calcObject_1321", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

