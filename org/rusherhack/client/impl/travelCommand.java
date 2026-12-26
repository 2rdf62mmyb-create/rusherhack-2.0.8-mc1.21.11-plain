/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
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
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.local.LocalAccess;

public final class travelCommand
extends Command {
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1961;
    private static /* synthetic */ CallSite siteCS_1962;
    private static /* synthetic */ CallSite siteCS_1963;
    private static /* synthetic */ CallSite siteCS_1964;

    public travelCommand() {
        long l = longValue ^ 0x6637B7BCC315L;
        long cfr_ignored_0 = 0x1D346F1B0647EF7L ^ l;
        long cfr_ignored_1 = 0x75F41233FE36BE29L ^ l;
        super("travel", "Tells baritone to go to one of your waypoints");
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"waypoint"})
    public String calcString_470(Waypoint waypoint) {
        travelCommand travelCommand2;
        IBaritone iBaritone;
        long l;
        block12: {
            boolean bl;
            block13: {
                Dimension dimension;
                String string;
                block10: {
                    block11: {
                        block9: {
                            block8: {
                                Minecraft class_3102;
                                block7: {
                                    l = longValue ^ 0x7B938784848DL;
                                    string = yawCommand.getString();
                                    travelCommand travelCommand3 = travelCommand2;
                                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                                    if (string == null) break block7;
                                    if (travelCommand.plainSite_1961(MonsterRoomFeature, 167308819448652096L, l) == null) break block8;
                                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                                }
                                if (class_3102.player != null) break block9;
                            }
                            throw new ValidationException(RenderContext.calcString_51(travelCommand.plainSite_1962(20227, 0x1D31268E3DA2B8DEL ^ l)));
                        }
                        iBaritone = travelCommand.plainSite_1963(170015572848036303L, l).getPrimaryBaritone();
                        Waypoint waypoint2 = waypoint;
                        travelCommand2 = waypoint2.getPos();
                        dimension = Dimension.getLoaded();
                        bl = waypoint2.getDimension().equals((Object)Dimension.OVERWORLD);
                        if (string == null) break block10;
                        if (!bl) break block11;
                        bl = dimension.equals((Object)Dimension.NETHER);
                        if (string == null) break block10;
                        if (!bl) break block11;
                        travelCommand2 = travelCommand2.method_18805(0.125, 0.125, 0.125);
                        if (string != null) break block12;
                    }
                    bl = waypoint.getDimension().equals((Object)Dimension.NETHER);
                }
                if (string == null) break block13;
                if (!bl) break block12;
                bl = dimension.equals((Object)Dimension.OVERWORLD);
            }
            if (bl) {
                travelCommand2 = travelCommand2.method_18805(8.0, 8.0, 8.0);
            }
        }
        travelCommand2 = new GoalBlock((int)((Vec3)travelCommand2).x, (int)((Vec3)travelCommand2).y, (int)((Vec3)travelCommand2).z);
        String string = travelCommand.plainSite_1964(12693, 0x74B9E7E4B6DC64AL ^ l);
        iBaritone.getCustomGoalProcess().setGoalAndPath((Goal)travelCommand2);
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 ^ 3] = waypoint.getName();
        return String.format(Scrollbar.calcString_118(string), objectArray);
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                travelCommand.longValue = VectorUtil.calcUtil3_2(-5017487922346106228L, -1297668197707554736L, MethodHandles.lookup().lookupClass()).calcLong_10(272134683056839L);
                travelCommand.listOfObject = new Object[46];
                travelCommand.listOfString_2 = new String[46];
                travelCommand.doVoid_574();
                travelCommand.map = new HashMap<K, V>(13);
                var0 = travelCommand.longValue ^ 16320404026213L;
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
                var6_5 = "\u001fs\u00e3%\u00fd\u001c\u0014\u0085\u00959fW\u00e6\u0088\n\u00e4D\u00f1\u00bd5\u00d6\u000b\u00c7\u00fb\u00d2\u0019\u00ca\u001d\u00bfD\u00b49>\u0018\u0098UCsh\u00ca\u00e2\u000ef,\"~\u00fc\u0087\u00ad\u00c3&C\u008b\r\b}1}+P\u00ec|g\u00a16\u00c7\u00e3\u0016D\u00eb\u00eb\u0080',\u00f0M^<\u00e3\u0000\u0010\u00fc\u0013\u00be\u009cQ(\u00b7(\u00d2\u008a*\u0087*0>\u00f2";
                var8_6 = "\u001fs\u00e3%\u00fd\u001c\u0014\u0085\u00959fW\u00e6\u0088\n\u00e4D\u00f1\u00bd5\u00d6\u000b\u00c7\u00fb\u00d2\u0019\u00ca\u001d\u00bfD\u00b49>\u0018\u0098UCsh\u00ca\u00e2\u000ef,\"~\u00fc\u0087\u00ad\u00c3&C\u008b\r\b}1}+P\u00ec|g\u00a16\u00c7\u00e3\u0016D\u00eb\u00eb\u0080',\u00f0M^<\u00e3\u0000\u0010\u00fc\u0013\u00be\u009cQ(\u00b7(\u00d2\u008a*\u0087*0>\u00f2".length();
                var5_7 = 80;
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
                    var9_3[var7_4++] = travelCommand.calcString_471(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00c5d\u00b9\u00ce\u00e9\u00c6gD\u00a3\u00e4f\u00ba\u00eeu/5\u00f1\u00a3rQ*xjA\u0010e\u00ec\u0090\u00b4[F8\u00f2\u00ae)\u00e4\u00b5\u009a\u00cd~\u009b\u001ai\u00faC)'\u00c6\u00fc\u0084\u0012c\u00fc\u00bd\u00e6R\u00ef\u00fa\u0013?\u00f1\u00f2\u0093\u001aP\u00ab\u00b09\u00a1\u00c9G\u009b\\\u008a\u009c0\u00ad\u0090\u00c0\u00b8\u008d\u0083<\u008b\u00da\u0090\u00f3\u008bT1I\u00ad\u000bk\u00a5\b\u00cd\u000b-#\u00fbR?-\u0082J\u00aa3\u0016`c\u0012\u00cd(\u0013\u0082d\u00ab\u00e48\u00c8\u00c6\u00ff\u00a5\u00bd\u009b\u001d\u0006U\u00aa\u00d6(\u009f\u00ad\u00966\u0096x\u00829\u0006by</";
                    var8_6 = "\u00c5d\u00b9\u00ce\u00e9\u00c6gD\u00a3\u00e4f\u00ba\u00eeu/5\u00f1\u00a3rQ*xjA\u0010e\u00ec\u0090\u00b4[F8\u00f2\u00ae)\u00e4\u00b5\u009a\u00cd~\u009b\u001ai\u00faC)'\u00c6\u00fc\u0084\u0012c\u00fc\u00bd\u00e6R\u00ef\u00fa\u0013?\u00f1\u00f2\u0093\u001aP\u00ab\u00b09\u00a1\u00c9G\u009b\\\u008a\u009c0\u00ad\u0090\u00c0\u00b8\u008d\u0083<\u008b\u00da\u0090\u00f3\u008bT1I\u00ad\u000bk\u00a5\b\u00cd\u000b-#\u00fbR?-\u0082J\u00aa3\u0016`c\u0012\u00cd(\u0013\u0082d\u00ab\u00e48\u00c8\u00c6\u00ff\u00a5\u00bd\u009b\u001d\u0006U\u00aa\u00d6(\u009f\u00ad\u00966\u0096x\u00829\u0006by</".length();
                    var5_7 = 64;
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
                    var9_3[var7_4++] = travelCommand.calcString_471(var10_9).intern();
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
        travelCommand.listOfString = var9_3;
        travelCommand.listOfString_1 = new String[4];
    }

    private static IdentifierException calcclass_151_265(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_471(byte[] byArray) {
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

    private static String calcString_472(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7587;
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
            travelCommand.listOfString_1[n2] = travelCommand.calcString_471(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_674(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = travelCommand.calcString_472(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_756(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_674(long l, long l2) {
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
            case 0 -> 20;
            case 1 -> 23;
            case 2 -> 41;
            case 3 -> 17;
            case 4 -> 31;
            case 5 -> 28;
            case 6 -> 7;
            case 7 -> 3;
            case 8 -> 8;
            case 9 -> 48;
            case 10 -> 30;
            case 11 -> 59;
            case 12 -> 16;
            case 13 -> 45;
            case 14 -> 21;
            case 15 -> 35;
            case 16 -> 51;
            case 17 -> 36;
            case 18 -> 22;
            case 19 -> 43;
            case 20 -> 10;
            case 21 -> 53;
            case 22 -> 4;
            case 23 -> 38;
            case 24 -> 47;
            case 25 -> 55;
            case 26 -> 34;
            case 27 -> 58;
            case 28 -> 5;
            case 29 -> 33;
            case 30 -> 14;
            case 31 -> 46;
            case 32 -> 57;
            case 33 -> 32;
            case 34 -> 24;
            case 35 -> 11;
            case 36 -> 12;
            case 37 -> 15;
            case 38 -> 27;
            case 39 -> 9;
            case 40 -> 52;
            case 41 -> 18;
            case 42 -> 54;
            case 43 -> 44;
            case 44 -> 1;
            case 45 -> 29;
            case 46 -> 0;
            case 47 -> 60;
            case 48 -> 19;
            case 49 -> 37;
            case 50 -> 2;
            case 51 -> 13;
            case 52 -> 26;
            case 53 -> 40;
            case 54 -> 62;
            case 55 -> 63;
            case 56 -> 25;
            case 57 -> 6;
            case 58 -> 56;
            case 59 -> 39;
            case 60 -> 50;
            case 61 -> 61;
            case 62 -> 49;
            default -> 42;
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
        travelCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_574() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "@>M\u0012P\u0011@>ZN\\\u001eZuZP\\\u000b]\u0004\u000b\b\u000e";
        objectArray[1] = Double.TYPE;
        travelCommand.listOfString_2[1] = "java/lang/Double";
        objectArray[2] = "02\\g\u000eF<6\u0000o\n@|\u0011O|\u0013]==KO*`";
        objectArray[3] = "j\u0006\u00001\u0003\u000ff\u0002\\9\u0007\t&.09\u0005\t|\b\u001c='\u0012g\u0011\u001b<\u0012\u0012";
        objectArray[4] = "RXk,xO^\\7$|I\u001ep[$~IDVw ";
        objectArray[5] = "l\u0007T\u0015\u0018{p\u001dVI\u0002o`\u001e\u001dX\u0006gf\u001bG\u0015\u000b~j[A^\u0004jf\u0007\u001di\u000f`g\u0010Ax\u0005`w\u0010KO";
        objectArray[6] = "\u0019gsb$L\u0012hb-YT\u0001okd";
        objectArray[7] = "k6ZY{Aw,X\u0005aUg/\u0013\u0014e]a*IYhDmjH\u0003`XwjR\u0015cQg0NYM]i!S\u0004`[j";
        objectArray[8] = "\"\u0016jS(V\"\u0016}\u000f$Y8]}\u0011$L?,-Lu";
        objectArray[9] = "\fUT\u001b\u001e\b\fUCG\u0012\u0007\u0016\u001eCY\u0012\u0012\u0011o\u0017\u0001E";
        objectArray[10] = "q\u00039^e\u001c}\u0007eVa\u001a=\u00129Xr\u0016`\u0011e~R\u0006`\u0016$ZV\u001cr\u000e\u001bE~\u0010v\u00118";
        objectArray[11] = "\u00044\u0017pB5\b0KxF3H%\u0004m^3\b2K~Y;\n&K^Y;\n";
        objectArray[12] = Void.TYPE;
        travelCommand.listOfString_2[12] = "java/lang/Void";
        objectArray[13] = "sVp\u0002t2oLr^n&\u007fO9Oj.yJc\u0002g7u\ndUu3yI9[g>lK~BriKEn\\i.rP";
        objectArray[14] = "+ ]M4\u0010+ J\u00118\u001f1kJ\u000f8\n6\u001a\u001fPa";
        objectArray[15] = "\"\u0017+\u0016\u0007`)\u0018:Yfn\"\u0013>\u0003";
        objectArray[16] = Boolean.TYPE;
        travelCommand.listOfString_2[16] = "java/lang/Boolean";
        objectArray[17] = "7\u0018/E\u0014$B8$J\u0005k#6/A\u00011W";
        objectArray[18] = "md%,Cqq~'pYea}la]mgx6,Xirzl\u01df";
        objectArray[19] = "Y|#&v\u0016Y|4zz\u0019C74dz\fDFf=*";
        objectArray[20] = "\u001f\u000f\u0003`qm\u0003\u0015\u0001<ky\u0013\u0016J-oq\u0015\u0013\u0010`ju\u0000\u0011J\u0176";
        objectArray[21] = "xi(ku\u0018ds*7o\ftpa&k\u0004ru;kf\u001d~5\b)h\u000fvw<";
        objectArray[22] = "rw$LO.nm&\u0010U:~nm\u0001Q2xk7L\\+t+6\u0016T7n+,\u0000W>~q0Ln8oj/\u000e_:o";
        objectArray[23] = "<,1\n?z+cj60},qnZ\u0002)`!1\u000bUoh{iUj!2w\tImz0r6\u00077vPn1\\5so kPU|m)5\\?k\"r\t";
        objectArray[24] = "gU2>\t\u00184U:8p\u00113U\t<\u0017\u0000?E<<pDbY-}\u0002\u0001'NlF";
        objectArray[25] = "_S\u000f(g|\u001a\u0016\u0018i\\a\b\u0013'.=k\f\u0015\u000e\u001e5t\u0004\u0013\u001821\u000e^\u0000A:\"?\u001bT\u0014&\\";
        objectArray[26] = "|,\u0013\u0010m^}0L\u0017\u0003\u0017GvT\u000eq@$sR\u0014h;{1Q\u0002xX~7K\u001b\u0003";
        objectArray[27] = "i\b\u0014DIH6\u0003CW*\\9\u001a6\\C_9\nr\u0006DU+\u0005\tYO\u00028f";
        objectArray[28] = "[~;'\u001bxL1`\u001b\u001fsZ'oLH)\ny\u0003dIxW <*\u0013t";
        objectArray[29] = "\u0005'I\u0007Z\u000e]/\u0002\u0011j\u0003Y8\u0016\u0007=T\u0007oNkT\u0016C%\u0014\u0006Z\u0006\b$";
        objectArray[30] = "NvH.\u001d\u0011\u0000\"R)`V\u001c:\u007fv\tI8 \\I\tQ\u0011F\u000fh\u001aQ\n6\r+\r\u0011qvZq\u000f\\\u00169Vq\u0005-";
        objectArray[31] = ")<\u0011,ffugU{Veu}! 3g~z\f&0\n%o\u000b>5qzd\\-V";
        objectArray[32] = "J\u0017)L\u0019I\u0016Lm\u001b)J\u0016V\u0013HLH{\u0016._[^\u0018\u0013(EB%";
        objectArray[33] = "\u0018J9\u0006y~@Br\u0010IsDUf\u0006\u001e$\u001b\b=jxaJH{\f6%O\u0005";
        objectArray[34] = "\u0002N6g+\\]EatHJF]9|3'V_6\u007f3\u001d\u0006XafHMS\u0011h\u007f9\\X\u001di\u0018";
        objectArray[35] = "$\u0007[,|\u0002x\\\u001f{L\u0001xF\u007f&7ny\u0007\u001f}&\u0004nHDA";
        objectArray[36] = "\u001c#\u001d`]\u0004\u000blF\\Y\u000f\u001dzI\u000b\u000eUM'%#\u000f\u0004\u0010}\u001amU\b";
        objectArray[37] = "5\r#\u0017Nt0\u000b9\u000e5yn\f8\fI\u00175\r#\u0017Nt0\u000b9\u000e5|6\n4ZL-h\u0006/e\tlw\u0004&\u0006\fjm\u001d]";
        objectArray[38] = "Dc$=Wm\u00017q!)3\u0012pQ.R \u0018iU4@8'v}8D'\u0004\f%cQc\u00020k7Kd\u007f";
        objectArray[39] = "M2\u0012\\EX\u00129EO&d.\u0011.|ay4\u0010t\u001eHE\u000f?\u000fAC\u0012\u001c";
        objectArray[40] = "|Txn&\u0015jL-!\u0018\u0011\u0017^x h\nlSs.zx{_k.j\u0003vTe<\u0018";
        objectArray[41] = "ex\f|zp:s[o\u0019M\u0015J*NC\u000bex\f|zp:s[o";
        objectArray[42] = "\u0001/qr\u001e<\u0016`*N\u001a7\u0000v%\u0019MmP*I1L<\rqv\u007f\u00160";
        objectArray[43] = "\b0\u00033f\u001d\u001drYg^\u02ecd~\u001b$,\u0018\u0007{\u001d>5c";
        objectArray[44] = "@n\u000e&e\u001cKoM%X\u0015ERI.c\u001c\u001e1\u0011&(\n";
        Object[] objectArray2 = objectArray;
        objectArray[45] = ">(\u0012\u0019\u0003Fn/O\n?\bP\u007f\b\u0016M_3z\u000e\fT$l8\r\u001aDGi>\u0017\u0003?";
    }

    private static Class calcClass_508(long l, long l2) {
        Class<?> clazz = null;
        int n = travelCommand.calcInt_674(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            travelCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1524(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1525(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1526(long l, long l2) {
        int n = travelCommand.calcInt_674(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = travelCommand.calcClass_508(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = travelCommand.calcClass_508(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = travelCommand.calcField_1524(clazz3, string2, clazz2)) != null) {
                    travelCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = travelCommand.calcField_1525(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        travelCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = travelCommand.calcClass_508(1107731398764595L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1524(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1525(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1526(long l, long l2) {
        int n = travelCommand.calcInt_674(l, l2);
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
                clazz3 = travelCommand.calcClass_508(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = travelCommand.calcClass_508(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = travelCommand.calcMethod_1524(clazz, string, clazz2, n2, classArray2)) != null) {
                        travelCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = travelCommand.calcClass_508(1107731398764595L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = travelCommand.calcMethod_1525(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        travelCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = travelCommand.calcClass_508(1107731398764595L, 0L);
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

    private static MethodHandle calcMethodHandle_508(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'F' || c == '\u00f2' || c == '\u00a5' || c == '\u00c1') {
                field = travelCommand.calcField_1526(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'F' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00f2' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00a5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = travelCommand.calcMethod_1526(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'G' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_675(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = travelCommand.calcMethodHandle_508(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_757(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ ClientLevel plainSite_1961(Object object, long l, long l2) {
        CallSite callSite = siteCS_1961;
        if (callSite == null) {
            callSite = siteCS_1961 = travelCommand.calcCallSite_757(MethodHandles.lookup(), "F", MethodType.fromMethodDescriptorString("(Ljava/lang/Object;JJ)Lnet/minecraft/ClientLevel;", null));
        }
        return callSite.getTarget().invokeExact(object, l, l2);
    }

    private static /* synthetic */ String plainSite_1962(int n, long l) {
        CallSite callSite = siteCS_1962;
        if (callSite == null) {
            callSite = siteCS_1962 = travelCommand.calcCallSite_756(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ IBaritoneProvider plainSite_1963(long l, long l2) {
        CallSite callSite = siteCS_1963;
        if (callSite == null) {
            callSite = siteCS_1963 = travelCommand.calcCallSite_757(MethodHandles.lookup(), "\u00c4", MethodType.fromMethodDescriptorString("(JJ)Lbaritone/api/IBaritoneProvider;", null));
        }
        return callSite.getTarget().invokeExact(l, l2);
    }

    private static /* synthetic */ String plainSite_1964(int n, long l) {
        CallSite callSite = siteCS_1964;
        if (callSite == null) {
            callSite = siteCS_1964 = travelCommand.calcCallSite_756(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(travelCommand.class, "calcObject_674", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(travelCommand.class, "calcObject_675", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

