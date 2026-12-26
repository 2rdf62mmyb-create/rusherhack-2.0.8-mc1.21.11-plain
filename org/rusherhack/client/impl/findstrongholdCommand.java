/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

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
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.yawCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class findstrongholdCommand
extends Command {
    private Vec3 Vec3;
    private Vec3 class_243_1;
    private Vec3 class_243_2;
    private Vec3 class_243_3;
    private static final long longValue;
    private static final String[] listOfString;
    private static final String[] listOfString_1;
    private static final Map map;
    private static final Object[] listOfObject;
    private static final String[] listOfString_2;
    private static /* synthetic */ CallSite siteCS_1778;
    private static /* synthetic */ CallSite siteCS_1780;

    @Subscribe
    private void setEventEntityRemove(EventEntity$Remove object) {
        block4: {
            Entity class_12972;
            Object object2;
            String string;
            long l;
            block3: {
                Entity class_12973;
                l = longValue ^ 0x8299F71A34EL;
                string = yawCommand.getString();
                findstrongholdCommand findstrongholdCommand2 = object2;
                object2 = object;
                object = findstrongholdCommand2;
                Object object3 = object2;
                class_12972 = class_12973 = ((EventEntity)object3).getEntity();
                if (string == null) break block3;
                if (!(class_12972 instanceof EyeOfEnder)) break block4;
                class_12972 = class_12973;
            }
            object2 = (EyeOfEnder)class_12972;
            Vec3 VanillaChestLoot = ((findstrongholdCommand)object).class_243_2;
            if (string != null) {
                if (VanillaChestLoot == null) {
                    long cfr_ignored_0 = 0x705ED729C364F09FL ^ l;
                    Object object4 = object;
                    Object object5 = object2;
                    Object object6 = object2;
                    Object object7 = object2;
                    ((findstrongholdCommand)object4).class_243_2 = new Vec3(((Entity)object5).method_23317(), ((Entity)object6).method_23318(), ((Entity)object7).method_23321());
                    ChatUtils.print(ContextAction.calcString_94("7@\u0003Z\u0005\t\u0014P\u0014\t\u001eOQL\u001fM\u0014[QZ\u0014]]\t\u0001E\u0014H\u0002LQN\u001e\t\u0017\\\u0003]\u0019L\u0003\t\u0010^\u0010PQH\u001fMQ]\u0019[\u001e^QH\u001fF\u0005A\u0014[QF\u001fL_"));
                    return;
                }
                VanillaChestLoot = ((findstrongholdCommand)object).class_243_3;
            }
            if (VanillaChestLoot == null) {
                Object object8 = object;
                Object object9 = object2;
                Object object10 = object2;
                Object object11 = object2;
                ((findstrongholdCommand)object8).class_243_3 = new Vec3(((Entity)object9).method_23317(), ((Entity)object10).method_23318(), ((Entity)object11).method_23321());
            }
        }
    }

    @Subscribe
    private void setEventUpdate(EventUpdate object) {
        block3: {
            long l;
            block10: {
                block6: {
                    block7: {
                        boolean bl;
                        block9: {
                            String string;
                            block8: {
                                Vec3 VanillaChestLoot;
                                Object object2;
                                block5: {
                                    block4: {
                                        block2: {
                                            l = longValue ^ 0x45074FC47B3CL;
                                            string = yawCommand.getString();
                                            findstrongholdCommand findstrongholdCommand2 = object2;
                                            object2 = object;
                                            object = findstrongholdCommand2;
                                            VanillaChestLoot = ((findstrongholdCommand)object).Vec3;
                                            if (string == null) break block2;
                                            if (VanillaChestLoot == null) break block3;
                                            VanillaChestLoot = ((findstrongholdCommand)object).class_243_2;
                                        }
                                        if (string == null) break block4;
                                        if (VanillaChestLoot == null) break block3;
                                        VanillaChestLoot = ((findstrongholdCommand)object).class_243_1;
                                    }
                                    if (string == null) break block5;
                                    if (VanillaChestLoot == null) break block3;
                                    VanillaChestLoot = ((findstrongholdCommand)object).class_243_3;
                                }
                                if (VanillaChestLoot == null) break block3;
                                double[] dArray = new double[4];
                                dArray[3 ^ 3] = ((findstrongholdCommand)object).class_243_1.x;
                                dArray[2 ^ 3] = ((findstrongholdCommand)object).class_243_1.z;
                                dArray[2] = ((findstrongholdCommand)object).class_243_3.x;
                                dArray[3] = ((findstrongholdCommand)object).class_243_3.z;
                                object2 = dArray;
                                double[] dArray2 = new double[4];
                                dArray2[3 ^ 3] = ((findstrongholdCommand)object).Vec3.x;
                                dArray2[3 & 5] = ((findstrongholdCommand)object).Vec3.z;
                                dArray2[2] = ((findstrongholdCommand)object).class_243_2.x;
                                dArray2[3] = ((findstrongholdCommand)object).class_243_2.z;
                                double[] dArray3 = dArray2;
                                if (string == null) break block6;
                                double[] dArray4 = MathUtils.calculateIntersection((double[])object2, dArray3);
                                object2 = dArray4;
                                if (Double.isNaN(dArray4[3 & 4])) break block7;
                                bl = Double.isNaN((double)object2[3 & 5]);
                                if (string == null) break block8;
                                if (bl) break block7;
                                bl = Double.isInfinite((double)object2[5 >> 3]);
                            }
                            if (string == null) break block9;
                            if (bl) break block7;
                            bl = Double.isInfinite((double)object2[5 >> 2]);
                        }
                        if (!bl) break block10;
                    }
                    JsonConfigurationUtil.CONST_4221.unsubscribe(object);
                    long cfr_ignored_0 = 0x677A378D6DCADC43L ^ l;
                    ChatUtils.print("Please try again.");
                }
                return;
            }
            Object object3 = object;
            ((findstrongholdCommand)object).Vec3 = null;
            ((findstrongholdCommand)object3).class_243_2 = null;
            ((findstrongholdCommand)object3).class_243_1 = null;
            ((findstrongholdCommand)object).class_243_3 = null;
            JsonConfigurationUtil.CONST_4221.unsubscribe(object);
            Object[] objectArray = new Object[2];
            int n = 3 & 4;
            objectArray[n] = (int)object2[n];
            int n2 = 5 >> 2;
            objectArray[n2] = (int)object2[n2];
            long cfr_ignored_1 = 0x1DCB1C8E36F986F1L ^ l;
            ChatUtils.print("Stronghold located at " + String.format(ContextAction.calcString_94(findstrongholdCommand.plainSite_1778(7438, 0x158BEFF6E17E9DA8L ^ l)), objectArray));
        }
    }

    public findstrongholdCommand() {
        long l = longValue ^ 0x3438A7358D34L;
        findstrongholdCommand findstrongholdCommand2 = this;
        long cfr_ignored_0 = 0x3DCA0778FF9BC821L ^ l;
        long cfr_ignored_1 = 0x7328418941EE45C5L ^ l;
        super("findstronghold", "Triangulate where the coords to a stronghold can be");
        String[] stringArray = new String[3];
        long cfr_ignored_2 = 0x287CE11C8A51F3DCL ^ l;
        stringArray[5 >> 3] = "triangulate";
        long cfr_ignored_3 = 0x297CEFC4E67DE1BCL ^ l;
        stringArray[3 >> 1] = "stronghold";
        long cfr_ignored_4 = 0x1BD2A2E70E41814CL ^ l;
        stringArray[2] = "endportal";
        findstrongholdCommand2.addAliases(stringArray);
    }

    @Override
    @CommandExecutor
    private String getString() {
        long l;
        block4: {
            block3: {
                Minecraft class_3102;
                block2: {
                    l = longValue ^ 0x200AE4056DA6L;
                    String string = yawCommand.getString();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (string == null) break block2;
                    Minecraft SaveAllCommand = MonsterRoomFeature;
                    if (SaveAllCommand.level == null) break block3;
                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                }
                if (class_3102.player != null) break block4;
            }
            long cfr_ignored_0 = 0x6B1D38F6432CED81L ^ l;
            throw new ValidationException("You must be in-game to use this command.");
        }
        findstrongholdCommand findstrongholdCommand2 = this;
        this.Vec3 = null;
        findstrongholdCommand2.class_243_2 = null;
        findstrongholdCommand2.class_243_1 = null;
        this.class_243_3 = null;
        JsonConfigurationUtil.CONST_4221.subscribe(this);
        return ContextAction.calcString_94(findstrongholdCommand.plainSite_1780(2942, 0x2AEBEB5365699D4FL ^ l));
    }

    @Subscribe
    private void setEventEntityAdd(EventEntity$Add object) {
        block4: {
            Entity class_12972;
            Object object2;
            String string;
            long l;
            block3: {
                Entity class_12973;
                l = longValue ^ 0x69C142A63BA6L;
                string = yawCommand.getString();
                findstrongholdCommand findstrongholdCommand2 = object2;
                object2 = object;
                object = findstrongholdCommand2;
                Object object3 = object2;
                class_12972 = class_12973 = ((EventEntity)object3).getEntity();
                if (string == null) break block3;
                if (!(class_12972 instanceof EyeOfEnder)) break block4;
                class_12972 = class_12973;
            }
            object2 = (EyeOfEnder)class_12972;
            Vec3 VanillaChestLoot = ((findstrongholdCommand)object).Vec3;
            if (string != null) {
                if (VanillaChestLoot == null) {
                    Object object4 = object;
                    Object object5 = object2;
                    Object object6 = object2;
                    Object object7 = object2;
                    ((findstrongholdCommand)object4).Vec3 = new Vec3(((Entity)object5).method_23317(), ((Entity)object6).method_23318(), ((Entity)object7).method_23321());
                    return;
                }
                VanillaChestLoot = ((findstrongholdCommand)object).class_243_1;
            }
            if (VanillaChestLoot == null) {
                long cfr_ignored_0 = 0x54FD2DC5E227804EL ^ l;
                Object object8 = object;
                Object object9 = object2;
                Object object10 = object2;
                Object object11 = object2;
                ((findstrongholdCommand)object8).class_243_1 = new Vec3(((Entity)object9).method_23317(), ((Entity)object10).method_23318(), ((Entity)object11).method_23321());
                ChatUtils.print(PlayerMessage.calcString_112("8-\r \u001b$H6\t(\u001coFo"));
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                findstrongholdCommand.longValue = VectorUtil.calcUtil3_2(-6011713075394271507L, 6785396579162532326L, MethodHandles.lookup().lookupClass()).calcLong_10(17291362330157L);
                findstrongholdCommand.listOfObject = new Object[58];
                findstrongholdCommand.listOfString_2 = new String[58];
                findstrongholdCommand.doVoid_656();
                findstrongholdCommand.map = new HashMap<K, V>(13);
                var0 = findstrongholdCommand.longValue ^ 14550612763062L;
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
                var9_3 = new String[12];
                var7_4 = 0;
                var6_5 = "O\u00a9\u00f9\u009e7\u00b2k\u0097l\u0087\u00dd9.~\u00dc\u00e4\u00cao\u00c4)eruLH\u00bfu\u009d\u0001D0\u00f3\u00b12va\u00b0\u0097E:\u0006x\u00f8\f\u00ac\u0006\u00d8\u000b\u00ed\u00d0\u00a4\u00ba\u00ec\u00f7b9\u00cb<\u00bc\u00bd\u0087\u00f4\u0001\u00f9\u00ac\u00e5Z\u0005\u00ffl\u00be\u008c\t\u00aa\u0082\u0093\u00edn\u00ce\u00c0\u001eNTb\u00929\u00eb\u008c'=\u00fbl\u001e\u00dd\u000b\u00d9\u00cd \u00a5pp\u00f9\u00ef\u00a9\u0094=X\u00baOu,(\u0016\u00d3M\u00d9\u0082\u00cev~\u001d\u0094\u00f0\u0012\u00d9\u00fe\u00a4\u00d8cE \u0016)\u00ed\u00b1\u00da\u008a9\rdm\b\u008a^\u00b5\u0093\u00faL\u009c[\u000b\u00b8Y\u00a5\u00a8O\u00e9`6\u00f0\u00c5\u00aeM(\u0001gGY\u00df%\u00129\r\u001e\u00b1gM\u001a\"[\u00fe\u00bd\u00af\u000b6c\u008cp\u008f\u0088\u00b5\u00d6\u0097\u001ewq\u00844\u0015\u00c0\u00a6\u00d1`Mhe\u000b2\u00eb\u00cal\u00a6\te;\u001d\u00d1[X#I\u00e1+\u00e2Em\u0084p\u00fbG^\u0098\u0010\u0088\u001d',\u00ccrI,\u00d6\u00d1x\u00ebt`En\u0084\u001e\u008e\u000f\u00a0\u0004!y\u000e\u00fbu-\u00a4\u00e9[a/\u00c4\u00c3~\u00c5\u0094\u00dc{\u00b3t\u00ce\u00bd*\u00a5\u00c3\u00c4\u009c\u0099\u00b4\u0081\u00f8\u0088\u0095}tJ\u00fd\u00c9dS\u00bdh6Z\u009b\u00dc\t)\u0001\u00aa\u00a9\u001cW'(\u00a7j\u00cd9Aig\u009b\u001a\u00d8\u00a3\u00f1%A\u009c\u0018[t\u00106\u00bd$\n\u00c7Z\u00f4\u0015\u00ba\u00dd?\u00b6v\u00b3\u001d\u008dq\u00b3\u00c2\u001ef\u0018\u00c7\u00f3\u0087\u00e2\u00198\u00a0\u00b2f;\u0013\u00c9\u00fb\u0080x\u00f4\u00cd2\u0091j\u0094\u00c6\u0002\u00a5\u0018\u00f2?\u00ec\u00d3\u0003\u00ea\u0011\u00b8\u0096\u00e5\u00e8\u00a0n\u00cf\u009d\u00bc\u00a1\u0012\u0006\u00f5Q\u0003\u00fd9p\u000f\u000b\u00a47\u0098:k\u00f6B.,J\u001b\u0005\u0090h\u00f5\u009e\"\u00e2\u00f5\u00fb\u0088\u00de!\u00d5\u00b3\u001cg\u00b9\u0017\u00fa\u00d0v\u0083\u00da\u00d0\u00cej\u001d\u00b4\",\u00beo\u0092%+\u0085#E&\u00b2\u0099\u0082D\u000eo\u008aPWsq\u00b8\u00c3\u009cb\n\u00df\u00f6\u00f4\u0000\u008e\t\"\u0005E\u0080\u00bf\u00f8p(W\u00f7\\\fq\u00df\u0014\u00a0\u00d5n\u000e\u0095\u00c3\u0085\u00e3oh\u00c0f\u00a9\u00ef>\u00a3X\u00deZ\u00c2r!\u0099";
                var8_6 = "O\u00a9\u00f9\u009e7\u00b2k\u0097l\u0087\u00dd9.~\u00dc\u00e4\u00cao\u00c4)eruLH\u00bfu\u009d\u0001D0\u00f3\u00b12va\u00b0\u0097E:\u0006x\u00f8\f\u00ac\u0006\u00d8\u000b\u00ed\u00d0\u00a4\u00ba\u00ec\u00f7b9\u00cb<\u00bc\u00bd\u0087\u00f4\u0001\u00f9\u00ac\u00e5Z\u0005\u00ffl\u00be\u008c\t\u00aa\u0082\u0093\u00edn\u00ce\u00c0\u001eNTb\u00929\u00eb\u008c'=\u00fbl\u001e\u00dd\u000b\u00d9\u00cd \u00a5pp\u00f9\u00ef\u00a9\u0094=X\u00baOu,(\u0016\u00d3M\u00d9\u0082\u00cev~\u001d\u0094\u00f0\u0012\u00d9\u00fe\u00a4\u00d8cE \u0016)\u00ed\u00b1\u00da\u008a9\rdm\b\u008a^\u00b5\u0093\u00faL\u009c[\u000b\u00b8Y\u00a5\u00a8O\u00e9`6\u00f0\u00c5\u00aeM(\u0001gGY\u00df%\u00129\r\u001e\u00b1gM\u001a\"[\u00fe\u00bd\u00af\u000b6c\u008cp\u008f\u0088\u00b5\u00d6\u0097\u001ewq\u00844\u0015\u00c0\u00a6\u00d1`Mhe\u000b2\u00eb\u00cal\u00a6\te;\u001d\u00d1[X#I\u00e1+\u00e2Em\u0084p\u00fbG^\u0098\u0010\u0088\u001d',\u00ccrI,\u00d6\u00d1x\u00ebt`En\u0084\u001e\u008e\u000f\u00a0\u0004!y\u000e\u00fbu-\u00a4\u00e9[a/\u00c4\u00c3~\u00c5\u0094\u00dc{\u00b3t\u00ce\u00bd*\u00a5\u00c3\u00c4\u009c\u0099\u00b4\u0081\u00f8\u0088\u0095}tJ\u00fd\u00c9dS\u00bdh6Z\u009b\u00dc\t)\u0001\u00aa\u00a9\u001cW'(\u00a7j\u00cd9Aig\u009b\u001a\u00d8\u00a3\u00f1%A\u009c\u0018[t\u00106\u00bd$\n\u00c7Z\u00f4\u0015\u00ba\u00dd?\u00b6v\u00b3\u001d\u008dq\u00b3\u00c2\u001ef\u0018\u00c7\u00f3\u0087\u00e2\u00198\u00a0\u00b2f;\u0013\u00c9\u00fb\u0080x\u00f4\u00cd2\u0091j\u0094\u00c6\u0002\u00a5\u0018\u00f2?\u00ec\u00d3\u0003\u00ea\u0011\u00b8\u0096\u00e5\u00e8\u00a0n\u00cf\u009d\u00bc\u00a1\u0012\u0006\u00f5Q\u0003\u00fd9p\u000f\u000b\u00a47\u0098:k\u00f6B.,J\u001b\u0005\u0090h\u00f5\u009e\"\u00e2\u00f5\u00fb\u0088\u00de!\u00d5\u00b3\u001cg\u00b9\u0017\u00fa\u00d0v\u0083\u00da\u00d0\u00cej\u001d\u00b4\",\u00beo\u0092%+\u0085#E&\u00b2\u0099\u0082D\u000eo\u008aPWsq\u00b8\u00c3\u009cb\n\u00df\u00f6\u00f4\u0000\u008e\t\"\u0005E\u0080\u00bf\u00f8p(W\u00f7\\\fq\u00df\u0014\u00a0\u00d5n\u000e\u0095\u00c3\u0085\u00e3oh\u00c0f\u00a9\u00ef>\u00a3X\u00deZ\u00c2r!\u0099".length();
                var5_7 = 24;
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
                    var9_3[var7_4++] = findstrongholdCommand.calcString_573(var10_9).intern();
                    if ((var4_8 += var5_7) < var8_6) {
                        var5_7 = var6_5.charAt(var4_8);
                        ** continue;
                    }
                    var6_5 = "\u00d8\u0016I\u00a3\u00bd\u00ecQt\u001f'\u009b\u009a\u00a5\u00b0_Y\u00cb\u00ea\u00c1\u0086\u0011x\u0002\u007f=\f\u0085'\u00bf\u00a8\u00c7@X2\u0012*\u0005\u00fc2\rsZb\u00ee\u0095\u00bb\u0002\u0013\u0016\u00d6\u00f6K\u00aa\u0000=\\\u0089\b\u000f\u00ea\u00a5g\u0014\u00f6P\u00fd\u0096\u001as\u0088\r\u001e\u00f6\u00b1A\u00f9\u00e3M\u00fd\u00c9\u008er\u00f0c\u0086\u0095\u001b.\u00fd\u00a1\u00f9\u0095\u00a8\t\u001c\u0010,\u0001\u0014\u00cc<\u00b0y\u00ef\u00f3|#[q\u00c2\u0016>\u00e9\u0093xoj\u000f\u00a0\u000e\u0014";
                    var8_6 = "\u00d8\u0016I\u00a3\u00bd\u00ecQt\u001f'\u009b\u009a\u00a5\u00b0_Y\u00cb\u00ea\u00c1\u0086\u0011x\u0002\u007f=\f\u0085'\u00bf\u00a8\u00c7@X2\u0012*\u0005\u00fc2\rsZb\u00ee\u0095\u00bb\u0002\u0013\u0016\u00d6\u00f6K\u00aa\u0000=\\\u0089\b\u000f\u00ea\u00a5g\u0014\u00f6P\u00fd\u0096\u001as\u0088\r\u001e\u00f6\u00b1A\u00f9\u00e3M\u00fd\u00c9\u008er\u00f0c\u0086\u0095\u001b.\u00fd\u00a1\u00f9\u0095\u00a8\t\u001c\u0010,\u0001\u0014\u00cc<\u00b0y\u00ef\u00f3|#[q\u00c2\u0016>\u00e9\u0093xoj\u000f\u00a0\u000e\u0014".length();
                    var5_7 = 32;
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
                    var9_3[var7_4++] = findstrongholdCommand.calcString_573(var10_9).intern();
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
        findstrongholdCommand.listOfString = var9_3;
        findstrongholdCommand.listOfString_1 = new String[12];
        findstrongholdCommand.listOfString_2[7] = "java/lang/Double";
        findstrongholdCommand.listOfString_2[10] = "java/lang/Void";
        findstrongholdCommand.listOfString_2[16] = "java/lang/Integer";
        findstrongholdCommand.listOfString_2[18] = "java/lang/Boolean";
    }

    private static IdentifierException calcclass_151_302(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }

    private static String calcString_573(byte[] byArray) {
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

    private static String calcString_574(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x561A;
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
            findstrongholdCommand.listOfString_1[n2] = findstrongholdCommand.calcString_573(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return listOfString_1[n2];
    }

    private static Object calcObject_779(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = findstrongholdCommand.calcString_574(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite calcCallSite_878(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int calcInt_783(long l, long l2) {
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
            case 0 -> 12;
            case 1 -> 43;
            case 2 -> 1;
            case 3 -> 41;
            case 4 -> 53;
            case 5 -> 34;
            case 6 -> 36;
            case 7 -> 2;
            case 8 -> 59;
            case 9 -> 6;
            case 10 -> 5;
            case 11 -> 31;
            case 12 -> 47;
            case 13 -> 49;
            case 14 -> 11;
            case 15 -> 63;
            case 16 -> 44;
            case 17 -> 18;
            case 18 -> 17;
            case 19 -> 8;
            case 20 -> 38;
            case 21 -> 27;
            case 22 -> 7;
            case 23 -> 30;
            case 24 -> 15;
            case 25 -> 16;
            case 26 -> 61;
            case 27 -> 54;
            case 28 -> 29;
            case 29 -> 23;
            case 30 -> 33;
            case 31 -> 40;
            case 32 -> 45;
            case 33 -> 57;
            case 34 -> 3;
            case 35 -> 24;
            case 36 -> 10;
            case 37 -> 50;
            case 38 -> 35;
            case 39 -> 55;
            case 40 -> 26;
            case 41 -> 0;
            case 42 -> 28;
            case 43 -> 9;
            case 44 -> 46;
            case 45 -> 37;
            case 46 -> 19;
            case 47 -> 56;
            case 48 -> 42;
            case 49 -> 4;
            case 50 -> 13;
            case 51 -> 62;
            case 52 -> 60;
            case 53 -> 58;
            case 54 -> 21;
            case 55 -> 22;
            case 56 -> 14;
            case 57 -> 48;
            case 58 -> 39;
            case 59 -> 25;
            case 60 -> 51;
            case 61 -> 20;
            case 62 -> 52;
            default -> 32;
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
        findstrongholdCommand.listOfString_2[n3] = new String(cArray);
        return n3;
    }

    private static void doVoid_656() {
        Object[] objectArray = listOfObject;
        listOfObject[0] = "7u>RN\u0001+o<\u000eT\u0015;lw\u001fP\u001d=i-R]\u00041)<\nY\u001a,tw\u000bS\u00064cw9J\u00116s\u001c\u0012H\u001d,~";
        objectArray[1] = "&%2\u0011\u0014U&%%M\u0018Z<n%S\u0018O;\u001fw\r@\u000b";
        objectArray[2] = "\u001e\u001f\u007f\u0011n=\u0002\u0005}Mt)\u0012\u00066\\p!\u0014\u0003l\u0011u%\u0001\u00016\u026d";
        objectArray[3] = "i!s+j~i!dwfqsjdifdt\u001b514";
        objectArray[4] = "WZCiNrK@A5Tf[C\n$Pn]FPi]wQ\u0006Q3UkK\u0006K%Vb[\\WilkYQA5qbK[E Y";
        objectArray[5] = "@,\fb,+K#\u001d-Q3X$\u0014d";
        objectArray[6] = "N\u0012\u00146\u000f[N\u0012\u0003j\u0003TTY\u0003t\u0003AS(Q.U\u0000";
        objectArray[7] = Double.TYPE;
        findstrongholdCommand.listOfString_2[7] = "java/lang/Double";
        objectArray[8] = "k6%-Ehk62qIgq}2oIrv\f`6\u0019";
        objectArray[9] = "\u001bw\u0015b\u0000\u001e\u0007m\u0017>\u001a\n\u0017n\\/\u001e\u0002\u0011k\u0006b\u0013\u001b\u001d+\u00078\u001b\u0007\u0007+1$\u0013\u001f!q\u001b \u0001";
        objectArray[10] = Void.TYPE;
        findstrongholdCommand.listOfString_2[10] = "java/lang/Void";
        objectArray[11] = "3O\u001ekmU/U\u001c7wA?VW&sI9S\rkvM,QW\u017d";
        objectArray[12] = "A\u001e \u000b\u0012\u0016]\u0004\"W\b\u0002M\u0007iF\u000f\u0011KB$J\r\u000eO\u0002#\u000b!\u0001]\u00185D\u0003\u0017m\u0003*H\u0001\rJ";
        objectArray[13] = "\u0015V)dT\u0001`v\"kEN\u001dn1lL\u0007u";
        objectArray[14] = "\u0019N3\\T\"\u0005T1\u0000N6\u0015Wz\u0011J>\u0013R \\G'\u001f\u0012!\u001b\b \u001fR0\u001dQy\u0015S:\u0006C/\u0002\u0012\u0017\u001dH#\u0013D 3E#\u001fS:";
        objectArray[15] = "(\n\u0004\u00057\u0006#\u0005\u0015JP\u00046\u000e\u0015\u0001k";
        objectArray[16] = Integer.TYPE;
        findstrongholdCommand.listOfString_2[16] = "java/lang/Integer";
        objectArray[17] = "c4Uc<=h;D,V>|7Og";
        objectArray[18] = Boolean.TYPE;
        findstrongholdCommand.listOfString_2[18] = "java/lang/Boolean";
        objectArray[19] = "$\u0007iT\u0011b8\u001dk\b\u000bv(\u001e \u0019\fe.[k\f\u0006y?[K\f\u0006y?7{\t";
        objectArray[20] = "\\`I\"VkWoXm7e\\d\\7";
        objectArray[21] = "p[\u001c\u0018\tS\u0005{\u0017\u0017\u0018\u001cdu\u001c\u001c\u001cF\u0010";
        objectArray[22] = "\u0012\u001eE+\u0014p\u000e\u0004Gw\u000ed\u001e\u0007\ff\nl\u0018\u0002V+\u0439";
        objectArray[23] = "^<\u007f#h3B&}\u007fr'R%6nu4T`mys*B`Uln.d:qai";
        objectArray[24] = "j&";
        objectArray[25] = "d\"";
        objectArray[26] = "}\u0012";
        objectArray[27] = "\u0019XaqO>\u0019Xv-C1\u0003\u0013v3C$\u0004b&n\u0012";
        objectArray[28] = "|Lj>\u0005A|L}b\tNf\u0007}|\t[av)$^";
        objectArray[29] = "Mvw\r\u001dqMv`Q\u0011~W=`O\u0011kPL5\u0010H";
        objectArray[30] = "-'\bD')1=\n\u0018==!>A\t95';\u001bD4,+{(\u0006:>#9\u001c";
        objectArray[31] = "]\rX\n~bQHMf*6O~R\u001a$'B3K\u0004|<IYZ\u001a8[";
        objectArray[32] = "e^7\u001b\u0004\u0005uQ'I>\u0001eK#\u0019y\u0011\fE>\u000eDC7Q<\u0018D\u007fe^7\u001b\u0004\u0005uQ'I>";
        objectArray[33] = "1`\u0002Wq1#d\u001b@\u0011v p\u0012Ekl7wiC h#\"\f\u0017ip`\u001aV@q|lw\u0012\u0014wf]";
        objectArray[34] = "E\u001a)N!H\u0016\u0011,D\u001a\u0017FF3RM@\u0018\u0011k>x\u000bFKkGu\u001dX\u001a";
        objectArray[35] = "\u0003:4:\u0012u\u0019c:2b(\u0013@!\u0017bt\u0003t9oR)\u000fi+Q\t)\n=/=\u0013xRkH";
        objectArray[36] = "\u001e\u00125\u0012D(V\b>\u0003ty$T%S\u001e<]^;QMU\u001f\u001dn\u0000\u001d,\u0015\u0003lSt";
        objectArray[37] = "r-%\u0015E\u0014%9iS8\u001cKo%\u001f_\u000f/8o\u0013Yuv fIB\u0011!jjO8";
        objectArray[38] = "*jEJw\u000bya@@LT)6_V\u001b\u0003vk\u0004:/\u0005t1GZ(\u00064?";
        objectArray[39] = "\fMn>\u0003q\u0016\u0014`6s,\u001c0t;\u0012+\u0006\r\u007fUN&\u0015\u0000,e\u0013*\b\u0012\u0012>\u0013/\\\u0016~$Bw\nq";
        objectArray[40] = "+se;3B9w|,S\u0003!rs((\u0015=hd/S\u0013vlpz6G?t3Bl\u0010'x?/(D!b\u000e";
        objectArray[41] = "\u00167r}\u0002\u0004Bpmdz\u02ef&0q!\u0010\t_:o#C`";
        objectArray[42] = ">YpYt\u001f5\u0010|DD\u0014e\u0005jN\u0013C?U6\"y\u0011v\u00190\u0012$\u001dk\u000b";
        objectArray[43] = "`\u000edH8?e\u001bnP\u0000\u051b\u000e\u0005xGy=2\u0017|^n";
        objectArray[44] = "\u007fW\u001f/\u0004qm\tE5y&yS\u00114\u001d$lZ;/\u0005 jL\u0017\"\u0005,wQz(F!,\tK$\u0018s(7\u001bv\u0015q.\u0006\u0017(Gu\u0010VE%Es!Z\u001bwAM";
        objectArray[45] = "a_\u001e\u000e[[6KRH&^X\u001a]K]\n=\u0011\u0014G@";
        objectArray[46] = "I{\"\\NaB2.A~j\u0012'8K)=Hwf'Co\u0001;b\u0017\u001ec\u001c)";
        objectArray[47] = "7\u0005ra#S`\u0011>'^\u04a0\u000e@1$%\u0002kKx(8";
        objectArray[48] = "k=W3*3fpQu\u0016c7-s+wc ,AO';0.^+k7k+:pxj*pW4,l0A";
        objectArray[49] = "N\u00009dL\u0011[\u000f\u007f6%E'WueO\u0000^]kg\u001ci\u001c\u001e>6L\u0010\u0016\u0000<e%";
        objectArray[50] = "2(\u0010G7wd \u001b\u0012N(c,\u001aE\"\u001a4kA\u001bqM3;\bSp}n7\u0015AN";
        objectArray[51] = "-\u001f6y\u0010R{\u0017=,i\r|\u001b<{\u0005?+\\g&Ph,\f.mWXq\u00003\u007fi";
        objectArray[52] = "X8[0\u001fh\u000f,\u0017vb\u027da}\u0018u\u00199\u0004vQy\u0004";
        objectArray[53] = "9|UG\u001dPnh\u0019\u0001`\u0139\u00009\u0016\u0002\u001b\u0001e2_\u000e\u0006";
        objectArray[54] = "CYy,\u000bn\u0018]y8m(\u0007A\"(mk\u000f\u0019.=\u0014a\u0011\u001b}TR>\u001dQu9\u0016j\u001bKD";
        objectArray[55] = "t\u001e\u0006oVf~\u0000\u0004<?q(\u0016ZlC\u001ft\u001e\u0006oVf~\u0000\u0004<?r0\u001eO|\u000f!$\u001e[\u0005\u0004mv\u0006V|\u000estU?";
        objectArray[56] = "vd'H\u001ar{ .\u0004ql~\u001a)I\u000fy.+zB\ns";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "j'\u0014\u0015Q5</\u001f@(j;#\u001e\u0017DXldEI\u0018\u000fk4\f\u0001\u0016?68\u0011\u0013(";
    }

    private static Class calcClass_580(long l, long l2) {
        Class<?> clazz = null;
        int n = findstrongholdCommand.calcInt_783(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            findstrongholdCommand.listOfObject[n] = clazz = RenameBridge.forName(listOfString_2[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field calcField_1740(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1741(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field calcField_1742(long l, long l2) {
        int n = findstrongholdCommand.calcInt_783(l, l2);
        Object object = listOfObject[n];
        if (object instanceof String) {
            String string = listOfString_2[n];
            int n2 = string.indexOf(8);
            Class clazz = findstrongholdCommand.calcClass_580(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = findstrongholdCommand.calcClass_580(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = findstrongholdCommand.calcField_1740(clazz3, string2, clazz2)) != null) {
                    findstrongholdCommand.listOfObject[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = findstrongholdCommand.calcField_1741(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        findstrongholdCommand.listOfObject[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = findstrongholdCommand.calcClass_580(1449020911419149L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method calcMethod_1740(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1741(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method calcMethod_1742(long l, long l2) {
        int n = findstrongholdCommand.calcInt_783(l, l2);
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
                clazz3 = findstrongholdCommand.calcClass_580(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = findstrongholdCommand.calcClass_580(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = findstrongholdCommand.calcMethod_1740(clazz, string, clazz2, n2, classArray2)) != null) {
                        findstrongholdCommand.listOfObject[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = findstrongholdCommand.calcClass_580(1449020911419149L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = findstrongholdCommand.calcMethod_1741(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        findstrongholdCommand.listOfObject[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = findstrongholdCommand.calcClass_580(1449020911419149L, 0L);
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

    private static MethodHandle calcMethodHandle_580(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00e3' || c == '\u00fe' || c == '\u00e5' || c == '\u00da') {
                field = findstrongholdCommand.calcField_1742(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e3' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00fe' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == '\u00e5' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = findstrongholdCommand.calcMethod_1742(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fc' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object calcObject_780(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = findstrongholdCommand.calcMethodHandle_580(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite calcCallSite_879(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    private static /* synthetic */ String plainSite_1778(int n, long l) {
        CallSite callSite = siteCS_1778;
        if (callSite == null) {
            callSite = siteCS_1778 = findstrongholdCommand.calcCallSite_878(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    private static /* synthetic */ String plainSite_1780(int n, long l) {
        CallSite callSite = siteCS_1780;
        if (callSite == null) {
            callSite = siteCS_1780 = findstrongholdCommand.calcCallSite_878(MethodHandles.lookup(), "a", MethodType.fromMethodDescriptorString("(IJ)Ljava/lang/String;", null));
        }
        return callSite.getTarget().invokeExact(n, l);
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(findstrongholdCommand.class, "calcObject_779", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(findstrongholdCommand.class, "calcObject_780", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

