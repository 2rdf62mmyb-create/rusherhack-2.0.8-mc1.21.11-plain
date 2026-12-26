/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.command.dispatch;

import java.lang.invoke.CallSite;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class StringCommandDispatcher
implements ICommandDispatcher<String> {
    public final CommandManager commandManager;
    private static String string;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;

    /*
     * Unable to fully structure code
     */
    @Override
    public String dispatch(ICommandSource var1_1, String var2_3) {
        block10: {
            var3_4 = StringCommandDispatcher.longValue ^ 114700828945121L;
            var5_5 = StringCommandDispatcher.getString();
            v0 = this;
            this = var2_3;
            var2_3 = v0;
            if (this.isEmpty()) {
                1328176305366266823L ^ var3_4;
                throw new UnknownCommandException("Empty command");
            }
            var6_6 = var2_3.commandManager.getCommandProcessor().processCommand(var2_3.commandManager, (String)this);
            if (!var1_1.validate(var6_6.getCommandData())) {
                3540789627737459658L ^ var3_4;
                throw new ValidationException("You do not have permission to execute this command");
            }
            v1 = var1_1 = var6_6.finish((boolean)(3 ^ 3));
            if (var5_5 == null) {
                if (v1 == null) {
                    5699089923548775728L ^ var3_4;
                    throw new UnknownCommandException("Unknown command: " + (String)this);
                }
                v1 = var1_1;
            }
            var1_1 = v1.commandData();
            this = v1.methodData().method();
            var6_6 = v1.parsedArguments();
            v2 = this.getReturnType();
            if (var5_5 != null) ** GOTO lbl35
            if (!v2.isAssignableFrom(String.class)) ** GOTO lbl34
            try {
                return (String)this.invoke((Object)var1_1.getCommand(), var6_6.values().toArray());
lbl34:
                // 1 sources

                v2 = this.invoke((Object)var1_1.getCommand(), var6_6.values().toArray());
lbl35:
                // 2 sources

                v3 = null;
                if (var5_5 == null) break block10;
            }
            catch (IllegalAccessException | InvocationTargetException var1_2) {
                block12: {
                    block11: {
                        v4 = this = var1_2.getCause();
                        if (var5_5 != null) break block11;
                        if (!(v4 instanceof CommandException)) break block12;
                        v4 = this;
                    }
                    throw (CommandException)v4;
                }
                1799482428637237449L ^ var3_4;
                throw new DispatchException("Failed to dispatch command", var1_2);
            }
            Setting.setBool_49(Setting.isEnabled_2550() == false);
        }
        return v3;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public String execute(ICommandSource var1_3, String var2_8) {
        var3_9 = StringCommandDispatcher.longValue ^ 70383601338262L;
        var5_10 = StringCommandDispatcher.getString();
        var9_11 = this;
        try {
            return var9_11.dispatch(var1_3, var2_8);
        }
        catch (UnknownCommandException var1_4) {
            3864618382988953969L ^ var3_9;
            5462196842457216198L ^ var3_9;
            return var1_4.getMessage() + " (Type " + var9_11.commandManager.getPrefix() + "help for a list of commands)";
        }
        catch (ValidationException var1_5) {
            return var1_5.getMessage();
        }
        catch (CommandException var1_6) {
            block21: {
                var6_12 = new StringBuilder(var1_6.getMessage());
                v0 = var7_14 = var1_6.getContext();
                if (var5_10 == null) {
                    if (v0 == null) {
                        return var6_12.toString();
                    }
                    v0 = var7_14;
                }
                var8_15 = CommandUtils.processArguments(v0.getCommandString(), (boolean)(2 & 5));
                v1 = this = v0.getCurrentEntry();
                if (var5_10 != null) ** GOTO lbl34
                if (v1 == null) {
                    v2 = var8_15.size();
                } else {
                    v1 = this;
lbl34:
                    // 2 sources

                    v2 = v1.getBaseDepth() + this.getParsedArguments().size() + (3 & 5);
                }
                var10_16 = v2;
                1204713884335059152L ^ var3_9;
                var6_12.append("\n\nINPUT: ");
                var0_1 = 3 & 4;
                v3 = var0_1;
                while (v3 <= var10_16) {
                    block23: {
                        block22: {
                            6658364021573791670L ^ var3_9;
                            var11_17 = "[missing argument]";
                            try {
                                var11_17 = var8_15.get(var0_1);
                                v4 = var0_1;
                                if (var5_10 != null) break block21;
                            }
                            catch (IndexOutOfBoundsException var12_19) {
                                v4 = var0_1;
                            }
                            if (v4 != var10_16) break block22;
                            1997493964075175836L ^ var3_9;
                            2885716903469990663L ^ var3_9;
                            var6_12.append(" >>> ").append(var11_17).append(" <<< ");
                            if (var5_10 == null) break block23;
                        }
                        var6_12.append(var11_17).append(" ");
                    }
                    v3 = ++var0_1;
                }
                v4 = var1_6.shouldPrintSyntax();
            }
            if (v4 != 0) {
                2022292727250694865L ^ var3_9;
                var6_12.append("\n\n");
                3431853154348193319L ^ var3_9;
                var6_12.append("USAGE:    ");
                v5 = 3 & 5;
                var0_2 = CommandUtils.generateSyntaxList(var7_14.getCommandData(), v5, v5);
                var11_18 = 3 >> 2;
                v6 = var11_18;
                while (v6 < var0_2.size()) {
                    v7 = var0_2.get(var11_18);
                    if (var5_10 == null) {
                        var12_20 = v7;
                        v6 = var11_18;
                        if (var5_10 != null) continue;
                        if (v6 != 0) {
                            3758405631792414688L ^ var3_9;
                            var6_12.append("\n\t\tOR:    ");
                        }
                        var6_12.append(var12_20);
                        v6 = ++var11_18;
                        continue;
                    }
                    break;
                }
            } else {
                v7 = var6_12.toString();
            }
            return v7;
        }
        catch (Throwable var1_7) {
            5543275378782277839L ^ var3_9;
            v8 = new Object[2];
            v8[3 >> 2] = var2_8;
            v8[3 >> 1] = var1_7.getMessage();
            var6_13 = String.format("An error occurred while executing \"%s\" command: %s. Check console for more information.", v8);
            4520417718970110786L ^ var3_9;
            v9 = new Object[2];
            v9[3 & 4] = var2_8;
            v9[3 & 5] = var1_7;
            var9_11.commandManager.getLogger().error("Error whilst executing {0}", v9);
            return var6_13;
        }
    }

    public StringCommandDispatcher(CommandManager object) {
        block0: {
            long l = longValue ^ 0x33E1E9046EB6L;
            StringCommandDispatcher stringCommandDispatcher = object2;
            Object object2 = object;
            object = stringCommandDispatcher;
            object();
            ((StringCommandDispatcher)object).commandManager = object2;
            String string = StringCommandDispatcher.getString();
            if (!Setting.isEnabled_2549()) break block0;
            StringCommandDispatcher.setString("tTGq5b");
        }
    }

    public static void setString(String string) {
        StringCommandDispatcher.string = string;
    }

    public static String getString() {
        return string;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                StringCommandDispatcher.longValue = VectorUtil.calcUtil3_2(-8007465273670619326L, 1473922062784261185L, MethodHandles.lookup().lookupClass()).calcLong_10(204220870412964L);
                var9 = StringCommandDispatcher.longValue ^ 111160728304099L;
                StringCommandDispatcher.listOfObject = new Object[86];
                StringCommandDispatcher.listOfString_2 = new String[86];
                StringCommandDispatcher.doVoid_1160();
                StringCommandDispatcher.map = new HashMap<K, V>(13);
                StringCommandDispatcher.setString(null);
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
                var7_3 = new String[15];
                var5_4 = 0;
                var4_5 = "i\u00d4]\u00d1\u0093\u00c0\u00cb\u00c4\u00da\u00ee\u008fL\u00e3eIh'\u00b9\u00e2o\u00a7\u00a9\u00e9\u0097\u0010^\u00b9\u0095\u00a6H\u0006\u00f58\u0012l\u0085g\u00e5\u00f0UK\u00f1\u00b2\u001b\u0090\r\u00e0\u00ef *\u00ce\u00e8H\u0015\u00d0%\u00ea\u0097r\u00f5\u00f1\u00d3\u00c5\u00ca\u00a2\u0013\u00a5BZ\u0094\u00f5\u0098B\u00c3Td\u00f3\u009c\u0017\u00a77\u0018\u008eihG\u00c7\u00fe_\u00e8\u00be\"\u00dcV\u0081\u0090:A\u0019\u00e86\u00a4\u00cf&\u00ce\u00bf\u0010X\u00a6\u001b\u00fb\u00ee\rN\u0097\u00fa\u00ba\u001f:\u00c6\u0090\u0012Z\u0090\u00ae\b\u00d5\u00dbR\u0010T\u0086\u0015\u000b\u00b2\u00e4\u00ba\u00c1p\u00f0s\u00900\u00daZNV\u008f\u00bb\u00c2\u0089A\u0013t\u0091O\u00a9\u00d71a\u00ac*\u009a\u0011f\u00d8\u0014/\u0092\u009a\u008e\u009d\u0094)\u0016oE\u00cfNW\u0010\u00b7\u00bf\u00b1}xd#i\u0085\u00a5\u0083 I\u00b7v\u00ed\u009c\u00eaZNe\u00e5`\u00e4D\u007f\u00a5jA)6\\q\u00ce?\u00f2\u00bf\u00d2\u00db\u00ce\u0081\n\u001e{\u00fe\u00c0\u00f3\u00a6\u00e2\u0093\u008a\u00ad\u00bb\u000e\u00d4\u0091\u00ae\u00bfyU\u00bd\u0010W\u000b\u00fd\u00fe\u000f,\u0098\u00bf\u00e3\u00a1l\u00b5\u00a7\u00be\u00a6b\u00f4\rK\u008f\u009c\u00ea.\u00a1\u0095\u0010/\u000f\u00fec?\u0004hO\u00c6MQ\u00a2\u00ceC\u00a3\u00b5\u0018\n\u0097=\u0083\u00a7\u0001E9F\u00f3\u00f06\fEu\u00c6\u00dfzTK\u0095\u00fd\u009c\u00c6(Yue5\u0004\u00f3|L\u0004\u0003\u0007QW\u00c4\u00a4\u00e6\u0088\u009e1X\u0092\u00bc\u00eb\u00d6}/\u00bb\u00be\u0089\u00b9;\u000f\u00f3\u00ee\u00f9Q\u00b9\u0003s\u0081\u0010\u009f \u00a3b&\b@\u00a8\u00cav\u00a5\u00d1\u009b\u00c2z\u00e9h9\n4\u00b8\u0087\n\u009d\u0084g\bR*\u00bd\u00a3C\u00fd4\u00f6\u00cea\u00e3\u0089}|\u00c8W\u00af5\u009a\u00aa\u00dc)\u00a1?{XK\u0017\u00e2A\u00f8<Gf(\u0001\u00f5\u00dc]\u00a6\u001c`\u00a2*\u00c4\u0093\u007f\u0084?\u00ea\u0096}!.\u00fa&\u00c5,\u009e\u0001\u0014\u00e9\u0088Yr\u00e6M\u00dd\u000b\u00b5\u000b\u00d6\u00e3(\u00c8\u00f0\u00cf\u00b6\u00a6\"\u00d0\u0098\u00f9@\u00ba&\u00d4L\u009c<\u001a1\u0091H8h('G.\u0006\u00b0\u00a36\u0004@\u00d8D>\u0006|z]\u00be\u007f*\u00b0\u0017t\u00fd\u0081\u0089\u00d0\u00d0,]\u00d0\u008a\u00bf\u00f4N\u00bd\f\u0004Y\u00a0s\u00f95\u00eb\u00db\u00bd\u000ek!\u00a9}Bf\u00dbn(\u00a4\u00a6rP\u00cfU\u00c5\u00fdku/f\"\u0012\u00cb\u00d2=yV\u00cfY#\u0015&\u0006\u0096\u00e63\tu\u00cd\u00c5\u00dc,\u00cb\u00a7b\u0093\u0014\u00850\u00f0\u00c9\u00e1\u0085\u00b2\u00e9Z\u00a7\u0098\u00d0\u00e7\u00e4\u001a\u00af\u008a$~\u0013\u00db\u00b4\u00ecO\u00d2\nf\u00bd\u0081\u008bd\u001c\u00d8\u00bc\u0012\u001e\u00b3\u008a\\\u0013\u00fc\u0093\u00a4\u00a8\u00bai\u001ao\u0016\u001c";
                var6_6 = "i\u00d4]\u00d1\u0093\u00c0\u00cb\u00c4\u00da\u00ee\u008fL\u00e3eIh'\u00b9\u00e2o\u00a7\u00a9\u00e9\u0097\u0010^\u00b9\u0095\u00a6H\u0006\u00f58\u0012l\u0085g\u00e5\u00f0UK\u00f1\u00b2\u001b\u0090\r\u00e0\u00ef *\u00ce\u00e8H\u0015\u00d0%\u00ea\u0097r\u00f5\u00f1\u00d3\u00c5\u00ca\u00a2\u0013\u00a5BZ\u0094\u00f5\u0098B\u00c3Td\u00f3\u009c\u0017\u00a77\u0018\u008eihG\u00c7\u00fe_\u00e8\u00be\"\u00dcV\u0081\u0090:A\u0019\u00e86\u00a4\u00cf&\u00ce\u00bf\u0010X\u00a6\u001b\u00fb\u00ee\rN\u0097\u00fa\u00ba\u001f:\u00c6\u0090\u0012Z\u0090\u00ae\b\u00d5\u00dbR\u0010T\u0086\u0015\u000b\u00b2\u00e4\u00ba\u00c1p\u00f0s\u00900\u00daZNV\u008f\u00bb\u00c2\u0089A\u0013t\u0091O\u00a9\u00d71a\u00ac*\u009a\u0011f\u00d8\u0014/\u0092\u009a\u008e\u009d\u0094)\u0016oE\u00cfNW\u0010\u00b7\u00bf\u00b1}xd#i\u0085\u00a5\u0083 I\u00b7v\u00ed\u009c\u00eaZNe\u00e5`\u00e4D\u007f\u00a5jA)6\\q\u00ce?\u00f2\u00bf\u00d2\u00db\u00ce\u0081\n\u001e{\u00fe\u00c0\u00f3\u00a6\u00e2\u0093\u008a\u00ad\u00bb\u000e\u00d4\u0091\u00ae\u00bfyU\u00bd\u0010W\u000b\u00fd\u00fe\u000f,\u0098\u00bf\u00e3\u00a1l\u00b5\u00a7\u00be\u00a6b\u00f4\rK\u008f\u009c\u00ea.\u00a1\u0095\u0010/\u000f\u00fec?\u0004hO\u00c6MQ\u00a2\u00ceC\u00a3\u00b5\u0018\n\u0097=\u0083\u00a7\u0001E9F\u00f3\u00f06\fEu\u00c6\u00dfzTK\u0095\u00fd\u009c\u00c6(Yue5\u0004\u00f3|L\u0004\u0003\u0007QW\u00c4\u00a4\u00e6\u0088\u009e1X\u0092\u00bc\u00eb\u00d6}/\u00bb\u00be\u0089\u00b9;\u000f\u00f3\u00ee\u00f9Q\u00b9\u0003s\u0081\u0010\u009f \u00a3b&\b@\u00a8\u00cav\u00a5\u00d1\u009b\u00c2z\u00e9h9\n4\u00b8\u0087\n\u009d\u0084g\bR*\u00bd\u00a3C\u00fd4\u00f6\u00cea\u00e3\u0089}|\u00c8W\u00af5\u009a\u00aa\u00dc)\u00a1?{XK\u0017\u00e2A\u00f8<Gf(\u0001\u00f5\u00dc]\u00a6\u001c`\u00a2*\u00c4\u0093\u007f\u0084?\u00ea\u0096}!.\u00fa&\u00c5,\u009e\u0001\u0014\u00e9\u0088Yr\u00e6M\u00dd\u000b\u00b5\u000b\u00d6\u00e3(\u00c8\u00f0\u00cf\u00b6\u00a6\"\u00d0\u0098\u00f9@\u00ba&\u00d4L\u009c<\u001a1\u0091H8h('G.\u0006\u00b0\u00a36\u0004@\u00d8D>\u0006|z]\u00be\u007f*\u00b0\u0017t\u00fd\u0081\u0089\u00d0\u00d0,]\u00d0\u008a\u00bf\u00f4N\u00bd\f\u0004Y\u00a0s\u00f95\u00eb\u00db\u00bd\u000ek!\u00a9}Bf\u00dbn(\u00a4\u00a6rP\u00cfU\u00c5\u00fdku/f\"\u0012\u00cb\u00d2=yV\u00cfY#\u0015&\u0006\u0096\u00e63\tu\u00cd\u00c5\u00dc,\u00cb\u00a7b\u0093\u0014\u00850\u00f0\u00c9\u00e1\u0085\u00b2\u00e9Z\u00a7\u0098\u00d0\u00e7\u00e4\u001a\u00af\u008a$~\u0013\u00db\u00b4\u00ecO\u00d2\nf\u00bd\u0081\u008bd\u001c\u00d8\u00bc\u0012\u001e\u00b3\u008a\\\u0013\u00fc\u0093\u00a4\u00a8\u00bai\u001ao\u0016\u001c".length();
                var3_7 = 48;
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
                    var7_3[var5_4++] = StringCommandDispatcher.calcString_1195(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        ** continue;
                    }
                    var4_5 = "Dw%\u00cf3m\u00a42\u00f0\u0015\u000fr\u0097\u00ef\u00f9\u00e6Cw\u00e8\u0098\u009f\u00fd\u0088a\u0011\u00e8Xj\u00e5o\u0092`\u0010\u0095\u00ff\u00b9Z\u00dc\u00a9'B\nR\u0085\u00bb\u00a6B\u00f1\"";
                    var6_6 = "Dw%\u00cf3m\u00a42\u00f0\u0015\u000fr\u0097\u00ef\u00f9\u00e6Cw\u00e8\u0098\u009f\u00fd\u0088a\u0011\u00e8Xj\u00e5o\u0092`\u0010\u0095\u00ff\u00b9Z\u00dc\u00a9'B\nR\u0085\u00bb\u00a6B\u00f1\"".length();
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
                    var7_3[var5_4++] = StringCommandDispatcher.calcString_1195(var8_9).intern();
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
        StringCommandDispatcher.listOfString = var7_3;
        StringCommandDispatcher.listOfString_1 = new String[15];
        StringCommandDispatcher.listOfString[8] = "\u00b1\u009e\u00ac\u00dc\u00cb\u00b3*\u00c1";
        StringCommandDispatcher.listOfString[14] = "\u00a9\u00a7u\u00ce\u00f9\u00f8\u00d2\u00c2";
        StringCommandDispatcher.listOfString_2[1] = "java/lang/Boolean";
        StringCommandDispatcher.listOfString_2[5] = "java/lang/Void";
        StringCommandDispatcher.listOfString_2[9] = "java/lang/Integer";
    }

    private static Exception calcException_14(Exception exception) {
        return exception;
    }

    private static String calcString_1195(byte[] byArray) {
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

    private static String calcString_1196(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x44A1;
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
            StringCommandDispatcher.listOfString_1[n2] = StringCommandDispatcher.calcString_1195(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_1458(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = StringCommandDispatcher.calcString_1196(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_1664(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_1451(long l, long l2) {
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
            case 0 -> 55;
            case 1 -> 26;
            case 2 -> 11;
            case 3 -> 45;
            case 4 -> 51;
            case 5 -> 42;
            case 6 -> 22;
            case 7 -> 18;
            case 8 -> 12;
            case 9 -> 44;
            case 10 -> 23;
            case 11 -> 6;
            case 12 -> 3;
            case 13 -> 21;
            case 14 -> 48;
            case 15 -> 1;
            case 16 -> 59;
            case 17 -> 47;
            case 18 -> 56;
            case 19 -> 52;
            case 20 -> 30;
            case 21 -> 14;
            case 22 -> 37;
            case 23 -> 9;
            case 24 -> 53;
            case 25 -> 29;
            case 26 -> 57;
            case 27 -> 39;
            case 28 -> 15;
            case 29 -> 16;
            case 30 -> 34;
            case 31 -> 54;
            case 32 -> 8;
            case 33 -> 32;
            case 34 -> 35;
            case 35 -> 2;
            case 36 -> 20;
            case 37 -> 17;
            case 38 -> 63;
            case 39 -> 43;
            case 40 -> 10;
            case 41 -> 28;
            case 42 -> 49;
            case 43 -> 13;
            case 44 -> 27;
            case 45 -> 62;
            case 46 -> 38;
            case 47 -> 0;
            case 48 -> 36;
            case 49 -> 46;
            case 50 -> 61;
            case 51 -> 25;
            case 52 -> 50;
            case 53 -> 5;
            case 54 -> 19;
            case 55 -> 33;
            case 56 -> 7;
            case 57 -> 58;
            case 58 -> 24;
            case 59 -> 31;
            case 60 -> 40;
            case 61 -> 4;
            case 62 -> 41;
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
        StringCommandDispatcher.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_1160() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "S\u0001(k\u0017)O\u001b*7\r=_\u0018a&\n.Y]< \u0011(U\u001d(k69H\u0007&+\u0002";
        objectArray[1] = Boolean.TYPE;
        StringCommandDispatcher.listOfString_2[1] = "java/lang/Boolean";
        objectArray[2] = "F\u0011W\u001fS\tZ\u000bUCI\u001dJ\b\u001eRN\u000eLMS^L\u0011H\rT\u001fE\u0015Z\u0013QEB\u0014\u00070DCH\u0012N _\\L\u001dG\u0007tXR\fH\u0017SYD\u000e";
        objectArray[3] = "%\u001b.\u0013A\r.\u0014?\\*\u0019,\u001f(\u0006\u0006\u000e!";
        objectArray[4] = "#8\u00128/T(7\u0003wRL;0\n>";
        objectArray[5] = Void.TYPE;
        StringCommandDispatcher.listOfString_2[5] = "java/lang/Void";
        objectArray[6] = "2>oE8\u0011.$m\u0019\"\u0005>'&\b%\u00168bk\u0004'\t<\"lE\u0003'2!e\n$\u0000\u000e#}\u0019)\u0001";
        objectArray[7] = "tndm=\u0004htf1'\u0010xw-  \u0003~2`,\"\u001czrgm*\txys7&\u001euo-\u0016!\u001aust-\f\u001evqb-+4c\u007ff3;\u0018tr";
        objectArray[8] = "j\"^!tQv8\\}nEf;\u0017liV`~Z`kId>]!vVj3\\|uMk7\u0017LiIh1WkVVj3\\|uMk7jfhO!\u001d\\{nKa\u0000K`eAv#V}";
        objectArray[9] = Integer.TYPE;
        StringCommandDispatcher.listOfString_2[9] = "java/lang/Integer";
        objectArray[10] = "2;\t+x\u000b,3\u0013d\u001a\u0017+.";
        objectArray[11] = "u^\u0001W'liD\u0003\u000b=xyGH\u001a:k\u007f\u0002\u0005\u00168t{B\u0002W\u0016vwA\u0007\u00171LnE\n\n";
        objectArray[12] = "m\u00069R\u007fVq\u001c;\u000eeBa\u001fp\u001fbQgZ=\u0013`Nc\u001a:R}Qm\u0017;\u000f~Jl\u0013p?bNo\u00150\u0018]Qm\u0017;\u000f~Jl\u0013\r\u0015cH";
        objectArray[13] = "|\u0004t'L\u0002`\u001ev{V\u0016p\u001d=jQ\u0005vXpfS\u001ar\u0018w'}\u0018~\u001brgZ3r\u0002r";
        objectArray[14] = "\n.\u0006Pf4\u00164\u0004\f| \u00067O\u001dx(\u00002\u0015P},\u00150O\u00bf";
        objectArray[15] = "\\&WI}\u0005@<U\u0015g\u0011P?\u001e\u0004`\u0002VzS\bb\u001dR:TIj\bP1@\u0013f\u001f]'\u001e$`\u001d^5^\u0003J\bP1@\u0013f\u001f]";
        objectArray[16] = "\u0016Qz0[\u0012\nKxlA\u0006\u001aH3}F\u0015\u001c\r~qD\n\u0018My0j\b\u0014N|pM*\u0018M|yL\u0015";
        objectArray[17] = "T+M,[BJ#Wc9^P!^)=VM\"v,\u0005";
        objectArray[18] = "k\u0007[I\u0004'w\u001dY\u0015\u001e3g\u001e\u0012\u0004\u0019 a[P\b\u00115m\u001b[I?\u001ek\u0012[\u0002\u0004";
        objectArray[19] = ",\u0018QQD20\u0002S\r^& \u0001\u0018\u001cY5&DZ\u0010Q *\u0004QQ\u007f\u000b,\r";
        objectArray[20] = "Hw'%A\u0014=W,*P[\\Y'!T\u0001(";
        objectArray[21] = "&V'm^0-Y6\"#(>^?k2)%[5i\u0002";
        objectArray[22] = ".*c~n\u0007%%r1\u000f\t..vk";
        objectArray[23] = ";nVpqE'tT,kQ7w\u001f=lB12R1n]5rUpfH7yA*j_:o\u001f\bb\\=xP*j_:YI=f@ u^0";
        objectArray[24] = "Y#3\u0014(K,\u00038\u001b9\u0004M\r3\u0010=^9";
        objectArray[25] = "#\u0016\u0002\u007f3\b(\u0019\u00130I\f;\u0018\u0003\u007f\u007f\b,";
        objectArray[26] = "\u001d[D\u001b8\u0012\u0003S^TU\b\u001bVW\u0019b\u000e\u0018T";
        objectArray[27] = "Ts\u0005Dl\n!S\u000eK}E@]\u0005@y\u001f4";
        objectArray[28] = "<Z:$\u0004c @8x\u001ew0Csi\u0019d6\u0006>e\u001b{2F9$\u0006d<K8y\u0005\u007f=OsI\u0019{>I3n&d<K8y\u0005\u007f=O\u000ec\u0018}wx/e\u0015s [8n5y>E<d\u0012";
        objectArray[29] = "\u0000!Pj2\u0001\u000b.A%_\u0001\u000b3U";
        objectArray[30] = "X`\u0006evEFh\u001c*\u0015QB";
        objectArray[31] = "\u0016&\u007fqH/\u001d)n>\u0014&\u001a+ls\u0012m1\"}x\t'";
        objectArray[32] = "$^4\u001b45Q~?\u0014%z0p4\u001f! D";
        objectArray[33] = "\u001du$WZz\u0001o&\u000b@n\u0011lm\u001aG}\u0017) \u0016Eb\u0013i'Wk`\u001fj\"\u0017LK\u0013s\"]ej\u0006o,\u001dln\u0006f";
        objectArray[34] = "\r_O\u001fm0\u0006P^P\u00119\u0001R\\\u001d75\u0011[v\u000e&.\u0006JP\u0011-\u0019\u001f]\\\u000e75\bP";
        objectArray[35] = "6\u001c\u0010p\u000b\"*\u0006\u0012,\u00116:\u0005Y=\u0016%<@\u00141\u0014:8\u0000\u0013p\t%6\r\u0012-\n>7\tY\u001d\u0016:4\u000f\u0019:)%6\r\u0012-\n8+";
        objectArray[36] = "RNT%dWNTVy~C^W\u001dhyPX\u0012Pd{O\\RW%W@NHAjuV~S^fwLY";
        objectArray[37] = "\u000b\fK $D\u0006\u000fU=\u001bA[Lo3`U__G^!TL@V1}C]N*";
        objectArray[38] = "(># (U*>m1LY0\u001c''-W-<68!v129\\/S4)81-Sz8\\#rI;67'/EK";
        objectArray[39] = "Y\u000e\u0014\u001d#8\u0003\fQGN#[\u0017I@#BS\f\u0010^qyMV^SN'\rSD\u001e\u007f+\u0005\nS# '\u0003\u0014\u0011\u0018>}M\u0019.";
        objectArray[40] = "\u0018\u0005gB1y^\u0005-ZS3F\u0014q%m!I\u0002|\u001a)-\u001f\u001f\u001c";
        objectArray[41] = "jQ@Z*OeLFJ\u001a\u00107]qS\u007f\u001a3GVxs\u00033!\u000bQc\u0018aO\u0004ZcFZ";
        objectArray[42] = "r&c\u00143\u0015-rtQA\u001a'.kF(\u0018#J;O8\u0003u$4D8]N54[1\u0007%1iWA";
        objectArray[43] = "K\u001cy3p\u000bC\u0015\u007f,A\u04d9rE}-1L\u001d\u0019j<?0";
        objectArray[44] = "3Nh],\t;GnB\u001d^kVnPaYj-*Ut\fx\\u\u0001cI\n\u0017lCmNeK{Rc20WlIa]l@}G\u001d";
        objectArray[45] = "\u0000\u0001Hx\u0011.\u000f\u0007\u0019`uj\t\u001aT}\u0019I\u0013\u001cOe.`\u000f\u0001@iunW\fYz\u001ej\n\u0000)";
        objectArray[46] = "\u0018%\u001el#SQ7F\u0002\u01fb*^v\fr|AZ+\u0000\u0002$OC+A{t@Fs}";
        objectArray[47] = "h\u0010r9T@l\u0003s&8Wo\rT1UVc\u0001\fqBBr\rc-US|q";
        objectArray[48] = "\u0014U\u0006);J\u001bSW1_\u001a\u0010U\"%$\u000e\u0014F\nHe\u000f\u0007Y\u001b'9\u0018\u0016Wg";
        objectArray[49] = "97$&~\u001b6*\"6N\u0007\t}$2>Wf!3#0+3=$82Do*56N";
        objectArray[50] = "\u0010HM`cNP\tI+\u000fQ@E+ruE@U:a`CHT\u0015gt>FP\u001dyf_RD\rj\u000f";
        objectArray[51] = "Yug\re)\u0010g?c\u0558P\u001f&u\u0013:;\u001b{yc";
        objectArray[52] = "\u0006\u001b(^\\ \u001d\u001c.W71\u000b@<QLO\u0003F.CO>^\u0019xQ7";
        objectArray[53] = "~U?\u001b+||\u0005x]A;t\u00159N-\ng\u0000?F,%a\u0014BG~*\u007f\u0004-\\y,vo";
        objectArray[54] = "c`{4z\u0001*r#Z\u039dx%3i*%\u0013!neZ";
        objectArray[55] = "\u0001d+YNjL`~N'wS}/ONdS@3S[qN_#N[\u0018\u000f~;R\u001cv\u0000u;\f'g\u0000j2VLc]fBJ\u0019iNx)NDe>$!N@z\u000fb!\u0004X\u0018";
        objectArray[56] = "\bn}&-$Nn7>OzZq\u0006\u007f&{Sm9;*-N\rh$qh\b6v~?e7";
        objectArray[57] = "j_&E&\"bV Z\u0017r4Y=Hqu\u0016U>Hxt)<2@ik?D6Sht";
        objectArray[58] = "\u0015ceSCGItt]?ITTz[CY/f!ROKDb|^?";
        objectArray[59] = "\u0001!?(}x]6.&\u0001y\\! 1}\u0017\u0001!?(}x]6.&\u0001r\u000ba/e0~\u000388X;mA+97gzP%E";
        objectArray[60] = "\u001c\u0016\u001eGl\u000e\u001c\u0003\u0012T\u0015\r\u0001\u0018\u0017Wn\u000e0\u0018\u0019_|\u0013\u0017\u007f\u0016[k\u0007\u0017\u0007\u0012Hj\u0018{E\u0006@e\t\u0014\u0019\u0011QkuK\u000f\u0006T%ED\u0012\u0000D\u0015";
        objectArray[61] = "a\u0014ZM}?cD\u001d\u000b\u0017keKB\u001cqlNG[\u001c\u00171gW@Ny>lW\u001eu";
        objectArray[62] = "y\\|@P@'[vWo]t_I]\u0014IpLa0UHcSp_\t_r]\f";
        objectArray[63] = "14b\u0003Y:>)d\u0013id`\"y\u0016\t\n~zi\u001d\naz'em\n0||rR\b`;:\u0018";
        objectArray[64] = "\u0013\u0004p\t/\u001bSEtBC\u0004C\t\u0004\u001b8\u0006b\u00186\u000e#k\u0010\u001c \u0016#TT\u0010v\u000bC";
        objectArray[65] = "\u0004\u0006\u000e@\u0018\u001eI\u0002[Wq\u0014A\u001e\fA\n\u0017r\u0003\bQ\u0014\u0001]\u0005\u001c,K\u0016A\t\u001bC\u0017\u0001P\u0007gSO\u001dK\u001a\fW\u0012\u0011;F\u0004W\u0016\u000e\n\u0000\u0004\u001d\u000el";
        objectArray[66] = "\u0013\u001f,e</\u001fD.>X\u04b9z\u0018l~(3\u0015D{o&O@Xlt$ \u001cO}zX";
        objectArray[67] = "Jjt\u001b~P\u0010h1A\u0013ECq\u0014HoWTk\u0012TkG.n%ZoNCl%\u0014~*";
        objectArray[68] = "a\u0017\u0003\t,Xi\u001e\u0005\u0016\u001d\u000e(\u0019\u0016\u0010a\u000eXH\u0011\u0004#\u0011)\u0017E\u0013fcb\u000e\u0007\u001da\f>\u0019\u0016\u0013\u001dY\"\u000e\r\u0011r\u00055\u001f\u0003m";
        objectArray[69] = "\u0006M\u0007[iv\u000eD\u0001DX\u0169?\u0014\u0003E(1PH\u0014T&M\u0004K\u001b\\d4TD\u001e\u0004X";
        objectArray[70] = "YfN1*TV`\u001f)N\u0004]fd7(\u0017]jSP~\u001bJt\u001f`q\u0006Ld/";
        objectArray[71] = "_\u0000f8-\u0004[\u0013g'A\u0013X\u001d\\-.\u0013X\u001b\u0018&yFQ\u001a'z0\u0006\fa";
        objectArray[72] = "kr`R\u0012\u00016-6@j\fmYuW\u0003\u0001\nu?\u0017\u0000M;y7N\u0017p";
        objectArray[73] = "7+]vh\u0011d.Hq\u0010\u0004!>Qf\u0010S!>F`\u007f\u000f6/H\u001cuYa.\u000b-yQ896'u\u000b8xOwz\u000e`D";
        objectArray[74] = "\u0017u$\n\tX\u0018h\"\u001a9\u0007Jy\u0015\u0019C\u0012Jc\")_\u0014]t^YHV\\i.\u0019\tR\u0017\u0005";
        objectArray[75] = "Af\u0006TX\u0013Io\u0000KiAx?\u001aW\u0005C\u00069\bA\u0019(Bg\u001f\\\u0002VDu\t@i";
        objectArray[76] = "D\u001db\u0010;\u0012P\u0005cTA\u000bN8d\u0013 \u0011Fc\"\u0013;\u0007U\f~\u0004*\t)";
        objectArray[77] = "^$&&\u0000_J065iET?%DWW[)({\u0013[\r4H";
        objectArray[78] = "\u0002+,p!)\r6*`\u0011v_'\u001dyt|[=:EmcS=9\u001e+cH+*qwtY%V";
        objectArray[79] = "}z5Seuib4\u0017\u001fyh|\"Ls\u0010*~5Zc\u007fvi$T\u001f}n~6Pziv\u007fr*";
        objectArray[80] = "\\PL99}QJOyZ~^Fv*!jZU^G`kIJO(<|XD3";
        objectArray[81] = "pzvX0_v!\"_^G{f)X2\"r}s\u00013X(\u007f6[^";
        objectArray[82] = "|PnV8\fy_dL\u0006\\v\u0012\u001fD{Hvn4RvC$\u001cjU|T\u001b";
        objectArray[83] = "\u001cjN1F\u0018\u0013aNo}\u0019@s|1\u0018\u0013Di[V\u0005\u0012\u0011rZ=\u001bH\u001dn7";
        objectArray[84] = "R3}cx\u0004Pc:%\u0012^\\u`<~wXui[t[\u000enn&r\u0000Zi\u0000";
        Object[] objectArray2 = objectArray;
        objectArray[85] = "Uz)\u0017:YQi(\bVNRg\u001c\u00023DV};=,FTv,\u001e1[?|>\u0007+XD|+\u000b8!";
    }

    private static Class calcClass_1041(long l, long l2) {
        Class<?> clazz = null;
        int n = StringCommandDispatcher.calcInt_1451(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            StringCommandDispatcher.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_3123(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3124(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_3125(long l, long l2) {
        int n = StringCommandDispatcher.calcInt_1451(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = StringCommandDispatcher.calcClass_1041(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = StringCommandDispatcher.calcClass_1041(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = StringCommandDispatcher.calcField_3123(clazz3, string2, clazz2)) != null) {
                    StringCommandDispatcher.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = StringCommandDispatcher.calcField_3124(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        StringCommandDispatcher.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = StringCommandDispatcher.calcClass_1041(1585999686296949L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_3123(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3124(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_3125(long l, long l2) {
        int n = StringCommandDispatcher.calcInt_1451(l, l2);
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
                clazz3 = StringCommandDispatcher.calcClass_1041(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = StringCommandDispatcher.calcClass_1041(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = StringCommandDispatcher.calcMethod_3123(clazz, string, clazz2, n2, classArray2)) != null) {
                        StringCommandDispatcher.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = StringCommandDispatcher.calcClass_1041(1585999686296949L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = StringCommandDispatcher.calcMethod_3124(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        StringCommandDispatcher.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = StringCommandDispatcher.calcClass_1041(1585999686296949L, 0L);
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

    private static MethodHandle calcMethodHandle_1041(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'H' || c == 'Q' || c == '\u00ce' || c == '\u00c3') {
                field = StringCommandDispatcher.calcField_3125(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == 'Q' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00ce' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = StringCommandDispatcher.calcMethod_3125(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'B' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_1459(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = StringCommandDispatcher.calcMethodHandle_1041(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_1665(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(StringCommandDispatcher.class, "calcObject_1458", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(StringCommandDispatcher.class, "calcObject_1459", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

