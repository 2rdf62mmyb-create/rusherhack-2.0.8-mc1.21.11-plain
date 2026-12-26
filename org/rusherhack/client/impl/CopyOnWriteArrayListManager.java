/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.client.GuiMessageTag;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.internal.EventNotification;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.BOTHCHATMode;
import org.rusherhack.client.impl.HUD;
import org.rusherhack.client.impl.RenderableNotificationUtil;
import org.rusherhack.client.impl.SIMILARMode;
import org.rusherhack.client.impl.StringBufferUtil23;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CopyOnWriteArrayListManager
implements INotificationManager,
IRenderable2D,
Globals {
    private final List<LivingNotification> list;
    public static ImmutableMap<NotificationType, IGraphic> immutableMap;
    private final List<RenderableNotification> list_1;
    private final Queue<Runnable> queue;
    private static final byte[] CONST_2654;
    private static int[] listOfInt;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    public void setRenderableNotification(RenderableNotification iRenderable2D) {
        long l = longValue ^ 0x96022C27F1AL;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager = iRenderable2D2;
        IRenderable2D iRenderable2D2 = iRenderable2D;
        iRenderable2D = copyOnWriteArrayListManager;
        ((CopyOnWriteArrayListManager)iRenderable2D).list_1.add((RenderableNotification)iRenderable2D2);
    }

    public void doclass_2561(Component object, int n, Style class_25832, int n2, boolean bl) {
        long l = longValue ^ 0x3BB649E0496L;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager = copyOnWriteArrayListManager2;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager2 = object;
        object = copyOnWriteArrayListManager;
        if (bl) {
            JsonConfigurationUtil.CONST_4230.info(copyOnWriteArrayListManager2.getString());
        }
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.level == null) {
            return;
        }
        object.queue.add(() -> CopyOnWriteArrayListManager.lambda$chat$2((Component)copyOnWriteArrayListManager2, n, class_25832, n2));
    }

    public CopyOnWriteArrayListManager() {
        long l = longValue ^ 0x55BA430B58D1L;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager = this;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager2 = copyOnWriteArrayListManager;
        copyOnWriteArrayListManager.list = new CopyOnWriteArrayList<LivingNotification>();
        CopyOnWriteArrayListManager copyOnWriteArrayListManager3 = copyOnWriteArrayListManager;
        copyOnWriteArrayListManager2.list_1 = new CopyOnWriteArrayList<RenderableNotification>();
        CopyOnWriteArrayListManager copyOnWriteArrayListManager4 = copyOnWriteArrayListManager;
        copyOnWriteArrayListManager.queue = new ConcurrentLinkedQueue<Runnable>();
        try {
            long cfr_ignored_0 = 0xB796AC80B8BF809L ^ l;
            long cfr_ignored_1 = 0x7B592A97F1CBE3A5L ^ l;
            long cfr_ignored_2 = 0x1D755F64891B7EDFL ^ l;
            long cfr_ignored_3 = 0x63421B6F07B499B2L ^ l;
            long cfr_ignored_4 = 0x4A122265FB93D869L ^ l;
            long cfr_ignored_5 = 0x5092AE0D4814189CL ^ l;
            long cfr_ignored_6 = 0x136D76C46B584EF7L ^ l;
            long cfr_ignored_7 = 0x5092AE0D4814189CL ^ l;
            long cfr_ignored_8 = 0x5092AE0D4814189CL ^ l;
            long cfr_ignored_9 = 0x75861AE4DFF7DD92L ^ l;
            long cfr_ignored_10 = 0x5092AE0D4814189CL ^ l;
            long cfr_ignored_11 = 0x5092AE0D4814189CL ^ l;
            long cfr_ignored_12 = 0x12A4C5206B84E5B4L ^ l;
            long cfr_ignored_13 = 0x5092AE0D4814189CL ^ l;
            long cfr_ignored_14 = 0x5092AE0D4814189CL ^ l;
            immutableMap = ImmutableMap.builder().put((Object)NotificationType.INFO, (Object)new VectorGraphic("rusherhack/graphics/notices/info.svg", 112, 126)).put((Object)NotificationType.WARNING, (Object)new VectorGraphic("rusherhack/graphics/notices/warning.svg", 128, 128)).put((Object)NotificationType.ERROR, (Object)new VectorGraphic("rusherhack/graphics/notices/error.svg", 128, 128)).put((Object)NotificationType.HINT, (Object)new VectorGraphic("rusherhack/graphics/notices/hint.svg", 128, 128)).put((Object)NotificationType.DEBUG, (Object)new VectorGraphic("rusherhack/graphics/notices/warning.svg", 128, 128)).build();
            try {
            }
            catch (Throwable throwable) {}
        }
        catch (Throwable throwable) {
            long cfr_ignored_15 = 0x65EE2DD216E0D7FDL ^ l;
            Object[] objectArray = new Object[3 & 5];
            objectArray[5 >> 3] = throwable;
            JsonConfigurationUtil.CONST_4230.error("Failed to load notification icons.", objectArray);
        }
        if (JsonConfigurationUtil.CONST_4219) {
            long cfr_ignored_16 = 0x18021D022FAEAF58L ^ l;
            JsonConfigurationUtil.jsonConfigurationUtil.getKeyboardKeyManager().register(() -> {
                long l = longValue ^ 0x4603987EBEB7L;
                long cfr_ignored_0 = 0x4F400131F0E2F083L ^ l;
                this.setRenderableNotification(new RenderableNotificationUtil((Component)Component.method_43470((String)"This is a test notification."), NotificationType.values()[new Random().nextInt(NotificationType.values().length)], this));
            }, new KeyboardKey(296));
        }
        JsonConfigurationUtil.CONST_4221.subscribe(copyOnWriteArrayListManager);
    }

    private static void doclass_2561_1(Component class_25612, int n, Style class_25832, int n2) {
        long l = longValue ^ 0x44FFAB72859BL;
        int n3 = n2;
        Component class_25613 = class_25612;
        Minecraft class_3102 = Globals.Minecraft;
        if (class_3102.level != null) {
            long cfr_ignored_0 = 0x21CD417C26D3B7E5L ^ l;
            long cfr_ignored_1 = 0x1B468FEE7F4440CL ^ l;
            GuiMessageTag class_75912 = new GuiMessageTag(n, null, (Component)Component.method_43470((String)"RusherHack"), "RusherHack");
            long cfr_ignored_2 = 0x6ACCE2FBCCD1BBDAL ^ l;
            long cfr_ignored_3 = 0x430140D8F21B9499L ^ l;
            class_25832 = Component.method_43470((String)"[").method_10852((Component)Component.method_43470((String)"rusherhack").method_27696(class_25832)).method_10852((Component)Component.method_43470((String)"] "));
            long cfr_ignored_4 = 0x4D0AD105F232EB54L ^ l;
            byte[] byArray = Arrays.copyOf(CONST_2654, 256);
            ByteBuffer.wrap(byArray).putInt(CONST_2654.length, n3);
            MessageSignature class_74692 = new MessageSignature(byArray);
            Globals.Minecraft.gui.method_1743().method_44811((Component)class_25832.method_10852(class_25613), class_74692, class_75912);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block21: {
            block20: {
                block19: {
                    block18: {
                        CopyOnWriteArrayListManager.longValue = VectorUtil.calcUtil3_2(-8971932110000077694L, -746137549026432176L, MethodHandles.lookup().lookupClass()).calcLong_10(45007027784504L);
                        var20 = CopyOnWriteArrayListManager.longValue ^ 46555109580192L;
                        CopyOnWriteArrayListManager.listOfObject = new Object[224];
                        CopyOnWriteArrayListManager.listOfString_2 = new String[224];
                        CopyOnWriteArrayListManager.doVoid_730();
                        CopyOnWriteArrayListManager.map = new HashMap<K, V>(13);
                        CopyOnWriteArrayListManager.setIntArray_22(null);
                        var11_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                            v2 = v2;
                            v2[var12_2] = (byte)(var20 << var12_2 * 8 >>> 56);
                        }
                        var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_3 = new String[14];
                        var16_4 = 0;
                        var15_5 = "P\u0094\"\u0090&\u00063\u00dd\u00070\u00d6g\u00efy\u00d5\u0015uh\u00c7~\u0088\u00b6j\u00b7\u00dby,\u00fbO\n#\u00c2\u0010\u008a~\u00d9\u0005\u00d5{a\u00bf\"\u0002\u00f5\u0002\u00b6\u00c5h\u00c4@\u008b\u00a5\u0015\u00e9\u0014\u0019\u00a7\u0016*\u00c2\u00e7\u00ac\u00f86H\u00f0\u00ed\u0012\u0091\u0004\u00ecX\u00fb\u00f1^\u009cT\u00cf\u0013\u00db\u0015L\n6\u00f4\u00d4l\u0091\u00c4\u00fb^1\u00f4\u00b0\u00da\u00d2\u00c6j\u00a4\u000b\u00b9I\u008d2\u0006&Rk~\u00d4\u0099=\u0006B@\u00ed\u00f6\u0004R\u0010ubQ\u008e\u00a6\bZ\u000b\u00e3\u00b9\f\u0013\u00a2u\u00a1YWU\u00d0\u00eb:\u00f5\u00c7\u008a\u00a1\u0015\u008b\fOWt\u0004\u00b3\u0012\u00b7\u00d3\u00f3b\u00ef\u00fd\u00d5j\\\"m\u00d3\u00dcP\u00d1\u00ae\u00e0~\u0098\u00f6F's%n\u0010\u001c)\u00d8M\u0004\u00ee\u00d5\u001c\u00bc\u0093b.\u00a6\u0085M\u000f@.$\u00da\u0012\u0004$\u00acn\u00cc.\u009a\u0010\u00a0M]G\u00c5\u00ad\u00d1\u00f7\u00ee=C\u009eLu\u00cb\u00ac\u00e6\u00d3O\u00c2fzp\u00ab\u00c6\u00fd&a\u008a\u00a3p\u00d6\u00ff\u00ea\u009b\u0011\u0015<d\u008f\u009d|n\u00ac\u00db\u00d6\u00a9\u001cM\u00c3\u00b7EP\u000fM\u00c4\u007fK\u0096yM(wi\u0003\u00acz\u0001jQ\u00d4\u00df\u00d1F\u00f1\u0095\u00b4\u00f3\u00cc\u00b1{\u00e2CZ\ni3\u00c0\u008b\u008f\u00c9\u00f0\u00b5b\u0097\u0001\u0088H{\u00f4yn\u00b44\"\u0019\u00ea_2\u0012_\u00ff\u00ab\u001f\u00feM8\u0080\u00c6\u00ad+\u00ea\u00c2\u007f\u00e2JY\u00abl\u00ef\u0090LS\u0010\u00e0d\f\u008e\u008d\u001b\u0003\u00b52FhS\u00d5\u001b\u00b4D8\u00a2K\u0093|-F\u00f9\u00efCQZ\u00ba\u00cd\u00d9\"\u0016c)\u00c7\u0084c(\u00b0\u00ff\u009a4-\u0091\u0018\u00c4\"\u00b0\u0001\u001au\u00a8Z#M\u00e9\u0094\u00001J\u00e5\u00f75\u0012\u00ec\u00f9s!\u00ef\u00ab\u00b8r@<\u00cb4}\u00fa\u0019\u00c2\u00dfA\u00f3\u009d\u00e9:++\u00ee\u0013\u0002\u0086\u007feW\u0091\u00f7\u00e6N\u00d5\u00d0SZ\u0004\u00f9\u00b4\u0085|\u00eb\tV\u00b5\u0082\u00d0\u0083\u00ce~\u0095K\u009f\u001az\u0090\u00a7\u00e2\u00f6\u00fe&1\u001f\u00e1\u0016\u009f\u00c8\u00def\u00d9 \u008a?Q\u00c2\u0014T\u00fak\u008f\u00f6R\u00d2\u00d5l\u00cbZ%Bi\u00c4\u008f\u00f2X\u00d4-ca(1yo\u009f\u0018\u00a3;\u00b2\u009e~\u0098\u00fb\u00fc\u001dc]\b\u00a2^\u001a\u0017se\u0088D\u0088\u00f6\u00d9\u00fd";
                        var17_6 = "P\u0094\"\u0090&\u00063\u00dd\u00070\u00d6g\u00efy\u00d5\u0015uh\u00c7~\u0088\u00b6j\u00b7\u00dby,\u00fbO\n#\u00c2\u0010\u008a~\u00d9\u0005\u00d5{a\u00bf\"\u0002\u00f5\u0002\u00b6\u00c5h\u00c4@\u008b\u00a5\u0015\u00e9\u0014\u0019\u00a7\u0016*\u00c2\u00e7\u00ac\u00f86H\u00f0\u00ed\u0012\u0091\u0004\u00ecX\u00fb\u00f1^\u009cT\u00cf\u0013\u00db\u0015L\n6\u00f4\u00d4l\u0091\u00c4\u00fb^1\u00f4\u00b0\u00da\u00d2\u00c6j\u00a4\u000b\u00b9I\u008d2\u0006&Rk~\u00d4\u0099=\u0006B@\u00ed\u00f6\u0004R\u0010ubQ\u008e\u00a6\bZ\u000b\u00e3\u00b9\f\u0013\u00a2u\u00a1YWU\u00d0\u00eb:\u00f5\u00c7\u008a\u00a1\u0015\u008b\fOWt\u0004\u00b3\u0012\u00b7\u00d3\u00f3b\u00ef\u00fd\u00d5j\\\"m\u00d3\u00dcP\u00d1\u00ae\u00e0~\u0098\u00f6F's%n\u0010\u001c)\u00d8M\u0004\u00ee\u00d5\u001c\u00bc\u0093b.\u00a6\u0085M\u000f@.$\u00da\u0012\u0004$\u00acn\u00cc.\u009a\u0010\u00a0M]G\u00c5\u00ad\u00d1\u00f7\u00ee=C\u009eLu\u00cb\u00ac\u00e6\u00d3O\u00c2fzp\u00ab\u00c6\u00fd&a\u008a\u00a3p\u00d6\u00ff\u00ea\u009b\u0011\u0015<d\u008f\u009d|n\u00ac\u00db\u00d6\u00a9\u001cM\u00c3\u00b7EP\u000fM\u00c4\u007fK\u0096yM(wi\u0003\u00acz\u0001jQ\u00d4\u00df\u00d1F\u00f1\u0095\u00b4\u00f3\u00cc\u00b1{\u00e2CZ\ni3\u00c0\u008b\u008f\u00c9\u00f0\u00b5b\u0097\u0001\u0088H{\u00f4yn\u00b44\"\u0019\u00ea_2\u0012_\u00ff\u00ab\u001f\u00feM8\u0080\u00c6\u00ad+\u00ea\u00c2\u007f\u00e2JY\u00abl\u00ef\u0090LS\u0010\u00e0d\f\u008e\u008d\u001b\u0003\u00b52FhS\u00d5\u001b\u00b4D8\u00a2K\u0093|-F\u00f9\u00efCQZ\u00ba\u00cd\u00d9\"\u0016c)\u00c7\u0084c(\u00b0\u00ff\u009a4-\u0091\u0018\u00c4\"\u00b0\u0001\u001au\u00a8Z#M\u00e9\u0094\u00001J\u00e5\u00f75\u0012\u00ec\u00f9s!\u00ef\u00ab\u00b8r@<\u00cb4}\u00fa\u0019\u00c2\u00dfA\u00f3\u009d\u00e9:++\u00ee\u0013\u0002\u0086\u007feW\u0091\u00f7\u00e6N\u00d5\u00d0SZ\u0004\u00f9\u00b4\u0085|\u00eb\tV\u00b5\u0082\u00d0\u0083\u00ce~\u0095K\u009f\u001az\u0090\u00a7\u00e2\u00f6\u00fe&1\u001f\u00e1\u0016\u009f\u00c8\u00def\u00d9 \u008a?Q\u00c2\u0014T\u00fak\u008f\u00f6R\u00d2\u00d5l\u00cbZ%Bi\u00c4\u008f\u00f2X\u00d4-ca(1yo\u009f\u0018\u00a3;\u00b2\u009e~\u0098\u00fb\u00fc\u001dc]\b\u00a2^\u001a\u0017se\u0088D\u0088\u00f6\u00d9\u00fd".length();
                        var14_7 = 32;
                        var13_8 = -1;
lbl24:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl29:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CopyOnWriteArrayListManager.calcString_668(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "\u00d6\u001b\u008b\u00e1\u008c\u001c\u00baN\u00b2}*\u00fd\u00bd(\u00ac<\n7\rCrn\u00fb\u00a6h\u007f\u008b\u00c9\u008c\u00c0\u00bd\u00cbV\u001d\u00f5\u00b0!\u0086\u00e5\u00a1\u00b9%\u00cf\u0093\u00b0\u0080~n\u0002\u0005u\u00f7\u00c6\u0092\u00ce\u00ae@#\u00b5\u0098\u00c6\u00e7\u00b3\u00c5P\u0002\u00c7\u00eb'A\u0003\u00e3\u00aa\u008a\u00d3\u00a4[\u00d4\u001d\rL}\u00c1\u001f\u00a5\u00a9${w\u00cfq\u00a8B\u0099\u00ed\u00c8\u0017X\u0099J\u0090\u00e5\u00a0k+\u00af\u0089\u009dM\u00f0\u00c0\u0003I\u0085U\rB\u00fa\u0000\u000e\u00d6";
                            var17_6 = "\u00d6\u001b\u008b\u00e1\u008c\u001c\u00baN\u00b2}*\u00fd\u00bd(\u00ac<\n7\rCrn\u00fb\u00a6h\u007f\u008b\u00c9\u008c\u00c0\u00bd\u00cbV\u001d\u00f5\u00b0!\u0086\u00e5\u00a1\u00b9%\u00cf\u0093\u00b0\u0080~n\u0002\u0005u\u00f7\u00c6\u0092\u00ce\u00ae@#\u00b5\u0098\u00c6\u00e7\u00b3\u00c5P\u0002\u00c7\u00eb'A\u0003\u00e3\u00aa\u008a\u00d3\u00a4[\u00d4\u001d\rL}\u00c1\u001f\u00a5\u00a9${w\u00cfq\u00a8B\u0099\u00ed\u00c8\u0017X\u0099J\u0090\u00e5\u00a0k+\u00af\u0089\u009dM\u00f0\u00c0\u0003I\u0085U\rB\u00fa\u0000\u000e\u00d6".length();
                            var14_7 = 56;
                            var13_8 = -1;
lbl38:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl43:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = CopyOnWriteArrayListManager.calcString_668(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                CopyOnWriteArrayListManager.listOfString = var18_3;
                CopyOnWriteArrayListManager.listOfString_1 = new String[14];
                CopyOnWriteArrayListManager.map_1 = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var20 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[18];
                var3_13 = 0;
                var4_14 = "U\u00b0\u00d7C\u0007<d\u0080\u0005\u0094\u00f4\u0010\n\u00d2\u00aa\u00f6&'\u00b2\u000f\u00dd\u0007o\u0080a\u0090\u00a7\u001c\u0002\u00c3\u00b2\u00ed\u00ec\u00a4x\u00b1y\u007f\u00ad}=/\u00b6\u00b0\u0013F\u00c9\u00e9\u008e\u0080\u00c6:\f\u0086\u00be\u00fa\u0089L\u00b9=\u00be\b]\u009eh\u0004qp\u0014\u00f6\n\u0017c\u00e6F\u00e0G|\u0016a\u0012-~\u001ap\u00a1@6\f\u00ba!\u00ae\u0017o\u0001\u0010\u0099\u00caM\u0097k\u00fe\u0013\u00f6\u00ed\u001e\u00b9{\u00d2\u000b \u000fV\u00c3\u00e7K\u00e3\u00a1\u00b9\u0014\u001d\u00e3+\u00f4\u00e7\u00c2\u00ffI";
                var5_15 = "U\u00b0\u00d7C\u0007<d\u0080\u0005\u0094\u00f4\u0010\n\u00d2\u00aa\u00f6&'\u00b2\u000f\u00dd\u0007o\u0080a\u0090\u00a7\u001c\u0002\u00c3\u00b2\u00ed\u00ec\u00a4x\u00b1y\u007f\u00ad}=/\u00b6\u00b0\u0013F\u00c9\u00e9\u008e\u0080\u00c6:\f\u0086\u00be\u00fa\u0089L\u00b9=\u00be\b]\u009eh\u0004qp\u0014\u00f6\n\u0017c\u00e6F\u00e0G|\u0016a\u0012-~\u001ap\u00a1@6\f\u00ba!\u00ae\u0017o\u0001\u0010\u0099\u00caM\u0097k\u00fe\u0013\u00f6\u00ed\u001e\u00b9{\u00d2\u000b \u000fV\u00c3\u00e7K\u00e3\u00a1\u00b9\u0014\u001d\u00e3+\u00f4\u00e7\u00c2\u00ffI".length();
                var2_16 = 0;
                while (true) {
                    var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                    v10 = var6_12;
                    v11 = var3_13++;
                    v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl82:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    var4_14 = "\u00149\u0011r\u00fa\u00a5\n\u00a1>\u00cc\u00f7\u00fa\u00d7\u00ee\u00b3@";
                    var5_15 = "\u00149\u0011r\u00fa\u00a5\n\u00a1>\u00cc\u00f7\u00fa\u00d7\u00ee\u00b3@".length();
                    var2_16 = 0;
                    while (true) {
                        var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
                        v10 = var6_12;
                        v11 = var3_13++;
                        v12 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl95:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_16 < var5_15) ** continue;
                    break block21;
                    break;
                }
            }
            var8_18 = v12;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            v14 = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl108:
                // 1 sources

                ** continue;
            }
        }
        CopyOnWriteArrayListManager.listOfLong = var6_12;
        CopyOnWriteArrayListManager.listOfInteger = new Integer[18];
        421544541532257977L ^ var20;
        v15 = new byte[8];
        2565521914019365244L ^ var20;
        v15[5 >> 3] = 13;
        5829609725669244854L ^ var20;
        v15[5 >> 2] = 14;
        4637139737470235119L ^ var20;
        v15[2] = 10;
        5462726293556449547L ^ var20;
        v15[3] = 13;
        1208692312072469808L ^ var20;
        v15[4] = 11;
        5983194916854772456L ^ var20;
        v15[5] = 14;
        2251349911142537696L ^ var20;
        5983194916854772456L ^ var20;
        v15[6] = 14;
        2195705144678253126L ^ var20;
        1087651873173112357L ^ var20;
        v15[7] = 15;
        CopyOnWriteArrayListManager.CONST_2654 = v15;
        CopyOnWriteArrayListManager.listOfString_2[3] = "java/lang/Boolean";
        CopyOnWriteArrayListManager.listOfString_2[5] = "java/lang/Void";
        CopyOnWriteArrayListManager.listOfString_2[26] = "java/lang/Integer";
        CopyOnWriteArrayListManager.listOfString_2[91] = "java/lang/Double";
    }

    @Subscribe
    private void setEventMouseKey(EventMouse$Key object) {
        block6: {
            int n;
            block5: {
                long l = longValue ^ 0x1E3BE32EE427L;
                int[] nArray = CopyOnWriteArrayListManager.getIntArray_22();
                CopyOnWriteArrayListManager copyOnWriteArrayListManager = object2;
                Object object2 = object;
                object = copyOnWriteArrayListManager;
                n = ((EventMouse$Key)object2).getAction();
                if (nArray != null) break block5;
                if (n != 3 >> 1) break block6;
                n = ((EventMouse$Key)object2).getButton();
            }
            if (n == 0) {
                Iterator<RenderableNotification> iterator;
                Iterator<RenderableNotification> iterator2 = iterator = ((CopyOnWriteArrayListManager)object).list_1.iterator();
                while (iterator2.hasNext()) {
                    iterator.next().mouseClicked(((EventMouse)object2).getMouseX(), ((EventMouse)object2).getMouseY(), ((EventMouse$Key)object2).getButton());
                    iterator2 = iterator;
                }
            }
        }
    }

    @Subscribe(stage=Stage.PRE)
    private void setEventRender2D(EventRender2D object) {
        long l = longValue ^ 0x425D256A0E6EL;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager = object2;
        Object object2 = object;
        object = copyOnWriteArrayListManager;
        Object object3 = object2 = ((CopyOnWriteArrayListManager)object).queue.poll();
        while (object3 != null) {
            object2.run();
            object3 = ((CopyOnWriteArrayListManager)object).queue.poll();
        }
    }

    @Override
    public void chat(Component class_25612, int n, Style class_25832, int n2) {
        block0: {
            long l = longValue ^ 0x4AAC9DB3DCB1L;
            int n3 = n2;
            CopyOnWriteArrayListManager copyOnWriteArrayListManager = this;
            int[] nArray = CopyOnWriteArrayListManager.getIntArray_22();
            copyOnWriteArrayListManager.doclass_2561(class_25612, n, class_25832, n3, 5 >> 2);
            int[] nArray2 = nArray;
            if (Setting.isEnabled_2550()) break block0;
            CopyOnWriteArrayListManager.setIntArray_22(new int[5]);
        }
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        block4: {
            Iterator<RenderableNotification> iterator;
            long l = longValue ^ 0x62978F298A94L;
            int[] nArray = CopyOnWriteArrayListManager.getIntArray_22();
            CopyOnWriteArrayListManager copyOnWriteArrayListManager = object2;
            Object object2 = object;
            object = copyOnWriteArrayListManager;
            List<RenderableNotification> list = ((CopyOnWriteArrayListManager)object).list_1;
            if (nArray == null) {
                if (list.isEmpty()) {
                    return;
                }
                Object object3 = object;
                object3.getRenderer().begin(((RenderContext)object2).graphics(), object.getFontRenderer());
                list = ((CopyOnWriteArrayListManager)object3).list_1;
            }
            Iterator<RenderableNotification> iterator2 = iterator = list.iterator();
            while (iterator2.hasNext()) {
                iterator.next().render((RenderContext)object2);
                if (nArray == null) {
                    iterator2 = iterator;
                    continue;
                }
                break block4;
            }
            object.getRenderer().end();
        }
    }

    public void setNotification(Notification object) {
        block3: {
            Object object2;
            Object object3;
            block4: {
                boolean bl;
                block2: {
                    long l = longValue ^ 0x3CF62C9283A0L;
                    int[] nArray = CopyOnWriteArrayListManager.getIntArray_22();
                    CopyOnWriteArrayListManager copyOnWriteArrayListManager = object3;
                    object3 = object;
                    object = copyOnWriteArrayListManager;
                    bl = object3 instanceof LivingNotification;
                    if (nArray != null) break block2;
                    if (!bl) break block3;
                    ((CopyOnWriteArrayListManager)object).list.add((LivingNotification)object3);
                    object2 = object3;
                    if (nArray != null) break block4;
                    bl = object2 instanceof RenderableNotification;
                }
                if (!bl) break block3;
                object2 = object3;
            }
            object3 = (RenderableNotification)object2;
            ((CopyOnWriteArrayListManager)object).setRenderableNotification((RenderableNotification)object3);
        }
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        long l = longValue ^ 0x3079CB724BD3L;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager = object2;
        Object object2 = object;
        object = copyOnWriteArrayListManager;
        ((CopyOnWriteArrayListManager)object).list_1.removeIf(LivingNotification::shouldKillSelf);
        ((CopyOnWriteArrayListManager)object).list.removeIf(LivingNotification::shouldKillSelf);
        ((CopyOnWriteArrayListManager)object).list.forEach(ITickable::tick);
    }

    @Override
    public void send(NotificationType notificationType, String string, Component class_25612, int n) {
        String string2;
        int[] nArray;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager;
        block27: {
            String string3;
            block26: {
                block25: {
                    long l;
                    block24: {
                        block23: {
                            l = longValue ^ 0xB53F1F8985DL;
                            copyOnWriteArrayListManager = string3;
                            string3 = ChatUtils.stripFormatting(class_25612.getString());
                            nArray = CopyOnWriteArrayListManager.getIntArray_22();
                            string2 = "";
                            String string4 = string;
                            if (nArray != null) break block23;
                            if (string4.isEmpty()) break block24;
                            long cfr_ignored_0 = 0x56DD866BB382B883L ^ l;
                            Object[] objectArray = new Object[4 ^ 5];
                            objectArray[2 & 5] = string;
                            string4 = string2 = String.format("[%s] ", objectArray);
                        }
                        if (nArray == null) break block25;
                        Setting.setBool_49(!Setting.isEnabled_2549());
                    }
                    if (notificationType != null) {
                        long cfr_ignored_1 = 0x5D3659607623E525L ^ l;
                        Object[] objectArray = new Object[3 & 5];
                        objectArray[3 >> 2] = notificationType.name();
                        string2 = String.format("[%s] ", objectArray);
                    }
                }
                string = Style.EMPTY;
                if (notificationType == null) break block26;
                switch (StringBufferUtil23.CONST_3318[notificationType.ordinal()]) {
                    case 1: 
                    case 2: {
                        while (false) {
                        }
                        JsonConfigurationUtil.CONST_4230.info(string2 + (String)string3);
                        if (nArray == null) break block27;
                    }
                    case 3: {
                        JsonConfigurationUtil.CONST_4230.warn(string2 + (String)string3);
                        string = Style.EMPTY.method_10977(ChatFormatting.YELLOW);
                        if (nArray == null) break block27;
                    }
                    case 4: {
                        JsonConfigurationUtil.CONST_4230.error(string2 + (String)string3);
                        string = Style.EMPTY.method_10977(ChatFormatting.RED);
                    }
                    {
                        break block27;
                    }
                    case 5: {
                        JsonConfigurationUtil.CONST_4230.debug(string2 + (String)string3);
                    }
                    default: {
                        if (nArray == null) break block27;
                    }
                }
            }
            JsonConfigurationUtil.CONST_4230.info(string2 + (String)string3);
        }
        int n2 = ((BOTHCHATMode)((Object)HUD.CONST_3762.getValue())).equals((Object)BOTHCHATMode.HUD);
        if (nArray == null) {
            n2 = n2 == 0 ? 2 ^ 3 : 0;
        }
        int n3 = n2;
        int n4 = ((BOTHCHATMode)((Object)HUD.CONST_3762.getValue())).equals((Object)BOTHCHATMode.CHAT);
        if (nArray == null) {
            n4 = n4 == 0 ? 5 >> 2 : 0;
        }
        int n5 = n4;
        EventNotification eventNotification = new EventNotification(notificationType, class_25612, n3 != 0, n5 != 0);
        JsonConfigurationUtil.CONST_4221.post(eventNotification);
        int n6 = eventNotification.isCancelled();
        if (nArray == null) {
            if (n6) {
                return;
            }
            copyOnWriteArrayListManager.setInt_26(n);
            n6 = n3;
        }
        if (nArray == null) {
            if (n6) {
                int n7;
                MutableComponent class_52502 = (Boolean)HUD.CONST_3763.getValue() != false ? Component.method_43470((String)string2).method_10852(class_25612) : class_25612.method_27661();
                int n8 = ((Boolean)HUD.CONST_3756.getValue()).booleanValue();
                if (nArray == null) {
                    if (n8 != 0) {
                        class_52502.method_27696((Style)string);
                    }
                    n8 = RusherHackAPI.colors().primaryColor().getRealValue().getRGB();
                }
                int n9 = n7 = n8;
                copyOnWriteArrayListManager.doclass_2561((Component)class_52502, n9, Style.EMPTY.method_36139(n9), n, (2 & 5) != 0);
            }
            n6 = n5;
        }
        if (nArray == null && n6) {
            n6 = copyOnWriteArrayListManager.queue.add(() -> {
                int n2;
                NotificationType notificationType2;
                CopyOnWriteArrayListManager copyOnWriteArrayListManager;
                long l = longValue ^ 0x755884E05042L;
                int n3 = n;
                CopyOnWriteArrayListManager copyOnWriteArrayListManager2 = copyOnWriteArrayListManager = this;
                if (notificationType == null) {
                    notificationType2 = NotificationType.INFO;
                    n2 = n3;
                } else {
                    notificationType2 = notificationType;
                    n2 = n3;
                }
                copyOnWriteArrayListManager2.setNotification(new RenderableNotificationUtil(class_25612, notificationType2, n2, copyOnWriteArrayListManager));
            });
        }
    }

    /*
     * WARNING - void declaration
     */
    private void setInt_26(int n) {
        void var1_4;
        int[] nArray;
        SIMILARMode sIMILARMode;
        CopyOnWriteArrayListManager copyOnWriteArrayListManager;
        long l;
        block24: {
            block23: {
                boolean bl;
                block22: {
                    CopyOnWriteArrayListManager hashSet2;
                    l = longValue ^ 0x81D31849ABEL;
                    copyOnWriteArrayListManager = hashSet2;
                    sIMILARMode = (SIMILARMode)((Object)HUD.CONST_3765.getValue());
                    nArray = CopyOnWriteArrayListManager.getIntArray_22();
                    bl = var1_4;
                    if (nArray != null) break block22;
                    if (!bl) break block23;
                    bl = sIMILARMode.equals((Object)SIMILARMode.OFF);
                }
                if (!bl) break block24;
            }
            return;
        }
        for (LivingNotification livingNotification : copyOnWriteArrayListManager.list) {
            if (nArray == null) {
                LivingNotification livingNotification2;
                if (!sIMILARMode.equals((Object)SIMILARMode.ALL)) {
                    livingNotification2 = livingNotification;
                    if (nArray == null) {
                        if (livingNotification2.getID() != var1_4) continue;
                    }
                } else {
                    livingNotification2 = livingNotification;
                }
                livingNotification2.kill();
            }
            if (nArray == null) continue;
        }
        IMixinChatComponent iMixinChatComponent = (IMixinChatComponent)Globals.Minecraft.gui.method_1743();
        HashSet hashSet = new HashSet();
        Iterator<GuiMessage> iterator = iMixinChatComponent.getAllMessages().iterator();
        block3: while (true) {
            Iterator<GuiMessage> iterator2 = iterator;
            while (iterator2.hasNext()) {
                Object object;
                GuiMessage DebugCommand = iterator.next();
                MessageSignature class_74692 = DebugCommand.signature();
                if (nArray == null) {
                    if (class_74692 == null) {
                        iterator2 = iterator;
                        continue;
                    }
                    class_74692 = object;
                }
                byte[] byArray = class_74692.bytes();
                object = byArray;
                int n2 = Arrays.equals(Arrays.copyOfRange(byArray, 2 & 5, CONST_2654.length), CONST_2654);
                if (nArray == null) {
                    if (n2 == 0) {
                        iterator2 = iterator;
                        continue;
                    }
                    n2 = ByteBuffer.wrap((byte[])object).getInt(CONST_2654.length);
                }
                int n3 = n2;
                int n4 = sIMILARMode.equals((Object)SIMILARMode.ALL);
                if (nArray == null) {
                    if (n4 == 0) {
                        n4 = n3;
                        if (nArray == null) {
                            if (n4 != var1_4) continue block3;
                        }
                    } else {
                        n4 = hashSet.add(DebugCommand) ? 1 : 0;
                    }
                }
                if (nArray != null) break block3;
                continue block3;
            }
            break;
        }
        if (!hashSet.isEmpty()) {
            try {
                IMixinChatComponent iMixinChatComponent2 = iMixinChatComponent;
                iMixinChatComponent2.getAllMessages().removeAll(hashSet);
                RusherHackAPI.schedule(iMixinChatComponent2::invokeRefreshTrimmedMessage);
                return;
            }
            catch (Throwable throwable) {
                long cfr_ignored_0 = 0x5B1F4DE8C8C16451L ^ l;
                Object[] objectArray = new Object[3 >> 1];
                objectArray[3 & 4] = throwable;
                JsonConfigurationUtil.CONST_4230.warn("Failed to filter chat notification!", objectArray);
            }
        }
    }

    @Override
    public boolean shouldNotifyModuleToggles() {
        long l = longValue ^ 0x48824E519C44L;
        return (Boolean)HUD.booleanSetting.getValue();
    }

    public List<RenderableNotification> getList() {
        long l = longValue ^ 0x438777ED8333L;
        return this.list_1;
    }

    private static /* synthetic */ void lambda$chat$2(Component class_25612, int n, Style class_25832, int n2) {
        long l = longValue ^ 0x7FE34DCBAECEL;
        int n3 = n2;
        Component class_25613 = class_25612;
        CopyOnWriteArrayListManager.doclass_2561_1(class_25613, n, class_25832, n3);
    }

    public static void setIntArray_22(int[] nArray) {
        listOfInt = nArray;
    }

    public static int[] getIntArray_22() {
        return listOfInt;
    }

    private static Throwable calcThrowable_28(Throwable throwable) {
        return throwable;
    }

    private static String calcString_668(byte[] byArray) {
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

    private static String calcString_669(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x53CF;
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
            CopyOnWriteArrayListManager.listOfString_1[n2] = CopyOnWriteArrayListManager.calcString_668(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_880(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CopyOnWriteArrayListManager.calcString_669(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_994(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_878(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x24B3;
        if (listOfInteger[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = listOfLong[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])map_1.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                map_1.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            CopyOnWriteArrayListManager.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_879(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CopyOnWriteArrayListManager.calcInt_878(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_995(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_880(long l, long l2) {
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
            case 0 -> 50;
            case 1 -> 11;
            case 2 -> 35;
            case 3 -> 0;
            case 4 -> 36;
            case 5 -> 32;
            case 6 -> 46;
            case 7 -> 49;
            case 8 -> 44;
            case 9 -> 37;
            case 10 -> 8;
            case 11 -> 14;
            case 12 -> 20;
            case 13 -> 23;
            case 14 -> 56;
            case 15 -> 6;
            case 16 -> 7;
            case 17 -> 9;
            case 18 -> 30;
            case 19 -> 21;
            case 20 -> 45;
            case 21 -> 33;
            case 22 -> 40;
            case 23 -> 16;
            case 24 -> 54;
            case 25 -> 52;
            case 26 -> 60;
            case 27 -> 48;
            case 28 -> 38;
            case 29 -> 63;
            case 30 -> 43;
            case 31 -> 29;
            case 32 -> 17;
            case 33 -> 39;
            case 34 -> 57;
            case 35 -> 10;
            case 36 -> 15;
            case 37 -> 41;
            case 38 -> 5;
            case 39 -> 47;
            case 40 -> 27;
            case 41 -> 19;
            case 42 -> 24;
            case 43 -> 58;
            case 44 -> 25;
            case 45 -> 28;
            case 46 -> 51;
            case 47 -> 3;
            case 48 -> 55;
            case 49 -> 31;
            case 50 -> 13;
            case 51 -> 34;
            case 52 -> 62;
            case 53 -> 4;
            case 54 -> 22;
            case 55 -> 2;
            case 56 -> 42;
            case 57 -> 26;
            case 58 -> 61;
            case 59 -> 1;
            case 60 -> 12;
            case 61 -> 53;
            case 62 -> 59;
            default -> 18;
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
        CopyOnWriteArrayListManager.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_730() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "I\u0016l-\nRU\fnq\u0010FE\u000f%`\u0014NC\n\u007f-\u0011JV\b%\u02a8";
        objectArray[1] = "\u000bF\u00104KU\u0015N\n{)I\u0012S";
        objectArray[2] = "X\u0002Y\u000507F\nCJx7\\\u0000[\rq,\u001c3]\u0001z+Q\u0002[\u0001";
        objectArray[3] = Boolean.TYPE;
        CopyOnWriteArrayListManager.listOfString_2[3] = "java/lang/Boolean";
        objectArray[4] = ":(\bP8T$ \u0012\u001fpT>*\nXyO~\n\u0011_eT=,\f";
        objectArray[5] = Void.TYPE;
        CopyOnWriteArrayListManager.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "*l],\u000f\u007f&d\\gFs&n]m\u0006>*l\\n\rs=-yo\u0005e=bRn\r](s";
        objectArray[7] = "g\u0010QG*uk\u0018P\fcyk\u0012Q\u0006#4g\u0010P\u0005(ypQu\u0004 op\u001e^\u0005(We\u000f\u0018+8sh\u001bY\u001b";
        objectArray[8] = "kt\u001dQ\u0019%wn\u001f\r\u00031gmT\u001c\u0004\"a(\u001f\t\u000e>p(?\t\u000e>pD\u000f\f";
        objectArray[9] = "kmQ1!|`b@~@rkiD$";
        objectArray[10] = "p\u0017\"o-X\u007f\u0002z[Qz";
        objectArray[11] = "A:][\u0005\u001eN/\u0005oy9";
        objectArray[12] = "f1/G\rHz+-\u001b\u0017\\j(f\n\u0010Olm*\u0000\u0011Y'\u0001!\u0007\u001bph-)\u000e\u001aOK\";\f";
        objectArray[13] = "Z\t\u0012>\u000fUF\u0013\u0010b\u0015AV\u0010[s\u0012RPU\u0017y\u0013D\u001b27y\u0013DT\u0019\u0019u";
        objectArray[14] = "\u00184pc!O\u0004.r?;[\u0014-9.<H\u0012hu$=^Y-r4}s<#n";
        objectArray[15] = "M6^WO\u0017Q,\\\u000bU\u0003A/\u0017\u001aQ\u000bG*MW\\\u0012KjL\rT\u000eQjp\u0017M\u0017V\u0006L\u0010Q\u0006G6";
        objectArray[16] = "x.k`=]s!z/@E`&sf";
        objectArray[17] = "zj<\u001d]guh?\u000e\u001a`i%\t\u0013\u0017qCd?\u000e\u0010q";
        objectArray[18] = "z/5H;uy!mO|wu`\u0013Has";
        objectArray[19] = "a:\n6wEdu:>5I";
        objectArray[20] = "ZabJy6F{`\u0016c\"Vx+\u0007g*P}qJj3\\=p\u0010b/F=j\u0006a&VgvJ[/Tj`\u0016F&F`d\u0003n";
        objectArray[21] = "{\u0000\"~\u0006'g\u001a \"\u001c3w\u0019k3\u0018;q\u001c1~\u042b";
        objectArray[22] = "<fLW-U |N\u000b7A0\u007f\u0005\u001a0R6:G\u00168G:zLW\u0013O4sN\u000b";
        objectArray[23] = "44{8sH(.ydi\\8-2unO>hryuT=/\u007fwuT4(2XnI2 uu`I2)rBxM>";
        objectArray[24] = "\u0018D9J-s\u001d\u000b\r^e|\u0017W*OLo\u0006U:_Pn\u0000@.F";
        objectArray[25] = "\b:";
        objectArray[26] = Integer.TYPE;
        CopyOnWriteArrayListManager.listOfString_2[26] = "java/lang/Integer";
        objectArray[27] = "&\u0014y\u0019\u0002N:\u000e{E\u0018Z*\r0T\u001cR,\bj\u0019\u0019V9\n0\u0137";
        objectArray[28] = "j!b\u000e\u0004\nv;`R\u001e\u001ef8+C\u0019\r`}iO\u0011\u0018l=b\u000e?3j4";
        objectArray[29] = "\u001e97%\n\u0002k\u0019<*\u001bM\n\u00177!\u001f\u0017~";
        objectArray[30] = "R%UK\u001d7Q+\rLZ5]jsKG1K";
        objectArray[31] = "\u0019\b\u0004\u000eN}\u0016\n\u0007\u001d\tz\nG\"\u001d\u000fz\u0016\n\u0006\u0006\u000f`7\u0006\u001f\u000e\t`";
        objectArray[32] = "|V;-:\u0016wY*b@\u0012dX:-v\u0016s";
        objectArray[33] = "\u0018$V\nT\u0002\u0013+GE9\u0002\u00136S";
        objectArray[34] = "Z<";
        objectArray[35] = "%[>\u0016\u0016\u001d9A<J\f\t)Bw[\u000b\u001a/\u0007*]\u0010\u001c#G>\u00167\r>]0V\u0003";
        objectArray[36] = "-@";
        objectArray[37] = "uve\"U-uvr~Y\"o=r`Y7hL#9\u000eu";
        objectArray[38] = ")TZNDO)TM\u0012H@3\u001fM\fHU4n\u001cU\u0011\u0015";
        objectArray[39] = "\u0011(\\L\u00077\u000f F\u0003x7\u001e<O";
        objectArray[40] = "f\u000e>\u0000kZm\u0001/O\u0017Cb\u0001)\u0003)S";
        objectArray[41] = "mB\u0006\\\u0002\u0001mB\u0011\u0000\u000e\u000ew\t\u0011\u001e\u000e\u001bpxAAW";
        objectArray[42] = "kWl\u0010{CkW{LwLq\u001c{RwYvm/\n \u0013";
        objectArray[43] = "\u001cBFOnk\u001cBQ\u0013bd\u0006\tQ\rbq\u0001x\u0005T:3";
        objectArray[44] = "\u0011E\u00108\"\n\u0012KH\u001bu\u0010\u001ef\u0013?j\u0001\t";
        objectArray[45] = "Y%";
        objectArray[46] = "P7u\u0000\u0016+P7b\\\u001a$J|bB\u001a1M\r2\u001fK";
        objectArray[47] = "KP#U*3KP4\t&<Q\u001b4\u0017&)VjdI~";
        objectArray[48] = "q\u0003W\u0004+eo\u000bMKDbi\u0003X\u0016";
        objectArray[49] = "\u0007Z";
        objectArray[50] = "I2";
        objectArray[51] = "'vzY#U'vm\u0005/Z==m\u001b/O:L;E{\f";
        objectArray[52] = "\u00005F#\t0\u00005Q\u007f\u0005?\u001a~Qa\u0005*\u001d\u000f\u0004>\\";
        objectArray[53] = "j\u001aL_:\u0015v\u0000N\u0003 \u0001f\u0003\u0005\u0012$\t`\u0006__)\u0010lFl\u001d'\u0002d\u0004X";
        objectArray[54] = "j\u0001";
        objectArray[55] = "#\r0[iN?\u00172\u0007sZ/\u0014y\u0016wR)\u0011#[zK%Q6\u0016x^?\f8\u0007h\u0015+\n>[Rv%\u0007>\u001bXS-\u000b\u0014\u001avK#\u00112\u001bo";
        objectArray[56] = "\u0011(";
        objectArray[57] = "[^ TW\u0002EV:\u001b6\u0015[Z5A\n";
        objectArray[58] = "2stY\u000b$,{n\u0016f>4~g[Q87|";
        objectArray[59] = "\u001bA";
        objectArray[60] = "V\u0000";
        objectArray[61] = "\u0019\bDe`Z\u0005\u0012F9zN\u0015\u0011\r(}]\u0013TM$fF\u0010\u0013@*fF\u0019\u0014\r?k_\u0013To\"dF\u0018\u001dm$fF\u0010\u0013@*fF\u0019\u0014";
        objectArray[62] = "\tBqw}Q\u0015Xs+gE\u0005[8:cM\u0003^bwfI\u0016\\8\u0012";
        objectArray[63] = "\u0013\nO\u001c;_\r\u0002US\\^\u001c\u0019X\tzX";
        objectArray[64] = "k\u0001\\yQ\u0018\u001e!Wv@W\u007f/\\}D\r\u000b";
        objectArray[65] = "jV!K\u0016njV6\u0017\u001aap\u001d6\t\u001atwlfUH";
        objectArray[66] = "\u007fa";
        objectArray[67] = "W\b";
        objectArray[68] = "\u0019\u0000~1[t\u0005\u001a|mA`\u0015\u00197|Fs\u0013\\wp]h\u0010\u001bz~]h\u0019\u001c7kPq\u0013\\Wp]h\u0010\u001bz~]h\u0019\u001c";
        objectArray[69] = "\u000fy\u0013\u0002GE\u0011q\tM:U\u0011";
        objectArray[70] = ">v3Ax\b\"l1\u001db\u001c2oz\ff\u00144j Ac\u0010!hz\u0490";
        objectArray[71] = "A7YP.h]-[\f4|M.\u0010\u001d3oKkM\u001b(iG+YP\u0019s[(m\u001b(iG+Y";
        objectArray[72] = ")\u0015Z\n$f5\u000fXV>r%\f\u0013G:z#\tI\n7c/IoQ%{#\u0015uE5x\u00077t";
        objectArray[73] = "SLP\r\u0014WOVRQ\u000eC_U\u0019@\nKYPC\r\u0007RU\u0010BJHLSJ^E\u000fA]J^L\b\fn[YG\u0003P]\\[F(MHWQJ\u0005CHWXM";
        objectArray[74] = "n\u0011]\\s8G(AFqd]<QE:uZ/W\u0000zyA4TGwwA4]@:XZ)[H}uT)[AzBL-W\u0015";
        objectArray[75] = ":\u000b\u0000\rN\u001f$\u0003\u001aB2\u000b>\u000e\u0019\u0001";
        objectArray[76] = "yS\b\u000b\u0000\u000fyS\u001fW\f\u0000c\u0018\u001fI\f\u0015diM\u0017Y";
        objectArray[77] = "Xb.t5\tDx,(/\u001dT{g9(\u000eR>,,\"\u0012C>=#7\u0019\u0019U??)\b";
        objectArray[78] = "^| 6!GBf\"j;SRei{<@T 4}'FX` 6\u0011]^b\"y=aTz3q=U";
        objectArray[79] = "~\nGga\u0012b\u0010E;{\u0006r\u0013\u000e*\u007f\u000et\u0016Tgr\u0017xVS0`\u0013t\u0015\u000e\n|\u000b~\nS";
        objectArray[80] = "B_&]1F^E$\u0001+RNFo\u0010/ZHC5]*^]Ao\u027e";
        objectArray[81] = "'jSCI-;pQ\u001fS9+s\u001a\u000eW1-v@CR58t\u001a\u0434";
        objectArray[82] = "H>";
        objectArray[83] = "\u0007D\u0004H\u0000}\fK\u0015\u0007l~\u0002I\u0017H@";
        objectArray[84] = "I qiG\tU:s5]\u001dE98$Y\u0015C<biT\fO|e\"A\bO<qiv\u0013J=d\u0014P\bR;x ";
        objectArray[85] = "\u0005yU.{y\u0018l\r\f:t\u0000j";
        objectArray[86] = "M\\ES&aQFG\u000f<uAE\f\u001e8}G@VS5dK\u0000W\t=xQ\u0000a\u00155`wZK\u0011'";
        objectArray[87] = "Jt\u0001W\u0017O?T\nX\u0006\u0000^Z\u0001S\u0002Z*";
        objectArray[88] = "xg\u000e\u00132-d}\fO(9t~G^/*r;\fK%6c;\u001dD0=9P\u001fX.,Tt\u0007^%4{t\u000bQ%";
        objectArray[89] = "^\t\neA\u001dB\u0013\b9[\tR\u0010C(_\u0001T\u0015\u0019eR\u0018XU\b=V\u0006E\bC(_\u0001T\u0015\u0019eZ\u0006A\u000e\u0019ev\u001eT\u0015\u0019\u0006\\\u001dB\u001eI\u0000V\u0011";
        objectArray[90] = "#Nw\u0012j\u0016?TuNp\u0002/W>_t\n)Rd\u0012y\u0013%\u0012uJ}\r8O>_t\n)Rd\u0012q\r<Id\u0012]\u0015)Rdqw\u0016?Y";
        objectArray[91] = Double.TYPE;
        CopyOnWriteArrayListManager.listOfString_2[91] = "java/lang/Double";
        objectArray[92] = "j!yz-`v;{&7tf8070g`}w:+pw5\u007f7:f+\u001a]86vn2|8:";
        objectArray[93] = "\u001a)\u0016\\\"K\u00063\u0014\u00008_\u00160_\u0011<W\u00105\u0005\\1N\u001cu\u0003\u0017>Z\u0010)_;\u0002[\u001b?\u0014\u00001\\\u0019>C6";
        objectArray[94] = "=h\u001bcL0!r\u0019?V$1qR.R,7t\bc_5;4\u000e(P!7hR\u0004l <~\u0019?[7`^";
        objectArray[95] = "ASI5S]AS^i_R[\u0018^w_G\\i\u000e(\f";
        objectArray[96] = "\u0004h\u001e\u0019KG\u0018r\u001cEQS\bqWTU[\u000et\r\u0019XB\u00024\u000bRWV\u000ehWQV\\\u001f40qV\\\u001fH\u001cY]W\u0019\u007f\u000b";
        objectArray[97] = "\r\bX6e\u0001\u0011\u0012Zj\u007f\u0015\u0001\u0011\u0011{{\u001d\u0007\u0014K6v\u0004\u000bTM}y\u0010\u0007\b\u0011Jr\u001a\u0006\u001fM[x\u001a\u0016\u001fGl";
        objectArray[98] = "SA\u0014cua\u0015^P>\u000b~EE\t:gL\u0014\u0005Yd2\u001bQ\u0007\u0007fn\u007fWI\u000f \u000bg\u0018Y\u00199upD\u0003\u0012]v+QI\u0011-k*OWia7q\u0012\u0000\u001b/s%L9";
        objectArray[99] = "%#MFozezQ[W\u007f!rX4njcrDY<0=rG4)86i\u0018Nia*t ";
        objectArray[100] = "`E5U3\u00166O<CB\n8t\nkBFnFoD'\f?F**";
        objectArray[101] = "9=}MSA06gY)N.'ngG\u007f 9pM)\u001c#gvDDNy9vG)D'/.J[Z'%t HK9nuRVK34\u001f\u0019C\u001d ;rK\u0019C 8\u001f";
        objectArray[102] = "\u001d+\u007f\u0001'M\u00103%\u001dHG@>\"\u001e4PWQr\u000epG\\>\"\u0014%Z-8r\u001d6\u0007\u0012=#\f5=\u0011m)_qO_)}\u0001H";
        objectArray[103] = "N\u0004Cp^N\u0014\u0000Xi=I\u000e\u0016 -T\u000f\u0019\u000bM(B\u0000\u0017j\u001ez\u0003[\u0012\u0007\u001bl\fUsWNp^R\f\rJkG1";
        objectArray[104] = "%5m<\\4b0a~AMv$?\"FM%4` E0|rhxQM%4)\"]+ wi,\u001aM u:y\u0019?n1n' ";
        objectArray[105] = "9\u0014(;,\u000e`\r/:-\u007fz\u00027.9\u0005\u0000V/.2\u00040Va 7N\u0000Sm(nFr\u001d)|0\u007f";
        objectArray[106] = "V\u007fc\nw#\u0017\u007f&\u0005k\u001c\u001f\u0013d\u0004zyPm4\u001ak'\u0005";
        objectArray[107] = "vbm<vV}9 !\u001cEzO~\"q9q?f)#\u0003l=u \u001c";
        objectArray[108] = "\u00124\u0003\u001b`7\u0010f\u001dYjYlE+%hfM5TKj4Sw^";
        objectArray[109] = "nlFXYogg\\L#`yvUrM\u000b'd\u001c\\Gfu>B\\D\u000b\u007f`T\u0004Iya`^^#2t6MQN`.hMR#";
        objectArray[110] = "\u0012egBmDB<m\u0003{6\u00cd\u0006n]-\u000fA::WzS\u0013";
        objectArray[111] = "tBDFF`sMR\tZ\u0018\r}y4\u0001z<RKL\u0006u*\u001dW";
        objectArray[112] = "\u001c\\j\f9#E_eq\u0146E\u001a\u000e'\nguN\u0002tJ{E\u001f\\qK97Q\u0018%\u0015\u0000";
        objectArray[113] = "G_dFj\u000e\u001eFcGk\u007f\u0011Iaqu\u0019\u0002~pY~\u0012\u0004Ig?+\u0002\u0007E`Y.AGK'?";
        objectArray[114] = "8\u0016T{V81Q\u0017}6\u0524V\u0015L,\u0007{&T\u0016%W";
        objectArray[115] = "rUh\fb)t\u001b`J\u0007(f\u0017fPk\u001a1T8\t>My\u0006wZw2m\u0019jQ\u0007";
        objectArray[116] = "X*YA&+\u0010-P\r=\u0017\u000b(\u0006Y!~\u0007\u0011\bY1zau\u0002\r}.\u00114X\u0004-\u0017";
        objectArray[117] = ",\u000e(\\\u0005\u007f$Y|F`P\u000et\u001bc`ssP6I\u0003{$\u0004,";
        objectArray[118] = "m\u0004brP|4\u0007m\u000f\u0279\u001akTmf\u0010+7\u0007uo";
        objectArray[119] = "Q\u000b\u000e\n3n\\ZQ\u0017BiKW\u001c\u0003B/[\u000e\t\n/}\u0001P\t\tBw_FQ\u00040i_L\u000bn#xA\u0007\n\u001c=xK]`R~|\u000b\u000f\u0012\u001c:(U6";
        objectArray[120] = "@CY|\u0007\u000bI\u0004\u001azg\u0498.\u001bYr\u0016\u0011T\u0017\u0019u\nq";
        objectArray[121] = "\rlF\u001fAm\bm\u0015M\"l\u0006w\u0019sH~\u0013w\u000e\bK\"\u0000l\u007fJEw_sN\u0003\\c\u0015n\u007fO\u001eyU4\r\u0001Z-\u000b\r";
        objectArray[122] = "p[i\u001c\u000bz)Xfa\u01bc\u001cs\ti\u001aQf*\u000b!\u0011";
        objectArray[123] = "Xyi.u}Z+wl\u007f\u0013\f?ry haxf..r\f}p! \u0013[%?!}c\u001a\u007f6qD";
        objectArray[124] = "\u0007>1:?bGwxae\\UhoxUm\u00072\n|2<NktknfE\u000f";
        objectArray[125] = "Lj,\u0000!o\u0015i#}\u03f5\tJ<e\u0014|d\u0018f;\u0014\u007f";
        objectArray[126] = "B\u0017u\u00045+\u0005\u0012yF(R\u0016\r${un\u0011Qq\t;*E\u000fH";
        objectArray[127] = "Kf\u0007\u00115g\u00175\u001f\u0018L8\u0015p4\u0011'6r1\u0015\u0011>k\u0018jI\n'VN6\u0013Bu$\u0000rG\u001cL";
        objectArray[128] = "Sv\u0003u\u0019BTy\u0015:\u0005:\u0007m\u000fn\u0003Aj*\u001b9\r[\u0007/\r6\u0003:PwB6^J\u0011-Kfg";
        objectArray[129] = "b(\u000fJ&Dw1\n\u001fL\u0522\u0005o\u0011\u001e}\u001au.K\u0017-#";
        objectArray[130] = "\u001fG\f0(f\u0017\u0010X*MH*-%\u001aMj@\u0019\u0012%.b\u0017M\b";
        objectArray[131] = ":|\u0005Q_Vc\u007f\n,\u02730<,\nE\u001f\u0001`\u007f\u0012L";
        objectArray[132] = "th\u001dd\u0010@(;\u0005mi\u000b a\u0004s\u00040#\u0004Zw\u0003M t\u001fuQ\u001dM>\u0000=XH=\u007fZ4\bq";
        objectArray[133] = "\u001cK\u0012\u0010 l\u0014\u001cF\nEh\t\u0017\u001d\u0006,ks\u001a\u0012\u0010te\u0001\u0004\u0012\u001a.\u000f";
        objectArray[134] = "##E\u007f}^b#\u0000paa\u039eOB|a\u0001v~\t q\u0005g";
        objectArray[135] = "4k}c]\u0006n6gbXyupl|\f\u0003|Aj}\u0002\u0003\r3ha_@kp5$U\u0000\r";
        objectArray[136] = "j\u001b\u001c\u0001\u007f\u00153\u0018\u0013|\u02ecslCVE,O8I\u0001\u0019~s";
        objectArray[137] = "NN]f$mZQ@mTwQ_Ll8E\u0005\u001b\u001c6n\u0012E\u001dB01vCSJvT`QRA{+tNOJ\u000b";
        objectArray[138] = ",9jpE3!h5m4 (c\u007fy4wpn>-F94:`\u0014";
        objectArray[139] = "2!nS'\u001e1}}HV\u0004#\u0001wQ*\u0014Xvq\u0019g\\(7+\u00107e";
        objectArray[140] = "Z\u0013\u00011<eP\u0001Q+CbL\u0011:n*5J\u001cWk<:D}\u00003s:\u0019\rAizj ";
        objectArray[141] = "9-gQ=r\"b9_Of?v\u0003]svx)q\u00137\"&\u0010";
        objectArray[142] = "\u001d\u000fgV\u001e \u001eStMo5\u0010\u0018~E\u0013[\u001d\u000fgV\u001e \u001eStMob\u0010\u0006+R^+\t\u0012aOo1\u001a\u001ea]\u00142F\rz,";
        objectArray[143] = "= *&\u001d)4gi }\u039bSwh:\u001a3)~/y\u001c";
        objectArray[144] = "W\u000f\u001c5(xPM\u0003w\u0010qO\u001c\u0001 G%\u0012J[t\u0010fP\b\u001ctwa\u0012\u0017^";
        objectArray[145] = "B\u001d\u0003G d\u001b\u001fKLCt\u0003\u0012\u0016P.d~N\u001c_ }\u0001\u0014\u0018D9\u001e";
        objectArray[146] = "Yn\u0015zA3^,\n8y1Ml\fd\u0015\u0003\u0019(]<FT\u0019pQi\u001d.]~Po\u0006TYn\u0015zA3^,\n8y";
        objectArray[147] = "\u001e9\u0010aCNHyM(A,HnWXXHbnPjUCJx+(PRNz\u001at\u0003JG\u0003";
        objectArray[148] = ";\u0013\u001e!\u00156,OD*q# F\u0006\u0006@rz#G;I!#N\u0015a\u0017! #";
        objectArray[149] = "*\u007f6?W7phpy\u0010\\|ks\u000eE raiGO2c7e5Q2im\u000f";
        objectArray[150] = "\u001a{~N#sMv}ORc\u001cmWU9e\rptTR3\u001dtlC2e\u0017}z2";
        objectArray[151] = "hBs9K\u0015=L$y5\u000f`G-\u0005_\u0003zS;~\\_iHJ9\t\u0004<\u00108wMPb)";
        objectArray[152] = "xZ\u0001MrglE\u001cF\u0002}gK\u0010GnO0\bN\u0011<\u0018sI\tY:\u007ft\u000b\u0016\u001b\u0002jgF\u001dP}~x[\u0016 ";
        objectArray[153] = "\rH.O\u0019LU\u000fk\u000fUqR\u001a!IkO]I;T\u0006JKF55";
        objectArray[154] = "~}\f$Xdyr\u001akD\u001c\f_4\n&%%n\u000f(^\"*x@4";
        objectArray[155] = "J\"ECn\u001f\u00105\u0003\u0005)t\u001c6\u0000qj\b\u000f<\u001a;v\u001a\u0003j\u0016Ih\u001a\t0|";
        objectArray[156] = "\u001cC@XB)\u0015\u0004\u0003^\"\u057fr\u0014P\u0006\u001e-\tA^Q^";
        objectArray[157] = "\u0000~* \f\u0011\u00060\"fi\u0010\u0014<$|\u0005\"E{x$Qu\u0013-8a\u0018\u000e\u0010q+zi\u0007\u00141)k\u0016\u0013\u000b,\"\u001b";
        objectArray[158] = "BB(\u000ecY\u0004[$[zc\u0014V%${\u001e\u0000V\ta%\u0019EE>^wR\u0014Y5a";
        objectArray[159] = "\u0019d\u0001\u001as\u000f\u001b6\u001fXyai\u001f#${^FeVJy\fX'\\";
        objectArray[160] = "Cz\u001e\r)\u0011\u0000'[\u0007iw\u0015r\u001am}\u001e\u001eA\u000fSm\u001az&\u0003Ep\u0011\u000b W\u0006a\nz";
        objectArray[161] = "h8eb\u001e,0\u007f \"R\u00111na^\u0001a-\u0007 {\\ hwa!UpQ";
        objectArray[162] = "\u000e\u000e\u0001zv#\u0007\u0005\u001bn\f*\u0007\u0011\nswGG\u0006[~h*\u0015\\\u0005~kGG\u0006[~h*\u0015\\\u0005~kGD\u000fS&57\u0005UZv\f";
        objectArray[163] = "c\u0014 w~Y6\u001aw7\u0000Ow\u0005~1\u0000H`\u0003c:{K<\u0010xK<\u001egE 9rZ3\u001b\u0019";
        objectArray[164] = "`6IP\u0007wgtV\u0012?ut4PNSG\"v\t\u0012\u000e\u0010x&@\u0018Ubf&JB?ig1I\u0011Xn%.\u000b)";
        objectArray[165] = "ha5vXem`f$;vpzk`;qg|vk@r;om\u001a\u0002|n0r+Kezzo\u001a\u0007'`:5hIc4d\f";
        objectArray[166] = "\u001c\"]`5\u0002E!R\u001d\u04b1d\u001az\u0017$fXNp@x4d\u001f\"F'5\u0016Qf\u0012y\f";
        objectArray[167] = "\u001a>g\u000f\u0004\u0006Zg{\u0012<\u0004\u0019zK\u001b@|\u0005hzLV\u000e\u001bhp\u0016<\u001d\nv;\u0017N\u0003\n|a}BD\tt2\u0007\u0002\u001d\u0015i\n";
        objectArray[168] = "\u001a+\u0019B\u0018-\u0006m\u0012]%'\u0013mt\f\u0014'A\u007f\u0011FE'\u0004\u0011\u001f_W2\u0014~\u0014\u0004\u001a/~";
        objectArray[169] = "zQ6S\u0010>&\u0002.Zif/QH\u0004\u00001)\\%\u0001\u0016>'=rYY>zM3\u0003PnC";
        objectArray[170] = "\u001dv/6.DDu K\u050a\"\u001b b-p^E#</y\"\u001ev4q.PP2`/\u0017";
        objectArray[171] = "\u0013('j7\u0010I,<sT\u0005S' eTS@7?j.\nB\u007f4\t";
        objectArray[172] = "p\u0004u{\u0014\u0014xS!aq(Vn]J78\u001f[+e\u0001\u0012|S|1\u001b";
        objectArray[173] = "\u007f\u0014\u0017\"T\u001b%\u0010\u000b;\u0010# \u0016\n?jE:{\u001b-[\u0012,\t\u0005-QHF\u001a\u00143\u001aI4\u0004\u00149@#";
        objectArray[174] = "Fw\u0004iY9\\+\u0011se.Tn\u001dp\t\u001c\u0000-A,e0AoCi\u001fv^+\u001e\u0017";
        objectArray[175] = "\u000f\u000bOVOSV\u0012HWN\"Y\u001dJuZDZ\u001dLBM\"\u000f\f\u000bPK[H\t\u0007\u0012V\"";
        objectArray[176] = "WtzU/\b_#.OJ\rQ!y% \u0006D>e^#ZW%\u0014";
        objectArray[177] = "\u0012\u0010\u001d<\u001b.J\u000bI9\"%R\u000b]oX?E\f&:K`E\u0000K?]oKa\u001a8Hd\u0016\u0013T|\u001c:/";
        objectArray[178] = "P6P}ZE\b-\u0004xcM\n<\u0017EZU\t%W;\u0013OP5\u001bE_\t\u0007}R7\u0011MS#k";
        objectArray[179] = "\u0001\u0011[$(.AHG9\u0010;\u0012Uw0lT\u001eGFgz&\u0000GL=\u00105\u0011Y\u0007<b+\u0011S]V";
        objectArray[180] = "L4\\\u0018Q;Y-YM;3F5\u007f\u0015_!FI\u001f\u0015\u00056J$\u001a\u0003\n8+";
        objectArray[181] = "\u007f.\u000fA;J\u007f`\u0001Dqz)*\n_ \u001b-+c\u001e=J%5\u001eG{B}!c";
        objectArray[182] = "st{-\u001a\u00052t>\"\u0006:\u04ce\u0018|#\u0017_uf,=\u0006\u0001 ";
        objectArray[183] = "z\f\u001eC|v~\u0018\u001e\n\u001e1\u0017\r\u000e\u000edll\u000eR\u001d\u007f\u001d}\n\u001f\bof~V\f\u0013\u001e";
        objectArray[184] = "KxH`2P\u001ev\u001f LTLi\u0017\\&FYi\u0000'%\u001aJrq`pA\u001f*\u0003.4\u0015A\u0013";
        objectArray[185] = "\u0010L}MQI\u001e\u001c|MhV\u000e\u001b}\u0010?\u0001QF&|Q\u0000P\u0014(\u0003\u0005\u0005S\u0012(";
        objectArray[186] = "\u007fKQh-\u0013>K\u0014g1,\u0477'Vf IyY\u0006x1\u0017,";
        objectArray[187] = "WxFnJw\u000b+^g3'\u0012yBnO!\u0014\u0014\u00018L<\u001c)Y\u007f\t|P\u0014";
        objectArray[188] = "':'\u0003\u0006-a#+V\u001f\u0017q.*)\u001eje.\u0007l@m =1S\u0012&q!:l";
        objectArray[189] = "bQ]q2S;RR\f\u012b5$SB7nQ\"\u001dJq\u000bT3\u001d\u001dfyJ3\u0017G\frK$\u0014\u0014ku\t;V,meEl\u0007^seO6m\u0016o;\u0004d\u001dW52T]Q\u0010f1\f/\u001fT2o5";
        objectArray[190] = "N2\u007fASU[+z\u00149\u01d6)ua\u0015\b\u000bY4;\u001cX2\u0015sh\u001f\u0000@[7<A9";
        objectArray[191] = "\u0014j\b76>D|\u0001ag\u000fVp\u0002lqAJv\u001ddusLj\u0017\rcbQv\tv`>BmxgdsW}\u0003d8`L\f";
        objectArray[192] = "D8\u001c\u0012S~\u00058Y\u001dOA\u0251T\u001b\u0011O!\u0011ePM_%\u0000";
        objectArray[193] = "f__t\u0012\\;HR\u007fZ?:C\u001fcNt;E\t{NS_\u001d\u0018&]X`OSwAS_\u001d\u0018&]X`OSwAS_E\fh\u0012U-[\fbH?eGR)\u001aO$\u001d[y#";
        objectArray[194] = "u\fv?c{|K59\u0003\u0547\u001b\b|c;8kPg7>";
        objectArray[195] = "$~o\u0007JS1gjR \u03efC9qS\u0011\r3x+ZA4";
        objectArray[196] = "\u0002\u0005P o\u0019[\u0006_]\u025e\u007f\\WQl<\rBW[6VC\u0001S\u001bd$\rE\u0007E]";
        objectArray[197] = "D;E\u0002M\u000eN)\u0015\u00182\u0018Y1\u001ac\f\t\u0000?\u001f\u000e\t\u001f\u000f1~";
        objectArray[198] = "b1eV5r;2j+e\u00148mfE=(24~E\fq=\u007fz\u001a0{dgz+";
        objectArray[199] = "O>n\nLz\u0019>|\u001d\nD\u0017=I\u001f\u0010/\u001b\"f\u001b\u001aDL%2GO4\r\u007f;\u0017v";
        objectArray[200] = "V{Bu~VP5J3\u001b]B9w2aSI*,$vNU4W'*]NE";
        objectArray[201] = "$+} !Y}q4!\u007f8gz?3 BpQ!(\u0007EysFp(\u0006wv+u>\ty\u0017x'\u007fR|z}1p\\\u001d";
        objectArray[202] = "J=#u=j\u0016n;|D!\u001e4:b)\u0012\u00175]%x \u000bj;x'5\u001e*]&'kBh-g}b\u0012Q";
        objectArray[203] = "KU4\u0011e\u001b\u001aQ7U\u0003\\\"]>Vy\u0001Y^bEbpHZ/Pr\u000bK\u0006<K\u0003";
        objectArray[204] = "\u007f\u0002\u0002_K{7S\u001dLHA%]\u000bW+}zVU\nY3>\u0002\u000b3";
        objectArray[205] = "7M_\u001c\u0019UsC^\u001a\u0002/`L\u000f\u0012\u0011x7\u0015_J}\u0016n\u0010\b\u0012\u0007R`\u0011\u000e\t";
        objectArray[206] = "l>@mWt7,KeV\u0006>4DaU}UjAvU>*0\u001clT;U";
        objectArray[207] = "lrE\fUs5qJq\u017f\u0015*pZJ\tq,>R\flt=>\u0005\u001b\u001ej=4_q\u0015k*7\f\u0016\u0012)5u4\u0010\u0002eb$F\u000e\u0002o8N\bM\u0006/j<F\tRqS";
        objectArray[208] = "D\u0006O&_E\u0018UW/&\u0015\u0006'T7Z\u0005}PR\u007f\u0017M\r\u0011\bvGt";
        objectArray[209] = "+\rb\u0013MJ~\u00035S3](\f&@3[(\u001a!^HXt\t:/\u000f\r/\\b]AI{\u0002[";
        objectArray[210] = "SK\u0001\u0015+n[\u001cU\u000fNLz5(e!=R\u000b\n\u0006)j\u0006\u0011";
        objectArray[211] = "k\t\u001e6Kgc^J,.zm]\r+U\u0004=W\f&^|8\u0006H%P\u0004";
        objectArray[212] = "]2F\u001d\u000b\u000eUe\u0012\u0007n-sDtm\u0001]\\rM\u000e\t\n\bh";
        objectArray[213] = "7c_rfDi`\u0001po8ad\u001fUM8og\u0013%kJqg\u0019\u007f\u0001";
        objectArray[214] = "A\u001d\u000b\u0000\u0011nOM\n\u0000(q_J\u000b]\u007f&\u0001\u001fR1WzGYSCM&RC";
        objectArray[215] = "9ZhAz`}TiGa\u001an[8OrM9\u0002k\u0012\u001e#`\u0007?Odgn\u00069T";
        objectArray[216] = "\u0010#\u0017''%Dy\u001c}*AH3`'9=XH\u0017!qp\u00108V{x )";
        objectArray[217] = "9=dTzkmgo\u000ew\u000fi:21\"f><?\\'p12^\u000b\u007f?1o.J%6aV";
        objectArray[218] = "B.\u0012b\u000bPDzQs\u0010!\u0014&\u001cX\"k{*\u000er\\K\t4\u000ex\u0006!";
        objectArray[219] = "R\u0018\r>Z[K@\u000e4bVZ]'>\u000eTlF\u0011#\tT7J\u00064\u001eHH\u001d\u000b7\u001f9";
        objectArray[220] = "\u0015]\u007ft\u001eZL^p\t\u019b<P\u000f5hXRZ\u001der";
        objectArray[221] = "\bx9\u0015\u000fPSj2\u001d\u000e\"J~9\u0013\u001b_UxY\u0005JF\u0001g7\u001e\u0005\u0018\u000f\u0015eB\u001d\u0018\bg+\u0006IF1";
        objectArray[222] = "CpPAc.K8\u0011\u0004iU\u001f#.\u0006?1Kq_\bo0K";
        Object[] objectArray2 = objectArray;
        objectArray[223] = "Qn-;m1\tz(9QeYcJ-6vYtn66lxxw>0l4z+662Vcs5<\n";
    }

    private static Class calcClass_647(long l, long l2) {
        Class<?> clazz = null;
        int n = CopyOnWriteArrayListManager.calcInt_880(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            CopyOnWriteArrayListManager.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1941(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1942(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1943(long l, long l2) {
        int n = CopyOnWriteArrayListManager.calcInt_880(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = CopyOnWriteArrayListManager.calcClass_647(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CopyOnWriteArrayListManager.calcClass_647(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CopyOnWriteArrayListManager.calcField_1941(clazz3, string2, clazz2)) != null) {
                    CopyOnWriteArrayListManager.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CopyOnWriteArrayListManager.calcField_1942(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CopyOnWriteArrayListManager.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CopyOnWriteArrayListManager.calcClass_647(638066080762905L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1941(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1942(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1943(long l, long l2) {
        int n = CopyOnWriteArrayListManager.calcInt_880(l, l2);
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
                clazz3 = CopyOnWriteArrayListManager.calcClass_647(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CopyOnWriteArrayListManager.calcClass_647(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CopyOnWriteArrayListManager.calcMethod_1941(clazz, string, clazz2, n2, classArray2)) != null) {
                        CopyOnWriteArrayListManager.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CopyOnWriteArrayListManager.calcClass_647(638066080762905L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CopyOnWriteArrayListManager.calcMethod_1942(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CopyOnWriteArrayListManager.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CopyOnWriteArrayListManager.calcClass_647(638066080762905L, 0L);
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

    private static MethodHandle calcMethodHandle_647(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00de' || c == '\u00ff' || c == 'I' || c == '\u00f2') {
                field = CopyOnWriteArrayListManager.calcField_1943(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00de' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00ff' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'I' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = CopyOnWriteArrayListManager.calcMethod_1943(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_881(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = CopyOnWriteArrayListManager.calcMethodHandle_647(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_996(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(CopyOnWriteArrayListManager.class, "calcObject_880", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CopyOnWriteArrayListManager.class, "calcInt_879", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_2() {
        try {
            return MethodHandles.lookup().findStatic(CopyOnWriteArrayListManager.class, "calcObject_881", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

