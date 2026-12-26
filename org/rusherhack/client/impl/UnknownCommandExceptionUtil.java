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
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.SettingUtil3;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class UnknownCommandExceptionUtil
implements ICommandDispatcher<Component> {
    private final CommandManager commandManager;
    public static final Style CONST_1582;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final long[] listOfLong;
    private static final Integer[] listOfInteger;
    private static final Map map_1;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1690;

    /*
     * Unable to fully structure code
     */
    public Component calcclass_2561(ICommandSource var1_1, String var2_2) {
        block13: {
            var3_3 = UnknownCommandExceptionUtil.longValue ^ 56741756953970L;
            var5_4 = SettingUtil3.getIntArray_26();
            v0 = this;
            this = var2_2;
            var2_2 = v0;
            if (this.isEmpty()) {
                6554076027328449034L ^ var3_3;
                throw new UnknownCommandException("Empty command");
            }
            var6_5 = var2_2.commandManager.getCommandProcessor().processCommand(var2_2.commandManager, (String)this);
            if (!var1_1.validate(var6_5.getCommandData())) {
                7724756327984119555L ^ var3_3;
                throw new ValidationException("You do not have permission to execute this command");
            }
            v1 = var1_1 = var6_5.finish(3 >> 2);
            if (var5_4 == null) {
                if (v1 == null) {
                    3513766958287685733L ^ var3_3;
                    throw new UnknownCommandException("Unknown command: " + (String)this);
                }
                v1 = var1_1;
            }
            var1_1 = v1.commandData();
            this = v1.methodData().method();
            var6_5 = v1.parsedArguments();
            v2 = this.getReturnType().isAssignableFrom(String.class);
            if (var5_4 != null) break block13;
            if (!v2) ** GOTO lbl40
            v3 = var7_6 = (String)this.invoke((Object)var1_1.getCommand(), var6_5.values().toArray());
            if (var5_4 != null) ** GOTO lbl39
            if (v3 != null) ** GOTO lbl38
            return null;
lbl38:
            // 1 sources

            v3 = var7_6;
lbl39:
            // 2 sources

            return Component.method_43470((String)v3);
lbl40:
            // 1 sources

            v4 = this.getReturnType();
            if (var5_4 != null) ** GOTO lbl48
            v2 = v4.isAssignableFrom(Component.class);
        }
        try {
            if (v2) {
                return (Component)this.invoke((Object)var1_1.getCommand(), var6_5.values().toArray());
            }
            v4 = this.invoke((Object)var1_1.getCommand(), var6_5.values().toArray());
lbl48:
            // 2 sources

            return null;
        }
        catch (IllegalAccessException | InvocationTargetException var7_7) {
            block15: {
                block14: {
                    v5 = var1_1 = var7_7.getCause();
                    if (var5_4 != null) break block14;
                    if (!(v5 instanceof CommandException)) break block15;
                    v5 = var1_1;
                }
                throw (CommandException)v5;
            }
            1095384469984609538L ^ var3_3;
            throw new DispatchException("Failed to dispatch command", var7_7);
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        UnknownCommandExceptionUtil.longValue = VectorUtil.calcUtil3_2(7288393682111023918L, -2771845867997877775L, MethodHandles.lookup().lookupClass()).calcLong_10(5250366089128L);
                        var20 = UnknownCommandExceptionUtil.longValue ^ 120580535802129L;
                        UnknownCommandExceptionUtil.listOfObject = new Object[103];
                        UnknownCommandExceptionUtil.listOfString_2 = new String[103];
                        UnknownCommandExceptionUtil.doVoid_489();
                        UnknownCommandExceptionUtil.map = new HashMap<K, V>(13);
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
                        var18_3 = new String[15];
                        var16_4 = 0;
                        var15_5 = "\u0096^\u00caqg&\u00b3\u0086\u0080\u0011\rO\u0087\r\u00d9cl\u00f9\u00bb\u00b9L\u0015\u00b5\t\u008e*\u00fb4\u001c#\u00b9\u0097q.\u00c8\u00b5\u00d6\u0092\u0094\u0093\u00dc8\u00a4CXZ)LB\u00fa\u00fe\u0098\u00f6\u009d\u00ef\u00b18&\u00f1\u00b6@u\u00ee\u00b6+\u00f8\u00e0+e\u00f0\u0016\u00ca\u009eE\u00bbY\u00ba{U\u0097\u00a4\u00fb\u007f\u001a;-\r\u00b0\u009f}\u0097\u0016\u0098fm\u00f1\u00c6\nv\u00f4\u0011\u00b5\u00eaf\u0098&\u0089#\u00b2\u00eb\u00dc8\u00bb`\u00e2\u00eb\u0083I\u0096\u00ce\u00f5\u00bcdE\u00d4\u000fSZ\u00den\u00c6\u0099\u00ba\u00a6\u009d\u0093a\u00c7\u00f1_\u0080\n\u00f4\u0017&BqF~\u0096\u008f\u0004a4\u00e4\u00b2\u00e6\u00e5\u00c1\u00c6p\u0097`\u0085\u00c9\u00a8\u0012\u00b4>[\u00dc(\u0014\u00a1\u001a_\u00a1\u0097\u0000\u00eb\u0010\u00d3\u0002|v\u0002l\u00ad\u00fb+\u001e\u00f2\u00f1{\u00a7\u000e\u00d0\u00db\u0000K\u00ae\u00d1\u00b8\u008aY\b87#\u0093(\u00e1\u00ae\u0086\u00cd\u00e0P\u0015\u00a7\r\u00cf`\u00bf\u00b807\u00de\u0007\u000b\u00c3\u0090 \u00fe\bN\u00ce\u00e6{n\tNO\u00dat\u009d>\u00d7\u00d8#d\u00e8\u0010sV\u00ca%\u00c1\u0006\u0088\u00a85\u008f\u00d2\u0001%X\"\b\u0018\u0085\u00c27D\fl\u000f\u0080\u00d7\u0019X\u00b7m=\u001e\u008b\u001aR.\n\u0091\u008c[+\u0010\u00e4\u0016\t\u00a9\u00be\u00a6\u001b\u0084M|\u001eDiQ\u00f3%\u0018k\u001f\u00c9\u00ff\u0016D\u009e\u00c2\u0084(\u0091\u0000=\u00b1\u009aS\u0000\u00ab= \u00ce\u00e7\u00ccv\u0018\u001c\u00ea\u00ee\u0017\u0011\u00be=\u00fc~|+\u0004\u00fc\u00favp\u009a\u00ac\u0099\u00f3\u00da\u00c4\u0088d0N\u00a6\u0097\u00d6?\u00a7\u00a9\u00bexY\u0017\u00a3\u00cc\u00b0\u00d1\u00f3F?i\u00c0\u00c9\u00da\u0087\u0004x\u0096\u00a7z1\u0095\u00ear\u00c6\u00b3\u00cc\u00a9g\u00980u\u009d\u0083\":A\u0090\u00fb\u00fd(<k\u009c\u00b4\u0014d\u009bp\u00adr\u0091\u00c4t\u0096\u00ac2\u00c2\u0085\u00b3\u00e0\u00ba\u00b4\u00e0{x\u0005q7\u0084s\t\u0099\u00c2\u00a5\u00cai\u00ef\u0098,\u00ad \u00f9\u00bb\u0015~c=I}\u00e84~0\u00a2\u0004\u00cb\u0080\u0086)*\u00f06\u00cdRf.\u00d8S{\u00ea\u0012f582w\u00bd\u00a4\u0005$\u00f4\u00ac\u0091z\u00b8\u0011P\u001b\u00b5\u00e4\u009cIL\u001c\u00b1\u009an|Y\u00f9\u00f4\u00b0\u00e6#\u00f22\t4\u00d0\u008f\u00dbg\u00a58\u00e3\u008f\u00b3m\u0088dPQ\u00d3\u00b4\u00fc\u00d0\u0097\u00ccX\u008c";
                        var17_6 = "\u0096^\u00caqg&\u00b3\u0086\u0080\u0011\rO\u0087\r\u00d9cl\u00f9\u00bb\u00b9L\u0015\u00b5\t\u008e*\u00fb4\u001c#\u00b9\u0097q.\u00c8\u00b5\u00d6\u0092\u0094\u0093\u00dc8\u00a4CXZ)LB\u00fa\u00fe\u0098\u00f6\u009d\u00ef\u00b18&\u00f1\u00b6@u\u00ee\u00b6+\u00f8\u00e0+e\u00f0\u0016\u00ca\u009eE\u00bbY\u00ba{U\u0097\u00a4\u00fb\u007f\u001a;-\r\u00b0\u009f}\u0097\u0016\u0098fm\u00f1\u00c6\nv\u00f4\u0011\u00b5\u00eaf\u0098&\u0089#\u00b2\u00eb\u00dc8\u00bb`\u00e2\u00eb\u0083I\u0096\u00ce\u00f5\u00bcdE\u00d4\u000fSZ\u00den\u00c6\u0099\u00ba\u00a6\u009d\u0093a\u00c7\u00f1_\u0080\n\u00f4\u0017&BqF~\u0096\u008f\u0004a4\u00e4\u00b2\u00e6\u00e5\u00c1\u00c6p\u0097`\u0085\u00c9\u00a8\u0012\u00b4>[\u00dc(\u0014\u00a1\u001a_\u00a1\u0097\u0000\u00eb\u0010\u00d3\u0002|v\u0002l\u00ad\u00fb+\u001e\u00f2\u00f1{\u00a7\u000e\u00d0\u00db\u0000K\u00ae\u00d1\u00b8\u008aY\b87#\u0093(\u00e1\u00ae\u0086\u00cd\u00e0P\u0015\u00a7\r\u00cf`\u00bf\u00b807\u00de\u0007\u000b\u00c3\u0090 \u00fe\bN\u00ce\u00e6{n\tNO\u00dat\u009d>\u00d7\u00d8#d\u00e8\u0010sV\u00ca%\u00c1\u0006\u0088\u00a85\u008f\u00d2\u0001%X\"\b\u0018\u0085\u00c27D\fl\u000f\u0080\u00d7\u0019X\u00b7m=\u001e\u008b\u001aR.\n\u0091\u008c[+\u0010\u00e4\u0016\t\u00a9\u00be\u00a6\u001b\u0084M|\u001eDiQ\u00f3%\u0018k\u001f\u00c9\u00ff\u0016D\u009e\u00c2\u0084(\u0091\u0000=\u00b1\u009aS\u0000\u00ab= \u00ce\u00e7\u00ccv\u0018\u001c\u00ea\u00ee\u0017\u0011\u00be=\u00fc~|+\u0004\u00fc\u00favp\u009a\u00ac\u0099\u00f3\u00da\u00c4\u0088d0N\u00a6\u0097\u00d6?\u00a7\u00a9\u00bexY\u0017\u00a3\u00cc\u00b0\u00d1\u00f3F?i\u00c0\u00c9\u00da\u0087\u0004x\u0096\u00a7z1\u0095\u00ear\u00c6\u00b3\u00cc\u00a9g\u00980u\u009d\u0083\":A\u0090\u00fb\u00fd(<k\u009c\u00b4\u0014d\u009bp\u00adr\u0091\u00c4t\u0096\u00ac2\u00c2\u0085\u00b3\u00e0\u00ba\u00b4\u00e0{x\u0005q7\u0084s\t\u0099\u00c2\u00a5\u00cai\u00ef\u0098,\u00ad \u00f9\u00bb\u0015~c=I}\u00e84~0\u00a2\u0004\u00cb\u0080\u0086)*\u00f06\u00cdRf.\u00d8S{\u00ea\u0012f582w\u00bd\u00a4\u0005$\u00f4\u00ac\u0091z\u00b8\u0011P\u001b\u00b5\u00e4\u009cIL\u001c\u00b1\u009an|Y\u00f9\u00f4\u00b0\u00e6#\u00f22\t4\u00d0\u008f\u00dbg\u00a58\u00e3\u008f\u00b3m\u0088dPQ\u00d3\u00b4\u00fc\u00d0\u0097\u00ccX\u008c".length();
                        var14_7 = 56;
                        var13_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_8;
                            v4 = var15_5.substring(v3, v3 + var14_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = UnknownCommandExceptionUtil.calcString_359(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            var15_5 = "'a\u00e0I\u00f9\u00e7KX.\u00e0\u0005\u00b4\u0082\u0000\u0012\u0015\u00fb!\u0017\u00ecX\u00f8\u00d2\u00e8\u00f8\u0010\u0019Wv\u00e0\u00baZ\u00e3tV\u0099;\u0091fm\u00a0w2\u00baEI\u00c8\u0093-\u0084\u0096\u009b\u0015\u001a\u00bd\u001d\u0003\u00c9\u001c.Xw74\u00ed\u009f+}\u00cc\u0014\u0090\u00cb\u0096\u00ebb9@pit$\u00e9\u00bb\u00f7\f\u00fa\t\u00ca\u00b8{\u009d\u0093\u00f5zAAw\u00ed\u00e7,l|\u000e\u008f[\u0096\u0011\u00e6\u0097`\u00e7O\u0003\u001c\u00f6\u009eiJ\u0097\u0012\u00a6oi\u00c2\u00f2q\u00a7\u00da>\u0080~\u0094\u00ee\u00aa\u00d4\u00be\u00b3A\u0099H]\u00c8\r\u00aes%wk\u0095\u00deY\u0015\u00e8\u0013\u00c0\u00ceq\u00b3\u00d8\u00ab\u0097\u0012\u0018\u008f_\u0096\u0005\u00ad\u00d7]\u0001\u00fc\u00b4\u0015 \u00acHf\u00a1\t\u00aa\u0087\u00b5\u00b1GR\u00c4\u0002\u0091:\u00c0\u00e6K7\u001a\u00c1\u00a8\u009d,\u00e4\u0090";
                            var17_6 = "'a\u00e0I\u00f9\u00e7KX.\u00e0\u0005\u00b4\u0082\u0000\u0012\u0015\u00fb!\u0017\u00ecX\u00f8\u00d2\u00e8\u00f8\u0010\u0019Wv\u00e0\u00baZ\u00e3tV\u0099;\u0091fm\u00a0w2\u00baEI\u00c8\u0093-\u0084\u0096\u009b\u0015\u001a\u00bd\u001d\u0003\u00c9\u001c.Xw74\u00ed\u009f+}\u00cc\u0014\u0090\u00cb\u0096\u00ebb9@pit$\u00e9\u00bb\u00f7\f\u00fa\t\u00ca\u00b8{\u009d\u0093\u00f5zAAw\u00ed\u00e7,l|\u000e\u008f[\u0096\u0011\u00e6\u0097`\u00e7O\u0003\u001c\u00f6\u009eiJ\u0097\u0012\u00a6oi\u00c2\u00f2q\u00a7\u00da>\u0080~\u0094\u00ee\u00aa\u00d4\u00be\u00b3A\u0099H]\u00c8\r\u00aes%wk\u0095\u00deY\u0015\u00e8\u0013\u00c0\u00ceq\u00b3\u00d8\u00ab\u0097\u0012\u0018\u008f_\u0096\u0005\u00ad\u00d7]\u0001\u00fc\u00b4\u0015 \u00acHf\u00a1\t\u00aa\u0087\u00b5\u00b1GR\u00c4\u0002\u0091:\u00c0\u00e6K7\u001a\u00c1\u00a8\u009d,\u00e4\u0090".length();
                            var14_7 = 40;
                            var13_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_8;
                                v4 = var15_5.substring(v6, v6 + var14_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var18_3[var16_4++] = UnknownCommandExceptionUtil.calcString_359(var19_9).intern();
                            if ((var13_8 += var14_7) < var17_6) {
                                var14_7 = var15_5.charAt(var13_8);
                                ** continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var19_9 = var11_1.doFinal(v4.getBytes("ISO-8859-1"));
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
                UnknownCommandExceptionUtil.listOfString = var18_3;
                UnknownCommandExceptionUtil.listOfString_1 = new String[15];
                UnknownCommandExceptionUtil.map_1 = new HashMap<K, V>(13);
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
                var6_12 = new long[3];
                var3_13 = 0;
                var4_14 = "\u0011\u00c1&-\u00acO\u0003V\u0003t\u00a2\u00d0L\u00ac\u00da\u00c5\u00aa\u00d5\u0015{s\u009a7\u0086";
                var5_15 = "\u0011\u00c1&-\u00acO\u0003V\u0003t\u00a2\u00d0L\u00ac\u00da\u00c5\u00aa\u00d5\u0015{s\u009a7\u0086".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) ** continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            ** while (true)
        }
        UnknownCommandExceptionUtil.listOfLong = var6_12;
        UnknownCommandExceptionUtil.listOfInteger = new Integer[3];
        UnknownCommandExceptionUtil.CONST_1582 = Style.EMPTY.method_10977(ChatFormatting.RED);
        UnknownCommandExceptionUtil.listOfString[10] = "v\u0086L]\u00df<i:T\u00ce\u007f\u00b2\u00b4B5\u00a5\u00ca\u00c7\u00d82\u00e9\u0088\u009c=";
        UnknownCommandExceptionUtil.listOfString[11] = "\u00ee\u00ba\u0092\u00d1q\rK^`\u00ca\u00a7\u008e'\u00d2\u00bd\u0088";
        UnknownCommandExceptionUtil.listOfString_2[5] = "java/lang/Boolean";
        UnknownCommandExceptionUtil.listOfString_2[32] = "java/lang/Integer";
        UnknownCommandExceptionUtil.listOfString_2[39] = "java/lang/Void";
    }

    /*
     * Unable to fully structure code
     */
    public Component calcclass_2561_1(ICommandSource var1_3, String var2_8) {
        var3_9 = UnknownCommandExceptionUtil.longValue ^ 104986084726518L;
        var5_10 = SettingUtil3.getIntArray_26();
        var6_11 = this;
        try {
            return var6_11.calcclass_2561(var1_3, var2_8);
        }
        catch (UnknownCommandException var1_4) {
            2377419240701008217L ^ var3_9;
            772853205043464384L ^ var3_9;
            return Component.method_43470((String)(var1_4.getMessage() + " (Type " + var6_11.commandManager.getPrefix() + "help for a list of commands)"));
        }
        catch (ValidationException var1_5) {
            return Component.method_43470((String)var1_5.getMessage()).method_27696(UnknownCommandExceptionUtil.CONST_1582);
        }
        catch (CommandException var1_6) {
            block27: {
                block24: {
                    var9_12 = Component.method_43473().method_10852((Component)Component.method_43470((String)var1_6.getMessage()).method_27696(UnknownCommandExceptionUtil.CONST_1582));
                    v0 = var7_14 = var1_6.getContext();
                    if (var5_10 == null) {
                        if (v0 == null) {
                            return var9_12;
                        }
                        v0 = var7_14;
                    }
                    var8_16 = CommandUtils.processArguments(v0.getCommandString(), 3 >> 2);
                    v1 = this = v0.getCurrentEntry();
                    if (var5_10 != null) ** GOTO lbl34
                    if (v1 == null) {
                        v2 = var8_16.size();
                    } else {
                        v1 = this;
lbl34:
                        // 2 sources

                        v2 = v1.getBaseDepth() + this.getParsedArguments().size() + (3 >> 1);
                    }
                    var10_18 = v2;
                    3152481588025463056L ^ var3_9;
                    var9_12.method_27693("\n\nINPUT: ");
                    var0_1 = 3 & 4;
                    v3 = var0_1;
                    while (v3 <= var10_18) {
                        block26: {
                            block25: {
                                5348634852950994293L ^ var3_9;
                                var11_20 = "[missing argument]";
                                try {
                                    var11_20 = var8_16.get(var0_1);
                                    v4 = var0_1;
                                    if (var5_10 != null) break block24;
                                }
                                catch (IndexOutOfBoundsException var12_21) {
                                    v4 = var0_1;
                                }
                                if (v4 != var10_18) break block25;
                                var9_12.method_10852((Component)Component.method_43470((String)var11_20).method_27696(UnknownCommandExceptionUtil.CONST_1582)).method_27693(" ");
                                if (var5_10 == null) break block26;
                            }
                            var9_12.method_27693((String)var11_20).method_27693(" ");
                        }
                        v3 = ++var0_1;
                    }
                    v4 = var1_6.shouldPrintSyntax();
                }
                if (v4 == 0) break block27;
                3861527200401815240L ^ var3_9;
                var9_12.method_27693("\n\n");
                6091723229992679576L ^ var3_9;
                var9_12.method_27693("USAGE:    ");
                v5 = 4 ^ 5;
                var0_2 = CommandUtils.generateSyntaxList(var7_14.getCommandData(), (boolean)v5, (boolean)v5, v5);
                var11_20 = new StringJoiner("\n");
                var0_2.forEach((Consumer<String>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, add(java.lang.CharSequence ), (Ljava/lang/String;)V)((StringJoiner)var11_20));
                8554070123129996103L ^ var3_9;
                var14_23 = new ClickEvent.class_10609("rusherhack.chat:" + String.valueOf(var11_20));
                var13_24 = UnknownCommandExceptionUtil.CONST_1582;
                var12_22 = Component.method_43470((String)PlayerMessage.calcString_112(UnknownCommandExceptionUtil.plainSite_1690(32365, 5581685235078891008L ^ var3_9))).method_27696(var13_24.method_10958((ClickEvent)var14_23));
                v6 = var0_2.size();
                2952677524065361149L ^ var3_9;
                v7 = 12;
                if (var5_10 == null) {
                    if (v6 > v7) {
                        v6 = 5 >> 2;
                    } else {
                        v6 = 0;
                        v7 = 1;
                    }
                }
                var7_15 = v6;
                v8 = var8_17 = 3 >> 2;
                while (true) {
                    block30: {
                        block29: {
                            block28: {
                                8328474822008690839L ^ var3_9;
                                if (v8 >= Math.min(var0_2.size(), 12)) break;
                                var10_19 = var0_2.get(var8_17);
                                v9 = var8_17;
                                if (var5_10 == null) {
                                    if (v9 != 0) {
                                        7018159969872669261L ^ var3_9;
                                        var9_12.method_27693("\n\t\tOR:    ");
                                    }
                                    v9 = var7_15;
                                }
                                if (var5_10 != null) break block28;
                                if (v9 == 0) break block29;
                                v9 = var8_17;
                            }
                            3229725503970727916L ^ var3_9;
                            if (v9 != 11) break block29;
                            var9_12.method_10852((Component)var12_22);
                            if (var5_10 == null) break block30;
                        }
                        var9_12.method_27693(var10_19);
                    }
                    v8 = ++var8_17;
                }
            }
            return var9_12;
        }
        catch (Throwable var1_7) {
            4266263901988725805L ^ var3_9;
            v10 = new Object[2];
            v10[2 & 5] = var2_8;
            v10[5 >> 2] = var1_7.getMessage();
            var9_13 = String.format("An error occurred while executing \"%s\" command: %s. Check console for more information.", v10);
            8457376436092835261L ^ var3_9;
            v11 = new Object[2];
            v11[3 & 4] = var2_8;
            v11[2 ^ 3] = var1_7;
            var6_11.commandManager.getLogger().error("Error whilst executing {0}", v11);
            return Component.method_43470((String)var9_13).method_27696(UnknownCommandExceptionUtil.CONST_1582);
        }
    }

    public UnknownCommandExceptionUtil(CommandManager object) {
        UnknownCommandExceptionUtil unknownCommandExceptionUtil = object2;
        Object object2 = object;
        object = unknownCommandExceptionUtil;
        object();
        ((UnknownCommandExceptionUtil)object).commandManager = object2;
    }

    private static Exception calcException_4(Exception exception) {
        return exception;
    }

    private static String calcString_359(byte[] byArray) {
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

    private static String calcString_360(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3C17;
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
            UnknownCommandExceptionUtil.listOfString_1[n2] = UnknownCommandExceptionUtil.calcString_359(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_555(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = UnknownCommandExceptionUtil.calcString_360(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_617(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_555(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3E42;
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
            UnknownCommandExceptionUtil.listOfInteger[n2] = n3;
        }
        return listOfInteger[n2];
    }

    private static int calcInt_556(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = UnknownCommandExceptionUtil.calcInt_555(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite calcCallSite_618(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_557(long l, long l2) {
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
            case 0 -> 31;
            case 1 -> 8;
            case 2 -> 28;
            case 3 -> 4;
            case 4 -> 53;
            case 5 -> 12;
            case 6 -> 7;
            case 7 -> 9;
            case 8 -> 17;
            case 9 -> 62;
            case 10 -> 48;
            case 11 -> 3;
            case 12 -> 42;
            case 13 -> 60;
            case 14 -> 59;
            case 15 -> 57;
            case 16 -> 35;
            case 17 -> 52;
            case 18 -> 47;
            case 19 -> 39;
            case 20 -> 55;
            case 21 -> 20;
            case 22 -> 0;
            case 23 -> 45;
            case 24 -> 54;
            case 25 -> 51;
            case 26 -> 36;
            case 27 -> 29;
            case 28 -> 46;
            case 29 -> 32;
            case 30 -> 61;
            case 31 -> 30;
            case 32 -> 14;
            case 33 -> 38;
            case 34 -> 40;
            case 35 -> 25;
            case 36 -> 49;
            case 37 -> 16;
            case 38 -> 44;
            case 39 -> 63;
            case 40 -> 11;
            case 41 -> 5;
            case 42 -> 6;
            case 43 -> 23;
            case 44 -> 22;
            case 45 -> 56;
            case 46 -> 1;
            case 47 -> 26;
            case 48 -> 15;
            case 49 -> 18;
            case 50 -> 37;
            case 51 -> 24;
            case 52 -> 41;
            case 53 -> 33;
            case 54 -> 21;
            case 55 -> 10;
            case 56 -> 19;
            case 57 -> 58;
            case 58 -> 34;
            case 59 -> 50;
            case 60 -> 43;
            case 61 -> 27;
            case 62 -> 2;
            default -> 13;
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
        UnknownCommandExceptionUtil.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_489() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "wq\u0010ms3wq\u00071\u007f<m:\u0007/\u007f)jKVv&i";
        objectArray[1] = "I$E>U\u0013I$RbY\u001cSoR|Y\tT\u001e\u0000\"\f";
        objectArray[2] = "&Htwn*8@n8\u00030 Egu46#G";
        objectArray[3] = "y\u00146\u0017\u0005:\f4=\u0018\u0014um:6\u0013\u0010/\u0019";
        objectArray[4] = "\u0019\u001ff\u0006\fs\u0005\u0005dZ\u0016g\u0015\u0006/K\u0011t\u0013CbG\u0013k\u0017\u0003e\u0006\u000et\u0019\u000ed[\ro\u0018\n/k\u0011k\u001b\foL.t\u0019\u000ed[\ro\u0018\nRA\u0010m";
        objectArray[5] = Boolean.TYPE;
        UnknownCommandExceptionUtil.listOfString_2[5] = "java/lang/Boolean";
        objectArray[6] = " \u007fYm$\n<e[1>\u001e,f\u0010 9\r*#],;\u0012.cZm&\r n[0%\u0016!j\u0010\u00009\u0012\"lP'\u0006\r n[0%\u0016!jm*8\u0014k]L,5\u001a<~['\u0015\u0010\"`_-2";
        objectArray[7] = "-k_\u0001xr1q]]bf!r\u0016Lfn'wL\u0001cj2u\u0016\u0142";
        objectArray[8] = "eP\tg<{yJ\u000b;&oiI@*!|o\f\r&#ckL\ng\ragO\u000f'*CkL\u000f.+|";
        objectArray[9] = "\u0007D3$=&\fK\"kP&\fV6";
        objectArray[10] = ".yElFS0q_#%G4";
        objectArray[11] = "bmo /~ib~oDjkii5h}f";
        objectArray[12] = "~\u0010u\u00038Tb\nw_\"@r\t<N&Ht\ff\u0003#La\u000e<\u04d5";
        objectArray[13] = "iF";
        objectArray[14] = "B7dYEc^-f\u0005_wN.-\u0014[\u007fH+wYVfDkv\u0003^z^kl\u0015]sN1pYgzL<f\u0005~x]0w";
        objectArray[15] = "tg(\u001d/T\u007fh9RRLlo0\u001b";
        objectArray[16] = "1%5\u0001v :*$N*)=(&\u0003,b\u0016!7\b7(";
        objectArray[17] = "?~nk\u0007:4q\u007f$f4?z{~";
        objectArray[18] = "qw3KB\u001d\u0004W8DSReY3OW\b\u0011";
        objectArray[19] = "VQP\u0019\u001a\fJKRE\u0000\u0018ZH\u0019T\u0004\u0010\\MC\u0019\t\tP\rBC\u0001\u0015J\rXU\u0002\u001cZWD\u00198\u0015XZRE%\u001cJPVP\r";
        objectArray[20] = "M\u0010}J\u0005PQ\n\u007f\u0016\u001fDA\t4\u0007\u0018WGLy\u000b\u001aHC\f~J4JO\u000f{\n\u0013aC\u0016{";
        objectArray[21] = "\u0014x2[O}\bb0\u0007Ui\u0018a{\u0016Rz\u001e$6\u001aPe\u001ad1[tK\u0014g8\u0014Sl(e \u0007^m";
        objectArray[22] = ">\u0017\u001awfF>\u0017\r+jI$\\\r5j\\#-\\l=\u001e";
        objectArray[23] = "_v\u0006\u0005tC_v\u0011YxLE=\u0011GxYBLG\u0019,\u001a";
        objectArray[24] = "2\u000bbq\u000fh.\u0011`-\u0015|>\u0012+<\u0012o8Wf0\u0010p<\u0017aq>r0\u0014d1\u0019Y<\rd{0x)\u0011j;9|)\u0018";
        objectArray[25] = "_\r\f|R\u001bT\u0002\u001d3.\u0012S\u0000\u001f~\b\u001eC\t5m\u0019\u0005T\u0018\u0013r\u00122M\u000f\u001fm\b\u001eZ\u0002";
        objectArray[26] = "Uq\ft#=^~\u001d;Y9M\u007f\rto=Z";
        objectArray[27] = "hYC\u0017h5tCAKr!d@\nZu2b\u0005GVw-fE@\u0017j2hHAJi)iL\nzu-jJJ]J2hHAJi/u";
        objectArray[28] = "\"?99\u001fa>%;e\u0005u.&pt\u0002f(c=x\u0000y,#:9,v>9,v\u000e`\u000e\"3z\fz)";
        objectArray[29] = "P\u001ex<e|L\u0004z`\u007fh\\\u00071qx{ZB|}zd^\u0002{<rq\\\tof~fQ\u001f1GybQ\u0003h|TfR\u0001~|sLG\u000fzbc`P\u0002";
        objectArray[30] = "\u0012Ip\b/K\fAjGN\\\u0012Me\u001dr";
        objectArray[31] = "\u001a+V\u0019\u0015\u0013\u00061TE\u000f\u0007\u00162\u001fT\b\u0014\u0010wRX\n\u000b\u00147U\u0019\u0017\u0014\u001a:TD\u0014\u000f\u001b>\u001ft\b\u000b\u00188_S7\u0014\u001a:TD\u0014\u000f\u001b>b^\t\rQ\u0014TC\u000f\t\u0011\tCX\u0004\u0003\u0006*^E";
        objectArray[32] = Integer.TYPE;
        UnknownCommandExceptionUtil.listOfString_2[32] = "java/lang/Integer";
        objectArray[33] = "|V+<\u007f\u001e|V<`s\u0011f\u001d<~s\u0004alm''O";
        objectArray[34] = "@'@PB@^/Z\u001f \\Y2";
        objectArray[35] = "\u0007l\u0013H}l\u001bv\u0011\u0014gx\u000buZ\u0005`k\r0\u0017\tbt\tp\u0010HLv\u0005s\u0015\bkL\u001cw\u0018\u0015";
        objectArray[36] = ";\u0010\u0011VS1'\n\u0013\nI%7\tX\u001bN61L\u0015\u0017L)5\f\u0012VD<7\u0007\u0006\fH+:\u0011X;N)9\u0003\u0018\u001cd<7\u0007\u0006\fH+:";
        objectArray[37] = "3 LS0\u00168/]\u001cS\u001b-)";
        objectArray[38] = "\u001b-7w~\u001d\u0005%-86\u001d\u001f/5\u007f?\u0006_\u000f.x#\u001d\u001c)3";
        objectArray[39] = Void.TYPE;
        UnknownCommandExceptionUtil.listOfString_2[39] = "java/lang/Void";
        objectArray[40] = "+\u0016\u0000zrI5\u001e\u001a5\u0010U/\u001c\u0013\u007f\u0014]2\u001f;z,";
        objectArray[41] = "<\u0014o\u0006Z\f \u000emZ@\u00180\r&KG\u000b6HdGO\u001e:\bo\u0006a5<\u0001oMZ";
        objectArray[42] = "nMj\u000f\u0006:rWhS\u001c.bT#B\u001b=d\u0011aN\u0013(hQj\u000f=\u0003nX";
        objectArray[43] = "\"8WL;\bW\u0018\\C*G6\u0016WH.\u001dB";
        objectArray[44] = "-\u0002Gk1;1\u0018E7+/!\u001b\u000e&,<'^C*.##\u001eDk&6!\u0015P1*!,\u0003\u000e\u0013\"\"+\u0014A1*!,5X&&>6\u0019O+";
        objectArray[45] = "6\u0019#\u0001_nC9(\u000eN!\"7#\u0005J{V";
        objectArray[46] = " \u007f:I\bD!*gSeZ.iFE\u001eN*zn(\u000f\r/~gG\nH/+\u0003";
        objectArray[47] = "1\u0010@Mv\r?T\u001a@M\u0014t&\u0003P,\u001ai\u0006\u0012O ;u\b\u001d+s\n7\tCS}Nm\u0004x\u0017w\r>\bGN3\u001a7o";
        objectArray[48] = "h\u000f.A\b}}StZryj\u0010sF\u001eK=S-\u0010I\u001cmT\u007fJ\u0016sh\u0011\u007f\u001frsdQs[\u0013f8\u000bh!";
        objectArray[49] = "\u0016B\u0001,\u0012=_\t\u00078i|'Z_9\u00024H_\u001a9WPM\b\u000b>\r?HM\u000bki";
        objectArray[50] = "\u0017\u001fi\u0003N!U\u0018srV1TA~\u001ede\u0010\u0010$B3:BL)\u0003S7T\\{r\fbXPd\u000fNeB!";
        objectArray[51] = "xkF^\u001bp#iG\u0003#otlXYN\u000ey}CH@0v\"Q]#pn`EWHr((\u0002:Han`\\\u0004G>|u?";
        objectArray[52] = "u\u001d}\u0014:\u0011,\u0011\"\u001fYWr\u001ewf<\u001c,\u0012sY Lk\u001d\u001a";
        objectArray[53] = "\u000eA\u001eTQ\u0015X\u0019Y\u0000(YbB\u0019\u0005C\u0011\rG\\\u0005\u0016u\b\u0010M\u0002L\u001a\rUMW(";
        objectArray[54] = "`w\u00191i\\k ^}\u0002_6fmfgU2|JMkL2\u001aK;<\rcwZ:xM[";
        objectArray[55] = "RB\u001bt g\u0005P\u001aj\u0011xVXEjxzR<I</;\u0007QX=k{?\u0000\u001e~ a\u0000YZi)\u0006";
        objectArray[56] = "l,\u0011DbL |[R\u0003\u046cQs\u001eZr],1\u0019@";
        objectArray[57] = "\u000b\fK3\n\u001f\u001d\u000f\\+4\u001e\u0013SP,X=\tUK4o\u0014\u0015HD84YIL\u001c/\u000b\u0000\r[\u0015H";
        objectArray[58] = "c\u000bI\\6\u0016\"\u0002I\u001aS\u00063\u0005l^>\u0007?\t4Nk\u00055\u001d[K.\u0005`y";
        objectArray[59] = "n\u000b\u0003l#'hPIoI>v\\;pydiS\u0004l)#f:^%v%~\u0005Bu1*\u0017_\u000b*72(C[m8[";
        objectArray[60] = "l\u001fQ\n*4z\u001cF\u0012\u0014!y[r\u001co5}HZq~vxLS\u001e{3x\u00197";
        objectArray[61] = "D\u0014vhGE\u001d\u0018)c$\u0016E\u001f\\sO\u0018\"\u001cl|_EX\u0006|&IxX\u000bi\"G\u0006O\u0003}&$";
        objectArray[62] = "\u0019\u0000?&K_\u0003]6~*\u000f\u0011D\f*P\u001b\u0011T\u001d9E\u001d\u0019U2?Q`\u0006H:|X\u0001\u0002\u0001(/*";
        objectArray[63] = "-_lzN\u001aw\u0006<$5[{\u000b|)N%(Wg'QKy\nf;5";
        objectArray[64] = "%\r<eP+c\u0004+8k=p\u001a\"7\u0007\fc\u000f$?\u0006#e\u001bYe[('\u001bf?\u0002xy`";
        objectArray[65] = "-ffEc28:<^\u00196/y;Bu\u0004{=k\u0018#S,kcHg3=f'N\u0019<!8;_x)}b %";
        objectArray[66] = "66WIX8o:\bB;j=;0^\u000b:..\u000fB[}!G[TGw3yT\u000bUbP";
        objectArray[67] = "C5\u0005~Q`C\"\u0000fhiI#\u0015m\u0001zI\u001e\tq\u0014oT\u0001\u0019l\u0014\u0006I\u007fF*PkX~\u0002jh:\u001e=IpWcZ*@\u0017T<\\t\u001f(\rxK}xrX9Z,Gn\b~UE\u001ef\u000ftGxGjP\u007f$";
        objectArray[68] = "=1@q.18t@$J?,DIb6/W5\u0016b{9hlRur^";
        objectArray[69] = ":RO]s])\u001b\\\u0001C_!M^\n8\\\u0010MP\u0002*A7*\b\u0015>_>UI\u001c>\u0019[@\r\u000b(C4EH\u000b}'`G\nW(Kk\u0010M\u001bC";
        objectArray[70] = "fW/\rz\u0002c\u0012/X\u001e\u0003k\u0015&\u000fbmfW/\rz\u0002c\u0012/X\u001e\u0013p\u001d9\u000bu\u00116U~ftU`\u0004'\tq\u0010`QC";
        objectArray[71] = "tt\u0005$a'6s\u001fUr;&.\u0019\u0002&fptMU#d;;\b(ac!";
        objectArray[72] = "~I3=\n68@$`13%A3kW4\u000eM*k15x\u001ak:\\$y^+\u0002";
        objectArray[73] = "F\b\u001bo>\"^D\u001a$_tJDc8$`NWKU5#KSB:0fK\u0006&";
        objectArray[74] = "y#WOA\u0006;$M>Y\u0016:}@RkB~,\u0018\u0001<B,oU\u0003P\u001e>w]>\u0003E6lZCAB,\u001d";
        objectArray[75] = "s_la]7v\u001al49&p\u0003}g~6\u0019\fovK;'\u00030d^Xs_la]7v\u001al49";
        objectArray[76] = "\u00160}R\u001e\u0019\u001dg:\u001eu\u001bL;#\u0019\u0015u\u0011g:S\u0012JH#-ZuI@8}Y\u001b\u000fI/ b";
        objectArray[77] = "@PxDzt\f\u00002R\u001b\u0433}\r;Wc}\u0002L2W%";
        objectArray[78] = "=i\u0013z\u0002jce\bx`-3n\u0012|\u001a:\u0018p\t[\u001d3:\u0017\u0004r\u001c%=)\u000b-\u000e0^|\u0000a\u00124`s_s\u0007W";
        objectArray[79] = "m\u000eFl\u001a\u0007!^\fz{\u010dP\u0003\t=\tZ1T\u001b<\u0017k:V\u001bi\u001f\u0004?\u0013\u001b<{\u0005>V\u001a|\u001b\u00143\u0012\u001c\u0002";
        objectArray[80] = "$d)E \u0004>9 \u001dAT, \bI:V\r1:\\!;$l}^(\u00048<:QA";
        objectArray[81] = "%3\u001e\u001ch\u0018icT\n\t\u023d\u0018>QM{EyiCLetrkC\u0019m\u001bw.CL\t\u001avkB\fi\u000b{/Dr";
        objectArray[82] = "\t[\u0003'Y$E\u000bI18!4\u0004H&\u0007%TI_$YH\u000bA]vU(FV_(8";
        objectArray[83] = "/=|UBk/*yM{u2*jQ\u0000v\u00017nA\u001e`.1z<\u00115$&eS\u0014p$s\u0001\u0000Auy*>Y\u0005bpMgM\u001c\u007f+p>ACtH";
        objectArray[84] = "Mz\\\u0003eQX&\u0006\u0018\u001fUOe\u0001\u0004sg\u0018&_R!0\u001d'\u0011\u0012bM_ \u000bcpS\u001fy\u001b\u0002e\u000fEba";
        objectArray[85] = "8($L:))%`JD,;:|F(\u001ej} \u001e|I<~pJ &9;p\u001fD&5{|[%3i!g!";
        objectArray[86] = "H>-@H\\\u0013<,\u001dpMO;\u000eI\f_X!\bU\bO\"y+\u001c\u0016\u0019ZwoF\u001b\"";
        objectArray[87] = "\u0006m%A?\u0002\u0010n2Y\u0001\u0017\u0013)\b]g\u0004\u0013%?::\u0015Ae(V1B\u0006)C";
        objectArray[88] = "G\u0019=r'\n\u0006\u0010=4B\u001a\u0017\u0017\u0004m-\u001a\u0017\u0011@vz\r\u001dU|3<\r@k";
        objectArray[89] = "J\u0015/},+\u001bH.aH9\u0017d3d!4pS5l2(\u001bQs$uE";
        objectArray[90] = ">c[X#\n=5\u0003TS\u00158p\\AS\u0012zfP_<\u0017?f\u0005;-\u00040pVP/Bx7;A=\u0000ziEV5\u0014~\n";
        objectArray[91] = "\u0001/n\u007fjP\nx)3\u0001SW>\u001a2{FW$-\u0002g@@3Q*9W_#n0d^\u0007B";
        objectArray[92] = "\\9\u0017\tbs\u0000+\u000f\u0001_q\u0004>\u0001\u0017\b&]m\\{fu\u0017!X\u0017:g\u000f)";
        objectArray[93] = "\u0013%-^JaZprNv\u015f#q!H\u000fjO*7K\u0015\f";
        objectArray[94] = "c\u001dpo:)gTb<H3x\u001fsP-x&\u0013wo1(a\u001c\u001e";
        objectArray[95] = "'u$R-V,\"c\u001eFUqdP\u0005#_u~w9:@}~tb,\u0002ps\u007f\r)Gp&\u001b";
        objectArray[96] = "P\u0004iU&cU\u0017hVMeR\u00029U!\u0000U\u0007 Vu~\u000e\u0005!\u000bM";
        objectArray[97] = "C<\u0006sEqX;\u0018 | S!;t\u00074W2\u0013\u0019\u0016wR6\u001av\u00132Rc~";
        objectArray[98] = "\u0014*UcgQ\b>\t}\u001cY\u0019=xuaM\u0019AR,!\f\u0015xJ` Gt";
        objectArray[99] = "B\u001d;2`SS\u001c\u007frXQB[Nh=[FAi\u000f:OT]f~$PED\u0005";
        objectArray[100] = "L4AVjd]9\u0005P\u0014aO&\u0019\\xS\u001eaE\u0004/\u0004M9D[neXe\u001e@\u0014";
        objectArray[101] = "7_cpcKqVt-X@fNf(4ibNoO7_;Um,2L:V\u0006";
        Object[] objectArray2 = objectArray;
        objectArray[102] = "\u0004AG0'mEHGvB}TOq/'wPUV\u00108uR^A3%h9RB2x\"CA\u000b!$\u0012";
    }

    private static Class calcClass_430(long l, long l2) {
        Class<?> clazz = null;
        int n = UnknownCommandExceptionUtil.calcInt_557(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            UnknownCommandExceptionUtil.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1290(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1291(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1292(long l, long l2) {
        int n = UnknownCommandExceptionUtil.calcInt_557(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = UnknownCommandExceptionUtil.calcClass_430(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = UnknownCommandExceptionUtil.calcClass_430(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = UnknownCommandExceptionUtil.calcField_1290(clazz3, string2, clazz2)) != null) {
                    UnknownCommandExceptionUtil.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = UnknownCommandExceptionUtil.calcField_1291(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        UnknownCommandExceptionUtil.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = UnknownCommandExceptionUtil.calcClass_430(1266207207072756L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1290(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1291(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1292(long l, long l2) {
        int n = UnknownCommandExceptionUtil.calcInt_557(l, l2);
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
                clazz3 = UnknownCommandExceptionUtil.calcClass_430(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = UnknownCommandExceptionUtil.calcClass_430(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = UnknownCommandExceptionUtil.calcMethod_1290(clazz, string, clazz2, n2, classArray2)) != null) {
                        UnknownCommandExceptionUtil.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = UnknownCommandExceptionUtil.calcClass_430(1266207207072756L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = UnknownCommandExceptionUtil.calcMethod_1291(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        UnknownCommandExceptionUtil.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = UnknownCommandExceptionUtil.calcClass_430(1266207207072756L, 0L);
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

    private static MethodHandle calcMethodHandle_430(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'c' || c == '\u00a3' || c == '\u00f6' || c == 'e') {
                field = UnknownCommandExceptionUtil.calcField_1292(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'c' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00a3' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00f6' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = UnknownCommandExceptionUtil.calcMethod_1292(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_556(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = UnknownCommandExceptionUtil.calcMethodHandle_430(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_619(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1690(int n, long l) {
        CallSite callSite = siteCS_1690;
        if (callSite == null) {
            callSite = siteCS_1690 = UnknownCommandExceptionUtil.calcCallSite_617(MethodHandles.lookup(), "u", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(UnknownCommandExceptionUtil.class, "calcObject_555", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(UnknownCommandExceptionUtil.class, "calcInt_556", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(UnknownCommandExceptionUtil.class, "calcObject_556", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

