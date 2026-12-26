/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.world.entity.player.Input;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.EndFlashState;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.ChatVisiblity;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.HitResult;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.Tuple;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.screens.Screen;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.tags.TagKey;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.network.protocol.PacketType;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.client.DeltaTracker;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.JsonConfigurationUtil;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.MemFix;
import org.rusherhack.client.api.RenameBridge;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinClientInput;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.accessors.client.IMixinOptions;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent$DrawingBackgroundGraphicsAccess;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent$DrawingFocusedGraphicsAccess;
import org.rusherhack.client.api.accessors.render.IMixinLightTexture;
import org.rusherhack.client.api.accessors.world.IMixinLevel;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Move;
import org.rusherhack.client.api.events.client.input.EventMouse$Scroll;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.BlockHitResultUtil;
import org.rusherhack.client.impl.BlockPosUtil6;
import org.rusherhack.client.impl.BlockTweaks;
import org.rusherhack.client.impl.BlockUtil;
import org.rusherhack.client.impl.CipherUtil26;
import org.rusherhack.client.impl.CipherUtil5;
import org.rusherhack.client.impl.CommandDataUtil;
import org.rusherhack.client.impl.CommandExceptionUtil3;
import org.rusherhack.client.impl.ContextActionUtil2;
import org.rusherhack.client.impl.DrawModeUtil2;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.client.impl.ElementBaseUtil4;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.client.impl.ExtraChat;
import org.rusherhack.client.impl.ExtraTabMode2;
import org.rusherhack.client.impl.Freecam;
import org.rusherhack.client.impl.IKeyUtil;
import org.rusherhack.client.impl.NoRender;
import org.rusherhack.client.impl.PairUtil3;
import org.rusherhack.client.impl.PingSpoof;
import org.rusherhack.client.impl.PlayerInputUtil2;
import org.rusherhack.client.impl.PlayerInputUtil5;
import org.rusherhack.client.impl.PlayerviewHudElement;
import org.rusherhack.client.impl.ReachMode;
import org.rusherhack.client.impl.ScrollbarUtil2;
import org.rusherhack.client.impl.ServerboundContainerClickPacketUtil;
import org.rusherhack.client.impl.ServerboundContainerClosePacketUtil;
import org.rusherhack.client.impl.ServerboundPaddleBoatPacketUtil;
import org.rusherhack.client.impl.SettingUtil3;
import org.rusherhack.client.impl.StringCaptureUtil;
import org.rusherhack.client.impl.Timer;
import org.rusherhack.client.impl.TimerUtil3;
import org.rusherhack.client.impl.ToggleableModuleUtil2;
import org.rusherhack.client.impl.ToggleableModuleUtil6;
import org.rusherhack.client.impl.VectorUtil;
import org.rusherhack.client.impl.VersionUtil;
import org.rusherhack.client.impl.VersionUtil4;
import org.rusherhack.client.impl.ViewModel;
import org.rusherhack.client.impl.WindowViewHandlerBaseUtil;
import org.rusherhack.client.impl.events.game.Event;
import org.rusherhack.client.impl.events.game.Event2;
import org.rusherhack.client.impl.events.game.EventBlock;
import org.rusherhack.client.impl.events.game.EventBlock2;
import org.rusherhack.client.impl.events.game.EventBlockPosBlockState;
import org.rusherhack.client.impl.events.game.EventEntity;
import org.rusherhack.client.impl.events.game.EventItemStack;
import org.rusherhack.client.impl.events.game.EventItemStackLivingEntity;
import org.rusherhack.client.impl.events.game.EventLivingEntity;
import org.rusherhack.client.impl.events.game.EventNativeImage;
import org.rusherhack.client.impl.events.game.EventPayload;
import org.rusherhack.client.impl.events.game.EventPayload2;
import org.rusherhack.client.impl.events.game.EventPayload4;
import org.rusherhack.client.impl.events.game.EventPayload5;
import org.rusherhack.client.impl.events.game.EventPayload6;
import org.rusherhack.client.impl.events.game.EventPayload7;
import org.rusherhack.client.impl.events.game.EventPlayerInfoPlayerSkin;
import org.rusherhack.client.impl.events.game.EventServerAddressServerData;
import org.rusherhack.client.impl.events.game.RAINSNOWTHUNDERMode;
import org.rusherhack.client.impl.events.game.UnsupportedOperationExceptionUtil;
import org.rusherhack.client.impl.events.game.UnsupportedOperationExceptionUtil2;
import org.rusherhack.client.impl.events.game.VoidUtil;
import org.rusherhack.client.impl.events.game.WATERENTITYMode;
import org.rusherhack.client.impl.events.game.render.EventClientTooltipPositionerGuiGraphics;
import org.rusherhack.client.impl.events.game.render.EventEditBoxGuiGraphics;
import org.rusherhack.client.impl.events.game.render.EventGuiGraphics;
import org.rusherhack.client.impl.events.game.render.EventGuiGraphics2;
import org.rusherhack.client.impl.events.game.render.EventGuiGraphicsGuiMessageLine;
import org.rusherhack.client.impl.events.game.render.EventGuiGraphicsItemStack;
import org.rusherhack.client.impl.events.game.render.EventGuiGraphicsSlot;
import org.rusherhack.client.impl.events.game.render.EventGuiMessageLineGuiGraphics;
import org.rusherhack.client.impl.events.game.render.EventHumanoidArmPoseStack;
import org.rusherhack.client.impl.events.game.render.EventPayload3;
import org.rusherhack.client.impl.events.game.render.EventPoseStackSubmitNodeCollector;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.events.game.render.Mode;
import org.rusherhack.client.impl.events.game.render.StringBufferUtil2;
import org.rusherhack.client.impl.events.game.render.StringBufferUtil3;
import org.rusherhack.client.impl.events.game.render.Util;
import org.rusherhack.client.impl.events.game.render.Util2;
import org.rusherhack.client.impl.events.game.render.Util3;
import org.rusherhack.client.impl.events.game.render.Util4;
import org.rusherhack.client.impl.events.game.render.Util5;
import org.rusherhack.client.impl.render.CameraRenderStateUtil;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.mixin.StringBufferUtil;
import org.rusherhack.mixin.duck.ExtBlockEntityRenderState;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class MixinHelper
implements Globals {
    private static boolean field;
    private static final boolean CONST;
    private static boolean field_0;
    public static boolean heap;
    private static Entity size;
    private static final HashMap<String, Tuple<Runnable, Runnable>> CONST_3;
    private static boolean WATER_BORDER;
    private static double DANGER_OTHER;
    private static double LEAVES;
    private static double OPEN;
    public static Color DOOR_IRON_CLOSED;
    public static boolean DANGER_FIRE;
    private static Entity FENCE;
    private static float field_11;
    private static boolean WALKABLE;
    private static boolean malus;
    private static float LAVA;
    private static boolean DOOR_OPEN;
    private static String[] BREACH;
    private static final long classSeed;
    private static final String[] startupNames;
    private static final String[] startupDescriptions;
    private static final Map mixinCache;
    private static final long[] mixinSeeds;
    private static final Integer[] mixinFlags;
    private static final Map memberCache;
    private static final Object[] cacheEntries;
    private static final String[] cacheNames;
    private static final String gPJN = "803cc37e68e9bdab3d82a87d802b6b4114816b03";

    public static void onEntityFallOnBlock(Entity object, Block class_22482) {
        long l = classSeed ^ 0x3206A50FC66CL;
        Entity class_12972 = object;
        object = class_22482;
        class_22482 = class_12972;
        Minecraft class_3102 = Globals.Minecraft;
        Block class_22483 = class_22482;
        LocalPlayer class_7462 = class_3102.player;
        if (((Entity)class_22483).equals((Object)class_7462)) {
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
            object = new EventMove$FallOnBlock((Block)object, ((Entity)ChatTypeDecoration).method_18798());
            Stage stage = Stage.PRE;
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            Minecraft SaveAllCommand = Globals.Minecraft;
            Object object3 = object;
            Vec3 VanillaChestLoot = ((EventMove)object3).getMotion();
            LocalPlayer class_7464 = SaveAllCommand.player;
            ((Entity)class_7464).method_18799(VanillaChestLoot);
        }
    }

    public static void onEntityStep(Entity class_12972, double d, int n) {
        block3: {
            Entity class_12973;
            block2: {
                Entity class_12974;
                long l = classSeed ^ 0x12848ABC75D8L;
                String[] stringArray = MixinHelper.method();
                class_12973 = class_12974 = class_12972;
                if (stringArray != null) break block2;
                if (!(class_12973 instanceof LivingEntity)) break block3;
                class_12973 = class_12974;
            }
            class_12972 = (LivingEntity)class_12973;
            Stage stage = Stage.getStage(n);
            EventLivingEntity eventLivingEntity = new EventLivingEntity((LivingEntity)class_12972, (float)d);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)eventLivingEntity, stage);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean shouldTridentBoost() {
        long l = classSeed ^ 0x5794EC78A31EL;
        String[] stringArray = MixinHelper.method();
        ScrollbarUtil2 scrollbarUtil2 = ScrollbarUtil2.scrollbarUtil2;
        boolean bl = ((ToggleableModule)scrollbarUtil2).isToggled();
        if (stringArray != null) return bl;
        if (!bl) return false;
        ScrollbarUtil2 scrollbarUtil22 = ScrollbarUtil2.scrollbarUtil2;
        BooleanSetting booleanSetting = scrollbarUtil22.booleanSetting_1;
        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
        bl = bl2;
        if (stringArray != null) return bl;
        if (!bl) return false;
        return 5 >> 2;
    }

    public static void sendPacket(Packet<?> object, CallbackInfo callbackInfo, boolean bl) {
        block5: {
            Packet<?> class_25962;
            block4: {
                block2: {
                    Minecraft class_3102;
                    block3: {
                        long l = classSeed ^ 0x17D26099686CL;
                        String[] stringArray = MixinHelper.method();
                        class_25962 = object;
                        if (class_25962 == null) break block2;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        if (stringArray != null) break block3;
                        Minecraft SaveAllCommand = MonsterRoomFeature;
                        if (SaveAllCommand.player == null) break block2;
                        MonsterRoomFeature = class_3102 = Globals.Minecraft;
                    }
                    if (class_3102.level != null) break block4;
                }
                return;
            }
            Stage stage = bl ? Stage.POST : Stage.PRE;
            object = new EventPacket$Send(class_25962);
            Stage stage2 = stage;
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block5;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void setCallbackInfoReturnable(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x113A08AA0AF3L;
                String[] stringArray = MixinHelper.method();
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                bl = ((ToggleableModule)commandExceptionUtil3).isToggled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                CommandExceptionUtil3 commandExceptionUtil32 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting = commandExceptionUtil32.booleanSetting_9;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                Float f = Float.valueOf(1.0f);
                CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)f);
            }
        }
    }

    public static void spawnItemParticles(ItemStack object, CallbackInfo callbackInfo) {
        block1: {
            ItemStack class_17992;
            long l = classSeed ^ 0x25C1343035E8L;
            ItemStack class_17993 = class_17992 = object;
            DataComponentType class_93312 = DataComponents.FOOD;
            DataComponentMap class_93232 = class_17993.method_57353();
            if (!class_93232.method_57832(class_93312)) break block1;
            Object object2 = object = new Util();
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (((EventCancellable)object3).isCancelled()) {
                CallbackInfo callbackInfo2 = callbackInfo;
                callbackInfo2.cancel();
            }
        }
    }

    public static void onScreenInit(Screen object, List<Renderable> class_4372, int n, boolean bl) {
        block3: {
            block2: {
                long l = classSeed ^ 0x26533FD4C2D7L;
                Screen class_4373 = object;
                object = class_4372;
                class_4372 = class_4373;
                object = new EventScreen$BuildButtons(class_4372, (List<Renderable>)object);
                String[] stringArray = MixinHelper.method();
                if (stringArray != null) break block2;
                if (!bl) break block3;
                Stage stage = Stage.getStage(n);
                Object object2 = object;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            }
            return;
        }
        EventScreen$Initialize eventScreen$Initialize = new EventScreen$Initialize(class_4372);
        Stage stage = Stage.getStage(n);
        EventScreen$Initialize eventScreen$Initialize2 = eventScreen$Initialize;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventScreen$Initialize2, stage);
        Stage stage2 = Stage.getStage(n);
        Object object3 = object;
        EventBus eventBus2 = JsonConfigurationUtil.CONST_4221;
        eventBus2.post((org.rusherhack.core.event.type.Event)object3, stage2);
    }

    public static EndFlashState getEndFlashState(EndFlashState class_117432) {
        block5: {
            boolean bl;
            block6: {
                NoRender noRender;
                String[] stringArray;
                block4: {
                    long l = classSeed ^ 0x127358B20440L;
                    stringArray = MixinHelper.method();
                    noRender = NoRender.noRender;
                    if (stringArray != null) break block4;
                    if (noRender == null) break block5;
                    noRender = NoRender.noRender;
                }
                NoRender noRender2 = noRender;
                bl = ((ToggleableModule)noRender2).isToggled();
                if (stringArray != null) break block6;
                if (!bl) break block5;
                NoRender noRender3 = NoRender.noRender;
                BooleanSetting booleanSetting = noRender3.booleanSetting_34;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                return null;
            }
        }
        return class_117432;
    }

    public static boolean isUsingPortalGui() {
        long l = classSeed ^ 0x6EDF84478D6EL;
        PlayerInputUtil5 playerInputUtil5 = PlayerInputUtil5.playerInputUtil5;
        return ((ToggleableModule)playerInputUtil5).isToggled();
    }

    public static void onContainerClose(CallbackInfoReturnable<Boolean> object) {
        block0: {
            long l = classSeed ^ 0x4E2A44BEAFB4L;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable = object;
            Object object2 = object = new EventPayload2();
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            Boolean bl = (3 & 5) != 0;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
            callbackInfoReturnable2.setReturnValue((Object)bl);
        }
    }

    public static boolean shouldAddExplosionEffect() {
        long l = classSeed ^ 0x5D570B8F1F74L;
        Util5 util5 = new Util5();
        String[] stringArray = MixinHelper.method();
        Util5 util52 = util5;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(util52);
        String[] stringArray2 = stringArray;
        Util5 util53 = util5;
        boolean bl = ((EventCancellable)util53).isCancelled();
        if (stringArray2 == null) {
            if (!bl) {
                return (2 ^ 3) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public static boolean shouldCancelBaseFeatureRendering() {
        long l = classSeed ^ 0x6E376F04DC9FL;
        return heap;
    }

    public static void resizeDisplay() {
        long l = classSeed ^ 0x7F793D9609D3L;
        EventResizeDisplay eventResizeDisplay = new EventResizeDisplay();
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventResizeDisplay);
    }

    public static Object[] shouldRenderChatBackground(GuiMessage.class_7590 object, GuiGraphics class_3322, int n, int n2, int n3, int n4, int n5) {
        long l = classSeed ^ 0x2206AC985A49L;
        GuiMessage.class_7590 class_75902 = object;
        object = class_3322;
        class_3322 = class_75902;
        object = new EventGuiGraphicsGuiMessageLine((GuiMessage.class_7590)class_3322, (GuiGraphics)object, n, n2, n3, n4, n5);
        String[] stringArray = MixinHelper.method();
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
        Object[] objectArray = new Object[3];
        Object object3 = object;
        int n6 = ((EventCancellable)object3).isCancelled();
        if (stringArray == null) {
            n6 = n6 == 0 ? 5 >> 2 : 0;
        }
        objectArray[3 ^ 3] = n6 != 0;
        int[] nArray = new int[4];
        Object object4 = object;
        nArray[3 & 4] = ((EventGuiGraphicsGuiMessageLine)object4).getInt_30();
        int n7 = 4 ^ 5;
        Object object5 = object;
        nArray[n7] = ((EventGuiGraphicsGuiMessageLine)object5).getInt_31();
        Object object6 = object;
        nArray[2] = ((EventGuiGraphicsGuiMessageLine)object6).getInt_29();
        Object object7 = object;
        nArray[3] = ((EventGuiGraphicsGuiMessageLine)object7).getInt_27();
        objectArray[n7] = nArray;
        Object object8 = object;
        objectArray[2] = ((EventGuiGraphicsGuiMessageLine)object8).getInt_28();
        if (stringArray != null) {
            Setting.setBool_49(!Setting.isEnabled_2550());
        }
        return objectArray;
    }

    public static void onRenderBeaconBeam(CallbackInfo callbackInfo) {
        block3: {
            NoRender noRender;
            block2: {
                long l = classSeed ^ 0x178D06FEFCCAL;
                String[] stringArray = MixinHelper.method();
                noRender = NoRender.noRender;
                if (stringArray != null) break block2;
                NoRender noRender2 = noRender;
                if (!((ToggleableModule)noRender2).isToggled()) break block3;
                noRender = NoRender.noRender;
            }
            CallbackInfo callbackInfo2 = callbackInfo;
            NoRender noRender3 = noRender;
            noRender3.setCallbackInfo_2(callbackInfo2);
        }
    }

    public static boolean isUsingNoSlowSneak() {
        long l = classSeed ^ 0x1EA066145B16L;
        BlockPosUtil6 blockPosUtil6 = BlockPosUtil6.blockPosUtil6;
        return blockPosUtil6.isEnabled_1604();
    }

    public static void onRegisterPacket(PacketFlow class_25982, PacketType class_91452) {
        block2: {
            long l = classSeed ^ 0x13828648FF37L;
            String[] stringArray = MixinHelper.method();
            PacketFlow class_25983 = class_25982;
            class_25982 = class_91452;
            PacketType class_91453 = class_91452 = class_25983;
            PacketFlow class_25984 = PacketFlow.CLIENTBOUND;
            if (stringArray == null) {
                if (class_91453 == class_25984) {
                    PacketFlow class_25985 = class_25982;
                    CipherUtil26.setclass_9145_2((PacketType)class_25985);
                    return;
                }
                class_91453 = class_91452;
                class_25984 = PacketFlow.SERVERBOUND;
            }
            if (class_91453 != class_25984) break block2;
            PacketFlow class_25986 = class_25982;
            CipherUtil26.setclass_9145((PacketType)class_25986);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getTabListItemColor(Options ReplaceBlockFeature, int n) {
        long l = classSeed ^ 0x4AC42577D36EL;
        String[] stringArray = MixinHelper.method();
        int n2 = n;
        Options TriggerCommand = ReplaceBlockFeature;
        VersionUtil4 versionUtil4 = VersionUtil4.versionUtil4;
        int n3 = ((ToggleableModule)versionUtil4).isToggled();
        if (stringArray != null) return n3;
        if (n3 != 0) {
            VersionUtil4 versionUtil42 = VersionUtil4.versionUtil4;
            BooleanSetting booleanSetting = versionUtil42.booleanSetting_4;
            Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
            n3 = bl.booleanValue() ? 1 : 0;
            if (stringArray != null) return n3;
            if (n3 != 0) {
                VersionUtil4 versionUtil43 = VersionUtil4.versionUtil4;
                ColorSetting colorSetting = versionUtil43.colorSetting_1;
                return colorSetting.getValueRGB();
            }
        }
        int n4 = n2;
        Options ReplaceBlockConfiguration = TriggerCommand;
        n3 = ReplaceBlockConfiguration.method_19344(n4);
        return n3;
    }

    public static void onTick(int n) {
        Stage stage;
        int n2;
        block2: {
            int n3;
            long l;
            block3: {
                block5: {
                    Minecraft class_3102;
                    block4: {
                        l = classSeed ^ 0x7B7108E4B83AL;
                        String[] stringArray = MixinHelper.method();
                        n2 = n3 = n;
                        if (stringArray != null) break block2;
                        if (n2 != 0) break block3;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        if (stringArray != null) break block4;
                        Minecraft SaveAllCommand = MonsterRoomFeature;
                        if (SaveAllCommand.level == null) break block5;
                        MonsterRoomFeature = class_3102 = Globals.Minecraft;
                    }
                    if (class_3102.player != null) break block3;
                }
                return;
            }
            long cfr_ignored_0 = 0x396196A29AC5E68EL ^ l;
            String string = "\u001c\"\u001d?\u000b%\u00066\r<1#\u00074\u0005";
            String string2 = "rusherhack_tick";
            ProfilerFiller class_36952 = Profiler.method_64146();
            class_36952.method_15396(string2);
            n2 = n3;
        }
        Stage stage2 = stage = Stage.getStage(n2);
        EventUpdate eventUpdate = new EventUpdate();
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventUpdate, stage2);
        ProfilerFiller class_36953 = Profiler.method_64146();
        class_36953.method_15407();
    }

    public static void onGameShutdown() {
        long l = classSeed ^ 0x6380C02295A4L;
        JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
        jsonConfigurationUtil.doVoid_1132();
    }

    public static void addParticle(ParticleOptions callbackInfoReturnable, double d, double d2, double d3, CallbackInfoReturnable<Particle> callbackInfoReturnable2) {
        block0: {
            StringBufferUtil2 stringBufferUtil2;
            long l = classSeed ^ 0x63C44D3178E2L;
            CallbackInfoReturnable<Particle> callbackInfoReturnable3 = callbackInfoReturnable;
            callbackInfoReturnable = callbackInfoReturnable2;
            callbackInfoReturnable2 = callbackInfoReturnable3;
            StringBufferUtil2 stringBufferUtil22 = stringBufferUtil2 = new StringBufferUtil2((ParticleOptions)callbackInfoReturnable2, d, d2, d3);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(stringBufferUtil22);
            StringBufferUtil2 stringBufferUtil23 = stringBufferUtil2;
            if (!((EventCancellable)stringBufferUtil23).isCancelled()) break block0;
            Object var18_10 = null;
            CallbackInfoReturnable<Particle> callbackInfoReturnable4 = callbackInfoReturnable;
            callbackInfoReturnable4.setReturnValue(var18_10);
        }
    }

    public static void getMapDecorations(CallbackInfoReturnable<Iterable<MapDecoration>> callbackInfoReturnable) {
        block3: {
            NoRender noRender;
            block2: {
                long l = classSeed ^ 0x69A4CBCA9329L;
                String[] stringArray = MixinHelper.method();
                noRender = NoRender.noRender;
                if (stringArray != null) break block2;
                NoRender noRender2 = noRender;
                if (!((ToggleableModule)noRender2).isToggled()) break block3;
                noRender = NoRender.noRender;
            }
            CallbackInfoReturnable<Iterable<MapDecoration>> callbackInfoReturnable2 = callbackInfoReturnable;
            NoRender noRender3 = noRender;
            noRender3.setCallbackInfoReturnable(callbackInfoReturnable2);
        }
    }

    public static void onRenderTooltip(GuiGraphics object, List<ClientTooltipComponent> class_3322, int n, int n2, ClientTooltipPositioner class_80002, int n3, CallbackInfo callbackInfo) {
        block0: {
            long l = classSeed ^ 0x1E16C678AACL;
            GuiGraphics class_3323 = object;
            object = class_3322;
            class_3322 = class_3323;
            object = new EventClientTooltipPositionerGuiGraphics(class_3322, (List<ClientTooltipComponent>)object, n, n2, class_80002);
            Stage stage = Stage.getStage(n3);
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void getBlockCollisionShape(BlockPos object, BlockState class_26802, CollisionContext class_37262, CallbackInfoReturnable<VoxelShape> callbackInfoReturnable) {
        String[] stringArray;
        block7: {
            block5: {
                Minecraft class_3102;
                block6: {
                    long l = classSeed ^ 0x5F57F1E333B8L;
                    stringArray = MixinHelper.method();
                    BlockPos class_23382 = object;
                    object = class_26802;
                    class_26802 = class_23382;
                    if (!WATER_BORDER) break block5;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (stringArray != null) break block6;
                    Minecraft SaveAllCommand = MonsterRoomFeature;
                    if (SaveAllCommand.player == null) break block5;
                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                }
                if (class_3102.level != null) break block7;
            }
            return;
        }
        CallbackInfoReturnable<VoxelShape> callbackInfoReturnable2 = callbackInfoReturnable;
        Object object2 = object = new EventBlockPosBlockState((BlockPos)class_26802, (BlockState)object, class_37262, (VoxelShape)callbackInfoReturnable2.getReturnValue());
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
        if (stringArray == null) {
            Object object3 = object;
            if (((EventCancellable)object3).isCancelled()) {
                VoxelShape class_2652 = Shapes.method_1073();
                CallbackInfoReturnable<VoxelShape> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable3.setReturnValue((Object)class_2652);
                return;
            }
            Object object4 = object;
            VoxelShape class_2654 = ((EventBlockPosBlockState)object4).getclass_265();
            CallbackInfoReturnable<VoxelShape> callbackInfoReturnable4 = callbackInfoReturnable;
            callbackInfoReturnable4.setReturnValue((Object)class_2654);
        }
    }

    public static void multiTaskHook(int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block12: {
            int n2;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2;
            block11: {
                String[] stringArray;
                block10: {
                    int n3;
                    int n4;
                    block9: {
                        long l = classSeed ^ 0x3F5AB0948684L;
                        stringArray = MixinHelper.method();
                        callbackInfoReturnable2 = callbackInfoReturnable;
                        n4 = n;
                        ToggleableModuleUtil6 toggleableModuleUtil6 = ToggleableModuleUtil6.toggleableModuleUtil6;
                        n2 = ((ToggleableModule)toggleableModuleUtil6).isToggled();
                        if (stringArray == null) {
                            if (n2 == 0) {
                                return;
                            }
                            n2 = n4;
                        }
                        n3 = -1;
                        if (stringArray != null) break block9;
                        if (n2 == n3) {
                            WALKABLE = 2 ^ 3;
                            return;
                        }
                        n2 = n4;
                        if (stringArray != null) break block10;
                        n3 = 2 ^ 3;
                    }
                    if (n2 == n3) {
                        WALKABLE = 3 & 4;
                        return;
                    }
                    n2 = n4;
                }
                if (stringArray != null) break block11;
                if (n2 != 0) break block12;
                n2 = WALKABLE ? 1 : 0;
            }
            if (n2 != 0) {
                Boolean bl = 5 >> 3;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable2;
                callbackInfoReturnable3.setReturnValue((Object)bl);
            }
        }
    }

    public static EventRenderFog onSetupFog(FogRenderer.class_4596 class_45962, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        EventRenderFog eventRenderFog;
        long l = classSeed ^ 0x7A4F566F3D52L;
        float f11 = f;
        FogRenderer.class_4596 class_45963 = class_45962;
        EventRenderFog eventRenderFog2 = eventRenderFog = new EventRenderFog(class_45963, f5, f6, f7, f8, f9, f10, f11, f2, f3, f4);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventRenderFog2);
        return eventRenderFog;
    }

    public static void onRenderEntityState(Entity class_12972, float f, CallbackInfoReturnable<EntityRenderState> callbackInfoReturnable) {
        EventRenderEntity$State eventRenderEntity$State;
        long l = classSeed ^ 0x1C287AB6AA21L;
        float f2 = f;
        Entity class_12973 = class_12972;
        CallbackInfoReturnable<EntityRenderState> callbackInfoReturnable2 = callbackInfoReturnable;
        EventRenderEntity$State eventRenderEntity$State2 = eventRenderEntity$State = new EventRenderEntity$State(class_12973, (EntityRenderState)callbackInfoReturnable2.getReturnValue(), f2);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventRenderEntity$State2);
    }

    public static void onHitBlock(BlockPos object, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n) {
        block3: {
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2;
            block4: {
                boolean bl;
                block2: {
                    long l = classSeed ^ 0xB3D595080A1L;
                    BlockPos class_23382 = object;
                    object = class_23502;
                    class_23502 = class_23382;
                    object = new org.rusherhack.client.impl.events.game.StringBufferUtil((BlockPos)class_23502, (Direction)object);
                    String[] stringArray = MixinHelper.method();
                    Stage stage = Stage.getStage(n);
                    Object object2 = object;
                    EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                    eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
                    Object object3 = object;
                    bl = ((EventCancellable)object3).isCancelled();
                    if (stringArray != null) break block2;
                    if (!bl) break block3;
                    callbackInfoReturnable2 = callbackInfoReturnable;
                    if (stringArray != null) break block4;
                    CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable2;
                    bl = ((CallbackInfo)callbackInfoReturnable3).isCancellable();
                }
                if (!bl) break block3;
                callbackInfoReturnable2 = callbackInfoReturnable;
            }
            Boolean bl = (3 & 5) != 0;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable2;
            callbackInfoReturnable4.setReturnValue((Object)bl);
        }
    }

    public static boolean isSpectator(boolean bl) {
        EventPayload3 eventPayload3;
        boolean bl2;
        String[] stringArray;
        block6: {
            boolean bl3;
            block5: {
                long l = classSeed ^ 0x1A9597F1D247L;
                stringArray = MixinHelper.method();
                bl2 = bl;
                bl3 = CONST;
                if (stringArray != null) break block5;
                if (!bl3) break block6;
                bl3 = bl2;
            }
            return bl3;
        }
        EventPayload3 eventPayload32 = eventPayload3 = new EventPayload3();
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventPayload32);
        EventPayload3 eventPayload33 = eventPayload3;
        boolean bl4 = ((EventCancellable)eventPayload33).isCancelled();
        if (stringArray == null) {
            if (bl4) {
                return (4 ^ 5) != 0;
            }
            bl4 = bl2;
        }
        return bl4;
    }

    public static void onCameraSetup(Camera object, Entity class_12972, int n) {
        block5: {
            int n2;
            int n3;
            block2: {
                block3: {
                    Entity class_12973;
                    block4: {
                        long l = classSeed ^ 0x25553ADAA833L;
                        Camera class_41842 = object;
                        String[] stringArray = MixinHelper.method();
                        object = new StringBufferUtil3(class_41842, class_12972);
                        Stage stage = Stage.getStage(n);
                        Object object2 = object;
                        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
                        String[] stringArray2 = stringArray;
                        n3 = n;
                        n2 = -1;
                        if (stringArray2 != null) break block2;
                        if (n3 != n2) break block3;
                        Object object3 = object;
                        class_12973 = ((StringBufferUtil3)object3).getclass_1297();
                        if (stringArray2 != null) break block4;
                        if (class_12973 == class_12972) break block5;
                        Minecraft class_3102 = Globals.Minecraft;
                        class_12973 = class_3102.method_1560();
                    }
                    FENCE = class_12973;
                    Object object4 = object;
                    Entity class_12974 = ((StringBufferUtil3)object4).getclass_1297();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    MonsterRoomFeature.method_1504(class_12974);
                    return;
                }
                n3 = n;
                n2 = 3 & 5;
            }
            if (n3 != n2 || FENCE == null) break block5;
            Entity class_12975 = FENCE;
            Minecraft SaveAllCommand = Globals.Minecraft;
            SaveAllCommand.method_1504(class_12975);
            FENCE = null;
        }
    }

    public static void getMaxInventoryArmorSlotStackSize(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block2: {
            boolean bl;
            long l;
            block1: {
                l = classSeed ^ 0x2DF3C1F04F40L;
                String[] stringArray = MixinHelper.method();
                ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil = ServerboundContainerClosePacketUtil.serverboundContainerClosePacketUtil;
                bl = ((ToggleableModule)serverboundContainerClosePacketUtil).isToggled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil2 = ServerboundContainerClosePacketUtil.serverboundContainerClosePacketUtil;
                BooleanSetting booleanSetting = serverboundContainerClosePacketUtil2.booleanSetting_1;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                long cfr_ignored_0 = 0x7DB4EFB0AEDCD418L ^ l;
                Integer n = 64;
                CallbackInfoReturnable<Integer> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)n);
            }
        }
    }

    public static void preStupidArrowKeyShitInScreens(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block3: {
            ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil;
            block2: {
                long l = classSeed ^ 0x3D2FEB08F85BL;
                String[] stringArray = MixinHelper.method();
                serverboundContainerClickPacketUtil = ServerboundContainerClickPacketUtil.serverboundContainerClickPacketUtil;
                if (stringArray != null) break block2;
                ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil2 = serverboundContainerClickPacketUtil;
                if (!((ToggleableModule)serverboundContainerClickPacketUtil2).isToggled()) break block3;
                serverboundContainerClickPacketUtil = ServerboundContainerClickPacketUtil.serverboundContainerClickPacketUtil;
            }
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
            ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil3 = serverboundContainerClickPacketUtil;
            serverboundContainerClickPacketUtil3.setCallbackInfoReturnable(callbackInfoReturnable2);
        }
    }

    public static void onScreenshot(NativeImage object, CallbackInfo callbackInfo) {
        block0: {
            long l = classSeed ^ 0x5DEABEA1E562L;
            NativeImage LootData = object;
            Object object2 = object = new EventNativeImage(LootData);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onUnloadChunk(int n, int n2, CallbackInfo callbackInfo) {
        long l = classSeed ^ 0x99AA2C2F5D5L;
        int n3 = n;
        n = n2;
        n2 = n3;
        EventChunk$Unload eventChunk$Unload = new EventChunk$Unload(new ChunkPos(n2, n));
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventChunk$Unload);
    }

    public static Entity getCurrentRenderEntity() {
        long l = classSeed ^ 0x1CC110A6E670L;
        return size;
    }

    public static void onEntityPushed(Entity class_12972, double d, double d2, double d3, CallbackInfo callbackInfo) {
        block1: {
            Event2 event2;
            long l = classSeed ^ 0x46F49E29A501L;
            Entity class_12973 = class_12972;
            class_12972 = callbackInfo;
            callbackInfo = class_12973;
            Minecraft class_3102 = Globals.Minecraft;
            CallbackInfo callbackInfo2 = callbackInfo;
            LocalPlayer class_7462 = class_3102.player;
            if (!((Entity)callbackInfo2).equals((Object)class_7462)) {
                return;
            }
            Event2 event22 = event2 = new Event2(WATERENTITYMode.ENTITY);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(event22);
            Event2 event23 = event2;
            if (!((EventCancellable)event23).isCancelled()) break block1;
            Entity class_12974 = class_12972;
            ((CallbackInfo)class_12974).cancel();
        }
    }

    public static void getDayTime(CallbackInfoReturnable<Long> callbackInfoReturnable) {
        block2: {
            DrawModeUtil2 drawModeUtil2;
            DrawModeUtil2 drawModeUtil22;
            block1: {
                long l = classSeed ^ 0x6E2CBFBA9755L;
                String[] stringArray = MixinHelper.method();
                drawModeUtil22 = DrawModeUtil2.drawModeUtil2;
                if (stringArray != null) break block1;
                if (drawModeUtil22 == null) break block2;
                drawModeUtil22 = DrawModeUtil2.drawModeUtil2;
            }
            if (((ToggleableModule)(drawModeUtil2 = drawModeUtil22)).isToggled()) {
                DrawModeUtil2 drawModeUtil23 = DrawModeUtil2.drawModeUtil2;
                Long l = drawModeUtil23.getLong_1();
                CallbackInfoReturnable<Long> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)l);
            }
        }
    }

    public static void onRender2D(GuiGraphics class_3322, float f, int n) {
        Stage stage;
        long l = classSeed ^ 0x6204CA91B07DL;
        int n2 = n;
        GuiGraphics class_3323 = class_3322;
        Stage stage2 = stage = Stage.getStage(n2);
        long cfr_ignored_0 = 0x6EE95744FEFC2A5EL ^ l;
        String string = "rusherhack_render2d_" + ((Enum)stage2).name();
        ProfilerFiller class_36952 = Profiler.method_64146();
        class_36952.method_15396(string);
        GuiGraphics PlayerList = class_3323;
        Matrix3x2fStack matrix3x2fStack = PlayerList.method_51448();
        matrix3x2fStack.pushMatrix();
        EventRender2D eventRender2D = new EventRender2D(class_3323, f);
        Stage stage3 = stage;
        EventRender2D eventRender2D2 = eventRender2D;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventRender2D2, stage3);
        GuiGraphics class_3325 = class_3323;
        Matrix3x2fStack matrix3x2fStack2 = class_3325.method_51448();
        matrix3x2fStack2.popMatrix();
        ProfilerFiller class_36953 = Profiler.method_64146();
        class_36953.method_15407();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static boolean onRenderEntity(Entity var0, EntityRenderState var1_1, double var2_2, double var4_3, double var6_4, PoseStack var8_5, SubmitNodeCollector var9_6, CallbackInfo var10_7, int var11_8) {
        block9: {
            var12_9 = MixinHelper.classSeed ^ 65619225312399L;
            var14_10 = MixinHelper.method();
            var17_11 = var0 /* !! */ ;
            v0 = var1_1;
            if (var14_10 != null) ** GOTO lbl8
            if (v0 instanceof LivingEntityRenderState) {
                v0 = var1_1;
lbl8:
                // 2 sources

                var24_14 = var16_12 = (LivingEntityRenderState)v0;
                v1 = var24_14.yRot;
            } else {
                v1 = 0.0f;
            }
            var15_15 = v1;
            v2 = var1_1;
            if (var14_10 != null) ** GOTO lbl17
            if (v2 instanceof ExtEntityRenderState) {
                v2 = var1_1;
lbl17:
                // 2 sources

                var0 /* !! */  = (ExtEntityRenderState)v2;
                var33_16 = var0 /* !! */ ;
                v3 = var33_16.rusherhack$getPartialTick();
            } else {
                v3 = 0.0f;
            }
            var16_13 = v3;
            var36_17 = var1_1;
            var0 /* !! */  = new EventRenderEntity(var17_11, var1_1, var2_2, var4_3, var6_4, var15_15, var16_13, var8_5, var9_6, var36_17.lightCoords);
            var41_18 = Stage.getStage(var11_8);
            var40_19 /* !! */  = var0 /* !! */ ;
            var39_20 = JsonConfigurationUtil.CONST_4221;
            var39_20.post((org.rusherhack.core.event.type.Event)var40_19 /* !! */ , var41_18);
            v4 = var11_8;
            v5 = -1;
            if (var14_10 != null) ** GOTO lbl42
            if (v4 == v5) {
                v6 /* !! */  = var0 /* !! */ ;
                MixinHelper.size = var17_11;
            } else {
                v4 = var11_8;
                v5 = 2 ^ 3;
lbl42:
                // 2 sources

                if (v4 == v5) {
                    MixinHelper.size = null;
                }
                v6 /* !! */  = var0 /* !! */ ;
            }
            var53_21 /* !! */  = v6 /* !! */ ;
            v7 = ((EventCancellable)var53_21 /* !! */ ).isCancelled();
            if (var14_10 == null) {
                if (v7) {
                    var59_22 = var10_7;
                    var59_22.cancel();
                }
                var65_23 /* !! */  = var0 /* !! */ ;
                v7 = ((EventRenderEntity)var65_23 /* !! */ ).shouldRenderModel();
            }
            if (Setting.isEnabled_2550()) break block9;
            var68_24 = new String[1];
            MixinHelper.preload(var68_24);
        }
        return v7;
    }

    /*
     * Unable to fully structure code
     */
    public static void onInteract(Player var0, Entity var1_1, EntityHitResult var2_2, InteractionHand var3_3, CallbackInfoReturnable<InteractionResult> var4_4, int var5_5) {
        block11: {
            block10: {
                var6_6 = MixinHelper.classSeed ^ 48846059470761L;
                var8_7 = MixinHelper.method();
                v0 = var0;
                var0 = var2_2;
                var10_8 = var2_2 = v0;
                v1 = ((Player)var10_8).method_21823();
                if (var0 == null) {
                    v2 = EventInteract$Action.INTERACT;
                    v3 = var0;
                } else {
                    v2 = EventInteract$Action.INTERACT_AT;
                    v3 = var0;
                }
                var9_9 = new EventInteract(var1_1, var3_3, v1, v2, (EntityHitResult)v3);
                var18_10 = Stage.getStage(var5_5);
                var17_11 = var9_9;
                var16_12 = JsonConfigurationUtil.CONST_4221;
                var16_12.post((org.rusherhack.core.event.type.Event)var17_11, var18_10);
                var21_13 = var9_9;
                v4 = ((EventCancellable)var21_13).isCancelled();
                if (var8_7 == null) {
                    if (v4 != 0) {
                        var28_14 = InteractionResult.FAIL;
                        var27_15 = var4_4;
                        var27_15.setReturnValue((Object)var28_14);
                        var31_16 = var27_15;
                        ((CallbackInfo)var31_16).cancel();
                        return;
                    }
                    v4 = var5_5;
                }
                v5 = -1;
                if (var8_7 != null) break block10;
                if (v4 != v5) break block11;
                var40_17 = var9_9;
                v4 = (int)var40_17.isUsingSecondaryAction();
                var43_18 = var2_2;
                v5 = (int)((Player)var43_18).method_21823();
            }
            if (v4 == v5) break block11;
            v6 = var0;
            if (var8_7 != null) ** GOTO lbl67
            if (v6 == null) {
                var55_19 = Globals.Minecraft;
                var58_20 = var55_19.player;
                var61_21 = var9_9;
                var66_22 = var3_3;
                var65_23 = var61_21.isUsingSecondaryAction();
                var64_24 = var1_1;
                var70_25 = ServerboundInteractPacket.method_34207((Entity)var64_24, (boolean)var65_23, (InteractionHand)var66_22);
                var69_26 = var58_20.connection;
                ((ClientCommonPacketListenerImpl)var69_26).method_52787((Packet)var70_25);
                var73_27 = Globals.Minecraft;
                var76_28 = var73_27.gameMode;
                if (var76_28.method_2920() == GameType.SPECTATOR) {
                    v7 = InteractionResult.PASS;
                } else {
                    var87_29 = var3_3;
                    var86_30 = var1_1;
                    var85_31 = var2_2;
                    v7 = ((Player)var85_31).method_7287(var86_30, var87_29);
                }
                var91_32 = v7;
                var90_33 = var4_4;
                var90_33.setReturnValue((Object)var91_32);
                v8 = var4_4;
            } else {
                v6 = var0;
lbl67:
                // 2 sources

                var94_34 = v6;
                var97_35 = var1_1;
                var100_36 = var1_1;
                var103_37 = var1_1;
                var111_38 = var103_37.method_23321();
                var109_39 = var100_36.method_23318();
                var107_40 = var97_35.method_23317();
                var106_41 = ((HitResult)var94_34).method_17784();
                var0 = var106_41.method_1023(var107_40, var109_39, var111_38);
                var115_42 = Globals.Minecraft;
                var118_43 = var115_42.player;
                var121_44 = var9_9;
                var127_45 = var0;
                var126_46 = var3_3;
                var125_47 = var121_44.isUsingSecondaryAction();
                var124_48 = var1_1;
                var131_49 = ServerboundInteractPacket.method_34208((Entity)var124_48, (boolean)var125_47, (InteractionHand)var126_46, (Vec3)((Vec3)var127_45));
                var130_50 = var118_43.connection;
                ((ClientCommonPacketListenerImpl)var130_50).method_52787((Packet)var131_49);
                var134_51 = Globals.Minecraft;
                var137_52 = var134_51.gameMode;
                if (var137_52.method_2920() == GameType.SPECTATOR) {
                    v9 = InteractionResult.PASS;
                } else {
                    var146_53 = var3_3;
                    var145_54 = var0;
                    var144_55 = var2_2;
                    var143_56 = var1_1;
                    v9 = var143_56.method_5664((Player)var144_55, (Vec3)var145_54, var146_53);
                }
                var150_57 = v9;
                var149_58 = var4_4;
                var149_58.setReturnValue((Object)var150_57);
                v8 = var4_4;
            }
            var153_59 = v8;
            ((CallbackInfo)var153_59).cancel();
            return;
        }
    }

    public static Vector4fc getGlintColorModulator(Vector4fc object, String string) {
        int n;
        block7: {
            block8: {
                block5: {
                    Object object2;
                    String[] stringArray;
                    long l;
                    block6: {
                        ContextActionUtil2 contextActionUtil2;
                        ContextActionUtil2 contextActionUtil22;
                        block4: {
                            l = classSeed ^ 0x1EBF6819BFC2L;
                            stringArray = MixinHelper.method();
                            Vector4fc vector4fc = object;
                            object = string;
                            string = vector4fc;
                            contextActionUtil22 = ContextActionUtil2.contextActionUtil2;
                            if (stringArray != null) break block4;
                            if (contextActionUtil22 == null) break block5;
                            contextActionUtil22 = ContextActionUtil2.contextActionUtil2;
                        }
                        if (!((ToggleableModule)(contextActionUtil2 = contextActionUtil22)).isToggled()) break block5;
                        object2 = object;
                        if (stringArray != null) break block6;
                        if (object2 == null) break block5;
                        object2 = object;
                    }
                    long cfr_ignored_0 = 0x7FD5CC72A006E737L ^ l;
                    String string2 = "\t;\u00079\u001a";
                    String string3 = "glint";
                    Object object3 = object2;
                    n = ((String)object3).contains(string3);
                    if (stringArray != null) break block7;
                    if (n != 0) break block8;
                }
                return string;
            }
            ColorSetting colorSetting = ContextActionUtil2.colorSetting;
            n = colorSetting.getValueRGB();
        }
        object = ColorUtils.getRGBA(n);
        BooleanSetting booleanSetting = ContextActionUtil2.CONST_2649;
        Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
        if (bl.booleanValue()) {
            return new Vector4f(0.35f + object[2 & 5] * 1.65f, 0.35f + object[4 ^ 5] * 1.65f, 0.35f + object[2] * 1.65f, (float)object[3]);
        }
        return new Vector4f((1.0f + object[5 >> 3]) * 0.5f, (1.0f + object[5 >> 2]) * 0.5f, (1.0f + object[2]) * 0.5f, (float)object[3]);
    }

    public static void onRenderHotbarItem(GuiGraphics class_3322, int n, int n2, float f, ItemStack class_17992, CallbackInfo callbackInfo, int n3) {
        long l = classSeed ^ 0x69B40B85B41EL;
        int n4 = n;
        GuiGraphics class_3323 = class_3322;
        EventGuiGraphicsItemStack eventGuiGraphicsItemStack = new EventGuiGraphicsItemStack(class_3323, n4, n2, f, class_17992);
        Stage stage = Stage.getStage(n3);
        EventGuiGraphicsItemStack eventGuiGraphicsItemStack2 = eventGuiGraphicsItemStack;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventGuiGraphicsItemStack2, stage);
    }

    public static Component onRenderEntityNametag(Entity object, Component class_25612, PoseStack class_45872, SubmitNodeCollector class_116592, int n, CallbackInfo callbackInfo, int n2) {
        long l = classSeed ^ 0x5546851DD742L;
        String[] stringArray = MixinHelper.method();
        Entity class_12972 = object;
        object = class_25612;
        class_25612 = class_12972;
        if (class_25612 == null) {
            return object;
        }
        object = new EventRenderEntity$Nametag((Entity)class_25612, (Component)object, class_45872, class_116592, n);
        Stage stage = Stage.getStage(n2);
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
        Object object3 = object;
        if (stringArray == null) {
            Object object4 = object3;
            if (((EventCancellable)object4).isCancelled()) {
                CallbackInfo callbackInfo2 = callbackInfo;
                callbackInfo2.cancel();
            }
            object3 = object;
        }
        Object object5 = object3;
        return ((EventRenderEntity$Nametag)object5).getDisplayName();
    }

    public static Entity getCameraEntityForPick(Minecraft class_3102) {
        block5: {
            boolean bl;
            block6: {
                Freecam freecam;
                String[] stringArray;
                block4: {
                    long l = classSeed ^ 0x22161A753E3DL;
                    stringArray = MixinHelper.method();
                    freecam = Freecam.freecam;
                    if (stringArray != null) break block4;
                    if (freecam == null) break block5;
                    freecam = Freecam.freecam;
                }
                Freecam freecam2 = freecam;
                bl = ((ToggleableModule)freecam2).isToggled();
                if (stringArray != null) break block6;
                if (!bl) break block5;
                Freecam freecam3 = Freecam.freecam;
                bl = freecam3.isEnabled_1459();
            }
            if (bl) {
                Minecraft MonsterRoomFeature = class_3102;
                return MonsterRoomFeature.player;
            }
        }
        Minecraft SaveAllCommand = class_3102;
        return SaveAllCommand.method_1560();
    }

    public static void loadWorld(boolean bl) {
        long l = classSeed ^ 0x38C2836BF226L;
        Stage stage = bl ? Stage.PRE : Stage.POST;
        EventLoadWorld eventLoadWorld = new EventLoadWorld();
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventLoadWorld, stage);
    }

    public static void getPlayerSkin(CallbackInfoReturnable<PlayerSkin> object, AbstractClientPlayer VecDeltaCodec, net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider) {
        block1: {
            long l = classSeed ^ 0x509301BC9394L;
            AbstractClientPlayer class_7423 = object;
            object = VecDeltaCodec;
            VecDeltaCodec = class_7423;
            if (ServerMetricsSamplersProvider == null) break block1;
            AbstractClientPlayer class_7424 = VecDeltaCodec;
            Object object2 = object = new EventPlayerInfoPlayerSkin((PlayerSkin)((CallbackInfoReturnable)class_7424).getReturnValue(), (AbstractClientPlayer)object, ServerMetricsSamplersProvider);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (((EventPlayerInfoPlayerSkin)object3).isEnabled_351()) {
                Object object4 = object;
                PlayerSkin class_86852 = ((EventPlayerInfoPlayerSkin)object4).getclass_8685();
                AbstractClientPlayer class_7425 = VecDeltaCodec;
                ((CallbackInfoReturnable)class_7425).setReturnValue((Object)class_86852);
            }
        }
    }

    public static void onCompleteUsingItem(LivingEntity object, ItemStack class_17992, int n) {
        long l = classSeed ^ 0x3A810C6F7D01L;
        LivingEntity class_13092 = object;
        object = class_17992;
        class_17992 = class_13092;
        object = new EventItemStackLivingEntity((LivingEntity)class_17992, (ItemStack)object);
        Stage stage = Stage.getStage(n);
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static double getEntityReach(double d) {
        long l = classSeed ^ 0x3953AAB53508L;
        String[] stringArray = MixinHelper.method();
        TimerUtil3 timerUtil3 = TimerUtil3.timerUtil3;
        int n = ((ToggleableModule)timerUtil3).isToggled();
        if (stringArray == null) {
            if (n == 0) {
                return d;
            }
            TimerUtil3 timerUtil32 = TimerUtil3.timerUtil3;
            EnumSetting<ReachMode> enumSetting = timerUtil32.enumSetting;
            ReachMode reachMode = (ReachMode)((Object)((Setting)enumSetting).getValue());
            n = StringBufferUtil.listOfInt[((Enum)reachMode).ordinal()];
        }
        switch (n) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                TimerUtil3 timerUtil33 = TimerUtil3.timerUtil3;
                NumberSetting<Float> numberSetting = timerUtil33.numberSetting_1;
                Float f = (Float)((Setting)numberSetting).getValue();
                return f.floatValue();
            }
            case 2: 
        }
        return 128.0;
    }

    public static boolean shouldRenderString(ChatComponent.class_12233 object, GuiGraphics class_3322, Font PackMetadataSection, FormattedCharSequence class_54812, int n, int n2, int n3, GuiMessage.class_7590 class_75902) {
        long l = classSeed ^ 0x1996B302E97L;
        ChatComponent.class_12233 class_122332 = object;
        object = class_3322;
        class_3322 = class_122332;
        object = new EventGuiMessageLineGuiGraphics((ChatComponent.class_12233)class_3322, (GuiGraphics)object, class_54812, class_75902, n, n2, n3);
        String[] stringArray = MixinHelper.method();
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
        Object object3 = object;
        boolean bl = ((EventCancellable)object3).isCancelled();
        if (stringArray == null) {
            if (!bl) {
                return (4 ^ 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public static Entity getEntityRenderStateEntity(EntityRenderState object) {
        ClientLevel NarrationElementOutput;
        block4: {
            block5: {
                block3: {
                    EntityRenderState class_100172;
                    String[] stringArray;
                    block2: {
                        EntityRenderState class_100173;
                        long l = classSeed ^ 0x1F4AE3EF36FEL;
                        stringArray = MixinHelper.method();
                        class_100172 = class_100173 = object;
                        if (stringArray != null) break block2;
                        if (!(class_100172 instanceof ExtEntityRenderState)) break block3;
                        class_100172 = class_100173;
                    }
                    object = (ExtEntityRenderState)class_100172;
                    Minecraft class_3102 = Globals.Minecraft;
                    NarrationElementOutput = class_3102.level;
                    if (stringArray != null) break block4;
                    if (NarrationElementOutput != null) break block5;
                }
                return null;
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            NarrationElementOutput = MonsterRoomFeature.level;
        }
        Object object2 = object;
        int n = ((ExtEntityRenderState)object2).rusherhack$getEntityId();
        ClientLevel NarrationSupplier = NarrationElementOutput;
        return NarrationSupplier.method_8469(n);
    }

    public static void shouldRenderBlockFace(BlockState callbackInfoReturnable, CallbackInfoReturnable<Boolean> callbackInfoReturnable2) {
        block1: {
            BlockUtil blockUtil;
            BlockUtil blockUtil2;
            block2: {
                long l = classSeed ^ 0x7BA34D19108BL;
                String[] stringArray = MixinHelper.method();
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                callbackInfoReturnable2 = callbackInfoReturnable3;
                if (!WATER_BORDER) break block1;
                blockUtil2 = BlockUtil.blockUtil;
                if (stringArray != null) break block2;
                if (blockUtil2 == null) break block1;
                blockUtil2 = BlockUtil.blockUtil;
            }
            if (((ToggleableModule)(blockUtil = blockUtil2)).isToggled()) {
                CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable2;
                Block class_22482 = ((BlockBehaviour.class_4971)callbackInfoReturnable4).method_26204();
                BlockUtil blockUtil3 = BlockUtil.blockUtil;
                Boolean bl = blockUtil3.calcBool_11(class_22482);
                CallbackInfoReturnable<Boolean> callbackInfoReturnable5 = callbackInfoReturnable;
                callbackInfoReturnable5.setReturnValue((Object)bl);
            }
        }
    }

    public static void onApplyItemTransforms(PoseStack object, HumanoidArm class_13062, boolean bl, CallbackInfo callbackInfo) {
        long l = classSeed ^ 0x35C6DD5971DBL;
        PoseStack class_45872 = object;
        object = class_13062;
        class_13062 = class_45872;
        Object object2 = object = new EventHumanoidArmPoseStack((PoseStack)class_13062, (HumanoidArm)object, bl);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
    }

    public static void onRenderScreenBackground(Screen object, GuiGraphics class_3322, CallbackInfo callbackInfo) {
        block0: {
            long l = classSeed ^ 0x281764CEECC5L;
            Screen class_4372 = object;
            object = class_3322;
            class_3322 = class_4372;
            Object object2 = object = new EventRenderScreen$Background((Screen)class_3322, (GuiGraphics)object);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void setBoatInput(AbstractBoat class_102552, boolean bl, boolean bl2, CallbackInfo callbackInfo) {
        block4: {
            int n;
            block7: {
                String[] stringArray;
                block6: {
                    block5: {
                        long l = classSeed ^ 0x6D77F6D051D3L;
                        stringArray = MixinHelper.method();
                        AbstractBoat class_102553 = class_102552;
                        class_102552 = callbackInfo;
                        callbackInfo = class_102553;
                        if (field_0) {
                            return;
                        }
                        Minecraft class_3102 = Globals.Minecraft;
                        if (class_3102.player == null) break block4;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer class_7462 = MonsterRoomFeature.player;
                        Entity class_12972 = ((Entity)class_7462).method_49694();
                        CallbackInfo callbackInfo2 = callbackInfo;
                        n = ((Entity)callbackInfo2).equals((Object)class_12972);
                        if (stringArray != null) break block5;
                        if (n == 0) break block4;
                        ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = ServerboundPaddleBoatPacketUtil.serverboundPaddleBoatPacketUtil;
                        n = ((ToggleableModule)serverboundPaddleBoatPacketUtil).isToggled();
                    }
                    if (stringArray != null) break block6;
                    if (n == 0) break block4;
                    ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = ServerboundPaddleBoatPacketUtil.serverboundPaddleBoatPacketUtil;
                    BooleanSetting booleanSetting = serverboundPaddleBoatPacketUtil.booleanSetting_2;
                    Boolean bl3 = (Boolean)((Setting)booleanSetting).getValue();
                    n = bl3.booleanValue() ? 1 : 0;
                }
                if (stringArray != null) break block7;
                if (n == 0) break block4;
                n = 3 >> 1;
            }
            field_0 = n;
            boolean bl4 = bl2;
            boolean bl5 = bl;
            boolean bl6 = 3 >> 2;
            boolean bl7 = 3 ^ 3;
            CallbackInfo callbackInfo3 = callbackInfo;
            ((AbstractBoat)callbackInfo3).method_64487(bl7, bl6, bl5, bl4);
            field_0 = bl6;
            AbstractBoat class_102554 = class_102552;
            ((CallbackInfo)class_102554).cancel();
        }
    }

    public static void getSwingSpeed(LivingEntity callbackInfoReturnable, CallbackInfoReturnable<Integer> callbackInfoReturnable2) {
        block3: {
            CallbackInfoReturnable<Integer> callbackInfoReturnable3;
            block6: {
                Object object;
                block5: {
                    boolean bl;
                    String[] stringArray;
                    block4: {
                        CallbackInfoReturnable<Integer> callbackInfoReturnable4;
                        block2: {
                            long l = classSeed ^ 0x49A2B761C4B6L;
                            stringArray = MixinHelper.method();
                            CallbackInfoReturnable<Integer> callbackInfoReturnable5 = callbackInfoReturnable;
                            callbackInfoReturnable = callbackInfoReturnable2;
                            callbackInfoReturnable4 = callbackInfoReturnable2 = callbackInfoReturnable5;
                            if (stringArray != null) break block2;
                            if (callbackInfoReturnable4 == null) break block3;
                            callbackInfoReturnable4 = callbackInfoReturnable2;
                        }
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        CallbackInfoReturnable<Integer> callbackInfoReturnable6 = callbackInfoReturnable4;
                        bl = ((Entity)callbackInfoReturnable6).equals((Object)class_7462);
                        if (stringArray != null) break block4;
                        if (!bl) break block3;
                        object = StringCaptureUtil.stringCaptureUtil;
                        if (stringArray != null) break block5;
                        StringCaptureUtil stringCaptureUtil = object;
                        bl = ((ToggleableModule)stringCaptureUtil).isToggled();
                    }
                    if (!bl) break block3;
                    callbackInfoReturnable3 = callbackInfoReturnable;
                    if (stringArray != null) break block6;
                    CallbackInfoReturnable<Integer> callbackInfoReturnable7 = callbackInfoReturnable3;
                    object = callbackInfoReturnable7.getReturnValue();
                }
                if (object == null) break block3;
                callbackInfoReturnable3 = callbackInfoReturnable;
            }
            CallbackInfoReturnable<Integer> callbackInfoReturnable8 = callbackInfoReturnable3;
            Integer n = (Integer)callbackInfoReturnable8.getReturnValue();
            StringCaptureUtil stringCaptureUtil = StringCaptureUtil.stringCaptureUtil;
            NumberSetting<Float> numberSetting = stringCaptureUtil.numberSetting;
            Float f = (Float)((Setting)numberSetting).getValue();
            Integer n2 = (int)((float)n.intValue() / f.floatValue());
            CallbackInfoReturnable<Integer> callbackInfoReturnable9 = callbackInfoReturnable3;
            callbackInfoReturnable9.setReturnValue((Object)n2);
        }
    }

    public static void onRenderPanorama(GuiGraphics object, CallbackInfo callbackInfo) {
        block1: {
            if (Boolean.getBoolean("rh.safegl")) {
                return;
            }
            long l = classSeed ^ 0x2FF0DE43699EL;
            GuiGraphics class_3322 = object;
            Object object2 = object = new EventGuiGraphics2(class_3322);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block1;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void getPigInput(Pig object, CallbackInfoReturnable<Vec3> callbackInfoReturnable) {
        block11: {
            boolean bl;
            block10: {
                String[] stringArray;
                block8: {
                    block9: {
                        block7: {
                            long l = classSeed ^ 0x58B5461D91CFL;
                            stringArray = MixinHelper.method();
                            Pig class_14522 = object;
                            Minecraft class_3102 = Globals.Minecraft;
                            if (class_3102.player == null) break block7;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer class_7462 = MonsterRoomFeature.player;
                            Entity class_12972 = ((Entity)class_7462).method_5854();
                            Pig class_14523 = class_14522;
                            bl = ((Entity)class_14523).equals((Object)class_12972);
                            if (stringArray != null) break block8;
                            if (bl) break block9;
                        }
                        return;
                    }
                    PairUtil3 pairUtil3 = PairUtil3.pairUtil3;
                    bl = ((ToggleableModule)pairUtil3).isToggled();
                }
                if (stringArray != null) break block10;
                if (!bl) break block11;
                PairUtil3 pairUtil3 = PairUtil3.pairUtil3;
                BooleanSetting booleanSetting = pairUtil3.booleanSetting;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                object = PlayerUtils.getInput();
                Object object2 = object;
                Object object3 = object;
                Vec3 VanillaChestLoot = new Vec3((double)((PlayerInput)object2).getFloat_1(), 0.0, (double)((PlayerInput)object3).getFloat());
                CallbackInfoReturnable<Vec3> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)VanillaChestLoot);
            }
        }
    }

    public static void sendChatCommand(String object, CallbackInfo callbackInfo, ClientPacketListener object2) {
        block0: {
            long l = classSeed ^ 0x16A113B446A0L;
            String string = object;
            object = object2;
            object2 = string;
            Object object3 = object = new EventChatCommand((String)object2);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object3);
            Object object4 = object;
            if (!((EventCancellable)object4).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onMouseScroll(long l, double d, double d2, CallbackInfo callbackInfo) {
        block0: {
            EventMouse$Scroll eventMouse$Scroll;
            long l2 = classSeed ^ 0xDD2BCD0BCB0L;
            EventMouse$Scroll eventMouse$Scroll2 = eventMouse$Scroll = new EventMouse$Scroll(d, d2);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(eventMouse$Scroll2);
            EventMouse$Scroll eventMouse$Scroll3 = eventMouse$Scroll;
            if (!((EventCancellable)eventMouse$Scroll3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void getTabListPlayers(CallbackInfoReturnable<List<net.minecraft.client.multiplayer.PlayerInfo>> object, Comparator<net.minecraft.client.multiplayer.PlayerInfo> comparator) {
        block0: {
            long l = classSeed ^ 0x45C43FAD5A77L;
            CallbackInfoReturnable<List<net.minecraft.client.multiplayer.PlayerInfo>> callbackInfoReturnable = object;
            object = comparator;
            comparator = callbackInfoReturnable;
            VersionUtil4 versionUtil4 = VersionUtil4.versionUtil4;
            if (!((ToggleableModule)versionUtil4).isToggled()) break block0;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer class_7462 = class_3102.player;
            ClientPacketListener TrapezoidHeight = class_7462.connection;
            Collection collection = TrapezoidHeight.method_45732();
            Object object2 = object;
            Stream stream = collection.stream();
            Stream stream2 = stream.sorted((Comparator)object2);
            List<net.minecraft.client.multiplayer.PlayerInfo> list = stream2.toList();
            VersionUtil4 versionUtil42 = VersionUtil4.versionUtil4;
            List<net.minecraft.client.multiplayer.PlayerInfo> list2 = versionUtil42.calcList_2(list);
            Comparator<net.minecraft.client.multiplayer.PlayerInfo> comparator2 = comparator;
            ((CallbackInfoReturnable)comparator2).setReturnValue(list2);
        }
    }

    public static void addParticle(Particle class_7032, double d, double d2, double d3, CallbackInfo callbackInfo) {
        block0: {
            StringBufferUtil2 stringBufferUtil2;
            long l = classSeed ^ 0x172594D2D82BL;
            Particle class_7033 = class_7032;
            class_7032 = callbackInfo;
            callbackInfo = class_7033;
            StringBufferUtil2 stringBufferUtil22 = stringBufferUtil2 = new StringBufferUtil2((Particle)callbackInfo, d, d2, d3);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(stringBufferUtil22);
            StringBufferUtil2 stringBufferUtil23 = stringBufferUtil2;
            if (!((EventCancellable)stringBufferUtil23).isCancelled()) break block0;
            Particle class_7034 = class_7032;
            ((CallbackInfo)class_7034).cancel();
        }
    }

    public static void isKeyMappingDown(CallbackInfoReturnable<Boolean> object, KeyMapping class_3042) {
        block0: {
            long l = classSeed ^ 0x17CC6F26DBECL;
            KeyMapping EffectCommands = object;
            object = class_3042;
            KeyMapping FossilFeature = class_3042 = EffectCommands;
            Boolean bl = (Boolean)((CallbackInfoReturnable)FossilFeature).getReturnValue();
            Object object2 = object = new VoidUtil((KeyMapping)object, bl);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            KeyMapping EmoteCommands = class_3042;
            if (((VoidUtil)object3).isEnabled_254() == ((CallbackInfoReturnable)EmoteCommands).getReturnValueZ()) break block0;
            Object object4 = object;
            Boolean bl2 = ((VoidUtil)object4).isEnabled_254();
            KeyMapping class_3046 = class_3042;
            ((CallbackInfoReturnable)class_3046).setReturnValue((Object)bl2);
        }
    }

    public static void getPigPassenger(Pig callbackInfoReturnable, CallbackInfoReturnable<LivingEntity> callbackInfoReturnable2) {
        block9: {
            boolean bl;
            block8: {
                String[] stringArray;
                block6: {
                    block7: {
                        block5: {
                            long l = classSeed ^ 0x7040D28D8061L;
                            stringArray = MixinHelper.method();
                            CallbackInfoReturnable<LivingEntity> callbackInfoReturnable3 = callbackInfoReturnable;
                            callbackInfoReturnable = callbackInfoReturnable2;
                            callbackInfoReturnable2 = callbackInfoReturnable3;
                            Minecraft class_3102 = Globals.Minecraft;
                            if (class_3102.player == null) break block5;
                            Minecraft MonsterRoomFeature = Globals.Minecraft;
                            LocalPlayer class_7462 = MonsterRoomFeature.player;
                            Entity class_12972 = ((Entity)class_7462).method_5854();
                            CallbackInfoReturnable<LivingEntity> callbackInfoReturnable4 = callbackInfoReturnable2;
                            bl = ((Entity)callbackInfoReturnable4).equals((Object)class_12972);
                            if (stringArray != null) break block6;
                            if (bl) break block7;
                        }
                        return;
                    }
                    PairUtil3 pairUtil3 = PairUtil3.pairUtil3;
                    bl = ((ToggleableModule)pairUtil3).isToggled();
                }
                if (stringArray != null) break block8;
                if (!bl) break block9;
                PairUtil3 pairUtil3 = PairUtil3.pairUtil3;
                BooleanSetting booleanSetting = pairUtil3.booleanSetting;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                Minecraft SaveAllCommand = Globals.Minecraft;
                LocalPlayer ChatTypeDecoration = SaveAllCommand.player;
                CallbackInfoReturnable<LivingEntity> callbackInfoReturnable5 = callbackInfoReturnable;
                callbackInfoReturnable5.setReturnValue((Object)ChatTypeDecoration);
            }
        }
    }

    public static void mayInteractWithInventoryArmorSlot(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x5B95E11847AAL;
                String[] stringArray = MixinHelper.method();
                ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil = ServerboundContainerClosePacketUtil.serverboundContainerClosePacketUtil;
                bl = ((ToggleableModule)serverboundContainerClosePacketUtil).isToggled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                ServerboundContainerClosePacketUtil serverboundContainerClosePacketUtil2 = ServerboundContainerClosePacketUtil.serverboundContainerClosePacketUtil;
                BooleanSetting booleanSetting = serverboundContainerClosePacketUtil2.booleanSetting_1;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                Boolean bl3 = (3 & 5) != 0;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)bl3);
            }
        }
    }

    public static void getFramerateLimit(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block1: {
            boolean bl;
            block3: {
                CipherUtil5 cipherUtil5;
                String[] stringArray;
                block2: {
                    long l = classSeed ^ 0x54BEA23CB4C8L;
                    stringArray = MixinHelper.method();
                    if (!WATER_BORDER) break block1;
                    cipherUtil5 = CipherUtil5.cipherUtil5;
                    if (stringArray != null) break block2;
                    if (cipherUtil5 == null) break block1;
                    cipherUtil5 = CipherUtil5.cipherUtil5;
                }
                CipherUtil5 cipherUtil52 = cipherUtil5;
                bl = ((ToggleableModule)cipherUtil52).isToggled();
                if (stringArray != null) break block3;
                if (!bl) break block1;
                Minecraft class_3102 = Globals.Minecraft;
                bl = class_3102.method_1569();
            }
            if (!bl) {
                NumberSetting<Integer> numberSetting = CipherUtil5.CONST_1325;
                Integer n = (Integer)((Setting)numberSetting).getValue();
                CallbackInfoReturnable<Integer> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)n);
            }
        }
    }

    public static void getBlockShadeBrightness(CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block1: {
            BlockUtil blockUtil;
            BlockUtil blockUtil2;
            block2: {
                long l = classSeed ^ 0x279B8E3A020BL;
                String[] stringArray = MixinHelper.method();
                if (!WATER_BORDER) break block1;
                blockUtil2 = BlockUtil.blockUtil;
                if (stringArray != null) break block2;
                if (blockUtil2 == null) break block1;
                blockUtil2 = BlockUtil.blockUtil;
            }
            if (((ToggleableModule)(blockUtil = blockUtil2)).isToggled()) {
                Float f = Float.valueOf(1.0f);
                CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)f);
            }
        }
    }

    public static boolean isUsingNoSlowItems() {
        long l = classSeed ^ 0x46496CEA260CL;
        BlockPosUtil6 blockPosUtil6 = BlockPosUtil6.blockPosUtil6;
        return blockPosUtil6.isEnabled_1601();
    }

    public static boolean onRenderScreen(Screen object, GuiGraphics class_3322, CallbackInfoReturnable<Integer> callbackInfoReturnable, CallbackInfoReturnable<Integer> callbackInfoReturnable2, float f, int n) {
        long l = classSeed ^ 0x14B97D691A4CL;
        Screen class_4372 = object;
        object = class_3322;
        class_3322 = class_4372;
        CallbackInfoReturnable<Integer> callbackInfoReturnable3 = callbackInfoReturnable;
        CallbackInfoReturnable<Integer> callbackInfoReturnable4 = callbackInfoReturnable2;
        object = new EventRenderScreen((Screen)class_3322, (GuiGraphics)object, callbackInfoReturnable3.getReturnValueI(), callbackInfoReturnable4.getReturnValueI(), f);
        String[] stringArray = MixinHelper.method();
        Stage stage = Stage.getStage(n);
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
        Object object3 = object;
        Integer n2 = ((EventRenderScreen)object3).getMouseX();
        CallbackInfoReturnable<Integer> callbackInfoReturnable5 = callbackInfoReturnable;
        callbackInfoReturnable5.setReturnValue((Object)n2);
        Object object4 = object;
        Integer n3 = ((EventRenderScreen)object4).getMouseY();
        CallbackInfoReturnable<Integer> callbackInfoReturnable6 = callbackInfoReturnable2;
        callbackInfoReturnable6.setReturnValue((Object)n3);
        Object object5 = object4;
        boolean bl = ((EventCancellable)object5).isCancelled();
        if (stringArray == null) {
            if (!bl) {
                return 3 >> 1;
            }
            bl = false;
        }
        return bl;
    }

    public static void onRenderBlock(BlockState class_26802, CallbackInfo callbackInfo) {
        block1: {
            boolean bl;
            block3: {
                BlockUtil blockUtil;
                String[] stringArray;
                block2: {
                    long l = classSeed ^ 0x233E9B9C6FF7L;
                    stringArray = MixinHelper.method();
                    BlockState class_26803 = class_26802;
                    class_26802 = callbackInfo;
                    callbackInfo = class_26803;
                    if (!WATER_BORDER) break block1;
                    blockUtil = BlockUtil.blockUtil;
                    if (stringArray != null) break block2;
                    if (blockUtil == null) break block1;
                    blockUtil = BlockUtil.blockUtil;
                }
                BlockUtil blockUtil2 = blockUtil;
                bl = ((ToggleableModule)blockUtil2).isToggled();
                if (stringArray != null) break block3;
                if (!bl) break block1;
                CallbackInfo callbackInfo2 = callbackInfo;
                Block class_22482 = ((BlockBehaviour.class_4971)callbackInfo2).method_26204();
                BlockUtil blockUtil3 = BlockUtil.blockUtil;
                bl = blockUtil3.calcBool_11(class_22482);
            }
            if (!bl) {
                BlockState class_26804 = class_26802;
                ((CallbackInfo)class_26804).cancel();
            }
        }
    }

    public static void onTurn(Entity class_12972, double d, double d2, CallbackInfo callbackInfo) {
        block1: {
            EventEntity eventEntity;
            long l = classSeed ^ 0x6015D74C9807L;
            Entity class_12973 = class_12972;
            class_12972 = callbackInfo;
            callbackInfo = class_12973;
            Minecraft class_3102 = Globals.Minecraft;
            CallbackInfo callbackInfo2 = callbackInfo;
            LocalPlayer class_7462 = class_3102.player;
            if (!((Entity)callbackInfo2).equals((Object)class_7462)) {
                return;
            }
            EventEntity eventEntity2 = eventEntity = new EventEntity((Entity)callbackInfo, d, d2);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(eventEntity2);
            EventEntity eventEntity3 = eventEntity;
            if (!((EventCancellable)eventEntity3).isCancelled()) break block1;
            Entity class_12974 = class_12972;
            ((CallbackInfo)class_12974).cancel();
        }
    }

    public static void getItemTooltip(ItemStack object, CallbackInfoReturnable<List<Component>> callbackInfoReturnable) {
        long l = classSeed ^ 0x169C492A3AB1L;
        CallbackInfoReturnable<List<Component>> callbackInfoReturnable2 = callbackInfoReturnable;
        ItemStack class_17992 = object;
        Object object2 = object = new EventItemStack(class_17992, new ArrayList<Component>((Collection)callbackInfoReturnable2.getReturnValue()));
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
        Object object3 = object;
        List<Component> list = ((EventItemStack)object3).getList();
        CallbackInfoReturnable<List<Component>> callbackInfoReturnable3 = callbackInfoReturnable;
        callbackInfoReturnable3.setReturnValue(list);
    }

    public static Font getChatFont(Font PackMetadataSection) {
        long l = classSeed ^ 0x6942E3FFE649L;
        Font class_3273 = PackMetadataSection;
        ExtraChat extraChat = ExtraChat.extraChat;
        return extraChat.calcclass_327(class_3273);
    }

    public static void onUpdateLightmapTexture(Vector3f object) {
        long l = classSeed ^ 0x6E27141940B9L;
        Vector3f vector3f = object;
        if (field) {
            CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
            ColorSetting colorSetting = commandExceptionUtil3.colorSetting_4;
            Object object2 = object = colorSetting.getValue();
            float f = (float)((Color)object2).getRed() / 255.0f;
            Vector3f vector3f2 = vector3f;
            vector3f2.x = f;
            Object object3 = object2;
            float f2 = (float)((Color)object3).getGreen() / 255.0f;
            Vector3f vector3f3 = vector3f;
            vector3f3.y = f2;
            Vector3f vector3f4 = object;
            float f3 = (float)((Color)vector3f4).getBlue() / 255.0f;
            Vector3f vector3f5 = vector3f3;
            vector3f5.z = f3;
        }
    }

    public static boolean shouldCancelItemFramePart(int n) {
        long l = classSeed ^ 0x3F0612522E29L;
        int n2 = n;
        Object object = n2 == 0 ? EventRenderEntity$ItemFrameParts$Part.ENTITY : EventRenderEntity$ItemFrameParts$Part.ITEM;
        Object object2 = object = new EventRenderEntity$ItemFrameParts((EventRenderEntity$ItemFrameParts$Part)((Object)object));
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
        Object object3 = object;
        return ((EventCancellable)object3).isCancelled();
    }

    public static void postGameStart() {
        long l = classSeed ^ 0x4E2B57D78024L;
        JsonConfigurationUtil.doVoid_1131();
        WATER_BORDER = 4 ^ 5;
    }

    public static void onBoatScale(PoseStack class_45872) {
        block3: {
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil;
            block2: {
                long l = classSeed ^ 0x642E961A8254L;
                String[] stringArray = MixinHelper.method();
                serverboundPaddleBoatPacketUtil = ServerboundPaddleBoatPacketUtil.serverboundPaddleBoatPacketUtil;
                if (stringArray != null) break block2;
                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil2 = serverboundPaddleBoatPacketUtil;
                if (!((ToggleableModule)serverboundPaddleBoatPacketUtil2).isToggled()) break block3;
                serverboundPaddleBoatPacketUtil = ServerboundPaddleBoatPacketUtil.serverboundPaddleBoatPacketUtil;
            }
            PoseStack class_45873 = class_45872;
            ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil3 = serverboundPaddleBoatPacketUtil;
            serverboundPaddleBoatPacketUtil3.setclass_4587(class_45873);
        }
    }

    public static void forcePlaceItemHook(LocalPlayer class_7462, InteractionHand class_12682) {
        PlayerInputUtil2 playerInputUtil2;
        block4: {
            block5: {
                block3: {
                    boolean bl;
                    block2: {
                        long l = classSeed ^ 0x7895DB24428DL;
                        String[] stringArray = MixinHelper.method();
                        LocalPlayer ChatTypeDecoration = class_7462;
                        class_7462 = class_12682;
                        class_12682 = ChatTypeDecoration;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7464 = class_3102.player;
                        InteractionHand class_12683 = class_12682;
                        bl = ((Entity)class_12683).equals((Object)class_7464);
                        if (stringArray != null) break block2;
                        if (!bl) break block3;
                        playerInputUtil2 = PlayerInputUtil2.playerInputUtil2;
                        if (stringArray != null) break block4;
                        PlayerInputUtil2 playerInputUtil22 = playerInputUtil2;
                        bl = ((ToggleableModule)playerInputUtil22).isToggled();
                    }
                    if (bl) break block5;
                }
                return;
            }
            playerInputUtil2 = PlayerInputUtil2.playerInputUtil2;
        }
        LocalPlayer class_7465 = class_7462;
        InteractionHand class_12684 = class_12682;
        ItemStack class_17992 = ((LivingEntity)class_12684).method_5998((InteractionHand)class_7465);
        Item class_17922 = class_17992.method_7909();
        PlayerInputUtil2 playerInputUtil23 = playerInputUtil2;
        playerInputUtil23.Item = class_17922;
    }

    public static void onEntityAdd(int n, Entity class_12972, CallbackInfo callbackInfo, int n2) {
        block0: {
            long l = classSeed ^ 0x7DFC8CE994DDL;
            Object object = class_12972;
            int n3 = n;
            object = new EventEntity$Add((Entity)object);
            Stage stage = Stage.getStage(n2);
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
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
                        MixinHelper.classSeed = VectorUtil.calcUtil3_2(2438389824165003956L, 6683177084896148168L, MethodHandles.lookup().lookupClass()).calcLong_10(135488811005380L);
                        var20 = MixinHelper.classSeed ^ 79205887287769L;
                        MixinHelper.cacheEntries = new Object[650];
                        MixinHelper.cacheNames = new String[650];
                        MixinHelper.initStringTables();
                        MixinHelper.mixinCache = new HashMap<K, V>(13);
                        var22_1 = null;
                        MixinHelper.preload(var22_1);
                        var11_2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var20 >>> 56);
                        for (var12_3 = 1; var12_3 < 8; ++var12_3) {
                            v2 = v2;
                            v2[var12_3] = (byte)(var20 << var12_3 * 8 >>> 56);
                        }
                        var11_2.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var18_4 = new String[13];
                        var16_5 = 0;
                        var15_6 = "\t\u009aQ\u00fa$(\u00db\u0093l[e=\u00a5^\b\u0081(uV\u00e3\u001aG\u00e3\u001d\u00ce\u000fe\u009e\u00cd\u00f6\u00ed\u0083\u00b3wg\u008b\u00e9\n'\u00e7\u0003\u0089\u009fV\u00f1\u00b3\u00d1\u00b1Gb\u00cd\u000b\u00a7^\u009a\u00c3\u00e4(\u00fe\u0017n\u001ak\u00bd\b\u00ab\u00fd?\u0095k\u00d1\u0001p;\r{\u00aa\n\u0092\u00da=Rk\u00b0>\u00fc\u00ca\u008b\u009b\u00b43\u008e\u00c3~\u00ef\u00a6\u00d0\u008e \u0090_\u0003\u00a0d4\u00c4\u0004\u008a\u0088\u00a3Eb\u00f1\u00da>\u0014J\u007fy\u00fc\u00e7\u0099\u009b\u00be\u0004d\u00fd\nf\u0007' \u00e2)\t\u00c5C\u00b4\u0017\u00f7\u0080\u00ce\u00b3\u00bf\u0012.#V\b\u001e\u0095\u00fcJm\u0004\u0083\u00c7A\u00ef\u00d9\u00db.5\u00f6(\u0007:\u00d1\u00f7\u00e5\u00bf}j=x\u00ae\u00c3\u000b\u0002\u0092\u00de6\u00b5\u007f\u00aa\u00e8\u00c8\u00f3KW\u0095\u00ec\u00a24\u00853\u000f\u0080\u00cd\u0098\u009e\u00936\u0015C(\u00c0\u00f4\u00ddb\u00ef\u00ca\u00d8x\u00f7\u0090\u00d7rU\u00cbN\u00f5\u00e8\u009c\u00923\u00a2\u00c1W#\u00a6\u00f3P\u00c1\u0012\u0096\u00c2\u00bd0S\u00dc&\u0011H\u00b0\u0094(\u001edh\u0019,\u0011?\u000b\u00cf\u0096y\u00a0\u0099\u00e4F/_\u00e4\n\u00ca\u00d7\u00d8\u0083\u00ba\u00ec\u009d\u00d3\u00ee\u0083\nXg\u00d3\u001a{\u00bf\u00d1\u00ccY\u00bf(\u009a\u00cc\u00058\u0082,\u00c9n}38\u007f\u00e2 \u008c\u0098\u00dc\u00fe\u0081\u00eb\u00a4n\u00cf\u0011\u0097\u00c5&gf$\u00c4c\u001fu\u008a\u000bJ:I\u00f7 \u00a4V\u0094\u0016\u00a5N\u00fd\th\u00a2\u00c1\u0097\u0007\u0085x34\u0088&\u008d\u00ca\u00ef1z\u00fa\u00ad\u00d4\u0081!\u008b\u00e1z\u0010!\u001cv2\u00f6{\u00f0\u00eaY\u00ba\f\u00e2!\u0093\u00f3(";
                        var17_7 = "\t\u009aQ\u00fa$(\u00db\u0093l[e=\u00a5^\b\u0081(uV\u00e3\u001aG\u00e3\u001d\u00ce\u000fe\u009e\u00cd\u00f6\u00ed\u0083\u00b3wg\u008b\u00e9\n'\u00e7\u0003\u0089\u009fV\u00f1\u00b3\u00d1\u00b1Gb\u00cd\u000b\u00a7^\u009a\u00c3\u00e4(\u00fe\u0017n\u001ak\u00bd\b\u00ab\u00fd?\u0095k\u00d1\u0001p;\r{\u00aa\n\u0092\u00da=Rk\u00b0>\u00fc\u00ca\u008b\u009b\u00b43\u008e\u00c3~\u00ef\u00a6\u00d0\u008e \u0090_\u0003\u00a0d4\u00c4\u0004\u008a\u0088\u00a3Eb\u00f1\u00da>\u0014J\u007fy\u00fc\u00e7\u0099\u009b\u00be\u0004d\u00fd\nf\u0007' \u00e2)\t\u00c5C\u00b4\u0017\u00f7\u0080\u00ce\u00b3\u00bf\u0012.#V\b\u001e\u0095\u00fcJm\u0004\u0083\u00c7A\u00ef\u00d9\u00db.5\u00f6(\u0007:\u00d1\u00f7\u00e5\u00bf}j=x\u00ae\u00c3\u000b\u0002\u0092\u00de6\u00b5\u007f\u00aa\u00e8\u00c8\u00f3KW\u0095\u00ec\u00a24\u00853\u000f\u0080\u00cd\u0098\u009e\u00936\u0015C(\u00c0\u00f4\u00ddb\u00ef\u00ca\u00d8x\u00f7\u0090\u00d7rU\u00cbN\u00f5\u00e8\u009c\u00923\u00a2\u00c1W#\u00a6\u00f3P\u00c1\u0012\u0096\u00c2\u00bd0S\u00dc&\u0011H\u00b0\u0094(\u001edh\u0019,\u0011?\u000b\u00cf\u0096y\u00a0\u0099\u00e4F/_\u00e4\n\u00ca\u00d7\u00d8\u0083\u00ba\u00ec\u009d\u00d3\u00ee\u0083\nXg\u00d3\u001a{\u00bf\u00d1\u00ccY\u00bf(\u009a\u00cc\u00058\u0082,\u00c9n}38\u007f\u00e2 \u008c\u0098\u00dc\u00fe\u0081\u00eb\u00a4n\u00cf\u0011\u0097\u00c5&gf$\u00c4c\u001fu\u008a\u000bJ:I\u00f7 \u00a4V\u0094\u0016\u00a5N\u00fd\th\u00a2\u00c1\u0097\u0007\u0085x34\u0088&\u008d\u00ca\u00ef1z\u00fa\u00ad\u00d4\u0081!\u008b\u00e1z\u0010!\u001cv2\u00f6{\u00f0\u00eaY\u00ba\f\u00e2!\u0093\u00f3(".length();
                        var14_8 = 16;
                        var13_9 = -1;
lbl25:
                        // 2 sources

                        while (true) {
                            v3 = ++var13_9;
                            v4 = var15_6.substring(v3, v3 + var14_8);
                            v5 = -1;
                            break block18;
                            break;
                        }
lbl30:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = MixinHelper.charsFromBytes(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            var15_6 = "l\u0013\u00b2B\u0005=^\u00aa\u00eb\t\u008a\fw\u00c5\u008d\u008c\u00b86\u00dd\u00fe\u0019\u0004#6\u0085\u000bT.!\u0086\u009d\u00b7L\u000e\u0087x\u009c\u00f0\u00a5R\u0088\u0091\u00e24\u00ee\u0088\u00bdy\u0010\u009f\u00be\u00cb\u00e36\u000b>\u0013\u009c\u00abc\u00d5\u00d1\"\u0084\u0098";
                            var17_7 = "l\u0013\u00b2B\u0005=^\u00aa\u00eb\t\u008a\fw\u00c5\u008d\u008c\u00b86\u00dd\u00fe\u0019\u0004#6\u0085\u000bT.!\u0086\u009d\u00b7L\u000e\u0087x\u009c\u00f0\u00a5R\u0088\u0091\u00e24\u00ee\u0088\u00bdy\u0010\u009f\u00be\u00cb\u00e36\u000b>\u0013\u009c\u00abc\u00d5\u00d1\"\u0084\u0098".length();
                            var14_8 = 48;
                            var13_9 = -1;
lbl39:
                            // 2 sources

                            while (true) {
                                v6 = ++var13_9;
                                v4 = var15_6.substring(v6, v6 + var14_8);
                                v5 = 0;
                                break block18;
                                break;
                            }
                            break;
                        }
lbl44:
                        // 1 sources

                        while (true) {
                            var18_4[var16_5++] = MixinHelper.charsFromBytes(var19_10).intern();
                            if ((var13_9 += var14_8) < var17_7) {
                                var14_8 = var15_6.charAt(var13_9);
                                ** continue;
                            }
                            break block19;
                            break;
                        }
                    }
                    var19_10 = var11_2.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            ** continue;
                        }
                        ** case 0:
lbl56:
                        // 1 sources

                        ** continue;
                    }
                }
                MixinHelper.startupNames = var18_4;
                MixinHelper.startupDescriptions = new String[13];
                MixinHelper.memberCache = new HashMap<K, V>(13);
                var0_11 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var20 >>> 56);
                for (var1_12 = 1; var1_12 < 8; ++var1_12) {
                    v9 = v9;
                    v9[var1_12] = (byte)(var20 << var1_12 * 8 >>> 56);
                }
                var0_11.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_13 = new long[6];
                var3_14 = 0;
                var4_15 = "\u00c2\u00c4\u0081\u00b4\b!\u009b\t\u009f\u00a7\u0080g\u00fc\u000e\u00ba\u00ab59_\u00b3\u0093\u0089\u00c8\u001c\u00b5\u009dd\u0082\u00af\u00d1\u0001y";
                var5_16 = "\u00c2\u00c4\u0081\u00b4\b!\u009b\t\u009f\u00a7\u0080g\u00fc\u000e\u00ba\u00ab59_\u00b3\u0093\u0089\u00c8\u001c\u00b5\u009dd\u0082\u00af\u00d1\u0001y".length();
                var2_17 = 0;
                while (true) {
                    var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                    v10 = var6_13;
                    v11 = var3_14++;
                    v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                    v13 = -1;
                    break block20;
                    break;
                }
lbl83:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    var4_15 = "\u009b\u001c:\u0096BZ\u00df\u00f4\u00e1\u0098\u00c0\u0093\u00ce\u00c2\n\"";
                    var5_16 = "\u009b\u001c:\u0096BZ\u00df\u00f4\u00e1\u0098\u00c0\u0093\u00ce\u00c2\n\"".length();
                    var2_17 = 0;
                    while (true) {
                        var7_18 = var4_15.substring(var2_17, var2_17 += 8).getBytes("ISO-8859-1");
                        v10 = var6_13;
                        v11 = var3_14++;
                        v12 = ((long)var7_18[0] & 255L) << 56 | ((long)var7_18[1] & 255L) << 48 | ((long)var7_18[2] & 255L) << 40 | ((long)var7_18[3] & 255L) << 32 | ((long)var7_18[4] & 255L) << 24 | ((long)var7_18[5] & 255L) << 16 | ((long)var7_18[6] & 255L) << 8 | (long)var7_18[7] & 255L;
                        v13 = 0;
                        break block20;
                        break;
                    }
                    break;
                }
lbl96:
                // 1 sources

                while (true) {
                    v10[v11] = v14;
                    if (var2_17 < var5_16) ** continue;
                    break block21;
                    break;
                }
            }
            var8_19 = v12;
            var10_20 = var0_11.doFinal(new byte[]{(byte)(var8_19 >>> 56), (byte)(var8_19 >>> 48), (byte)(var8_19 >>> 40), (byte)(var8_19 >>> 32), (byte)(var8_19 >>> 24), (byte)(var8_19 >>> 16), (byte)(var8_19 >>> 8), (byte)var8_19});
            v14 = ((long)var10_20[0] & 255L) << 56 | ((long)var10_20[1] & 255L) << 48 | ((long)var10_20[2] & 255L) << 40 | ((long)var10_20[3] & 255L) << 32 | ((long)var10_20[4] & 255L) << 24 | ((long)var10_20[5] & 255L) << 16 | ((long)var10_20[6] & 255L) << 8 | (long)var10_20[7] & 255L;
            switch (v13) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl109:
                // 1 sources

                ** continue;
            }
        }
        MixinHelper.mixinSeeds = var6_13;
        MixinHelper.mixinFlags = new Integer[6];
        8811963895961146067L ^ var20;
        var25_21 = "%\u001b$\u00062\u001c?\u000f4\u0005y\n2\f\"\ty\u001c2\u00003\u000b%1d\n";
        5359286864414873296L ^ var20;
        var28_22 = "~\u0014t\u0006}";
        var32_23 = "false";
        var31_24 = "rusherhack.debug.render_3d";
        2644337918862685669L ^ var20;
        var35_25 = "#\u001c\"\u000b";
        var39_26 = "true";
        var38_27 = System.getProperty(var31_24, var32_23);
        MixinHelper.CONST = var38_27.equalsIgnoreCase(var39_26);
        MixinHelper.WATER_BORDER = 3 >> 2;
        MixinHelper.field = 3 >> 2;
        MixinHelper.DOOR_IRON_CLOSED = null;
        MixinHelper.size = null;
        MixinHelper.FENCE = null;
        MixinHelper.WALKABLE = 5 >> 3;
        MixinHelper.CONST_3 = new HashMap<K, V>();
        MixinHelper.DANGER_FIRE = 5 >> 3;
        MixinHelper.heap = 3 & 4;
        MixinHelper.cacheNames[3] = "java/lang/Boolean";
        MixinHelper.cacheNames[12] = "java/lang/Void";
        MixinHelper.cacheNames[32] = "java/lang/Integer";
        MixinHelper.cacheNames[40] = "java/lang/Float";
        MixinHelper.cacheNames[42] = "java/lang/Double";
        MixinHelper.cacheNames[109] = "java/lang/Long";
    }

    public static void getBlockSpeedFactor(Block object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block0: {
            long l = classSeed ^ 0x72A71D6A101L;
            Block class_22482 = object;
            CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
            Float f = (Float)callbackInfoReturnable2.getReturnValue();
            Object object2 = object = new EventBlock2(class_22482, f.floatValue());
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable;
            if (((EventBlock2)object3).getFloat_12() == callbackInfoReturnable3.getReturnValueF()) break block0;
            Object object4 = object;
            Float f2 = Float.valueOf(((EventBlock2)object4).getFloat_12());
            CallbackInfoReturnable<Float> callbackInfoReturnable4 = callbackInfoReturnable;
            callbackInfoReturnable4.setReturnValue((Object)f2);
        }
    }

    public static Screen onSetScreen(Screen object, CallbackInfo callbackInfo, int n) {
        long l = classSeed ^ 0x5B0DF98568B6L;
        Screen class_4372 = object;
        Minecraft class_3102 = Globals.Minecraft;
        object = new EventScreen$Change(class_3102.screen, class_4372);
        String[] stringArray = MixinHelper.method();
        Stage stage = Stage.getStage(n);
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
        Object object3 = object;
        if (stringArray == null) {
            Object object4 = object3;
            if (((EventCancellable)object4).isCancelled()) {
                CallbackInfo callbackInfo2 = callbackInfo;
                callbackInfo2.cancel();
                return null;
            }
            object3 = object;
        }
        Object object5 = object3;
        return ((EventScreen$Change)object5).getTo();
    }

    public static void initOptions(Options ReplaceBlockFeature) {
        long l = classSeed ^ 0x7DFC541293C5L;
        long cfr_ignored_0 = 0x41B72F74BE77E5AFL ^ l;
        String string = "w\u0005l\u001cw\u001bk[~\u001an";
        long cfr_ignored_1 = 0x6EA2AB56C9E863EEL ^ l;
        long cfr_ignored_2 = 0x5EB3789593E2CCC6L ^ l;
        Function<Integer, Double> function = n -> {
            long l = classSeed ^ 0x52AB91A3C867L;
            Integer n2 = n;
            return ((double)n2.intValue() - 70.0) / 40.0;
        };
        Function<Double, Integer> function2 = d -> {
            long l = classSeed ^ 0x33FCC6FE1C45L;
            Double d2 = d;
            return (int)(d2 * 40.0 + 70.0);
        };
        PrimitiveCodec primitiveCodec = Codec.DOUBLE;
        long cfr_ignored_3 = 0xD61F42CFDA98BBAL ^ l;
        OptionInstance class_71722 = new OptionInstance("options.fov", OptionInstance.method_42399(), (object, n) -> {
            long l = classSeed ^ 0x7826087599FDL;
            Component class_25612 = object;
            object = n;
            n = class_25612;
            Object object2 = object;
            switch ((Integer)object2) {
                case 70: {
                    while (false) {
                    }
                    long cfr_ignored_0 = 0x4532110DEA3C5A52L ^ l;
                    String string = "\u0001'\u001a>\u00019\u001dy\b8\u0018y\u0003>\u0000";
                    String string2 = "options.fov.min";
                    MutableComponent class_52502 = Component.method_43471((String)string2);
                    Integer n2 = n;
                    return Options.method_41783((Component)((Component)n2), (Component)((Component)class_52502));
                }
                case 110: {
                    long cfr_ignored_1 = 0x50AD5BFF8DB65E19L ^ l;
                    String string = "w\u0005l\u001cw\u001bk[~\u001an[u\u0014`";
                    String string3 = "options.fov.max";
                    MutableComponent class_52503 = Component.method_43471((String)string3);
                    Integer n3 = n;
                    return Options.method_41783((Component)((Component)n3), (Component)((Component)class_52503));
                }
            }
            Object object3 = object;
            int n4 = (Integer)object3;
            Integer n5 = n;
            return Options.method_41782((Component)((Component)n5), (int)n4);
        }, (OptionInstance.class_7178)new OptionInstance.class_7174(30, 160), ((Codec)primitiveCodec).xmap(function2, function), (Object)70, n -> {
            long l = classSeed ^ 0x46AE7ACF34C7L;
            Minecraft class_3102 = Minecraft.method_1551();
            LevelRenderer class_7613 = class_3102.levelRenderer;
            class_7613.method_3292();
        });
        IMixinOptions iMixinOptions = (IMixinOptions)ReplaceBlockFeature;
        iMixinOptions.setFov((OptionInstance<Integer>)class_71722);
    }

    public static void onMousePress(long l, int n, int n2, int n3, CallbackInfo callbackInfo, int n4) {
        block0: {
            long l2 = classSeed ^ 0x6BBD2812D2CBL;
            int n5 = n;
            n = n4;
            n4 = n5;
            EventMouse$Key eventMouse$Key = new EventMouse$Key(n4, n2, n3);
            Stage stage = Stage.getStage(n);
            EventMouse$Key eventMouse$Key2 = eventMouse$Key;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)eventMouse$Key2, stage);
            EventMouse$Key eventMouse$Key3 = eventMouse$Key;
            if (!((EventCancellable)eventMouse$Key3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    /*
     * Unable to fully structure code
     */
    public static SubmitNodeCollector onRenderEntityMain(Entity var0, EntityRenderState var1_1, PoseStack var2_2, SubmitNodeCollector var3_3) {
        var4_4 = MixinHelper.classSeed ^ 139869537499188L;
        var6_5 = MixinHelper.method();
        v0 = var0;
        var0 = var1_1;
        var1_1 = v0;
        v1 = var0;
        if (var6_5 != null) ** GOTO lbl10
        if (v1 instanceof LivingEntityRenderState) {
            v1 = var0;
lbl10:
            // 2 sources

            var16_8 = var8_6 = (LivingEntityRenderState)v1;
            v2 = var16_8.yRot;
        } else {
            v2 = 0.0f;
        }
        var7_9 = v2;
        v3 = var0;
        if (var6_5 != null) ** GOTO lbl19
        if (v3 instanceof ExtEntityRenderState) {
            v3 = var0;
lbl19:
            // 2 sources

            var9_10 = (ExtEntityRenderState)v3;
            var25_11 = var9_10;
            v4 = var25_11.rusherhack$getPartialTick();
        } else {
            v4 = 0.0f;
        }
        var8_7 = v4;
        var28_12 = var1_1;
        var31_13 = var1_1;
        var34_14 = var1_1;
        var37_15 = var0;
        var9_10 = new EventRenderEntity((Entity)var28_12, (EntityRenderState)var0, ((Entity)var28_12).method_23317(), ((Entity)var31_13).method_23318(), ((Entity)var34_14).method_23321(), var7_9, var8_7, var2_2, var3_3, ((EntityRenderState)var37_15).lightCoords);
        var42_16 = Stage.ON;
        var41_17 = var9_10;
        var40_18 = JsonConfigurationUtil.CONST_4221;
        var40_18.post((org.rusherhack.core.event.type.Event)var41_17, var42_16);
        var45_19 = var9_10;
        v5 = ((EventRenderEntity)var45_19).getNodeCollector();
        if (var6_5 == null) {
            if (v5 != null) {
                var51_20 = var9_10;
                return ((EventRenderEntity)var51_20).getNodeCollector();
            }
            v5 = var3_3;
        }
        return v5;
    }

    public static void onRenderSignText(CallbackInfo callbackInfo) {
        block3: {
            NoRender noRender;
            block2: {
                long l = classSeed ^ 0xCB8B0D6F04BL;
                String[] stringArray = MixinHelper.method();
                noRender = NoRender.noRender;
                if (stringArray != null) break block2;
                NoRender noRender2 = noRender;
                if (!((ToggleableModule)noRender2).isToggled()) break block3;
                noRender = NoRender.noRender;
            }
            CallbackInfo callbackInfo2 = callbackInfo;
            NoRender noRender3 = noRender;
            noRender3.setCallbackInfo(callbackInfo2);
        }
    }

    public static void isPlayerPushedByFluid(Player object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block1: {
            long l = classSeed ^ 0x7F640FE175B6L;
            Player class_16572 = object;
            Minecraft class_3102 = Globals.Minecraft;
            Player class_16573 = class_16572;
            LocalPlayer class_7462 = class_3102.player;
            if (!((Entity)class_16573).equals((Object)class_7462)) {
                return;
            }
            Object object2 = object = new Event2(WATERENTITYMode.WATER);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block1;
            Boolean bl = (3 ^ 3) != 0;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
            callbackInfoReturnable2.setReturnValue((Object)bl);
        }
    }

    public static float getLightmapBrightness(float f) {
        block5: {
            block4: {
                boolean bl;
                block2: {
                    block3: {
                        long l = classSeed ^ 0x3A129C726FF6L;
                        String[] stringArray = MixinHelper.method();
                        VersionUtil versionUtil = VersionUtil.versionUtil;
                        bl = ((ToggleableModule)versionUtil).isToggled();
                        if (stringArray != null) break block2;
                        if (!bl) break block3;
                        VersionUtil versionUtil2 = VersionUtil.versionUtil;
                        BooleanSetting booleanSetting = versionUtil2.booleanSetting;
                        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                        bl = bl2;
                        if (stringArray != null) break block2;
                        if (!bl) break block4;
                    }
                    BlockUtil blockUtil = BlockUtil.blockUtil;
                    bl = ((ToggleableModule)blockUtil).isToggled();
                }
                if (!bl) break block5;
            }
            f = 1.0f;
        }
        return f;
    }

    public static void mayPlaceInShulkerSlot(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block2: {
            ToggleableModuleUtil2 toggleableModuleUtil2;
            ToggleableModuleUtil2 toggleableModuleUtil22;
            block1: {
                long l = classSeed ^ 0x413F2D253214L;
                String[] stringArray = MixinHelper.method();
                toggleableModuleUtil22 = ToggleableModuleUtil2.toggleableModuleUtil2;
                if (stringArray != null) break block1;
                if (toggleableModuleUtil22 == null) break block2;
                toggleableModuleUtil22 = ToggleableModuleUtil2.toggleableModuleUtil2;
            }
            if (((ToggleableModule)(toggleableModuleUtil2 = toggleableModuleUtil22)).isToggled()) {
                Boolean bl = 5 >> 2;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)bl);
            }
        }
    }

    public static void onPushOutOfBlocks(LocalPlayer object, CallbackInfo callbackInfo) {
        block1: {
            long l = classSeed ^ 0x5AFDFA479F75L;
            LocalPlayer class_7462 = object;
            Minecraft class_3102 = Globals.Minecraft;
            LocalPlayer ChatTypeDecoration = class_7462;
            LocalPlayer class_7464 = class_3102.player;
            if (!((Entity)ChatTypeDecoration).equals((Object)class_7464)) {
                return;
            }
            Object object2 = object = new Event2(WATERENTITYMode.BLOCK);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block1;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void postChatEdited(EditBox class_3422) {
        EditBox class_3423;
        block5: {
            block3: {
                EditBox class_3424;
                EditBox class_3425;
                block4: {
                    boolean bl;
                    block2: {
                        long l = classSeed ^ 0x42056D4FB595L;
                        String[] stringArray = MixinHelper.method();
                        EditBox class_3426 = class_3422;
                        Minecraft class_3102 = Globals.Minecraft;
                        class_3422 = class_3102.screen;
                        bl = class_3422 instanceof ChatScreen;
                        if (stringArray != null) break block2;
                        if (!bl) break block3;
                        EditBox class_3427 = class_3422;
                        class_3425 = class_3422 = ((AbstractContainerEventHandler)class_3427).method_25399();
                        if (stringArray != null) break block4;
                        bl = class_3425 instanceof EditBox;
                    }
                    if (!bl) break block3;
                    class_3425 = class_3423 = class_3422;
                }
                if ((class_3424 = class_3425).method_20315()) break block5;
            }
            return;
        }
        JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
        SettingUtil3 settingUtil3 = jsonConfigurationUtil.getSettingUtil3();
        EditBox class_3428 = class_3423;
        CommandDataUtil commandDataUtil = settingUtil3.getCommandDataUtil();
        commandDataUtil.setclass_342(class_3428);
    }

    public static void sendChatMessage(String object, CallbackInfo callbackInfo, ClientPacketListener TrapezoidHeight) {
        block9: {
            int n;
            block10: {
                long l = classSeed ^ 0x72F4C7D780F2L;
                String[] stringArray = MixinHelper.method();
                Object string = object;
                boolean bl = DOOR_OPEN;
                if (stringArray == null) {
                    if (bl) {
                        return;
                    }
                    JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
                    SettingUtil3 settingUtil3 = jsonConfigurationUtil.getSettingUtil3();
                    Object object2 = object = settingUtil3.getPrefix();
                    Object string2 = string;
                    bl = ((String)string2).startsWith((String)object2);
                }
                if (stringArray == null) {
                    if (bl) {
                        CallbackInfo callbackInfo2 = callbackInfo;
                        callbackInfo2.cancel();
                        JsonConfigurationUtil jsonConfigurationUtil = JsonConfigurationUtil.jsonConfigurationUtil;
                        Object object3 = object;
                        int n2 = ((String)object3).length();
                        Object string3 = string;
                        boolean bl2 = 4 ^ 5;
                        String string4 = ((String)string3).substring(n2);
                        SettingUtil3 settingUtil3 = jsonConfigurationUtil.getSettingUtil3();
                        settingUtil3.calcEventCommand(string4, bl2);
                        return;
                    }
                    bl = DOOR_OPEN;
                }
                if (bl) break block9;
                Object object4 = object = new EventChatMessage((String)string);
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object4);
                Object object5 = object;
                n = ((EventCancellable)object5).isCancelled();
                if (stringArray == null) {
                    if (n != 0) {
                        CallbackInfo callbackInfo3 = callbackInfo;
                        callbackInfo3.cancel();
                        return;
                    }
                    Object object6 = object;
                    Object string5 = string;
                    String string6 = ((EventChatMessage)object6).getMessage();
                    n = string6.equals(string5) ? 1 : 0;
                }
                if (stringArray != null) break block10;
                if (n != 0) break block9;
                n = 3 ^ 3;
                CallbackInfo callbackInfo4 = callbackInfo;
                callbackInfo4.cancel();
                DOOR_OPEN = 2 ^ 3;
                Object object7 = object;
                String string7 = ((EventChatMessage)object7).getMessage();
                ClientPacketListener VeryBiasedToBottomHeight = TrapezoidHeight;
                VeryBiasedToBottomHeight.method_45729(string7);
            }
            DOOR_OPEN = n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getBlockEntityViewDistance(int n) {
        long l = classSeed ^ 0x16F886E03D25L;
        String[] stringArray = MixinHelper.method();
        ESP eSP = ESP.eSP;
        int n2 = ((ToggleableModule)eSP).isToggled();
        if (stringArray != null) return n2;
        if (n2 != 0) {
            ESP eSP2 = ESP.eSP;
            BooleanSetting booleanSetting = eSP2.booleanSetting;
            Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
            n2 = bl.booleanValue() ? 1 : 0;
            if (stringArray != null) return n2;
            if (n2 != 0) {
                ESP eSP3 = ESP.eSP;
                NumberSetting<Double> numberSetting = eSP3.numberSetting_9;
                Double d = (Double)((Setting)numberSetting).getValue();
                return Mth.method_15384((double)d);
            }
        }
        n2 = n;
        return n2;
    }

    public static void updateMatrices(Camera class_41842, Matrix4f matrix4f, Matrix4f matrix4f2, Matrix4f matrix4f3, Frustum class_46042) {
        long l = classSeed ^ 0x4F5F6A7C976DL;
        Camera class_41843 = class_41842;
        class_41842 = class_46042;
        class_46042 = class_41843;
        Camera class_41844 = class_41842;
        Matrix4f matrix4f4 = matrix4f3;
        Matrix4f matrix4f5 = matrix4f2;
        Matrix4f matrix4f6 = matrix4f;
        Frustum class_46043 = class_46042;
        CameraRenderStateUtil cameraRenderStateUtil = CameraRenderStateUtil.CONST_935;
        cameraRenderStateUtil.doclass_4184((Camera)class_46043, matrix4f6, matrix4f5, matrix4f4, (Frustum)class_41844);
    }

    public static SubmitNodeCollector onRenderHands(float f, PoseStack class_45872, SubmitNodeCollector class_116592, LocalPlayer class_7462, int n, CallbackInfo callbackInfo, int n2) {
        long l = classSeed ^ 0x778BAFCB7FE9L;
        Object object = class_45872;
        float f2 = f;
        object = new EventPoseStackSubmitNodeCollector((PoseStack)object, f2, class_116592);
        String[] stringArray = MixinHelper.method();
        Stage stage = Stage.getStage(n2);
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
        Object object3 = object;
        if (stringArray == null) {
            Object object4 = object3;
            if (((EventCancellable)object4).isCancelled()) {
                CallbackInfo callbackInfo2 = callbackInfo;
                callbackInfo2.cancel();
            }
            object3 = object;
        }
        Object object5 = object3;
        return ((EventPoseStackSubmitNodeCollector)object5).getclass_11659();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean isInitialized() {
        long l = classSeed ^ 0x21767A829CC4L;
        String[] stringArray = MixinHelper.method();
        CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
        if (stringArray == null) {
            if (commandExceptionUtil3 == null) return false;
            commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
        }
        CommandExceptionUtil3 commandExceptionUtil32 = commandExceptionUtil3;
        boolean bl = ((ToggleableModule)commandExceptionUtil32).isToggled();
        if (stringArray != null) return bl;
        if (!bl) return false;
        CommandExceptionUtil3 commandExceptionUtil33 = CommandExceptionUtil3.commandExceptionUtil3;
        BooleanSetting booleanSetting = commandExceptionUtil33.booleanSetting;
        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
        bl = bl2;
        if (stringArray != null) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    /*
     * Unable to fully structure code
     */
    public static void decorateName(net.minecraft.client.multiplayer.PlayerInfo var0, CallbackInfoReturnable<Component> var1_1) {
        block3: {
            block2: {
                var2_2 = MixinHelper.classSeed ^ 97499322047750L;
                var4_3 = MixinHelper.method();
                v0 = var0;
                var0 = var1_1;
                var1_1 = v0;
                v1 = VersionUtil4.versionUtil4;
                if (var4_3 != null) break block2;
                var6_4 = v1;
                if (!((ToggleableModule)var6_4).isToggled()) break block3;
                var12_5 = var0;
                v1 = var12_5.getReturnValue();
            }
            if (var4_3 != null) ** GOTO lbl17
            if (v1 != null) {
                var21_6 = var0;
                v1 = var21_6.getReturnValue();
lbl17:
                // 2 sources

                var27_7 = (Component)v1;
                v2 = var27_7.method_27661();
            } else {
                var30_8 = var1_1;
                var33_9 = ((net.minecraft.client.multiplayer.PlayerInfo)var30_8).method_2966();
                var36_10 = var33_9.name();
                v2 = Component.method_43470((String)var36_10);
            }
            var41_12 = var5_11 = v2;
            var40_13 = var1_1;
            var39_14 = VersionUtil4.versionUtil4;
            var45_15 = var39_14.calcclass_5250_1((net.minecraft.client.multiplayer.PlayerInfo)var40_13, var41_12);
            var44_16 = var0;
            var44_16.setReturnValue((Object)var45_15);
        }
    }

    public static void onClearChatMessages(CallbackInfo callbackInfo, boolean bl) {
        block2: {
            boolean bl2;
            CallbackInfo callbackInfo2;
            block3: {
                String[] stringArray;
                block1: {
                    long l = classSeed ^ 0x1967D3291186L;
                    stringArray = MixinHelper.method();
                    boolean bl3 = bl;
                    callbackInfo2 = callbackInfo;
                    bl2 = bl3;
                    if (stringArray != null) break block1;
                    if (!bl2) break block2;
                    ExtraChat extraChat = ExtraChat.extraChat;
                    bl2 = ((ToggleableModule)extraChat).isToggled();
                }
                if (stringArray != null) break block3;
                if (!bl2) break block2;
                ExtraChat extraChat = ExtraChat.extraChat;
                BooleanSetting booleanSetting = extraChat.booleanSetting_6;
                Boolean bl4 = (Boolean)((Setting)booleanSetting).getValue();
                bl2 = bl4;
            }
            if (bl2) {
                CallbackInfo callbackInfo3 = callbackInfo2;
                callbackInfo3.cancel();
            }
        }
    }

    public static void onReleaseKey(KeyMapping class_3042) {
        block4: {
            block5: {
                boolean bl;
                block8: {
                    String[] stringArray;
                    block7: {
                        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil;
                        block6: {
                            long l = classSeed ^ 0x189D505BFDB5L;
                            stringArray = MixinHelper.method();
                            if (stringArray != null) break block4;
                            if (!WATER_BORDER) break block5;
                            serverboundContainerClickPacketUtil = ServerboundContainerClickPacketUtil.serverboundContainerClickPacketUtil;
                            if (stringArray != null) break block6;
                            if (serverboundContainerClickPacketUtil == null) break block5;
                            serverboundContainerClickPacketUtil = ServerboundContainerClickPacketUtil.serverboundContainerClickPacketUtil;
                        }
                        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil2 = serverboundContainerClickPacketUtil;
                        bl = ((ToggleableModule)serverboundContainerClickPacketUtil2).isToggled();
                        if (stringArray != null) break block7;
                        if (!bl) break block5;
                        boolean bl2 = 3 & 4;
                        ServerboundContainerClickPacketUtil serverboundContainerClickPacketUtil3 = ServerboundContainerClickPacketUtil.serverboundContainerClickPacketUtil;
                        bl = serverboundContainerClickPacketUtil3.calcBool_137(bl2);
                    }
                    if (stringArray != null) break block8;
                    if (!bl) break block5;
                    KeyMapping EffectCommands = class_3042;
                    List<KeyMapping> list = ServerboundContainerClickPacketUtil.CONST_3579;
                    bl = list.contains(EffectCommands);
                }
                if (bl) {
                    return;
                }
            }
            IMixinKeyMapping iMixinKeyMapping = (IMixinKeyMapping)class_3042;
            iMixinKeyMapping.invokeReleaseKey();
        }
    }

    public static void getCameraDistance(Camera object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block0: {
            long l = classSeed ^ 0x28DCE3A64DABL;
            Camera class_41842 = object;
            CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
            Object object2 = object = new org.rusherhack.client.impl.events.game.render.StringBufferUtil(class_41842, callbackInfoReturnable2.getReturnValueF());
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            float f = ((org.rusherhack.client.impl.events.game.render.StringBufferUtil)object3).getFloat_6();
            CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable;
            if (f == callbackInfoReturnable3.getReturnValueF()) break block0;
            Float f2 = Float.valueOf(f);
            CallbackInfoReturnable<Float> callbackInfoReturnable4 = callbackInfoReturnable;
            callbackInfoReturnable4.setReturnValue((Object)f2);
        }
    }

    public static void setBlockEntityRenderStateBlockEntity(BlockEntityRenderState object, BlockEntity class_25862, float f) {
        block2: {
            BlockEntityRenderState class_119542;
            block1: {
                BlockEntityRenderState class_119543;
                long l = classSeed ^ 0x28BA91D1D27BL;
                String[] stringArray = MixinHelper.method();
                class_119542 = class_119543 = object;
                if (stringArray != null) break block1;
                if (!(class_119542 instanceof ExtBlockEntityRenderState)) break block2;
                class_119542 = class_119543;
            }
            object = (ExtBlockEntityRenderState)class_119542;
            if (class_25862 != null) {
                BlockEntity class_25863 = class_25862;
                BlockPos class_23382 = class_25863.method_11016();
                Object object2 = object;
                ((ExtBlockEntityRenderState)object2).rusherhack$setBlockEntityPos(class_23382);
                float f2 = f;
                Object object3 = object2;
                ((ExtBlockEntityRenderState)object3).rusherhack$setPartialTick(f2);
            }
        }
    }

    public static void setCallbackInfoReturnable_20(CallbackInfoReturnable<Integer> object) {
        CallbackInfoReturnable<Integer> callbackInfoReturnable;
        block12: {
            block11: {
                boolean bl;
                block10: {
                    long l = classSeed ^ 0x60A911F46EF1L;
                    String[] stringArray = MixinHelper.method();
                    callbackInfoReturnable = object;
                    CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                    bl = ((ToggleableModule)commandExceptionUtil3).isToggled();
                    if (stringArray != null) break block10;
                    if (!bl) break block11;
                    CommandExceptionUtil3 commandExceptionUtil32 = CommandExceptionUtil3.commandExceptionUtil3;
                    BooleanSetting booleanSetting = commandExceptionUtil32.booleanSetting_9;
                    Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                    bl = bl2;
                }
                if (bl) break block12;
            }
            return;
        }
        object = Dimension.getLoaded();
        if (object == null) {
            return;
        }
        Object object2 = object;
        switch (StringBufferUtil.CONST_4366[((Enum)object2).ordinal()]) {
            case 1: {
                while (false) {
                }
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting = commandExceptionUtil3.booleanSetting_5;
                Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
                if (!bl.booleanValue()) break;
                CommandExceptionUtil3 commandExceptionUtil33 = CommandExceptionUtil3.commandExceptionUtil3;
                ColorSetting colorSetting = commandExceptionUtil33.colorSetting_1;
                Integer n = colorSetting.getValueRGB();
                CallbackInfoReturnable<Integer> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)n);
                return;
            }
            case 2: {
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting = commandExceptionUtil3.booleanSetting_8;
                Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
                if (!bl.booleanValue()) break;
                CommandExceptionUtil3 commandExceptionUtil34 = CommandExceptionUtil3.commandExceptionUtil3;
                ColorSetting colorSetting = commandExceptionUtil34.colorSetting_2;
                Integer n = colorSetting.getValueRGB();
                CallbackInfoReturnable<Integer> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable3.setReturnValue((Object)n);
                return;
            }
            case 3: {
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting = commandExceptionUtil3.booleanSetting_2;
                Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
                if (!bl.booleanValue()) break;
                CommandExceptionUtil3 commandExceptionUtil35 = CommandExceptionUtil3.commandExceptionUtil3;
                ColorSetting colorSetting = commandExceptionUtil35.colorSetting_7;
                Integer n = colorSetting.getValueRGB();
                CallbackInfoReturnable<Integer> callbackInfoReturnable4 = callbackInfoReturnable;
                callbackInfoReturnable4.setReturnValue((Object)n);
                break;
            }
        }
    }

    public static Vec3 onPlayerMove(LocalPlayer object, Vec3 VanillaChestLoot, int n) {
        long l = classSeed ^ 0x410C04079602L;
        String[] stringArray = MixinHelper.method();
        LocalPlayer class_7462 = object;
        object = VanillaChestLoot;
        VanillaChestLoot = class_7462;
        Minecraft class_3102 = Globals.Minecraft;
        Vec3 PlayerWallHeadBlock = VanillaChestLoot;
        LocalPlayer ChatTypeDecoration = class_3102.player;
        if (!((Entity)PlayerWallHeadBlock).equals((Object)ChatTypeDecoration)) {
            return object;
        }
        if (object == null) {
            return null;
        }
        Stage stage = Stage.getStage(n);
        object = new EventMove((Vec3)object);
        Stage stage2 = stage;
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage2);
        Object object3 = object;
        if (stringArray == null) {
            Object object4 = object3;
            if (((EventCancellable)object4).isCancelled()) {
                return Vec3.ZERO;
            }
            object3 = object;
        }
        Object object5 = object3;
        return ((EventMove)object5).getMotion();
    }

    public static void getBlockFriction(Block object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block0: {
            long l = classSeed ^ 0x52382E04B3C6L;
            Block class_22482 = object;
            CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
            Float f = (Float)callbackInfoReturnable2.getReturnValue();
            Object object2 = object = new EventBlock(class_22482, f.floatValue());
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable;
            if (((EventBlock)object3).getFloat_11() == callbackInfoReturnable3.getReturnValueF()) break block0;
            Object object4 = object;
            Float f2 = Float.valueOf(((EventBlock)object4).getFloat_11());
            CallbackInfoReturnable<Float> callbackInfoReturnable4 = callbackInfoReturnable;
            callbackInfoReturnable4.setReturnValue((Object)f2);
        }
    }

    public static void onRenderTablistPingIcon(GuiGraphics class_3322, int n, int n2, net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider, CallbackInfo callbackInfo) {
        long l = classSeed ^ 0xA1AEBF2E3EEL;
        String[] stringArray = MixinHelper.method();
        GuiGraphics class_3323 = class_3322;
        class_3322 = ServerMetricsSamplersProvider;
        ServerMetricsSamplersProvider = class_3323;
        VersionUtil4 versionUtil4 = VersionUtil4.versionUtil4;
        int n3 = ((ToggleableModule)versionUtil4).isToggled();
        if (stringArray == null) {
            if (n3 == 0) {
                return;
            }
            VersionUtil4 versionUtil42 = VersionUtil4.versionUtil4;
            EnumSetting<ExtraTabMode2> enumSetting = versionUtil42.enumSetting_1;
            ExtraTabMode2 extraTabMode2 = ExtraTabMode2.NORMAL;
            ExtraTabMode2 extraTabMode22 = (ExtraTabMode2)((Object)((Setting)enumSetting).getValue());
            n3 = ((Enum)extraTabMode22).equals((Object)extraTabMode2) ? 1 : 0;
        }
        if (stringArray == null) {
            if (n3 != 0) {
                return;
            }
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
            VersionUtil4 versionUtil43 = VersionUtil4.versionUtil4;
            EnumSetting<ExtraTabMode2> enumSetting = versionUtil43.enumSetting_1;
            ExtraTabMode2 extraTabMode2 = ExtraTabMode2.NUMBER;
            ExtraTabMode2 extraTabMode23 = (ExtraTabMode2)((Object)((Setting)enumSetting).getValue());
            n3 = ((Enum)extraTabMode23).equals((Object)extraTabMode2) ? 1 : 0;
        }
        if (stringArray == null) {
            if (n3 == 0) {
                return;
            }
            GuiGraphics PlayerList = class_3322;
            n3 = ((net.minecraft.client.multiplayer.PlayerInfo)PlayerList).method_2959();
        }
        int n4 = n3;
        Color color = Color.GREEN;
        Color color2 = Color.RED;
        long cfr_ignored_0 = 0x1761DFEF827AB60DL ^ l;
        int n5 = ColorUtils.interpolateColor(color.getRGB(), color2.getRGB(), (float)MathUtils.clamp(n4, 2 & 5, 200) / 200.0f);
        String string = String.valueOf(n4);
        Minecraft class_3102 = Globals.Minecraft;
        Minecraft MonsterRoomFeature = Globals.Minecraft;
        String string2 = string;
        Font PackMetadataSection = MonsterRoomFeature.font;
        int n6 = n5;
        int n7 = n2;
        int n8 = n - PackMetadataSection.method_1727(string2);
        String string3 = string2;
        Font class_3273 = class_3102.font;
        net.minecraft.client.multiplayer.PlayerInfo class_6403 = ServerMetricsSamplersProvider;
        ((GuiGraphics)class_6403).method_25303(class_3273, string3, n8, n7, n6);
    }

    public static boolean shouldAddEatEffect() {
        long l = classSeed ^ 0x682C37897E5FL;
        Util util = new Util();
        String[] stringArray = MixinHelper.method();
        Util util2 = util;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(util2);
        String[] stringArray2 = stringArray;
        Util util3 = util;
        boolean bl = ((EventCancellable)util3).isCancelled();
        if (stringArray2 == null) {
            if (!bl) {
                return (2 ^ 3) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public static boolean method(Level class_19372) {
        double d;
        block4: {
            block5: {
                boolean bl;
                block2: {
                    block3: {
                        long l = classSeed ^ 0x18EFF4557EF5L;
                        String[] stringArray = MixinHelper.method();
                        Level class_19373 = class_19372;
                        bl = class_19373.method_8419();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                        IMixinLevel iMixinLevel = (IMixinLevel)class_19372;
                        double d2 = (double)iMixinLevel.getRainLevel() - 0.2;
                        d = d2 == 0.0 ? 0 : (d2 > 0.0 ? 1 : -1);
                        if (stringArray != null) break block4;
                        if (d <= 0) break block5;
                    }
                    bl = true;
                }
                return bl;
            }
            d = 0.0;
        }
        return (boolean)d;
    }

    public static void onReleaseUseItem(CallbackInfo object) {
        block0: {
            long l = classSeed ^ 0x497EEBB5CB85L;
            CallbackInfo callbackInfo = object;
            Object object2 = object = new EventPayload7();
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static GuiGraphics unwrapChatGraphics(ChatComponent.class_12233 class_122332) {
        block6: {
            ChatComponent.class_12233 class_122333;
            block5: {
                boolean bl;
                block4: {
                    long l = classSeed ^ 0x3C4D9EF4CD9DL;
                    String[] stringArray = MixinHelper.method();
                    bl = class_122332 instanceof IMixinChatComponent$DrawingBackgroundGraphicsAccess;
                    if (stringArray != null) break block4;
                    if (bl) {
                        IMixinChatComponent$DrawingBackgroundGraphicsAccess iMixinChatComponent$DrawingBackgroundGraphicsAccess = (IMixinChatComponent$DrawingBackgroundGraphicsAccess)class_122332;
                        return iMixinChatComponent$DrawingBackgroundGraphicsAccess.rusherhack$getGraphics();
                    }
                    class_122333 = class_122332;
                    if (stringArray != null) break block5;
                    bl = class_122333 instanceof IMixinChatComponent$DrawingFocusedGraphicsAccess;
                }
                if (!bl) break block6;
                class_122333 = class_122332;
            }
            IMixinChatComponent$DrawingFocusedGraphicsAccess iMixinChatComponent$DrawingFocusedGraphicsAccess = (IMixinChatComponent$DrawingFocusedGraphicsAccess)class_122333;
            return iMixinChatComponent$DrawingFocusedGraphicsAccess.rusherhack$getGraphics();
        }
        return null;
    }

    public static void setCallbackInfoReturnable_21(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x3C7B28BB1BFAL;
                String[] stringArray = MixinHelper.method();
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                bl = ((ToggleableModule)commandExceptionUtil3).isToggled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                CommandExceptionUtil3 commandExceptionUtil32 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting = commandExceptionUtil32.booleanSetting_9;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                Integer n = 5 >> 3;
                CallbackInfoReturnable<Integer> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)n);
            }
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static EventRenderBlockEntity onRenderBlockEntity(BlockEntity var0, BlockEntityRenderState var1_1, PoseStack var2_2, SubmitNodeCollector var3_3, int var4_4) {
        var5_5 = MixinHelper.classSeed ^ 10388761902103L;
        var7_6 = MixinHelper.method();
        v0 = var0 /* !! */ ;
        var0 /* !! */  = var1_1;
        var1_1 = v0;
        v1 = var0 /* !! */ ;
        if (var7_6 != null) ** GOTO lbl10
        if (v1 instanceof ExtBlockEntityRenderState) {
            v1 = var0 /* !! */ ;
lbl10:
            // 2 sources

            var16_9 = var9_7 = (ExtBlockEntityRenderState)v1;
            v2 = var16_9.rusherhack$getPartialTick();
        } else {
            v2 = 0.0f;
        }
        var8_10 = v2;
        var19_11 = Globals.Minecraft;
        var22_12 = var19_11.gameRenderer;
        var9_8 = var3_3 == var22_12.method_72910() ? 2 ^ 3 : 0;
        var28_13 = var0 /* !! */ ;
        var0 /* !! */  = new EventRenderBlockEntity((BlockEntity)var1_1, (BlockEntityRenderState)var0 /* !! */ , var8_10, var2_2, var3_3, ((BlockEntityRenderState)var28_13).lightCoords, (boolean)var9_8);
        var33_14 = Stage.getStage(var4_4);
        var32_15 /* !! */  = var0 /* !! */ ;
        var31_16 = JsonConfigurationUtil.CONST_4221;
        var31_16.post((org.rusherhack.core.event.type.Event)var32_15 /* !! */ , var33_14);
        return var0 /* !! */ ;
    }

    public static void onDestroyBlock(BlockPos object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = classSeed ^ 0x5DEC1924B456L;
        CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = object;
        object = callbackInfoReturnable;
        callbackInfoReturnable = callbackInfoReturnable2;
        Object object2 = object = new UnsupportedOperationExceptionUtil((BlockPos)callbackInfoReturnable);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
    }

    public static void isElytraFlying(LivingEntity object, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n) {
        block5: {
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2;
            int n2;
            block4: {
                long l = classSeed ^ 0x1F3189D3A95AL;
                String[] stringArray = MixinHelper.method();
                LivingEntity class_13092 = object;
                Minecraft class_3102 = Globals.Minecraft;
                LivingEntity class_13093 = class_13092;
                LocalPlayer class_7462 = class_3102.player;
                if (!((Entity)class_13093).equals((Object)class_7462)) {
                    return;
                }
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
                object = new EventPayload5(callbackInfoReturnable3.getReturnValueZ());
                Stage stage = Stage.getStage(n);
                Object object2 = object;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
                Object object3 = object;
                n2 = ((EventCancellable)object3).isCancelled();
                if (stringArray == null) {
                    if (n2 != 0) {
                        Boolean bl = (3 ^ 3) != 0;
                        CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable;
                        callbackInfoReturnable4.setReturnValue((Object)bl);
                        return;
                    }
                    n2 = n;
                }
                if (stringArray != null) break block4;
                if (n2 != 0) break block5;
                Object object4 = object;
                n2 = ((EventPayload5)object4).getBool_1() ? 1 : 0;
            }
            if (n2 != (callbackInfoReturnable2 = callbackInfoReturnable).getReturnValueZ()) {
                Object object5 = object;
                Boolean bl = ((EventPayload5)object5).getBool_1();
                CallbackInfoReturnable<Boolean> callbackInfoReturnable5 = callbackInfoReturnable;
                callbackInfoReturnable5.setReturnValue((Object)bl);
            }
        }
    }

    public static void onRenderArmorLayer(CallbackInfo object) {
        block0: {
            long l = classSeed ^ 0x58FB24E4968L;
            CallbackInfo callbackInfo = object;
            Object object2 = object = new EventRenderEntity$Armor();
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    private static void setString_22(String string) {
        long l = classSeed ^ 0x5FD006450B77L;
        String[] stringArray = MixinHelper.method();
        if (stringArray == null) {
            if (DANGER_FIRE) {
                return;
            }
            String string2 = string;
            HashMap<String, Tuple<Runnable, Runnable>> hashMap = CONST_3;
            Tuple<Runnable, Runnable> class_35452 = hashMap.get(string2);
            Runnable runnable = (Runnable)class_35452.method_15442();
            runnable.run();
        }
    }

    public static float getTimerSpeed() {
        long l = classSeed ^ 0x7239568AD2A0L;
        return Timer.floatValue;
    }

    public static boolean canStartSprintingWhileElytraFlying(boolean bl) {
        boolean bl2;
        block4: {
            block5: {
                boolean bl3;
                block2: {
                    block3: {
                        long l = classSeed ^ 0x78F32B8CA25EL;
                        String[] stringArray = MixinHelper.method();
                        bl3 = bl;
                        if (stringArray != null) break block2;
                        if (bl3) break block3;
                        ElytraFly elytraFly = ElytraFly.elytraFly;
                        bl2 = ((ToggleableModule)elytraFly).isToggled();
                        if (stringArray != null) break block4;
                        if (!bl2) break block5;
                    }
                    bl3 = true;
                }
                return bl3;
            }
            bl2 = false;
        }
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getChatLineLimit(int n) {
        long l = classSeed ^ 0x5B94BFD96A9FL;
        String[] stringArray = MixinHelper.method();
        int n2 = WATER_BORDER;
        if (stringArray != null) return n2;
        if (n2 != 0) {
            ExtraChat extraChat = ExtraChat.extraChat;
            n2 = ((ToggleableModule)extraChat).isToggled() ? 1 : 0;
            if (stringArray != null) return n2;
            if (n2 != 0) {
                ExtraChat extraChat2 = ExtraChat.extraChat;
                NumberSetting<Integer> numberSetting = extraChat2.numberSetting_2;
                Integer n3 = (Integer)((Setting)numberSetting).getValue();
                return n3;
            }
        }
        n2 = n;
        return n2;
    }

    public static void onPlayerTick(LocalPlayer object, int n, CallbackInfo callbackInfo) {
        String[] stringArray;
        Stage stage;
        Object class_7462;
        long l;
        block14: {
            block13: {
                Minecraft class_3102;
                block12: {
                    l = classSeed ^ 0x799DA1125027L;
                    class_7462 = object;
                    stage = Stage.getStage(n);
                    stringArray = MixinHelper.method();
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    if (stringArray != null) break block12;
                    Minecraft SaveAllCommand = MonsterRoomFeature;
                    if (SaveAllCommand.player == null) break block13;
                    MonsterRoomFeature = class_3102 = Globals.Minecraft;
                }
                if (class_3102.level != null) break block14;
            }
            return;
        }
        long cfr_ignored_0 = 0x7021D0326B4F2B1FL ^ l;
        String string = "\u0007m\u0006p\u0010j\u001dy\u0016s*l\u001c{\u001eG\u0005t\u0014a\u0010j";
        String string2 = "rusherhack_tick_player";
        ProfilerFiller class_36952 = Profiler.method_64146();
        class_36952.method_15396(string2);
        object = new EventPlayerUpdate((LocalPlayer)class_7462);
        Stage stage2 = stage;
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage2);
        ProfilerFiller class_36953 = Profiler.method_64146();
        class_36953.method_15407();
        Object object3 = object;
        int n2 = ((EventCancellable)object3).isCancelled();
        if (stringArray == null) {
            if (n2 != 0) {
                CallbackInfo callbackInfo2 = callbackInfo;
                callbackInfo2.cancel();
                return;
            }
            Stage stage3 = Stage.PRE;
            Stage stage4 = stage;
            n2 = ((Enum)stage4).equals((Object)stage3);
        }
        if (stringArray == null) {
            if (n2 != 0) {
                Object ChatTypeDecoration = class_7462;
                field_11 = ((Entity)ChatTypeDecoration).method_36454();
                Object class_7464 = ChatTypeDecoration;
                LAVA = ((Entity)class_7464).method_36455();
                Object class_7465 = ChatTypeDecoration;
                OPEN = ((Entity)class_7465).method_23317();
                Object class_7466 = ChatTypeDecoration;
                DANGER_OTHER = ((Entity)class_7466).method_23318();
                Object class_7467 = ChatTypeDecoration;
                LEAVES = ((Entity)class_7467).method_23321();
                Object class_7468 = ChatTypeDecoration;
                malus = ((Entity)class_7468).method_24828();
            }
            Stage stage5 = stage;
            n2 = StringBufferUtil.CONST_4367[((Enum)stage5).ordinal()];
        }
        switch (n2) {
            case 1: {
                while (false) {
                }
                Object object4 = object;
                float f = ((EventPlayerUpdate)object4).getYaw();
                Object class_74610 = class_7462;
                ((Entity)class_74610).method_36456(f);
                Object object5 = object4;
                float f2 = ((EventPlayerUpdate)object5).getPitch();
                Object class_74611 = class_7462;
                ((Entity)class_74611).method_36457(f2);
                Object object6 = object;
                Object object7 = object;
                Object object8 = object;
                double d = ((EventPlayerUpdate)object8).getZ();
                double d2 = ((EventPlayerUpdate)object7).getY();
                double d3 = ((EventPlayerUpdate)object6).getX();
                Object class_74612 = class_74611;
                ((Entity)class_74612).method_5814(d3, d2, d);
                Object object9 = object;
                boolean bl = ((EventPlayerUpdate)object9).isOnGround();
                IMixinEntity iMixinEntity = (IMixinEntity)class_7462;
                iMixinEntity.setOnGround(bl);
                return;
            }
            case 2: {
                float f = field_11;
                Object class_74613 = class_7462;
                ((Entity)class_74613).method_36456(f);
                float f3 = LAVA;
                Object class_74614 = class_74613;
                ((Entity)class_74614).method_36457(f3);
                double d = LEAVES;
                double d4 = DANGER_OTHER;
                double d5 = OPEN;
                Object class_74615 = class_74613;
                ((Entity)class_74615).method_5814(d5, d4, d);
                boolean bl = malus;
                IMixinEntity iMixinEntity = (IMixinEntity)class_74613;
                iMixinEntity.setOnGround(bl);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static Object getCameraEntity(Object object) {
        long l = classSeed ^ 0x7DA58D49CB55L;
        String[] stringArray = MixinHelper.method();
        Object object2 = Freecam.freecam;
        if (stringArray != null) return object2;
        Object object3 = object2;
        if (((ToggleableModule)object3).isToggled()) {
            Minecraft class_3102 = Globals.Minecraft;
            object2 = class_3102.player;
            if (stringArray != null) return object2;
            if (object2 != null) {
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                object2 = MonsterRoomFeature.player;
                if (stringArray != null) return object2;
                Object object4 = object2;
                Object object5 = object;
                if (((Entity)object4).equals(object5)) {
                    return null;
                }
            }
        }
        object2 = object;
        return object2;
    }

    public static void onHealthUpdate(float f) {
        block0: {
            long l = classSeed ^ 0x5BF6D7428D8CL;
            if (!(f <= 0.0f)) break block0;
            EventPayload6 eventPayload6 = new EventPayload6();
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(eventPayload6);
        }
    }

    public static void onDamageBlock(BlockPos object, Direction class_23502, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x38C3248B356FL;
                Object object2 = object;
                object = class_23502;
                class_23502 = object2;
                object = new org.rusherhack.client.impl.events.game.Util((BlockPos)class_23502, (Direction)object);
                String[] stringArray = MixinHelper.method();
                Stage stage = Stage.getStage(n);
                Object object22 = object;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object22, stage);
                Object object3 = object;
                bl = ((EventCancellable)object3).isCancelled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                bl = ((CallbackInfo)callbackInfoReturnable2).isCancellable();
            }
            if (bl) {
                boolean bl2 = 2 ^ 3;
                Object object4 = object;
                ((EventCancellable)object4).setCancelled(bl2);
            }
        }
    }

    public static void onDisconnect(int n, CallbackInfo callbackInfo) {
        block2: {
            CallbackInfo callbackInfo2;
            block3: {
                long l = classSeed ^ 0x770BCA397C1AL;
                int n2 = n;
                Stage stage = Stage.getStage(n2);
                EventQuit eventQuit = new EventQuit(EventQuit$Reason.DISCONNECT);
                String[] stringArray = MixinHelper.method();
                Stage stage2 = stage;
                EventQuit eventQuit2 = eventQuit;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)eventQuit2, stage2);
                EventQuit eventQuit3 = eventQuit;
                if (!((EventCancellable)eventQuit3).isCancelled()) break block2;
                callbackInfo2 = callbackInfo;
                if (stringArray != null) break block3;
                if (callbackInfo2 == null) break block2;
                callbackInfo2 = callbackInfo;
            }
            CallbackInfo callbackInfo3 = callbackInfo2;
            callbackInfo3.cancel();
        }
    }

    public static Component onAddMessage(Component object) {
        long l = classSeed ^ 0x2BD0FE28787FL;
        Component class_25612 = object;
        String[] stringArray = MixinHelper.method();
        Object object2 = object = new EventAddChat(class_25612);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
        String[] stringArray2 = stringArray;
        Object object3 = object;
        if (stringArray2 == null) {
            Object object4 = object3;
            if (((EventCancellable)object4).isCancelled()) {
                return null;
            }
            object3 = object;
        }
        Object object5 = object3;
        return ((EventAddChat)object5).getChatComponent();
    }

    public static void onLoadChunk(int n, int n2, LevelChunk class_28182, CallbackInfoReturnable<LevelChunk> callbackInfoReturnable, int n3) {
        long l = classSeed ^ 0x3D01D503677FL;
        int n4 = n;
        n = n2;
        n2 = n4;
        EventChunk$Load eventChunk$Load = new EventChunk$Load(new ChunkPos(n2, n), class_28182);
        Stage stage = Stage.getStage(n3);
        EventChunk$Load eventChunk$Load2 = eventChunk$Load;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventChunk$Load2, stage);
    }

    public static void onRenderItemSlot(GuiGraphics object, Slot class_17352, int n, CallbackInfo callbackInfo) {
        block0: {
            long l = classSeed ^ 0x793D8FF137C1L;
            GuiGraphics class_3322 = object;
            object = class_17352;
            class_17352 = class_3322;
            object = new EventGuiGraphicsSlot((GuiGraphics)class_17352, (Slot)object);
            Stage stage = Stage.getStage(n);
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onRenderLevel(DeltaTracker class_97792, LightTexture class_7652, Operation<Void> operation) {
        block2: {
            boolean bl;
            long l = classSeed ^ 0x17EC14DD9B37L;
            String[] stringArray = MixinHelper.method();
            DeltaTracker class_97793 = class_97792;
            boolean bl2 = bl = MixinHelper.isInitialized();
            if (stringArray == null) {
                if (bl2) {
                    boolean bl3 = 3 & 5;
                    IMixinLightTexture iMixinLightTexture = (IMixinLightTexture)class_7652;
                    iMixinLightTexture.setUpdateLightTexture(bl3);
                }
                field = bl;
                Object[] objectArray = new Object[3 >> 1];
                objectArray[2 & 5] = class_97793;
                Object[] objectArray2 = objectArray;
                Operation<Void> operation2 = operation;
                operation2.call(objectArray2);
                field = 3 >> 2;
                bl2 = bl;
            }
            if (!bl2) break block2;
            boolean bl4 = 5 >> 2;
            IMixinLightTexture iMixinLightTexture = (IMixinLightTexture)class_7652;
            iMixinLightTexture.setUpdateLightTexture(bl4);
            float f = 1.0f;
            LightTexture class_7653 = class_7652;
            class_7653.method_3313(f);
        }
    }

    public static void isPlayerControllingCamera(LocalPlayer callbackInfoReturnable, CallbackInfoReturnable<Boolean> callbackInfoReturnable2) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x4F030A85962L;
                String[] stringArray = MixinHelper.method();
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                callbackInfoReturnable2 = callbackInfoReturnable3;
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable2;
                bl = ((Entity)callbackInfoReturnable4).equals((Object)class_7462);
                if (stringArray != null) break block1;
                if (!bl) break block2;
                Freecam freecam = Freecam.freecam;
                bl = ((ToggleableModule)freecam).isToggled();
            }
            if (bl) {
                Boolean bl2 = 3 >> 1;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable5 = callbackInfoReturnable;
                callbackInfoReturnable5.setReturnValue((Object)bl2);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void onReceivePacket(Packet<?> var0, CallbackInfo var1_3, boolean var2_4) {
        block15: {
            block12: {
                block13: {
                    block14: {
                        block11: {
                            block9: {
                                block10: {
                                    var3_6 = MixinHelper.classSeed ^ 127879127088563L;
                                    var5_7 = MixinHelper.method();
                                    var0_1 = var2_4;
                                    var2_5 = var0;
                                    if (var2_5 == null) break block9;
                                    v0 = Globals.Minecraft;
                                    if (var5_7 != null) break block10;
                                    var10_8 = v0;
                                    if (var10_8.player == null) break block9;
                                    v0 = var68_9 = Globals.Minecraft;
                                }
                                if (var68_9.level != null) break block11;
                            }
                            return;
                        }
                        v1 = var0_1;
                        if (var5_7 != null) break block12;
                        if (v1) break block13;
                        v2 = PingSpoof.pingSpoof;
                        if (var5_7 != null) break block14;
                        if (v2 == null) break block13;
                        v2 = PingSpoof.pingSpoof;
                    }
                    var31_10 = v2;
                    v1 = ((ToggleableModule)var31_10).isToggled();
                    if (var5_7 != null) break block12;
                    if (v1) {
                        var38_11 = var2_5;
                        var37_12 = PingSpoof.pingSpoof;
                        v1 = var37_12.calcBool_112(var38_11);
                        if (var5_7 == null) {
                            if (v1) {
                                var47_13 = var1_3;
                                var47_13.cancel();
                                return;
                            } else {
                                ** GOTO lbl38
                            }
                        } else {
                            ** GOTO lbl37
                        }
                    }
                    break block13;
lbl37:
                    // 2 sources

                    break block12;
                }
                v1 = var0_1;
            }
            var0_2 = v1 != false ? Stage.POST : Stage.PRE;
            var6_14 = new EventPacket$Receive(var2_5);
            var58_15 = var0_2;
            var57_16 = var6_14;
            var56_17 = JsonConfigurationUtil.CONST_4221;
            var56_17.post((org.rusherhack.core.event.type.Event)var57_16, var58_15);
            var61_18 = var6_14;
            if (!((EventCancellable)var61_18).isCancelled()) break block15;
            var64_19 = var1_3;
            var64_19.cancel();
        }
    }

    public static void onRenderChat(GuiGraphics class_3322, int n, int n2, int n3, int n4, CallbackInfo callbackInfo) {
        block1: {
            long l = classSeed ^ 0x4F3698528F90L;
            int n5 = n;
            GuiGraphics class_3323 = class_3322;
            Minecraft class_3102 = Globals.Minecraft;
            Options ReplaceBlockFeature = class_3102.options;
            OptionInstance class_71722 = ReplaceBlockFeature.method_42539();
            if (class_71722.method_41753() == ChatVisiblity.HIDDEN) {
                return;
            }
            Stage stage = Stage.getStage(n4);
            EventGuiGraphics eventGuiGraphics = new EventGuiGraphics(class_3323, n5, n2, n3);
            Stage stage2 = stage;
            EventGuiGraphics eventGuiGraphics2 = eventGuiGraphics;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)eventGuiGraphics2, stage2);
            EventGuiGraphics eventGuiGraphics3 = eventGuiGraphics;
            if (!((EventCancellable)eventGuiGraphics3).isCancelled()) break block1;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void modifyTridentCollision(Args args, LivingEntity class_13092) {
        block2: {
            long l = classSeed ^ 0x354FF53A96E8L;
            String[] stringArray = MixinHelper.method();
            Args args2 = args;
            args = class_13092;
            class_13092 = args2;
            boolean bl = args instanceof LocalPlayer;
            if (stringArray == null) {
                if (!bl) {
                    return;
                }
                ScrollbarUtil2 scrollbarUtil2 = ScrollbarUtil2.scrollbarUtil2;
                bl = ((ToggleableModule)scrollbarUtil2).isToggled();
            }
            if (!bl) break block2;
            Double d = 1.0;
            int n = 3 & 4;
            LivingEntity class_13093 = class_13092;
            ((Args)class_13093).set(n, (Object)d);
        }
    }

    public static void onBlockPlacePacket(InteractionHand class_12682, BlockHitResult class_39652, InteractionResult class_12692) {
        block3: {
            BlockHitResultUtil blockHitResultUtil;
            block2: {
                long l = classSeed ^ 0x56CB9298A1B2L;
                String[] stringArray = MixinHelper.method();
                InteractionHand class_12683 = class_12682;
                class_12682 = class_12692;
                class_12692 = class_12683;
                blockHitResultUtil = BlockHitResultUtil.blockHitResultUtil;
                if (stringArray != null) break block2;
                BlockHitResultUtil blockHitResultUtil2 = blockHitResultUtil;
                if (!((ToggleableModule)blockHitResultUtil2).isToggled()) break block3;
                blockHitResultUtil = BlockHitResultUtil.blockHitResultUtil;
            }
            InteractionHand class_12684 = class_12682;
            BlockHitResult class_39653 = class_39652;
            InteractionResult class_12693 = class_12692;
            BlockHitResultUtil blockHitResultUtil3 = blockHitResultUtil;
            blockHitResultUtil3.doclass_1268((InteractionHand)class_12693, class_39653, (InteractionResult)class_12684);
        }
    }

    public static void getEntityStepHeight(Entity object, CallbackInfoReturnable<Float> callbackInfoReturnable) {
        block3: {
            Entity class_12972;
            block2: {
                Entity class_12973;
                long l = classSeed ^ 0x6852BEE5DF31L;
                String[] stringArray = MixinHelper.method();
                class_12972 = class_12973 = object;
                if (stringArray != null) break block2;
                if (!(class_12972 instanceof LivingEntity)) break block3;
                class_12972 = class_12973;
            }
            object = (LivingEntity)class_12972;
            CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
            Object object2 = object = new org.rusherhack.client.impl.events.game.StringBufferUtil2((LivingEntity)object, callbackInfoReturnable2.getReturnValueF());
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            Float f = Float.valueOf(((EventLivingEntity)object3).getFloat_9());
            CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable;
            callbackInfoReturnable3.setReturnValue((Object)f);
        }
    }

    private static void setString_23(String string) {
        long l = classSeed ^ 0x13558B7260C2L;
        String[] stringArray = MixinHelper.method();
        if (stringArray == null) {
            if (DANGER_FIRE) {
                return;
            }
            String string2 = string;
            HashMap<String, Tuple<Runnable, Runnable>> hashMap = CONST_3;
            Tuple<Runnable, Runnable> class_35452 = hashMap.get(string2);
            Runnable runnable = (Runnable)class_35452.method_15441();
            runnable.run();
        }
    }

    public static void onHotbarScroll(double d, CallbackInfo callbackInfo) {
        block0: {
            org.rusherhack.client.impl.events.game.EventPayload3 eventPayload3;
            long l = classSeed ^ 0x4FCF15F2CB34L;
            org.rusherhack.client.impl.events.game.EventPayload3 eventPayload32 = eventPayload3 = new org.rusherhack.client.impl.events.game.EventPayload3(d);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(eventPayload32);
            org.rusherhack.client.impl.events.game.EventPayload3 eventPayload33 = eventPayload3;
            if (!((EventCancellable)eventPayload33).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void forcePlaceHook(Player class_16572, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        int n;
        InteractionHand[] class_1268Array;
        Player class_16573;
        String[] stringArray;
        block10: {
            block8: {
                InteractionHand[] class_1268Array2;
                block9: {
                    boolean bl;
                    block7: {
                        long l = classSeed ^ 0x4BCEE8658C65L;
                        stringArray = MixinHelper.method();
                        class_16573 = class_16572;
                        Minecraft class_3102 = Globals.Minecraft;
                        LocalPlayer class_7462 = class_3102.player;
                        Player class_16574 = class_16573;
                        bl = ((Entity)class_16574).equals((Object)class_7462);
                        if (stringArray != null) break block7;
                        if (!bl) break block8;
                        PlayerInputUtil2 playerInputUtil2 = PlayerInputUtil2.playerInputUtil2;
                        bl = ((ToggleableModule)playerInputUtil2).isToggled();
                    }
                    if (!bl) break block8;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    class_1268Array2 = class_1268Array = MonsterRoomFeature.hitResult;
                    if (stringArray != null) break block9;
                    if (!(class_1268Array2 instanceof BlockHitResult)) break block8;
                    class_1268Array2 = class_1268Array;
                }
                BlockHitResult cfr_ignored_0 = (BlockHitResult)class_1268Array2;
                if (stringArray == null) break block10;
            }
            return;
        }
        class_1268Array = InteractionHand.values();
        int n2 = class_1268Array.length;
        int n3 = n = 3 >> 2;
        while (n3 < n2) {
            Player class_16575 = class_16572 = class_1268Array[n];
            Player class_16576 = class_16573;
            Player class_16577 = class_16572 = ((LivingEntity)class_16576).method_5998((InteractionHand)class_16575);
            Item class_17922 = ((ItemStack)class_16577).method_7909();
            PlayerInputUtil2 playerInputUtil2 = PlayerInputUtil2.playerInputUtil2;
            n3 = playerInputUtil2.calcBool_36(class_17922) ? 1 : 0;
            if (stringArray == null) {
                if (n3 != 0) {
                    Boolean bl = (2 ^ 3) != 0;
                    CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                    callbackInfoReturnable2.setReturnValue((Object)bl);
                    return;
                }
                Player class_16578 = class_16572;
                n3 = ((ItemStack)class_16578).method_7960() ? 1 : 0;
            }
            if (stringArray != null) continue;
            if (n3 == 0) {
                return;
            }
            n3 = ++n;
        }
    }

    public static boolean onClickCommand(String string) {
        long l = classSeed ^ 0x4DA4D9D56087L;
        String[] stringArray = MixinHelper.method();
        long cfr_ignored_0 = 0x75348FB945BA4DA3L ^ l;
        String string2 = "%\u001b$\u00062\u001c?\u000f4\u0005y\r?\u000f#T";
        String string3 = "rusherhack.chat:";
        String string4 = string;
        boolean bl = string4.startsWith(string3);
        if (stringArray == null) {
            if (bl) {
                long cfr_ignored_1 = 0xA931A9AED3635ABL ^ l;
                String string5 = "\u0007m\u0006p\u0010j\u001dy\u0016s[{\u001dy\u0001\"";
                String string6 = "rusherhack.chat:";
                int n = string6.length();
                String string7 = string;
                String string8 = string7.substring(n);
                ChatUtils.print(string8);
                return (3 & 5) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public static void getCameraFov(Camera callbackInfoReturnable, float f, boolean bl, CallbackInfoReturnable<Float> callbackInfoReturnable2) {
        block4: {
            boolean bl2;
            block3: {
                long l = classSeed ^ 0x54EB4C89B0E6L;
                String[] stringArray = MixinHelper.method();
                CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable;
                callbackInfoReturnable = callbackInfoReturnable2;
                callbackInfoReturnable2 = callbackInfoReturnable3;
                bl2 = bl;
                if (stringArray == null) {
                    if (bl2) {
                        CallbackInfoReturnable<Float> callbackInfoReturnable4 = callbackInfoReturnable;
                        Float f2 = (Float)callbackInfoReturnable4.getReturnValue();
                        IKeyUtil iKeyUtil = IKeyUtil.iKeyUtil;
                        Float f3 = Float.valueOf(f2.floatValue() / iKeyUtil.getFloat_29());
                        CallbackInfoReturnable<Float> callbackInfoReturnable5 = callbackInfoReturnable4;
                        callbackInfoReturnable5.setReturnValue((Object)f3);
                        return;
                    }
                    ViewModel viewModel = ViewModel.viewModel;
                    bl2 = ((ToggleableModule)viewModel).isToggled();
                }
                if (stringArray != null) break block3;
                if (!bl2) break block4;
                bl2 = bl;
            }
            if (!bl2) {
                ViewModel viewModel = ViewModel.viewModel;
                NumberSetting<Float> numberSetting = viewModel.numberSetting_1;
                Float f4 = (Float)((Setting)numberSetting).getValue();
                CallbackInfoReturnable<Float> callbackInfoReturnable6 = callbackInfoReturnable;
                callbackInfoReturnable6.setReturnValue((Object)f4);
            }
        }
    }

    public static void isNoGravity(Entity callbackInfoReturnable, CallbackInfoReturnable<Boolean> callbackInfoReturnable2) {
        block2: {
            boolean bl;
            block3: {
                CallbackInfoReturnable<Boolean> callbackInfoReturnable3;
                String[] stringArray;
                block1: {
                    long l = classSeed ^ 0x9CC2540DA60L;
                    stringArray = MixinHelper.method();
                    CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable;
                    callbackInfoReturnable = callbackInfoReturnable2;
                    callbackInfoReturnable2 = callbackInfoReturnable4;
                    Minecraft class_3102 = Globals.Minecraft;
                    callbackInfoReturnable3 = class_3102.player;
                    if (stringArray != null) break block1;
                    if (callbackInfoReturnable3 == null) break block2;
                    callbackInfoReturnable3 = callbackInfoReturnable2;
                }
                Minecraft MonsterRoomFeature = Globals.Minecraft;
                LocalPlayer class_7462 = MonsterRoomFeature.player;
                Entity class_12972 = ((Entity)class_7462).method_49694();
                CallbackInfoReturnable<Boolean> callbackInfoReturnable5 = callbackInfoReturnable3;
                bl = ((Entity)callbackInfoReturnable5).equals((Object)class_12972);
                if (stringArray != null) break block3;
                if (!bl) break block2;
                ServerboundPaddleBoatPacketUtil serverboundPaddleBoatPacketUtil = ServerboundPaddleBoatPacketUtil.serverboundPaddleBoatPacketUtil;
                bl = ((ToggleableModule)serverboundPaddleBoatPacketUtil).isToggled();
            }
            if (bl) {
                Boolean bl2 = (3 & 5) != 0;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable6 = callbackInfoReturnable;
                callbackInfoReturnable6.setReturnValue((Object)bl2);
            }
        }
    }

    public static void onStopDestroyBlock(CallbackInfo callbackInfo) {
        block0: {
            long l = classSeed ^ 0x3E0754D15F08L;
            BlockTweaks blockTweaks = BlockTweaks.blockTweaks;
            if (!blockTweaks.isEnabled_1597()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onRender3D(PoseStack class_45872, float f, int n) {
        Stage stage;
        long l = classSeed ^ 0x55B5029050EBL;
        int n2 = n;
        PoseStack class_45873 = class_45872;
        Stage stage2 = stage = Stage.getStage(n2);
        long cfr_ignored_0 = 0x3ABA0EC5984EB6A2L ^ l;
        String string = "rusherhack_render3d_" + ((Enum)stage2).name();
        ProfilerFiller class_36952 = Profiler.method_64146();
        class_36952.method_15396(string);
        PoseStack class_45874 = class_45873;
        class_45874.method_22903();
        EventRender3D eventRender3D = new EventRender3D(RusherHackAPI.getRenderer3D(), class_45873, f);
        Stage stage3 = stage;
        EventRender3D eventRender3D2 = eventRender3D;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventRender3D2, stage3);
        PoseStack class_45875 = class_45874;
        class_45875.method_22909();
        ProfilerFiller class_36953 = Profiler.method_64146();
        class_36953.method_15407();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean shouldUseStrongGlint() {
        long l = classSeed ^ 0x573DFA49893AL;
        String[] stringArray = MixinHelper.method();
        ContextActionUtil2 contextActionUtil2 = ContextActionUtil2.contextActionUtil2;
        if (stringArray == null) {
            if (contextActionUtil2 == null) return false;
            contextActionUtil2 = ContextActionUtil2.contextActionUtil2;
        }
        ContextActionUtil2 contextActionUtil22 = contextActionUtil2;
        boolean bl = ((ToggleableModule)contextActionUtil22).isToggled();
        if (stringArray != null) return bl;
        if (!bl) return false;
        BooleanSetting booleanSetting = ContextActionUtil2.CONST_2649;
        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
        bl = bl2;
        if (stringArray != null) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void onInputTick(ClientInput object, int n) {
        PlayerInput playerInput;
        Object object2;
        block36: {
            int n2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            String[] stringArray;
            block35: {
                void var1_3;
                long l = classSeed ^ 0x43C68C5CAB4DL;
                object2 = object;
                Stage stage = Stage.getStage((int)var1_3);
                stringArray = MixinHelper.method();
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                if (!object2.equals(class_7462.input)) {
                    return;
                }
                Object object3 = object2;
                Object object4 = new PlayerInput$Builder(((ClientInput)object3).keyPresses);
                if (var1_3 <= 0) {
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    Options ReplaceBlockFeature = MonsterRoomFeature.options;
                    KeyMapping class_3042 = ReplaceBlockFeature.keyUp;
                    boolean bl = class_3042.method_1434();
                    PlayerInput$Builder playerInput$Builder = object4;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    Options TriggerCommand = SaveAllCommand.options;
                    KeyMapping EffectCommands = TriggerCommand.keyDown;
                    boolean bl2 = EffectCommands.method_1434();
                    PlayerInput$Builder playerInput$Builder2 = playerInput$Builder.forward(bl);
                    Minecraft class_3105 = Globals.Minecraft;
                    Options ReplaceBlockConfiguration = class_3105.options;
                    KeyMapping FossilFeature = ReplaceBlockConfiguration.keyLeft;
                    boolean bl3 = FossilFeature.method_1434();
                    PlayerInput$Builder playerInput$Builder3 = playerInput$Builder2.backwards(bl2);
                    Minecraft SaveOffCommand = Globals.Minecraft;
                    Options WeatherCommand = SaveOffCommand.options;
                    KeyMapping EmoteCommands = WeatherCommand.keyRight;
                    boolean bl4 = EmoteCommands.method_1434();
                    PlayerInput$Builder playerInput$Builder4 = playerInput$Builder3.left(bl3);
                    Minecraft SaveOnCommand = Globals.Minecraft;
                    Options WhitelistCommand = SaveOnCommand.options;
                    KeyMapping class_3046 = WhitelistCommand.keyJump;
                    boolean bl5 = class_3046.method_1434();
                    PlayerInput$Builder playerInput$Builder5 = playerInput$Builder4.right(bl4);
                    Minecraft NetherFortressStructure = Globals.Minecraft;
                    Options class_3157 = NetherFortressStructure.options;
                    KeyMapping GlowstoneFeature = class_3157.keyShift;
                    boolean bl6 = GlowstoneFeature.method_1434();
                    PlayerInput$Builder playerInput$Builder6 = playerInput$Builder5.jump(bl5);
                    playerInput$Builder6.sneak(bl6);
                }
                PlayerInput$Builder playerInput$Builder = object4;
                PlayerInput playerInput2 = playerInput$Builder.build();
                object4 = new EventInputTick((PlayerInput$Builder)object4);
                Stage stage2 = stage;
                Object object5 = object4;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object5, stage2);
                PlayerInput$Builder playerInput$Builder7 = playerInput$Builder;
                PlayerInput playerInput3 = playerInput = playerInput$Builder7.build();
                PlayerInput playerInput4 = playerInput2;
                int n8 = playerInput4.equals(playerInput3);
                if (stringArray == null) {
                    if (n8 != 0) {
                        return;
                    }
                    PlayerInput playerInput5 = playerInput2;
                    n8 = playerInput5.forward();
                }
                PlayerInput playerInput6 = playerInput;
                int n9 = playerInput6.forward();
                if (stringArray == null) {
                    if (n8 != n9) {
                        n8 = 4 ^ 5;
                    } else {
                        int n9 = 0;
                        n9 = 1;
                    }
                }
                int n10 = n8;
                PlayerInput playerInput7 = playerInput2;
                int n11 = playerInput7.backwards();
                PlayerInput playerInput8 = playerInput;
                int n12 = playerInput8.backwards();
                if (stringArray == null) {
                    if (n11 != n12) {
                        n11 = 5 >> 2;
                    } else {
                        int n12 = 0;
                        n12 = 1;
                    }
                }
                n7 = n11;
                PlayerInput playerInput9 = playerInput2;
                int n13 = playerInput9.left();
                PlayerInput playerInput10 = playerInput;
                int n14 = playerInput10.left();
                if (stringArray == null) {
                    if (n13 != n14) {
                        n13 = 5 >> 2;
                    } else {
                        int n14 = 0;
                        n14 = 1;
                    }
                }
                n6 = n13;
                PlayerInput playerInput11 = playerInput2;
                int n15 = playerInput11.right();
                PlayerInput playerInput12 = playerInput;
                int n16 = playerInput12.right();
                if (stringArray == null) {
                    if (n15 != n16) {
                        n15 = 3 >> 1;
                    } else {
                        int n16 = 0;
                        n16 = 1;
                    }
                }
                n5 = n15;
                PlayerInput playerInput13 = playerInput2;
                int n17 = playerInput13.jumping();
                PlayerInput playerInput14 = playerInput;
                int n18 = playerInput14.jumping();
                if (stringArray == null) {
                    if (n17 != n18) {
                        n17 = 4 ^ 5;
                    } else {
                        int n18 = 0;
                        n18 = 1;
                    }
                }
                n4 = n17;
                PlayerInput playerInput15 = playerInput2;
                int n19 = playerInput15.sneaking();
                PlayerInput playerInput16 = playerInput;
                int n20 = playerInput16.sneaking();
                if (stringArray == null) {
                    if (n19 != n20) {
                        n19 = 2 ^ 3;
                    } else {
                        int n20 = 0;
                        n20 = 1;
                    }
                }
                n3 = n19;
                n2 = var1_3;
                if (stringArray != null) break block35;
                if (n2 > 0) break block36;
                n2 = n10;
            }
            if (stringArray == null) {
                if (n2 != 0) {
                    Minecraft class_3109 = Globals.Minecraft;
                    Options WorldBorderCommand = class_3109.options;
                    PlayerInput playerInput17 = playerInput;
                    boolean bl = playerInput17.forward();
                    KeyMapping EnchantCommand = WorldBorderCommand.keyUp;
                    EnchantCommand.method_23481(bl);
                }
                n2 = n7;
            }
            if (stringArray == null) {
                if (n2 != 0) {
                    Minecraft class_31010 = Globals.Minecraft;
                    Options class_3159 = class_31010.options;
                    PlayerInput playerInput18 = playerInput;
                    boolean bl = playerInput18.backwards();
                    KeyMapping class_3049 = class_3159.keyDown;
                    class_3049.method_23481(bl);
                }
                n2 = n6;
            }
            if (stringArray == null) {
                if (n2 != 0) {
                    Minecraft class_31011 = Globals.Minecraft;
                    Options class_31510 = class_31011.options;
                    PlayerInput playerInput19 = playerInput;
                    boolean bl = playerInput19.left();
                    KeyMapping class_30410 = class_31510.keyLeft;
                    class_30410.method_23481(bl);
                }
                n2 = n5;
            }
            if (stringArray == null) {
                if (n2 != 0) {
                    Minecraft class_31012 = Globals.Minecraft;
                    Options class_31511 = class_31012.options;
                    PlayerInput playerInput20 = playerInput;
                    boolean bl = playerInput20.right();
                    KeyMapping class_30411 = class_31511.keyRight;
                    class_30411.method_23481(bl);
                }
                n2 = n4;
            }
            if (stringArray == null) {
                if (n2 != 0) {
                    Minecraft class_31013 = Globals.Minecraft;
                    Options class_31512 = class_31013.options;
                    PlayerInput playerInput21 = playerInput;
                    boolean bl = playerInput21.jumping();
                    KeyMapping class_30412 = class_31512.keyJump;
                    class_30412.method_23481(bl);
                }
                n2 = n3;
            }
            if (n2 == 0) return;
            Minecraft class_31014 = Globals.Minecraft;
            Options class_31513 = class_31014.options;
            PlayerInput playerInput22 = playerInput;
            boolean bl = playerInput22.sneaking();
            KeyMapping class_30413 = class_31513.keyShift;
            class_30413.method_23481(bl);
            return;
        }
        PlayerInput playerInput23 = playerInput;
        PlayerInput playerInput24 = playerInput;
        PlayerInput playerInput25 = playerInput;
        PlayerInput playerInput26 = playerInput;
        PlayerInput playerInput27 = playerInput;
        PlayerInput playerInput28 = playerInput;
        Object object6 = object2;
        net.minecraft.world.entity.player.Input class_101852 = ((ClientInput)object6).keyPresses;
        net.minecraft.world.entity.player.Input class_101853 = new net.minecraft.world.entity.player.Input(playerInput23.forward(), playerInput24.backwards(), playerInput25.left(), playerInput26.right(), playerInput27.jumping(), playerInput28.sneaking(), class_101852.sprint());
        Object object7 = object2;
        ((ClientInput)object7).keyPresses = class_101853;
        PlayerInput playerInput29 = playerInput;
        Vec2 VanillaAdventureAdvancements = playerInput29.horizontalVector();
        IMixinClientInput iMixinClientInput = (IMixinClientInput)object7;
        iMixinClientInput.setMoveVector(VanillaAdventureAdvancements);
    }

    public static boolean stopFireworkBoost() {
        EventPayload4 eventPayload4;
        long l = classSeed ^ 0x1C7CC72D64A9L;
        EventPayload4 eventPayload42 = eventPayload4 = new EventPayload4();
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventPayload42);
        EventPayload4 eventPayload43 = eventPayload4;
        return ((EventCancellable)eventPayload43).isCancelled();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean shouldUseCustomSky() {
        long l = classSeed ^ 0x42866EBF0069L;
        String[] stringArray = MixinHelper.method();
        CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
        if (stringArray == null) {
            if (commandExceptionUtil3 == null) return false;
            commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
        }
        CommandExceptionUtil3 commandExceptionUtil32 = commandExceptionUtil3;
        boolean bl = ((ToggleableModule)commandExceptionUtil32).isToggled();
        if (stringArray != null) return bl;
        if (!bl) return false;
        CommandExceptionUtil3 commandExceptionUtil33 = CommandExceptionUtil3.commandExceptionUtil3;
        BooleanSetting booleanSetting = commandExceptionUtil33.booleanSetting_9;
        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
        bl = bl2;
        if (stringArray != null) return bl;
        if (!bl) {
            return false;
        }
        Dimension dimension = Dimension.getLoaded();
        if (dimension == null) {
            return (3 & 4) != 0;
        }
        Dimension dimension2 = dimension;
        boolean bl3 = StringBufferUtil.CONST_4366[((Enum)dimension2).ordinal()];
        if (stringArray != null) return bl3;
        switch (bl3) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                CommandExceptionUtil3 commandExceptionUtil34 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting2 = commandExceptionUtil34.booleanSetting_5;
                Boolean bl4 = (Boolean)((Setting)booleanSetting2).getValue();
                return bl4;
            }
            case 2: {
                CommandExceptionUtil3 commandExceptionUtil35 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting3 = commandExceptionUtil35.booleanSetting_8;
                Boolean bl5 = (Boolean)((Setting)booleanSetting3).getValue();
                return bl5;
            }
            case 3: 
        }
        CommandExceptionUtil3 commandExceptionUtil36 = CommandExceptionUtil3.commandExceptionUtil3;
        BooleanSetting booleanSetting4 = commandExceptionUtil36.booleanSetting_2;
        Boolean bl6 = (Boolean)((Setting)booleanSetting4).getValue();
        bl3 = bl6;
        return bl3;
    }

    public static void shouldShowEntityNametag(Entity object, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block0: {
            long l = classSeed ^ 0x5760BC5CC8EBL;
            Entity class_12972 = object;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
            Object object2 = object = new EventRenderEntity$Nametag$Check(class_12972, callbackInfoReturnable2.getReturnValueZ());
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable3 = callbackInfoReturnable;
            if (((EventRenderEntity$Nametag$Check)object3).shouldShowName() == callbackInfoReturnable3.getReturnValueZ()) break block0;
            Object object4 = object;
            Boolean bl = ((EventRenderEntity$Nametag$Check)object4).shouldShowName();
            CallbackInfoReturnable<Boolean> callbackInfoReturnable4 = callbackInfoReturnable;
            callbackInfoReturnable4.setReturnValue((Object)bl);
        }
    }

    public static <Value> void getEnvironmentAttribute(EnvironmentAttribute<Value> class_121972, CallbackInfoReturnable<Value> callbackInfoReturnable) {
        block5: {
            long l = classSeed ^ 0x22190C5561EL;
            String[] stringArray = MixinHelper.method();
            EnvironmentAttribute<Value> class_121973 = class_121972;
            class_121972 = callbackInfoReturnable;
            callbackInfoReturnable = class_121973;
            if (CommandExceptionUtil3.commandExceptionUtil3 == null) {
                return;
            }
            CallbackInfoReturnable<Value> callbackInfoReturnable2 = callbackInfoReturnable;
            EnvironmentAttribute class_121974 = EnvironmentAttributes.SKY_COLOR;
            if (stringArray == null) {
                if (callbackInfoReturnable2 == class_121974) {
                    EnvironmentAttribute<Value> class_121975 = class_121972;
                    MixinHelper.setCallbackInfoReturnable_20((CallbackInfoReturnable<Integer>)((CallbackInfoReturnable)class_121975));
                    return;
                }
                callbackInfoReturnable2 = callbackInfoReturnable;
                class_121974 = EnvironmentAttributes.CLOUD_COLOR;
            }
            if (stringArray == null) {
                if (callbackInfoReturnable2 == class_121974) {
                    EnvironmentAttribute<Value> class_121976 = class_121972;
                    MixinHelper.setCallbackInfoReturnable_24((CallbackInfoReturnable<Integer>)((CallbackInfoReturnable)class_121976));
                    return;
                }
                callbackInfoReturnable2 = callbackInfoReturnable;
                class_121974 = EnvironmentAttributes.SUNRISE_SUNSET_COLOR;
            }
            if (callbackInfoReturnable2 != class_121974) break block5;
            EnvironmentAttribute<Value> class_121977 = class_121972;
            MixinHelper.setCallbackInfoReturnable_21((CallbackInfoReturnable<Integer>)((CallbackInfoReturnable)class_121977));
        }
    }

    public static void onConnectToServer(ServerAddress class_6392, ServerData class_6422) {
        long l = classSeed ^ 0x75E8D351442CL;
        ServerAddress class_6393 = class_6392;
        class_6392 = class_6422;
        class_6422 = class_6393;
        EventServerAddressServerData eventServerAddressServerData = new EventServerAddressServerData((ServerAddress)class_6422, (ServerData)class_6392);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventServerAddressServerData);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static double getBlockReach(double d) {
        long l = classSeed ^ 0x16ABD0EE7172L;
        String[] stringArray = MixinHelper.method();
        TimerUtil3 timerUtil3 = TimerUtil3.timerUtil3;
        int n = ((ToggleableModule)timerUtil3).isToggled();
        if (stringArray == null) {
            if (n == 0) {
                return d;
            }
            TimerUtil3 timerUtil32 = TimerUtil3.timerUtil3;
            EnumSetting<ReachMode> enumSetting = timerUtil32.enumSetting;
            ReachMode reachMode = (ReachMode)((Object)((Setting)enumSetting).getValue());
            n = StringBufferUtil.listOfInt[((Enum)reachMode).ordinal()];
        }
        switch (n) {
            default: {
                throw new MatchException(null, null);
            }
            case 1: {
                TimerUtil3 timerUtil33 = TimerUtil3.timerUtil3;
                NumberSetting<Float> numberSetting = timerUtil33.numberSetting;
                Float f = (Float)((Setting)numberSetting).getValue();
                return f.floatValue();
            }
            case 2: 
        }
        return 128.0;
    }

    public static boolean shouldCancelElytraSpin() {
        long l = classSeed ^ 0x40AF6D4E072L;
        return PlayerviewHudElement.boolValue;
    }

    public static void onRenderEffect(CallbackInfo object, int n) {
        block5: {
            CallbackInfo callbackInfo;
            long l = classSeed ^ 0x5C5BC1CE4E66L;
            CallbackInfo callbackInfo2 = object;
            object = null;
            String[] stringArray = MixinHelper.method();
            switch (n) {
                case 0: {
                    object = new Util3();
                }
            }
            CallbackInfo callbackInfo3 = object;
            if (stringArray == null) {
                if (callbackInfo3 == null) {
                    return;
                }
                Object object2 = object;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object2);
                callbackInfo3 = object;
            }
            if (!((EventCancellable)(callbackInfo = callbackInfo3)).isCancelled()) break block5;
            CallbackInfo callbackInfo4 = callbackInfo2;
            callbackInfo4.cancel();
        }
    }

    public static void onRenderOverlay(CallbackInfo callbackInfo, int n) {
        block0: {
            long l = classSeed ^ 0x3904E8776351L;
            int n2 = n;
            CallbackInfo callbackInfo2 = callbackInfo;
            Object object = Mode.calcMode(n2);
            Object object2 = object = new org.rusherhack.client.impl.events.game.render.Event((Mode)((Object)object));
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo3 = callbackInfo2;
            callbackInfo3.cancel();
        }
    }

    public static void onKeyPress(long l, int n, int n2, int n3, int n4, CallbackInfo callbackInfo, int n5) {
        block0: {
            long l2 = classSeed ^ 0x31BDC721D616L;
            int n6 = n;
            n = n5;
            n5 = n6;
            Stage stage = Stage.getStage(n);
            EventKeyboard eventKeyboard = new EventKeyboard(n5, n2, n3, n4);
            Stage stage2 = stage;
            EventKeyboard eventKeyboard2 = eventKeyboard;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)eventKeyboard2, stage2);
            EventKeyboard eventKeyboard3 = eventKeyboard;
            if (!((EventCancellable)eventKeyboard3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onViewTransform(CallbackInfo object, int n) {
        block5: {
            Object object2;
            long l = classSeed ^ 0x20A32EC442B8L;
            CallbackInfo callbackInfo = object;
            object = null;
            switch (n) {
                case 1: {
                    object2 = object = new Util4();
                    break;
                }
                case 2: {
                    object = new Util2();
                }
                default: {
                    object2 = object;
                }
            }
            if (object2 == null) {
                return;
            }
            Object object3 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object3);
            Object object4 = object;
            if (!((EventCancellable)object4).isCancelled()) break block5;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onAttack(Player object, Entity class_12972, CallbackInfo callbackInfo, int n) {
        block9: {
            int n2;
            int n3;
            String[] stringArray;
            Player class_16572;
            block8: {
                long l = classSeed ^ 0x25711210893EL;
                Player class_16573 = class_16572 = object;
                boolean bl = ((Entity)class_16573).method_5715();
                object = new EventInteract(class_12972, InteractionHand.MAIN_HAND, bl, EventInteract$Action.ATTACK, null);
                stringArray = MixinHelper.method();
                Stage stage = Stage.getStage(n);
                Object object2 = object;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
                Object object3 = object;
                n3 = ((EventCancellable)object3).isCancelled();
                if (stringArray == null) {
                    if (n3 != 0) {
                        CallbackInfo callbackInfo2 = callbackInfo;
                        callbackInfo2.cancel();
                        return;
                    }
                    n3 = n;
                }
                n2 = -1;
                if (stringArray != null) break block8;
                if (n3 != n2) break block9;
                Object object4 = object;
                n3 = ((EventInteract)object4).isUsingSecondaryAction() ? 1 : 0;
                n2 = bl ? 1 : 0;
            }
            if (n3 != n2) {
                Minecraft class_3102 = Globals.Minecraft;
                LocalPlayer class_7462 = class_3102.player;
                Object object5 = object;
                boolean bl = ((EventInteract)object5).isUsingSecondaryAction();
                Entity class_12973 = class_12972;
                ServerboundInteractPacket class_28242 = ServerboundInteractPacket.method_34206((Entity)class_12973, (boolean)bl);
                ClientPacketListener TrapezoidHeight = class_7462.connection;
                ((ClientCommonPacketListenerImpl)TrapezoidHeight).method_52787((Packet)class_28242);
                if (stringArray == null) {
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    MultiPlayerGameMode class_6362 = MonsterRoomFeature.gameMode;
                    if (class_6362.method_2920() != GameType.SPECTATOR) {
                        Entity class_12974 = class_12972;
                        Player class_16574 = class_16572;
                        class_16574.method_7324(class_12974);
                        Player class_16575 = class_16574;
                        class_16575.method_7350();
                    }
                    CallbackInfo callbackInfo3 = callbackInfo;
                    callbackInfo3.cancel();
                }
                return;
            }
        }
    }

    public static boolean onRenderChatInput(GuiGraphics object, int n, EditBox class_3422) {
        long l = classSeed ^ 0x529C9D900722L;
        GuiGraphics class_3322 = object;
        object = class_3422;
        class_3422 = class_3322;
        Stage stage = Stage.getStage(n);
        object = new EventEditBoxGuiGraphics((GuiGraphics)class_3422, (EditBox)object);
        Stage stage2 = stage;
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage2);
        Object object3 = object;
        return ((EventCancellable)object3).isCancelled();
    }

    public static void getLiquidBlockShape(BlockState callbackInfoReturnable, BlockGetter class_19222, BlockPos class_23382, CollisionContext class_37262, CallbackInfoReturnable<VoxelShape> callbackInfoReturnable2) {
        block10: {
            block9: {
                boolean bl;
                block8: {
                    String[] stringArray;
                    block6: {
                        block7: {
                            block5: {
                                WindowViewHandlerBaseUtil windowViewHandlerBaseUtil;
                                block4: {
                                    long l = classSeed ^ 0x197A853A9F3FL;
                                    stringArray = MixinHelper.method();
                                    CallbackInfoReturnable<VoxelShape> callbackInfoReturnable3 = callbackInfoReturnable;
                                    callbackInfoReturnable = callbackInfoReturnable2;
                                    callbackInfoReturnable2 = callbackInfoReturnable3;
                                    windowViewHandlerBaseUtil = WindowViewHandlerBaseUtil.windowViewHandlerBaseUtil;
                                    if (stringArray != null) break block4;
                                    if (windowViewHandlerBaseUtil == null) break block5;
                                    windowViewHandlerBaseUtil = WindowViewHandlerBaseUtil.windowViewHandlerBaseUtil;
                                }
                                WindowViewHandlerBaseUtil windowViewHandlerBaseUtil2 = windowViewHandlerBaseUtil;
                                bl = ((ToggleableModule)windowViewHandlerBaseUtil2).isToggled();
                                if (stringArray != null) break block6;
                                if (bl) break block7;
                            }
                            return;
                        }
                        Minecraft class_3102 = Globals.Minecraft;
                        TagKey class_68622 = FluidTags.WATER;
                        LocalPlayer class_7462 = class_3102.player;
                        bl = ((Entity)class_7462).method_5777(class_68622);
                    }
                    if (stringArray != null) break block8;
                    if (bl) break block9;
                    Minecraft MonsterRoomFeature = Globals.Minecraft;
                    TagKey class_68623 = FluidTags.LAVA;
                    LocalPlayer ChatTypeDecoration = MonsterRoomFeature.player;
                    bl = ((Entity)ChatTypeDecoration).method_5777(class_68623);
                }
                if (!bl) break block10;
            }
            return;
        }
        VoxelShape class_2652 = Shapes.method_1077();
        CallbackInfoReturnable<VoxelShape> callbackInfoReturnable4 = callbackInfoReturnable;
        callbackInfoReturnable4.setReturnValue((Object)class_2652);
    }

    public static void onEntityRemove(Entity object, Entity.class_5529 class_55292, CallbackInfo callbackInfo, int n) {
        block0: {
            long l = classSeed ^ 0x6D50D1FF6D16L;
            Entity class_12972 = object;
            object = class_55292;
            class_55292 = class_12972;
            object = new EventEntity$Remove((Entity)class_55292, (Entity.class_5529)object);
            Stage stage = Stage.getStage(n);
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void onGameStop(CallbackInfo object) {
        block3: {
            CallbackInfo callbackInfo;
            block2: {
                long l = classSeed ^ 0x79C051AA463BL;
                callbackInfo = object;
                object = new EventQuit(EventQuit$Reason.GAME_QUIT);
                String[] stringArray = MixinHelper.method();
                Stage stage = Stage.PRE;
                Object object2 = object;
                EventBus eventBus = JsonConfigurationUtil.CONST_4221;
                eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
                if (stringArray != null) break block2;
                Object object3 = object;
                if (!((EventCancellable)object3).isCancelled()) break block3;
                Minecraft class_3102 = Globals.Minecraft;
                Window net.minecraft.client.data.models.model.package-info = class_3102.method_22683();
                GLFW.glfwSetWindowShouldClose((long)net.minecraft.client.data.models.model.package-info.method_4490(), (boolean)(5 >> 3));
            }
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static void getWeatherLevel(CallbackInfoReturnable<Float> callbackInfoReturnable, int n) {
        block0: {
            long l = classSeed ^ 0x72A9FA0A1ACCL;
            int n2 = n;
            CallbackInfoReturnable<Float> callbackInfoReturnable2 = callbackInfoReturnable;
            Object object = n2 == 0 ? RAINSNOWTHUNDERMode.RAINSNOW : RAINSNOWTHUNDERMode.THUNDER;
            Object object2 = object = new Event((RAINSNOWTHUNDERMode)((Object)object));
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block0;
            Float f = Float.valueOf(0.0f);
            CallbackInfoReturnable<Float> callbackInfoReturnable3 = callbackInfoReturnable2;
            callbackInfoReturnable3.setReturnValue((Object)f);
        }
    }

    public static void onBlockChange(BlockPos object, BlockState class_26802, int n, CallbackInfoReturnable<Boolean> callbackInfoReturnable, int n2) {
        block4: {
            block3: {
                block2: {
                    long l = classSeed ^ 0x1227151E5852L;
                    BlockPos class_23382 = object;
                    object = class_26802;
                    class_26802 = class_23382;
                    if (!WATER_BORDER) break block2;
                    Minecraft class_3102 = Globals.Minecraft;
                    if (class_3102.level != null && class_26802 != null && object != null) break block3;
                }
                return;
            }
            object = new org.rusherhack.client.impl.events.game.StringBufferUtil3((BlockPos)class_26802, (BlockState)object, n);
            Stage stage = Stage.getStage(n2);
            Object object2 = object;
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
            Object object3 = object;
            if (!((EventCancellable)object3).isCancelled()) break block4;
            Boolean bl = (2 & 5) != 0;
            CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
            callbackInfoReturnable2.setReturnValue((Object)bl);
        }
    }

    public static void setEntityRenderStateEntity(EntityRenderState object, Entity class_12972, float f) {
        block2: {
            Object object2;
            block1: {
                Object class_100173;
                long l = classSeed ^ 0x66FF62862559L;
                String[] stringArray = MixinHelper.method();
                object2 = class_100173 = object;
                if (stringArray != null) break block1;
                if (!(object2 instanceof ExtEntityRenderState)) break block2;
                object2 = class_100173;
            }
            object = (ExtEntityRenderState)object2;
            if (class_12972 != null) {
                Entity class_12973 = class_12972;
                int n = class_12973.method_5628();
                Object object22 = object;
                ((ExtEntityRenderState)object22).rusherhack$setEntityId(n);
                float f2 = f;
                Object object3 = object;
                ((ExtEntityRenderState)object3).rusherhack$setPartialTick(f2);
                boolean bl = 3 & 5;
                Object object4 = object3;
                ((ExtEntityRenderState)object4).rusherhack$setShouldRenderModel(bl);
            }
        }
    }

    public static void onSocialManagerRemovePlayer(UUID object, String object2) {
        Object object3;
        long l = classSeed ^ 0x17E074B70078L;
        UUID uUID = object;
        object = object2;
        object2 = uUID;
        if (object != null) {
            object3 = object;
        } else {
            Object object4 = object2;
            object3 = ((UUID)object4).toString();
        }
        Object object5 = object = new EventPlayerConnection(EventPlayerConnection$Action.LEAVE, (UUID)object2, (String)object3, null);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object5);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getTabListBackgroundColor(int n) {
        long l = classSeed ^ 0xF4D3E0B64ECL;
        String[] stringArray = MixinHelper.method();
        VersionUtil4 versionUtil4 = VersionUtil4.versionUtil4;
        int n2 = ((ToggleableModule)versionUtil4).isToggled();
        if (stringArray != null) return n2;
        if (n2 != 0) {
            VersionUtil4 versionUtil42 = VersionUtil4.versionUtil4;
            BooleanSetting booleanSetting = versionUtil42.booleanSetting_4;
            Boolean bl = (Boolean)((Setting)booleanSetting).getValue();
            n2 = bl.booleanValue() ? 1 : 0;
            if (stringArray != null) return n2;
            if (n2 != 0) {
                VersionUtil4 versionUtil43 = VersionUtil4.versionUtil4;
                ColorSetting colorSetting = versionUtil43.colorSetting_2;
                return colorSetting.getValueRGB();
            }
        }
        n2 = n;
        return n2;
    }

    public static void onUpdateHitResult(float f) {
        EventPayload eventPayload;
        float f2;
        block3: {
            block2: {
                long l = classSeed ^ 0x710DA96E3A5EL;
                f2 = f;
                if (!WATER_BORDER) break block2;
                Minecraft class_3102 = Globals.Minecraft;
                if (class_3102.player != null) break block3;
            }
            return;
        }
        EventPayload eventPayload2 = eventPayload = new EventPayload(f2);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post(eventPayload2);
    }

    public static void onMouseMove(long l, double d, double d2, CallbackInfo callbackInfo) {
        block0: {
            EventMouse$Move eventMouse$Move;
            long l2 = classSeed ^ 0xBC039991372L;
            EventMouse$Move eventMouse$Move2 = eventMouse$Move = new EventMouse$Move(d, d2);
            EventBus eventBus = JsonConfigurationUtil.CONST_4221;
            eventBus.post(eventMouse$Move2);
            EventMouse$Move eventMouse$Move3 = eventMouse$Move;
            if (!((EventCancellable)eventMouse$Move3).isCancelled()) break block0;
            CallbackInfo callbackInfo2 = callbackInfo;
            callbackInfo2.cancel();
        }
    }

    public static int getTabListHeight(int n) {
        long l = classSeed ^ 0x2D8747F3F3BL;
        String[] stringArray = MixinHelper.method();
        VersionUtil4 versionUtil4 = VersionUtil4.versionUtil4;
        int n2 = ((ToggleableModule)versionUtil4).isToggled();
        if (stringArray == null) {
            if (n2 != 0) {
                VersionUtil4 versionUtil42 = VersionUtil4.versionUtil4;
                NumberSetting<Integer> numberSetting = versionUtil42.numberSetting;
                Integer n3 = (Integer)((Setting)numberSetting).getValue();
                return n3;
            }
            n2 = n;
        }
        return n2;
    }

    public static void playerHasForwardImpulse(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block3: {
                String[] stringArray;
                block1: {
                    long l = classSeed ^ 0x78DB02E1FB3L;
                    stringArray = MixinHelper.method();
                    ElementBaseUtil4 elementBaseUtil4 = ElementBaseUtil4.elementBaseUtil4;
                    bl = ((ToggleableModule)elementBaseUtil4).isToggled();
                    if (stringArray != null) break block1;
                    if (!bl) break block2;
                    ElementBaseUtil4 elementBaseUtil42 = ElementBaseUtil4.elementBaseUtil4;
                    BooleanSetting booleanSetting = elementBaseUtil42.booleanSetting_3;
                    Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                    bl = bl2;
                }
                if (stringArray != null) break block3;
                if (!bl) break block2;
                ElementBaseUtil4 elementBaseUtil4 = ElementBaseUtil4.elementBaseUtil4;
                bl = elementBaseUtil4.isEnabled_1509();
            }
            if (bl) {
                Boolean bl3 = 3 >> 1;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)bl3);
            }
        }
    }

    public static boolean isPlayerDestroyingBlock(MultiPlayerGameMode class_6362) {
        long l = classSeed ^ 0x282E5FA86BFFL;
        String[] stringArray = MixinHelper.method();
        BlockTweaks blockTweaks = BlockTweaks.blockTweaks;
        boolean bl = blockTweaks.isEnabled_1597();
        if (stringArray == null) {
            if (bl) {
                return (2 & 5) != 0;
            }
            MultiPlayerGameMode class_6363 = class_6362;
            bl = class_6363.method_2923();
        }
        return bl;
    }

    public static void onSocialManagerAddPlayer(net.minecraft.client.multiplayer.PlayerInfo object) {
        net.minecraft.client.multiplayer.PlayerInfo ServerMetricsSamplersProvider;
        block5: {
            block3: {
                Minecraft class_3102;
                long l;
                block4: {
                    String[] stringArray;
                    block2: {
                        l = classSeed ^ 0x2D9C39F9AD39L;
                        stringArray = MixinHelper.method();
                        ServerMetricsSamplersProvider = object;
                        class_3102 = Globals.Minecraft;
                        if (stringArray != null) break block2;
                        Minecraft MonsterRoomFeature = class_3102;
                        if (MonsterRoomFeature.player == null) break block3;
                        class_3102 = Globals.Minecraft;
                    }
                    if (stringArray != null) break block4;
                    Minecraft SaveAllCommand = class_3102;
                    if (SaveAllCommand.level == null) break block3;
                    class_3102 = Globals.Minecraft;
                }
                Minecraft class_3105 = class_3102;
                LocalPlayer class_7462 = class_3105.player;
                long cfr_ignored_0 = 0x3DAE86EB6843E128L ^ l;
                if (((Entity)class_7462).tickCount >= 20) break block5;
            }
            return;
        }
        net.minecraft.client.multiplayer.PlayerInfo class_6403 = ServerMetricsSamplersProvider;
        net.minecraft.client.multiplayer.PlayerInfo LightningBoltPredicate = object = class_6403.method_2966();
        net.minecraft.client.multiplayer.PlayerInfo LightningStrikeTrigger = object;
        Object object2 = object = new EventPlayerConnection(EventPlayerConnection$Action.JOIN, ((GameProfile)LightningBoltPredicate).id(), ((GameProfile)LightningStrikeTrigger).name(), ServerMetricsSamplersProvider);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
    }

    public static void canOccludeBlock(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block1: {
            BlockUtil blockUtil;
            BlockUtil blockUtil2;
            block2: {
                long l = classSeed ^ 0x45068D7A0CE5L;
                String[] stringArray = MixinHelper.method();
                if (!WATER_BORDER) break block1;
                blockUtil2 = BlockUtil.blockUtil;
                if (stringArray != null) break block2;
                if (blockUtil2 == null) break block1;
                blockUtil2 = BlockUtil.blockUtil;
            }
            if (((ToggleableModule)(blockUtil = blockUtil2)).isToggled()) {
                Boolean bl = (3 & 4) != 0;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)bl);
            }
        }
    }

    public static void onPlaceBlock(BlockPlaceContext object, BlockState class_26802, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        long l = classSeed ^ 0x12E12AF289ABL;
        BlockPlaceContext class_17502 = object;
        object = class_26802;
        class_26802 = class_17502;
        Object object2 = object = new UnsupportedOperationExceptionUtil2((BlockPlaceContext)class_26802, (BlockState)object);
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2);
    }

    public static Vec2 onPlayerTravel(Vec2 VanillaAdventureAdvancements, boolean bl, int n) {
        long l = classSeed ^ 0x5F000365B065L;
        boolean bl2 = bl;
        Vec2 MagmaBlock = VanillaAdventureAdvancements;
        EventTravel eventTravel = new EventTravel(MagmaBlock, bl2 ? EventTravel$Action.JUMP : EventTravel$Action.MOVE);
        Stage stage = Stage.getStage(n);
        EventTravel eventTravel2 = eventTravel;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)eventTravel2, stage);
        EventTravel eventTravel3 = eventTravel;
        return eventTravel3.getRotationVector();
    }

    public static void noSlowHook(int n, CallbackInfo callbackInfo) {
        block18: {
            CallbackInfo callbackInfo2;
            block20: {
                int n2;
                CallbackInfo callbackInfo3;
                block19: {
                    String[] stringArray;
                    block17: {
                        block16: {
                            int n3;
                            int n4;
                            block15: {
                                block13: {
                                    block14: {
                                        block12: {
                                            block11: {
                                                long l = classSeed ^ 0x5FE138315AABL;
                                                stringArray = MixinHelper.method();
                                                callbackInfo3 = callbackInfo;
                                                n4 = n;
                                                BlockPosUtil6 blockPosUtil6 = BlockPosUtil6.blockPosUtil6;
                                                n2 = ((ToggleableModule)blockPosUtil6).isToggled();
                                                if (stringArray != null) break block11;
                                                if (n2 == 0) break block12;
                                                BlockPosUtil6 blockPosUtil62 = BlockPosUtil6.blockPosUtil6;
                                                n2 = blockPosUtil62.boolValue ? 1 : 0;
                                            }
                                            if (stringArray != null) break block13;
                                            if (n2 != 0) break block14;
                                        }
                                        return;
                                    }
                                    n2 = n4;
                                }
                                n3 = -1;
                                if (stringArray != null) break block15;
                                if (n2 == n3) {
                                    WALKABLE = 3 >> 1;
                                    return;
                                }
                                n2 = n4;
                                if (stringArray != null) break block16;
                                n3 = 5 >> 2;
                            }
                            if (n2 == n3) {
                                WALKABLE = 5 >> 3;
                                return;
                            }
                            n2 = n4;
                        }
                        if (stringArray != null) break block17;
                        if (n2 != 0) break block18;
                        n2 = WALKABLE ? 1 : 0;
                    }
                    if (stringArray != null) break block19;
                    if (n2 == 0) break block18;
                    callbackInfo2 = callbackInfo3;
                    if (stringArray != null) break block20;
                    n2 = callbackInfo2 instanceof CallbackInfoReturnable;
                }
                if (n2 == 0) break block18;
                callbackInfo2 = callbackInfo3;
            }
            Boolean bl = (2 & 5) != 0;
            CallbackInfoReturnable callbackInfoReturnable = (CallbackInfoReturnable)callbackInfo2;
            callbackInfoReturnable.setReturnValue((Object)bl);
        }
    }

    public static void isMobSaddled(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x767257CE195DL;
                String[] stringArray = MixinHelper.method();
                PairUtil3 pairUtil3 = PairUtil3.pairUtil3;
                bl = ((ToggleableModule)pairUtil3).isToggled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                PairUtil3 pairUtil32 = PairUtil3.pairUtil3;
                BooleanSetting booleanSetting = pairUtil32.booleanSetting;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                Boolean bl3 = 3 >> 1;
                CallbackInfoReturnable<Boolean> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)bl3);
            }
        }
    }

    public static void setCallbackInfoReturnable_24(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
        block2: {
            boolean bl;
            block1: {
                long l = classSeed ^ 0x593C71C0B871L;
                String[] stringArray = MixinHelper.method();
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                bl = ((ToggleableModule)commandExceptionUtil3).isToggled();
                if (stringArray != null) break block1;
                if (!bl) break block2;
                CommandExceptionUtil3 commandExceptionUtil32 = CommandExceptionUtil3.commandExceptionUtil3;
                BooleanSetting booleanSetting = commandExceptionUtil32.booleanSetting_7;
                Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
                bl = bl2;
            }
            if (bl) {
                CommandExceptionUtil3 commandExceptionUtil3 = CommandExceptionUtil3.commandExceptionUtil3;
                ColorSetting colorSetting = commandExceptionUtil3.colorSetting_6;
                Integer n = colorSetting.getValueRGB();
                CallbackInfoReturnable<Integer> callbackInfoReturnable2 = callbackInfoReturnable;
                callbackInfoReturnable2.setReturnValue((Object)n);
            }
        }
    }

    public static Color getCurrentModelColor() {
        long l = classSeed ^ 0x55769831BCF4L;
        return DOOR_IRON_CLOSED;
    }

    public static BlockEntity getBlockEntityRenderStateBlockEntity(BlockEntityRenderState object) {
        ClientLevel NarrationElementOutput;
        block4: {
            block5: {
                block3: {
                    BlockEntityRenderState class_119542;
                    String[] stringArray;
                    block2: {
                        BlockEntityRenderState class_119543;
                        long l = classSeed ^ 0x4E8B6245ED93L;
                        stringArray = MixinHelper.method();
                        class_119542 = class_119543 = object;
                        if (stringArray != null) break block2;
                        if (!(class_119542 instanceof ExtBlockEntityRenderState)) break block3;
                        class_119542 = class_119543;
                    }
                    object = (ExtBlockEntityRenderState)class_119542;
                    Minecraft class_3102 = Globals.Minecraft;
                    NarrationElementOutput = class_3102.level;
                    if (stringArray != null) break block4;
                    if (NarrationElementOutput != null) break block5;
                }
                return null;
            }
            Minecraft MonsterRoomFeature = Globals.Minecraft;
            NarrationElementOutput = MonsterRoomFeature.level;
        }
        Object object2 = object;
        BlockPos class_23382 = ((ExtBlockEntityRenderState)object2).rusherhack$getBlockEntityPos();
        ClientLevel NarrationSupplier = NarrationElementOutput;
        return ((Level)NarrationSupplier).method_8321(class_23382);
    }

    public static Vec3 onEntityMove(Entity object, Vec3 VanillaChestLoot) {
        String[] stringArray;
        block8: {
            block6: {
                Vec3 PlayerWallHeadBlock;
                LocalPlayer class_7462;
                LocalPlayer ChatTypeDecoration;
                block7: {
                    block5: {
                        long l = classSeed ^ 0x16968CA83C05L;
                        stringArray = MixinHelper.method();
                        Entity class_12972 = object;
                        object = VanillaChestLoot;
                        VanillaChestLoot = class_12972;
                        Minecraft class_3102 = Globals.Minecraft;
                        ChatTypeDecoration = class_3102.player;
                        if (stringArray != null) break block5;
                        if (ChatTypeDecoration == null) break block6;
                        Minecraft MonsterRoomFeature = Globals.Minecraft;
                        LocalPlayer class_7464 = MonsterRoomFeature.player;
                        ChatTypeDecoration = ((Entity)class_7464).method_49694();
                    }
                    if (stringArray != null) break block7;
                    if (ChatTypeDecoration == null) break block6;
                    Minecraft SaveAllCommand = Globals.Minecraft;
                    LocalPlayer class_7465 = SaveAllCommand.player;
                    ChatTypeDecoration = ((Entity)class_7465).method_49694();
                }
                if (((Entity)(class_7462 = ChatTypeDecoration)).equals((Object)(PlayerWallHeadBlock = VanillaChestLoot))) break block8;
            }
            return object;
        }
        object = new EventMove$Mount((Entity)VanillaChestLoot, (Vec3)object);
        Stage stage = Stage.PRE;
        Object object2 = object;
        EventBus eventBus = JsonConfigurationUtil.CONST_4221;
        eventBus.post((org.rusherhack.core.event.type.Event)object2, stage);
        Object object3 = object;
        if (stringArray == null) {
            Object object4 = object3;
            if (((EventCancellable)object4).isCancelled()) {
                return Vec3.ZERO;
            }
            object3 = object;
        }
        Object object5 = object3;
        return ((EventMove)object5).getMotion();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean shouldInstantTrident() {
        long l = classSeed ^ 0x5B2D9BFECB0AL;
        String[] stringArray = MixinHelper.method();
        ScrollbarUtil2 scrollbarUtil2 = ScrollbarUtil2.scrollbarUtil2;
        boolean bl = ((ToggleableModule)scrollbarUtil2).isToggled();
        if (stringArray != null) return bl;
        if (!bl) return false;
        ScrollbarUtil2 scrollbarUtil22 = ScrollbarUtil2.scrollbarUtil2;
        BooleanSetting booleanSetting = scrollbarUtil22.booleanSetting_3;
        Boolean bl2 = (Boolean)((Setting)booleanSetting).getValue();
        bl = bl2;
        if (stringArray != null) return bl;
        if (!bl) return false;
        return 3 >> 1;
    }

    public static void preload(String[] stringArray) {
        BREACH = stringArray;
    }

    public static String[] method() {
        return BREACH;
    }

    private static MatchException rethrowMatch(MatchException matchException) {
        return matchException;
    }

    private static String charsFromBytes(byte[] byArray) {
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

    private static String decrypt(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x77AC;
        if (startupDescriptions[n2] == null) {
            Long l2 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])mixinCache.get(l2);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                mixinCache.put(l2, objectArray);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = startupNames[n2].getBytes("ISO-8859-1");
            MixinHelper.startupDescriptions[n2] = MixinHelper.charsFromBytes(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return startupDescriptions[n2];
    }

    private static Object bootstrapCacheObject(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = MixinHelper.decrypt(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite bootstrapCallSite(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int decryptInt(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6B1B;
        if (mixinFlags[n2] == null) {
            byte[] byArray = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = mixinSeeds[n2];
            byte[] byArray2 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])memberCache.get(l3);
            if (objectArray == null) {
                objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                memberCache.put(l3, objectArray);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            Cipher cipher = (Cipher)objectArray[0];
            cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray3 = cipher.doFinal(byArray2);
            int n3 = (byArray3[4] & 0xFF) << 24 | (byArray3[5] & 0xFF) << 16 | (byArray3[6] & 0xFF) << 8 | byArray3[7] & 0xFF;
            MixinHelper.mixinFlags[n2] = n3;
        }
        return mixinFlags[n2];
    }

    private static int bootstrapCacheInt(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = MixinHelper.decryptInt(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite bootstrapCallSiteB(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        return mutableCallSite;
    }

    private static int cacheIndex(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (cacheNames[n3] != null) {
            return n3;
        }
        Object object = cacheEntries[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 2;
            case 2 -> 47;
            case 3 -> 51;
            case 4 -> 48;
            case 5 -> 25;
            case 6 -> 40;
            case 7 -> 59;
            case 8 -> 46;
            case 9 -> 38;
            case 10 -> 26;
            case 11 -> 43;
            case 12 -> 42;
            case 13 -> 62;
            case 14 -> 55;
            case 15 -> 16;
            case 16 -> 54;
            case 17 -> 13;
            case 18 -> 30;
            case 19 -> 63;
            case 20 -> 34;
            case 21 -> 6;
            case 22 -> 35;
            case 23 -> 8;
            case 24 -> 9;
            case 25 -> 22;
            case 26 -> 7;
            case 27 -> 15;
            case 28 -> 50;
            case 29 -> 14;
            case 30 -> 36;
            case 31 -> 27;
            case 32 -> 29;
            case 33 -> 53;
            case 34 -> 57;
            case 35 -> 28;
            case 36 -> 41;
            case 37 -> 20;
            case 38 -> 49;
            case 39 -> 39;
            case 40 -> 60;
            case 41 -> 31;
            case 42 -> 18;
            case 43 -> 17;
            case 44 -> 58;
            case 45 -> 33;
            case 46 -> 45;
            case 47 -> 19;
            case 48 -> 11;
            case 49 -> 37;
            case 50 -> 44;
            case 51 -> 12;
            case 52 -> 24;
            case 53 -> 32;
            case 54 -> 56;
            case 55 -> 0;
            case 56 -> 21;
            case 57 -> 52;
            case 58 -> 3;
            case 59 -> 23;
            case 60 -> 61;
            case 61 -> 1;
            case 62 -> 4;
            default -> 5;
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
        MixinHelper.cacheNames[n3] = new String(cArray);
        return n3;
    }

    private static void initStringTables() {
        Object[] objectArray = cacheEntries;
        cacheEntries[0] = "b\u0015GUI|~\u000fE\tShn\f\u000e\u0016Rqd\t\u000e6Rqd\th\u001eWyh\u0015";
        objectArray[1] = "(4\u001dLd\u0011]\u0014\u0016Cu^ \f\u0005D|\u0017H";
        objectArray[2] = "0\u0013\bD\u0013$0\u0013\u001f\u0018\u001f+*X\u001f\u0006\u001f>-)O^L";
        objectArray[3] = Boolean.TYPE;
        MixinHelper.cacheNames[3] = "java/lang/Boolean";
        objectArray[4] = "y#\u0011\u0010:>e9\u0013L *u:X]$\"s?\u0002\u0010\u0417";
        objectArray[5] = "|z+kg7``)7}#pcb&y+vf8k|/cdb\u04bd";
        objectArray[6] = "`Cs]9\b|Yq\u0001#\u001clZ:\u0010'\u0014j_`]\"\u0010\u007f]:\u046e";
        objectArray[7] = "\u001b\u0017/w\u0013O\u001b\u00178+\u001f@\u0001\\85\u001fU\u0006-ojI";
        objectArray[8] = "\u001bI\u000f?4r\u001bI\u0018c8}\u0001\u0002\u0018}8h\u0006sH'm";
        objectArray[9] = "l\u0007|\u0010;\u000bg\bm_X\u0006r\u0005b4m\u0004c\u0016~\u0018z\t";
        objectArray[10] = "\\vODnB\\vX\u0018bMF=X\u0006bXAL\b[3";
        objectArray[11] = "(\u0012\u0002^\u0014\u00054\b\u0000\u0002\u000e\u0011$\u000bK\u0013\n\u0019\"\u000e\u0011^\u0007\u0000.N\"\u001c\t\u0012&\f\u0016";
        objectArray[12] = Void.TYPE;
        MixinHelper.cacheNames[12] = "java/lang/Void";
        objectArray[13] = "3e\u0011\n\u0019p/\u007f\u0013V\u0003d?|XG\u0004w99\u0013R\u000ek(93R\u000ek(U\u0003W";
        objectArray[14] = "bR\u0002P\\\f~H\u0000\fF\u0018nKK\u001dA\u000bh\u000e\u0000\bK\u0017y\u000e\u0011\u0007^\u001c#e\u0013\u001b@\r";
        objectArray[15] = "i\u001d<\fN u\u0007>PT4e\u0004uAP<c\u0001/\fU8v\u0003u\u012e";
        objectArray[16] = "\u0017!P\u001f?l\u0017=PT<s\u000f6ET(2\u0019 Z\u001f!u\u0000:Y\u001f%r\u00126TE%s\u0016}TP p\u001a2TZb_\u0019?[S-\u007f\u0013\u001aYW#";
        objectArray[17] = "D\u0000\u0001*X$X\u001a\u0003vB0H\u0019HgF8N\u001c\u0012*K!B\\\u0000aK%^\u0000\u0003*G>O\u0007\na\u0004\u0005D\u0015\u0001hO0I\u001e\u0003IE5^\u001e\u0003";
        objectArray[18] = "t\u000etS\n\u0013h\u0014v\u000f\u0010\u0007x\u0017=\u001e\u0017\u0014~Rv\u000b\u001d\boR`\t\u0019\u0001~R@\t\u0019\u0001~";
        objectArray[19] = "G\u0016~I|w[\f|\u0015fcK\u000f7\u0004bkM\nmIorAJ|\u0011kl\\\u00177\u0017bcQ\u0001kIKtM\nm*atM";
        objectArray[20] = "\u0016j{\r{w\u0016jlQwx\f!lOwm\u000bP=\u0017%";
        objectArray[21] = "&\f\u0010y4A&\f\u0007%8N<G\u0007;8[;6Sco";
        objectArray[22] = "#H>db\u007f#H)8np9\u0003)&ne>r{x6!";
        objectArray[23] = "n\b\u0006|\u001aEe\u0007\u00173{Kn\f\u0013i";
        objectArray[24] = "0\u000e*\u0010i*,\u0014(Ls><\u0017c]t-:R(H~1+R9Gk:q9;[u+\u001c\u001d#]~33\u001d/R~";
        objectArray[25] = "G\r\u0006=Dy[\u0017\u0004a^mK\u0014OpZeM\u0011\u0015=_aX\u0013O\u03fb";
        objectArray[26] = "t!O%68t!Xy:7njXg:\"i\u001b\t>bg";
        objectArray[27] = "K:\u0013`Q/K:\u0004<] Qq\u0004\"]5V\u0000Q}\u0004";
        objectArray[28] = "i\u00062gd.i\u0006%;h!sM%%h4t<u\u007f0r";
        objectArray[29] = "(2\u0004!\u001b=4(\u0006}\u0001)$+Ml\u0005!\".\u0017!\b8.n\u0005j\b<22\u0006!\n'*-\u0002a\rf&2\u0004!+$(#\b]\f.\"2\u0006a\n-";
        objectArray[30] = ",\u001csJMC'\u0013b\u00050[4\u0014kL";
        objectArray[31] = "R\u0006=20+R\u0006*n<$HM*p<1O<x,or\u0005";
        objectArray[32] = Integer.TYPE;
        MixinHelper.cacheNames[32] = "java/lang/Integer";
        objectArray[33] = "wqpd\u0000\"wqg8\f-m:g&\f8jK7\u007fY~";
        objectArray[34] = "M\u0019Aq?[S\u0011[>YOT\u0010zqa";
        objectArray[35] = "\u001f$s<gC\u0014+bs\u001bZ\u001b+d?%J";
        objectArray[36] = "/H\u0001r%a3R\u0003.?u#QH?;}%T\u0012r6d)\u0014\u0007?4q3I\t.$:2_\b82fns+5/}.v\u000f;?`\u0014_\u001e(\"f%";
        objectArray[37] = "$%T\u001dbQ&'X_oYpdTZvT)/AG|\\4dP]dX$>VA J5+I\\~X5+MZaSi\u0005IV|\\3#V]";
        objectArray[38] = "\u0014N-\t@jan&\u0006Q%\u0000`-\rU\u007ft";
        objectArray[39] = "O4\u001dw\u001b:O4\n+\u00175U\u007f\n5\u0017 R\u000e^oC";
        objectArray[40] = Float.TYPE;
        MixinHelper.cacheNames[40] = "java/lang/Float";
        objectArray[41] = "EO\u007f%\u000f`N@njecZLe!";
        objectArray[42] = Double.TYPE;
        MixinHelper.cacheNames[42] = "java/lang/Double";
        objectArray[43] = "\\Su9jG@IwepSPJ<tt[VOf9q_CM<\u0265";
        objectArray[44] = "*\u001cjl/\u001a*\u0000j',\u00052\u000b\u007f'8D$\u001d`l1\u0003=\u0007cl5\u0004/\u000bn65\u0005+@d,*\u0005.\u000b##.\rk/\u007f%/";
        objectArray[45] = "[L<kDz[P< GeC[) S$UM6kZcLW5k^d^[81^eZ\u00108$[fV_8.\u0019IUR7'Vi_w5#XXQJ.7YkVR>";
        objectArray[46] = "J,hL\rrV6j\u0010\u0017fF5!\u000f\u0016\u007fL0!\u0006\ndNpJ\u001a\u000bEI1l\t:iQ7{\u001b-bK:j\u0010,sD*j";
        objectArray[47] = "/J?KZ9/J(\u0017V65\u0001(\tV#2pzT\u000eeu";
        objectArray[48] = "m\u0005?\u0012%\u0011m\u0005(N)\u001ewN(P)\u000bp?|\t\u007f";
        objectArray[49] = "\\4V%C6\\4AyO9F\u007fAgO,A\u000e\u0013:\u0018i\u0003";
        objectArray[50] = "*\\=o\u0019C(Bt\f\u0012X7G\"r\u000b\u001e#}. \u0010G";
        objectArray[51] = "w4\n4)zw4\u001dh%um\u007f\u001dv%`j\u000eM)v";
        objectArray[52] = ".wA\u0006W\u00142mCZM\u0000\"n\bKI\b$kR\u0006D\u0011(+C^@\u000f5v\bZ@\u000f%`T\u0006`\u0017$kRz@\u000f%`TmK\u0015(q_";
        objectArray[53] = "\u0000?v:U>\u001c%tfO*\f&?wH9\ncbqS?\u0006#v:t.\u001b9xz@";
        objectArray[54] = "SNB|=\u0004OT@ '\u0010_W\u000b?&\tUR\u000b6:\u0012W\u0012`*;4RHL&6#YRA7=\"H]Q7";
        objectArray[55] = "q8ydv\bq8n8z\u0007ksn&z\u0012l\u0002<z+U-";
        objectArray[56] = "\u000e\u001aT\u000ew?{:_\u0001fp\u0006\"L\u0006o9n";
        objectArray[57] = "H\u0015-\u007fx8H\u0015:#t7R^:=t\"U/ha%`\u0011";
        objectArray[58] = "`toKAX`tx\u0017MWz?x\tMB}N)P\u0015\t";
        objectArray[59] = "L!\u001a/NMP;\u0018sTY@8SbPQF=\t/UUS?S\u0433";
        objectArray[60] = "\u0003^\u0015\u0006:)\u0003^\u0002Z6&\u0019\u0015\u0002D63\u001edX\u0019cu";
        objectArray[61] = "eqz#\u001fQykx\u007f\u0005Eih3n\u0001Momi#\u0004Izo3\u0398";
        objectArray[62] = "8{\u0003+(\t8{\u0014w$\u0006\"0\u0014i$\u0013%AA6s";
        objectArray[63] = "?KN\fV5#QLPL!3R\u0007AH)5W]\fM- U\u0007\u03c0";
        objectArray[64] = ".\u0019XIBr.\u0019O\u0015N}4RO\u000bNh3#\u001dS\u001a)";
        objectArray[65] = "\u001ev\u0004\u001bFf\u0015y\u0015T*e\u001b{\u0017\u001b\u0006";
        objectArray[66] = "G\bF\u000b\u0004W[\u0012DW\u001eCK\u0011\u000fF\u0019PMTR@\u0002VA\u0014F\u000b4MG\u0016DD\u0018qM\u000eUL\u0018E";
        objectArray[67] = "7dK_(\u0011+~I\u00032\u0005;}\u0002\u00126\r=xX_3\t(z\u0002\u04f1";
        objectArray[68] = "?UHwA]?U_+MR%\u001e_5MG\"o\rk\u001e\u0004g";
        objectArray[69] = "cQI=$qcQ^a(~y\u001a^\u007f(k~k\f!x!:";
        objectArray[70] = "0sq\f\u000b9,isP\u0011-<j8A\u0015%:ob\f\u0018<6/cV\u0010 ,/y@\u0013)<ue\f) >xsP0\"/tb";
        objectArray[71] = "Fm\u0018[KJFm\u000f\u0007GE\\&\u000f\u0019GP[W^A\u0017";
        objectArray[72] = "^\u0005Vc\u001e\u0002B\u001fT?\u0004\u0016R\u001c\u001f.\u0000\u001eT\u0019Ec\r\u0007XYD9\u0005\u001bBY^/\u0006\u0012R\u0003Bc<\u001bP\u000eT?%\u0019A\u0002Ei.\u0002X\u001bU(\u001e";
        objectArray[73] = "28`)3\u001228wu?\u001d(swk?\b/\u0002'6k";
        objectArray[74] = "\u0019m\u000bN\u0003\u001d\u0019m\u001c\u0012\u000f\u0012\u0003&\u001c\f\u000f\u0007\u0004WLPZ";
        objectArray[75] = "pP5)X\u001apP\"uT\u0015j\u001b\"kT\u0000mjv3\u0001";
        objectArray[76] = "i\u0003n7zhi\u0003ykvgsHyuvrt9+)&92";
        objectArray[77] = "y|03Z\u000bef2o@\u001fuey~D\u0017s`#3I\u000e\u007f 6~K\u001be}8o[Pub>xF\n8G\u001atP\u0017xM;tM\u0010bG9m]\n";
        objectArray[78] = "\u007f\u007f\u007f^3ece}\u0002)qsf6\u0013-yucl^(}`a6\u04a9";
        objectArray[79] = "\\wPC*\u0011WxA\fM\u0013BsAGv";
        objectArray[80] = "bno==$~tma'0nw&p#8hr|=.!d2}g&=~2gq%4nh{=\u000b8`yf`&>c";
        objectArray[81] = "?3<r}0#)>.g$3*u1f=9/u\u0168";
        objectArray[82] = "8w";
        objectArray[83] = "W,&&*\u001bK6$z0\u000f[5ok4\u0007]05&1\u0003H2om.\u000bV*2&?\u000fU;o\u02bb";
        objectArray[84] = " \u000b\"\u001cW\u0010 \u000b5@[\u001f:@5^[\n=1g\u0004\u000fN";
        objectArray[85] = ":\u0015}1\u0019w:\u0015jm\u0015x ^js\u0015m'/;)L.";
        objectArray[86] = "65ZN\fe65M\u0012\u0000j,~M\f\u0000\u007f+\u000f\u001cRU4";
        objectArray[87] = "\b>93p!\u0014$;oj5\u0004'p~n=\u0002\"*3k9\u0017 p\u007f";
        objectArray[88] = "Ag\u00008\u0011F]}\u0002d\u000bRM~Iu\u000fZK{\u00138\n^^yI\u0467";
        objectArray[89] = "Hh<@g\u0002Tr>\u001c}\u0016Dqu\rz\u0005B4(\u000ba\u0003Nt<@[\u0002Jx>\u001cF\u0012Sn2\u0000r";
        objectArray[90] = "2H)\u0015x\u0010.R+Ib\u0004>Q`Xf\f8T:\u0015c\b-V`\u0126";
        objectArray[91] = "\u000bB;]\u0003o\u000bB,\u0001\u000f`\u0011\t,\u001f\u000fu\u0016xy@Z";
        objectArray[92] = "A0x\u001fT}A0oCXr[{o]Xg\\\n>\t\u000b ";
        objectArray[93] = "\u000726o1'\u001b(43+3\u000b+\u007f\"/;\r.%o\"\"\u0001n47&<\u001c3\u007f1/3\u0011%#o\u0006$\r.%\b-&\r20\"7v)#%(,<";
        objectArray[94] = "L\u0012}5\u000bIL\u0012ji\u0007FVYjw\u0007SQ(8\"U\u0014";
        objectArray[95] = "D$!\u0011s%D$6M\u007f*^o6S\u007f?Y\u001ed\r(t";
        objectArray[96] = "\u0016N!s\u0011p\nT#/\u000bd\u001aWh>\u000fl\u001cR2s\u0002u\u0010\u0012#+\u0006k\rOh-\u000fd\u0000Y4s&s\u001cR2\u0014\rq\u001cN'>\u0017";
        objectArray[97] = ":HS\u001d\u0007[1GBRo[?HQ";
        objectArray[98] = "8E[\u0012:\t$_YN \u001d4\\\u0012_$\u00152YH\u0012!\u0011'[\u0012Y>\u00199CO\u0012/\u001d:R\u0012\u0192";
        objectArray[99] = "\r\u001ev-;~\u0011\u0004tq!j\u0001\u0007?`%b\u0007\u0002e- f\u0012\u0000?\u029f";
        objectArray[100] = "\u000fC\u000b\u001ave\u0006M\bS5y\t^\u000fUwc\u0016M\u0012]tdBO\tP~i\u001f\u00026Frg\u0005X\u000fB~I\u0003H\u0003W";
        objectArray[101] = "\u000br<tP:\u0015z&;\u0018:\u000fp>|\u0011!OU?{\u001d;\b|$";
        objectArray[102] = "K5Dz\t(B;G3J4M(@5\b.R;]=\u000b)\u0006\u0019F0\u0001$";
        objectArray[103] = "1}bX\u0017S-g`\u0004\rG=d+\u0015\tO;aqX\fK.c+\u0004\u0000H:jwX\u017c";
        objectArray[104] = "\u0019^4<\u0017J\u0005D6`\r^\u0015G}q\tV\u0013B'<\u0004O\u001f\u00022q\u0006Z\u0005_<`\u0016\u0011\u0015@:w\u000bKXe\u001e{\u001dV\u0018c#f\fP\u0018_";
        objectArray[105] = "oR\r\u001aKroR\u001aFG}u\u0019\u001aXGhrhN\u0005\u0011)";
        objectArray[106] = "\u0007\u0001\u0017:}\u001c\u0007\u0001\u0000fq\u0013\u001dJ\u0000xq\u0006\u001a;T%'GM\u0007\u000fuc\u00066SQ#'";
        objectArray[107] = "\u001f]1FIv\u0003G3\u001aSb\u0013Dx\u000bWj\u0015A\"FRn\u0000Cx\rMf\u001e[%F\\b\u001dJx\u001a^m\u0014J$F\u0578";
        objectArray[108] = "\u001ei2a\u001d`\u001ei%=\u0011o\u0004\"%#\u0011z\u0003Sw\u007fD8";
        objectArray[109] = Long.TYPE;
        MixinHelper.cacheNames[109] = "java/lang/Long";
        objectArray[110] = "KQLO\f\u0019WKN\u0013\u0016\rGH\u0005\u0002\u0012\u0005AM_O\u001f\u001cM\rN\u0017\u001b\u0002PP\u0005\u0002\u0012\u0005AM_O;\u001aAM_0\u000b\u0005P\u0007y\u0004\u001f\u001fKM";
        objectArray[111] = "_fc2\u0019rZsh2\u0012iVc*[9Cg";
        objectArray[112] = "b)QzO\u0017~3S&U\u0003n0\u00187Q\u000bh5Bz\\\u0012duE1I\u0016d5Qz~\ra4D\u0007X\u0016y2X3";
        objectArray[113] = "s\u000b%%{Ws\u000b2ywXi@2gwMn1c8%\u0006";
        objectArray[114] = "s\"k\u0014:]s\"|H6Rii|V6Gn\u0018-\u000fo\u0002";
        objectArray[115] = "\u0019\u0016}i\u0001\u0000\u0019\u0016j5\r\u000f\u0003]j+\r\u001a\u0004,8pUP";
        objectArray[116] = "%\u001e\u001a7Y\u000f9\u0004\u0018kC\u001b)\u0007SzG\u0013/\u0002\t7B\u0017:\u0000S\u00e8";
        objectArray[117] = "y&PQ%Yy&G\r)VcmG\u0013)Cd\u001c\u0015Hq\u0002";
        objectArray[118] = "b\u000e=sz$~\u0014?/`0n\u0017t>d8h\u0012.si!dR?+m?y\u000ft>d8h\u0012.s{2\u007f\u0019?3&\u0014{\u00194)[2\u007f\u0019?3,\u0012e\u001d4:m";
        objectArray[119] = "\u0019\u00147y\u0019_\u0004\u0001o[XR\u001c\u0007";
        objectArray[120] = "L,xY\u0002.P6z\u0005\u0018:@51\u0014\u001c2F0kY\u00196S21\u0012\u0006>M*lY\u0017:N;1\u0230";
        objectArray[121] = "\u0000\br2]c\t\u0006q{\u001em\u0016\u0013wpYnM ~qU\\\u0011\byu\\i";
        objectArray[122] = ".M~(&W0Edg]w\rh";
        objectArray[123] = "\u000f_}=tk\u0013E\u007fan\u007f\u0003F4pjw\u0005Cn=gn\t\u0003\u007fecp\u0014^4}cj\u0017Bhx([\u0016HtgVr\u0001T\u007faEq\u000eC\u007fprw\u000fC>Rej\tBt";
        objectArray[124] = "Ph\u007f-*6Phhq&9J#ho&,MR=7w";
        objectArray[125] = "k@i3\u0012\u0019wZko\b\rgY ~\f\u0005a\\z3\t\u0001t^ \u045b";
        objectArray[126] = "\u001d\u0005h!vs\u0001\u001fj}lg\u0011\u001c!lho\u0017\u0019{!ev\u001bYz{mj\u0001Y_ce\u007f\u0017\u0005Z{mj\u0001";
        objectArray[127] = "V)lq>\u0000J3n-$\u0014Z0%< \u001c\\5\u007fq%\u0018I7%\u02f5";
        objectArray[128] = "}\u0016k\u000b\u00178}\u0016|W\u001b7g]|I\u001b\"`,(\u0013K";
        objectArray[129] = "+5P0\u0002x7/Rl\u0018l',\u0019}\u001cd!)C0\u0019`4+\u0019\u045f";
        objectArray[130] = "}6yv\u001f\u0018}6n*\u0013\u0017g}n4\u0013\u0002`\f<iDD*";
        objectArray[131] = "D]#i\u0017eXG!5\rqHDj$\tyNA0i\f}[Cj\"\u0013uE[7i\u0002qFJj\u027c";
        objectArray[132] = "'5\u001c}fD;/\u001e!|P+,U0xX-)\u000f}}\\8+U\u01f7";
        objectArray[133] = "\u0005{M\t\u00165\u0005{ZU\u001a:\u001f0ZK\u001a/\u0018A\n\u0012Hn";
        objectArray[134] = "0=fJYd,'d\u0016Cp<$/\u0007Gx:!uJB|/#/\u01b5";
        objectArray[135] = "\u001e.i{\u007f\u000b\u00024k'e\u001f\u00127 6a\u0017\u00142z{d\u0013\u00010 \u03c3";
        objectArray[136] = "\u0003z\u0013\u0012wq\u0003z\u0004N{~\u00191\u0004P{k\u001e@V\n/!";
        objectArray[137] = "\u007f_q\tq1cEsUk%sF8Do-uCb\tj)`A8\u0283";
        objectArray[138] = "l\u0007i2\u0003Kp\u001dkn\u0019_`\u001e \u007f\u001eLf[}y\u0005Jj\u001bi24Pv\u0018]y\u0005Jj\u001bi";
        objectArray[139] = "\u0014\u0003nE\f\u0016\b\u0019l\u0019\u0016\u0002\u0018\u001a'\b\u0012\n\u001e\u001f}E\u0017\u000e\u000b\u001d'\u01e8";
        objectArray[140] = "zy";
        objectArray[141] = "z:\u0013v<=z:\u0004*02`q\u000440'g\u0000Smic";
        objectArray[142] = "!,%-W\u0013=6'qM\u0007-5l`I\u000f+06-L\u000b>2l\u03f2";
        objectArray[143] = "\u0018o\u001fD&I\u0018o\b\u0018*F\u0002$\b\u0006*S\u0005UZY{\u0019";
        objectArray[144] = "\u0015\r>\u0015\t+\t\u0017<I\u0013?\u0019\u0014wX\u00177\u001f\u0011-\u0015\u001a.\u0013Q<M\u001e0\u000e\fwI\u001e0\u001e\u001a+\u0015>(\u001f\u0011-i\u001e0\u001e\u001a+~\u0015*\u0013\u000b \u001f5?\u0017\u001a-Z\u001c";
        objectArray[145] = "D\u001eNkKgD\u001eY7Gh^UY)G}Y$\bp\u0010?";
        objectArray[146] = "Y$\u0013W$\u000fE>\u0011\u000b>\u001bU=Z\u001a:\u0013S8\u0000W?\u0017F:Z\u054b";
        objectArray[147] = "7/<\u0012sU7/+N\u007fZ-d+P\u007fO*\u0015{\u000e)";
        objectArray[148] = "s\u0017d\u0004i{o\rfXso\u007f\u000e-It|yKv^rboK@Ewan0wCw}";
        objectArray[149] = "M\u000eQ^\u0014\u0004Q\u0014S\u0002\u000e\u0010A\u0017\u0018\u0013\t\u0003GRC\u0004\u000f\u001dQR{\u0011\u0012\u0019w\b_\u001c\u0015";
        objectArray[150] = "r\u0018z\u0000k>n\u0002x\\q*~\u00013Mu\"x\u0004i\u0000p&m\u00063\u044f";
        objectArray[151] = "\u0016\u001eU6?S\u0016\u001eBj3\\\fUBt3I\u000b$\u0014*g\n";
        objectArray[152] = "{U\u0017 ocgO\u0015|uwwL^mq\u007fqI\u0004 |f}\t\u0015xxx`T^|xxpB\u0002 X`qI\u0004\\xxpB\u0002Ksb}S\t*TbqJ6||{qw\u0011|ie0w\u0011|i";
        objectArray[153] = "\u0000/\u001b\\`K\u001c5\u0019\u0000z_\f6R\u0011~W\n3\b\\sN\u0006s\u0019\u0004wP\u001b.R\u001b|J\n/\u0012\u0013~\u0010*+\u0019\u001cf}\u00000\u0011\u0013|Z";
        objectArray[154] = "hp\u0012=c\u0018tj\u0010ay\fdi[p}\u0004bl\u0001=p\u001dn,\u0010et\u0003sq[p}\u0004bl\u0001=r\u0005fv[Vg\biv6{p\u0019Jg\u0006`p\nb";
        objectArray[155] = "JzD*FTV`Fv\\@Fc\rgXH@fW*UQL&FrQOQ{\rvQOAmQ*qW@fWVQOAmQAZUL|Z z@HmWeS\u0005f`Fg_";
        objectArray[156] = "\u000e)eF@`\u00123g\u001aZt\u00020,\u000b^|\u00045vF[x\u00117,\rDp\u000f/qFUt\f>,\u001aW{\u0005>pF\u055f";
        objectArray[157] = "@9\u0006\u001bvfK6\u0017T\u001bbK*#\u001f)\u007fO6\u0013\u001f";
        objectArray[158] = "2T";
        objectArray[159] = "\t\u0007ha\u0000?\u0015\u001dj=\u001a+\u0005\u001e!,\u001e#\u0003\u001b{a\u001b'\u0016\u0019!\u053e";
        objectArray[160] = "\u0010\u0001qr\\A\f\u001bs.FU\u001c\u00188?B]\u001a\u001dbrGY\u000f\u001f89XQ\u0011\u0007erIU\u0012\u00168.KZ\u001b\u0016dr\u00e7";
        objectArray[161] = "y&F0H6e<DlR\"u?\u000f}V*s:U0S.f8\u000f{L&x R0]\"{1\u000f\u0294";
        objectArray[162] = "\"M-Tu[\"M:\byT8\u0006:\u0016yA?waL \u0007";
        objectArray[163] = "\\G*H\r_@](\u0014\u0017KP^c\u0005\u0013CV[9H\u0016GCYc\u0542";
        objectArray[164] = "}cG\fj\u001cayEPp\bqz\u000eAt\u0000w\u007fT\fy\u0019{?UVq\u0005a?cJy\u001dGeINk";
        objectArray[165] = "\u000f\u0005\u0013v\u0019f\u0013\u001f\u0011*\u0003r\u0003\u001cZ;\u0007z\u0005\u0019\u0000v\nc\tY\u0011.\u000e}\u0014\u0004Z;\u0007z\u0005\u0019\u0000v\b{\u0001\u0003Z\u001d\u001dv\u000e\u00035<\u000fP\b\u0016\u0000";
        objectArray[166] = "h\u00123@\fmt\b1\u001c\u0016yd\u000bz\r\u0012qb\u000e @\u0017uw\fz\u001c\u001bvc\u0005&@\u03b5";
        objectArray[167] = "3KaUk\u007f3Kv\tgp)\u0000v\u0017ge.q!J>\"";
        objectArray[168] = "<@V\u0005kQ>^\u001ff`J![I\u001fg";
        objectArray[169] = "r5)\u0013Lmr5>O@bh~>Q@wo\u000fi\u000b\u00110";
        objectArray[170] = "6/\rn\u0000\\*5\u000f2\u001aH:6D#\u001e@<3\u001en\u001bD)1D\u0465";
        objectArray[171] = "\u007f!v=Q$c;taK0s8?pO8u=e=J<`??vU4~'b=D0}6?\u0410";
        objectArray[172] = "JK-\u00076GVQ/[,SFRdJ([@W>\u0007-_UUd\u0159";
        objectArray[173] = "\u001b\u001e-vtx\u0007\u0004/*nl\u0017\u0007d;jd\u0011\u0002>vg}\u001dB+;eh\u0007\u001f%*u#\u0013\u0019#vO@\u001d\u0014#6Ee\u0015\u0018\t7k}\u001b\u0002/6r)0\u001e+/oc\u0013*%;s~\u0011\b\r*g}\u001c\u0005)+Gn\u0017\t9+";
        objectArray[174] = "s/e?]\u0006o5gcG\u0012\u007f6,rC\u001ay3v?N\u0003uscrL\u0016o.mc\\]{(k?f>u%k\u007fl\u001b})A~B\u0003s3g\u007f[WX/cfF\u001d{\u001fcrD\u0014n2w\u007fK4n<ryF\u0010o\u001carJ\u0000o";
        objectArray[175] = "lTP|\rIpNR \u0017]`M\u00191\u0013UfHC|\u0016QsJ\u00197\tYmRD|\u0018]nC\u0019\u0016";
        objectArray[176] = "4[\r@.m(A\u000f\u001c4y8BD\r0q>G\u001e@5u+ED\u0226";
        objectArray[177] = "ug'\u0019 2ug0E,=o,0[,(h]`\u000e{n";
        objectArray[178] = "[0`a\u001f\u0016[0w=\u0013\u0019A{w#\u0013\fF\n%}DF";
        objectArray[179] = "l\u0004xW\u0011EZ!xW\u0006\u0019V.b\u001c\u0006\u0007V;emTY\u0001p-";
        objectArray[180] = "\u0004y\u0019Z[\u000b\u0004y\u000e\u0006W\u0004\u001e2\u000e\u0018W\u0011\u0019C_G\u000f";
        objectArray[181] = "\\P\bo\u001e%@J\n3\u00041PIA\"\u00009VL\u001bo\u0005=CNA$\u001a5]V\u001co\u000b1^GA\u03fd";
        objectArray[182] = ":i.\u0001uq:i9]y~ \"9Cyk'Sh\u0019-";
        objectArray[183] = "-]\u0000$5:-]\u0017x957\u0016\u0017f9 0gF?a";
        objectArray[184] = "*\u0018D+aK6\u0002Fw{_&\u0001\rf\u007fW \u0004W+rN,Dqp`V \u0018kdpU\u0004:j";
        objectArray[185] = "\\b\u0012](\u000f@x\u0010\u00012\u001bP{[\u00106\u0013V~\u0001];\nZ>\u0007\u00164\u001eVb[:\b\u001f]t\u0010\u0001?\b\u0000T";
        objectArray[186] = "p$HE)\u0016l>J\u00193\u0002|=\u0001\b7\nz8[E:\u0013vxN\b8\u0006l%@\u0019(Mh9]\u0007?MV\u001bF\u00132\rS3Y\u000e7";
        objectArray[187] = "]j\b\u000bBB]j\u001fWNMG!\u001fINX@PM\u001c\u001c\u001c";
        objectArray[188] = "(\u0000n~\u0001'4\u001al\"\u001b3$\u0019'3\u001f;\"\u001c}~\u0012\".\\l&\u0016<3\u0001' \u001f3>\u0017{~6$\"\u001c}\u0004\u000131\u0017e";
        objectArray[189] = "=ah3FQ!{jo\\E1x!~XM7}{3UT;=jkQJ&`!mXE+v}3qR7}{IFE$vc9uG&z`s";
        objectArray[190] = "Du||\u0001~Z}f3\\\u007f\\qkp\u0001XZfo|B";
        objectArray[191] = "l&W1Tdr.M~9~k7@\"\u001bei5";
        objectArray[192] = "k\u0014\u001c,8lu\u001c\u0006cUvm\u0019\u000f.bpn\u001b";
        objectArray[193] = "J<c\bNLT4yG,PS)";
        objectArray[194] = "\u001em=\r;Y\u001em*Q7V\u0004&*O7C\u0003Wp\u0010e\u0004";
        objectArray[195] = "}O&\u0019\"\u007f}O1E.pg\u00041[.e`uk\u0004|'";
        objectArray[196] = "BEMxz/BEZ$v X\u000eZ:v5_\u007f\u0000e%u";
        objectArray[197] = "\u001b\noo\td\u0010\u0005~ tq\u0002\u001f|c";
        objectArray[198] = "[j9?X\"Gp;cB6WsprF>Qv*?C:Dtp\u057d";
        objectArray[199] = ".Mm\b-K2WoT7_\"T$E3W$Q~\b6S1S$\u0230";
        objectArray[200] = "'$\u0017U16;>\u0015\t+\"+=^\u0018/*-8\u0004U*.8:^\u001e5&&\"\u0003U$\"%3^\u040e";
        objectArray[201] = "JA8Up:V[:\tj.FXq\u0018n&@]+Uk\"U_q\u01d2";
        objectArray[202] = "\u001d'L_v<\u0001=N\u0003l(\u0011>\u0005\u0012h \u0017;__m$\u00029\u0005\u02dd";
        objectArray[203] = "\u0003w\u0006S<^\u0003w\u0011\u000f0Q\u0019<\u0011\u00110D\u001eMADg\u0001";
        objectArray[204] = "h\u0015\r\u0000\u0004Kh\u0015\u001a\\\bDr^\u001aB\bQu/H\u001c_\u001b\"\u0013\u0015O\u001aQYIA\u001b^";
        objectArray[205] = "v\b\u000bd!-v\b\u001c8-\"lC\u001c&-7k2Nxz}<\u000e\u0013+?7GTG\u007fu";
        objectArray[206] = "8*#dZ;$0!8@/43j)D'260dA#'4j/^+9,7dO/:=j8M 3=6d\u00e5";
        objectArray[207] = "\u0012%\u001fzy\u001b\u000e?\u001d&c\u000f\u001e<V7g\u0007\u00189\fzj\u001e\u0014y\u001d\"n\u0000\t$V$g\u000f\u00042\nzN\u0018\u00189\f\u0004g\u000f\u00042\n\u0001{\n\u001c#\u001d";
        objectArray[208] = "\u0013q;3%9\u000fk9o?-\u001fhr~;%\u0019m(36<\u0015-=~4)\u000fp3o$b\u0019m(t#5RJ\u0011t/%\u0012F2i>8\u0005";
        objectArray[209] = "`f";
        objectArray[210] = "mBo\u0010!]mBxL-Rw\txR-Gpx*\u000e~\u00016";
        objectArray[211] = "\u0019\u00033eK1\u0005\u001919Q%\u0015\u001az(U-\u0013\u001f eP)\u0006\u001dz\u0159";
        objectArray[212] = ",\u0005O\u0014\u0016D.\u001b\u0006l\u0019H7\u0018Z\t\u001a";
        objectArray[213] = "\u00005L;D\u0015\u001c/Ng^\u0001\f,\u0005vZ\t\n)_;_\r\u001f+\u0005\u026b";
        objectArray[214] = "\u0013Wg(#\u001d\u0018XvgA\u001e\u0017Q";
        objectArray[215] = "(s\u000f&\r34i\rz\u0017'$jFk\u0013/\"o\u001c&\u001e6./\r~\u001a(3rFz\u001a(#d\u001a&:0\"o\u001cZ\u001a(#d\u001a[\u001c4\"d\u0006";
        objectArray[216] = "\t<]a|A\u0015&_=fU\u0005%\u0014,b]\u0003 NaoD\u000f`[,mQ\u0015=U=}\u001a\u0005\"S*`@H\u0007w&v]\b\u0005_6CU\u0016>S!i";
        objectArray[217] = "]9\rTxBA#\u000f\bbVQ D\u0019f^W%\u001eTcZB'D\u001f|R\\?\u0019TmV_.D\boYV.\u0018T\u050d";
        objectArray[218] = "\\\u0011<\u0005\u0014^@\u000b>Y\u000eJP\buH\nBV\r/\u0005\u000fFC\u000fuN\u0010N]\u0017(\u0005\u0001J^\u0006u\u00c4";
        objectArray[219] = "\u001a#\u0001nIc\u001a#\u00162El\u0000h\u0016,Ey\u0007\u0019Ft\u001c<";
        objectArray[220] = "b[E\u0016?\u0003b[RJ3\fx\u0010RT3\u0019\u007fa\u0007\u0000dX";
        objectArray[221] = "H=\u0000W{cT'\u0002\u000bawD$I\u001ae\u007fB!\u0013W`{W#I\u0104";
        objectArray[222] = "G}\u001e\"\u0015Z\u00175L:\u00141\u023f\u0005\u0018;\fX\u00079C`\u0014_\u001b";
        objectArray[223] = "#\"LqW\u0006i\u007fI\"\u00169b3\n.CCx'\u001a-\u0002Vu2>4GAx/\u001a5.Ku!A\"\u0014V\u007f~\u0016N";
        objectArray[224] = "qb\u0010xE\u0002-n\u0016.\u001bl-j\b)\u001a\u0000\u001f8OtElxvK-\u0010\u0005,{\u00063}";
        objectArray[225] = "j\u0014{vK\f,PfwL~\u0012)@D}7\u00183\u001c0\\\u0019,\u0003nv\u0018\u0004-\u0004";
        objectArray[226] = "%{wc2U/t4s%-{t0a,AI t>p-%x/b1\\~%#o&-";
        objectArray[227] = "(X\u0013mdH+\u0006\u001co=%u\u0003\u001f7<HN\b\u0005=6^y&\f!_\u0015eZ\u0005=6Ah\u0017\u001bP";
        objectArray[228] = "\\YE?L\u001f\u0001PE\"\rd\tVH=\u001b3Z\u0007\u001c`w_\u0016ZO&\u0011\u001b\u000e\u0006G9";
        objectArray[229] = "1\u0011:?}rp\u0016+k%I\u0274+mx\u007f2iB8e%p|";
        objectArray[230] = "],.jGF\u0017,04Nv\u00a1\u001cq5E\u0019\u0000,;5[G\t";
        objectArray[231] = "\u001b\u0006N}M1H\u0002\t'.\u04e1']\u001a+^,K\u0005\u000f&_W\u0017\u0015K#C>C\u0018\u0006=.";
        objectArray[232] = "H\u001eo8+HE\nahMIN\u0007_}$IN{an,^X\u001f|ptZ#\u0010ajt@M\u001dud$&";
        objectArray[233] = "/!Y\u0013f0q1\u000bEk\nt0\u0000R;lyM_Pkdlp\u0015T*k\u0016";
        objectArray[234] = ",E\u00196\u000e\bgX\u001b(\u0012reP\u001c2nKdZH8\tHhI\u0015;nKdZH8\tHhI\u0015;nKg\u0005H)TBdO\u001e:n";
        objectArray[235] = "\u0002\u001fPZ\u001a\u001c\u0000\u0014W\u0007\"\u03abk\u0017QW[\u0015\u000f\u0013VR\u0018y[\fU\u000fO\u0010\u000f\u0001\u0018\u0011\"";
        objectArray[236] = "P?X\u0007m\t]+VW\u000b\u0000A6RXb\u0003;?\\_s\u001c_\"B\u0007wg";
        objectArray[237] = "vAEVjc'B\u000fM3\u0002&_\u001bCbc+C}P2o5\u0003\fR6k18GE:l7\u0005\rA{cM";
        objectArray[238] = "p0\\\u0011`Fog\u0018\t\u001f@rpC\u001aeZf`@[pWsAG\u0010tYBm_\u0016cKWlXw%\u0004rbRN{Gte@w";
        objectArray[239] = "\b\u0015}Ps#K\b/\u0001'Xq.\u00060JcUM{Q1 H\u001f*\u0005";
        objectArray[240] = "kZ-F(&4W-C~Z<G?\u001c/\ro\u0016jHCc.Yl\u0013?<#YiE";
        objectArray[241] = "\u0010-yFo\u0005N=+\u0010b?G&?\u0000:EEA\u007f\u0005bQS|5\u0001#^)";
        objectArray[242] = "r;c0\u001dD'-!'eK{747\u0005/s>:3\u001eKn b7e";
        objectArray[243] = "~ MCP\u0005|!V\u0015.Ad\"(\u0015_\u0004})AARIcD";
        objectArray[244] = "v V\u0003\u0011W|>\u0010\u001d\u001f4(6\u0013\u0007\u001aX\u001afPWF\u000eM`\u0015\u000e\u0007K2?\u000f\u0005\u0000\nMa\u0015V\u0013Np+\u0011\u0017\u001c4";
        objectArray[245] = "DJm\u0004[\u001b\u0007W?U\u000f`:k\rqb[\u0019\u0012k\u0005\u0019\u0018\u0004@:Q";
        objectArray[246] = "B%\\l:}\u0012'\u001e$jB\u001e.\u0010=`.,yRg?~{z\u000blz&\u0005{\u0014%a {";
        objectArray[247] = "\u000frz_[9P)~H\\@\u04a3\u0014!_\u001a;Q}tB@yD";
        objectArray[248] = "\u0006!8\u0004\u001cXT<!L\u00143S95Z\u0000d\u0000``\u0001Q3\u0006\"1D\u0013LY8:CR";
        objectArray[249] = " D?)\u0015;#\u001at)oa/Wd*\u0003S{\u00168uP\u0004rZ;)\u0002m&Wv7o";
        objectArray[250] = ">\u0007R$\\gz\u0006\t}D\u0004\u0176cPsLe;\u001bW$Znj";
        objectArray[251] = "6\u0007UR;+s\u0019EA0Nh\u001f[X='keRV:6t\u0001OHb2\u000f";
        objectArray[252] = ";\"lW\r.\u007f1i\u0017\b\u0017\u0534]4\u0011\\yz`~\u0015\u001dv\u0000";
        objectArray[253] = ":<LT\u001dH18FVR5Z\u001fcs{sG\t\"\u000fJ[ak_\u0004NQc$";
        objectArray[254] = "-gFt7m{x\u0006&o\fyhBG8jzhDp/7Z\u0005\u0005~/ijwGw/0&\u0005";
        objectArray[255] = "bj[_R\u0018=1_HUa\u0122\f\u0003@L\u0018$u\\\u001bH\u000f#";
        objectArray[256] = ".eJpoXs J'\f\u001cx#_L=\u0014r%R+0\u001da8#'i\u000f&>M*}\u0001vX\u0013=3\u0000r1G0~\u001e\u001f";
        objectArray[257] = "aI\u0019<\u001d~;\u0016\u0011\"\u0014\u00026G\u0019\"\tUe\u001aM{X\u0002aFD:\u001f| IL-\u000b";
        objectArray[258] = "e\u001c\u0017\u0002dleAUXb\u0000\u020by\u0017\u001e)n%D]\u001aha_";
        objectArray[259] = "w:\u001d\u000b`\re\"\u001eo\u0185ad7\u001e\u0010t\u0013p$B\u001f\u0004Qkc\u0018\u0002m\u0005f.\u0006o";
        objectArray[260] = "z#\u0016#\u0001\u0019. PqK%&qV \u001cI\u0014&\u001bzC%z`C|\u0004\u001f2vF|\u0000%";
        objectArray[261] = "\u0010T\\)1\"\r^\u0003~]}\u000fES~1OX\u0004\b!f\u0018XECf>d]IWua\u0018\u0006S\u000bb%sSEIu]}\rXKb9`\u0013\u0000O\u00198w\u0003AH}%i[E3|2y\u001aBWa,!\u001e9\u0003hb|\u000fPWe/bb";
        objectArray[262] = "zA?b^<y\u001ftb$fuRdaHT!\u0013?7\u001a\u0003|D<}\\h)R~j$3i\u0011`kMgd\\~\u0006";
        objectArray[263] = "gt\u0019i|%/cIl1F2w\u000f\u0012h> fsjbzd&I4r(2+s";
        objectArray[264] = "p7,#5:,;*ukT,?4rj8\u001ems(1T'/$}j)y\"x-\rd8m,\u007fd05 2\u0012";
        objectArray[265] = "y;o\u0019O4%+.\u0014US.02\u0002C\u0004~mf\\\u0011Sy:0\u0014I6{!f\u001cI";
        objectArray[266] = "\u0010\u0015v(2XUCa2o#ELu-\u0004NVwz43DUs{5\"GFc\u007f5$N*\u0012'o'AKOqi-A*\u0012ac1Y\u0017Xe\">#\u001aY$62JNTi(_";
        objectArray[267] = "\nPvx\t\u0001T@$.\u0004;S[0 G\\U@#%kVX@-;5\u0002_\\+3STCZv;5";
        objectArray[268] = "]Ed6TGX[fpM\"\u001aM|tIe\n$}fEZ\u001f@`x\u001d^d\u001dyu\u001bR\u0001\u0018gw]Kd";
        objectArray[269] = "2B@&op6\u001eU\"S\"lOK6\u0004u3\u0012\u0010Z1tpGHam%hO";
        objectArray[270] = "gjjK\u0006*&m{\u001f^\u0011\u026eP8OW/dkyHF{<";
        objectArray[271] = "\u001f\nJ1\u0000t\u0019\fT:\u0002\t\u01c22\u0002{Wg\\\u000fH\u007f\u0016h&\u0002I>\u0002dOVDs\u001c\t";
        objectArray[272] = "y\u0002\u0017OlI&\u0017U\u0017\u001cT{\u0000#BzD{\u0018\fFp/,\u0006YEf\u0012f\u0002\u0018J\u001c\u001fgC\fFuKj\u000e\u0012+";
        objectArray[273] = "C2Rwoy\u0019k\u0017sj\u000b\u00043kr~wxoV+lj\u0019>Uaw3x";
        objectArray[274] = "\u0016=\u0006K\u0019\u001b\u0002.ZDi\u0006\u0005*>Y\u0015\u0014\u00120:]\r\u0014\u0005V\u000b\r\u0004\u0011S'\t\t\u0000\u0015h";
        objectArray[275] = "\nx\u0010Op5\u0015/TW\u000f3\b8\u000fDu)\u001c(\f\u0005`$\t\u001b\u0006Ss(\u001c'3Hd*u8\u0006R~-\u0016z\u000f\u0012kI";
        objectArray[276] = "\"f``\f\u0006 mg=4\u0398K=k!U\\3:<7^\r";
        objectArray[277] = "~dlC\f\u0003$=)G\tq>ek[\u000b\u001dE9vG[I\u007fglJ\u0004\u0011E9wZ\u0002\u001b7c.\u001f\u0006\u001eE";
        objectArray[278] = "^}`\\F`Lec8\u039c\fO`hUDh\n}lV";
        objectArray[279] = "1-ahY?'9cx#:0)Ze_4:3\u001foM.,2eaQe6U";
        objectArray[280] = "2\"X<\u001b_q'K1\u001d3\u02e0]O>\u0007Bo>\r7GW\u000b";
        objectArray[281] = "`[v%n\u0019.\u0015 \"+`\u0475j'h>\u001ca\u0013i&h\u001b$";
        objectArray[282] = ">\b]\u001d]^d\u0014\r\u001b\u000f`\u045edV\r\\\u000e\u007fY\u001c\t\u001d\u0001\u0005";
        objectArray[283] = "k\u0005#\u001c<\u0019>\u0011.\u001fap+jv\u001c<\u000e;\u000f5\u001e:\u00116";
        objectArray[284] = "<R\u0012\u0004f~cGP\\\u0016y(g\u0004\u0006}u7H\u0000\f\u0016\")\u001d\u0003\u001a+h-\\\f`";
        objectArray[285] = "^\u0012|9/\u0002\u001d\u0006u+,\u007f\t\b`!m!\u000e\bz%\u0011\u0004\u000e\u0017v,rF\u0007WcH";
        objectArray[286] = "{kc\u0013!.0)b\u0000uB,1l\u0005|\u0015|i1[(B'?`\u0019k&:!8\u001d";
        objectArray[287] = "V[a\u001a\b?_Q3@s'CC\rR\u001f5RR\u0014K\u001c<Rc=Z\u000f!TRP\u0010\tm@EmZ\r,O?`[L8CV4V\u0001&.";
        objectArray[288] = ":m# \u000649>~r]Lx5 f[ Y8!wR6F2+v[L9/vuEqs+7z?";
        objectArray[289] = "\u001d\u001bD\u0003=eY\bAC8\\\u015fd\u001f\u000e-=\u0019\u001c\u0018Y;6H";
        objectArray[290] = "{&ny\u00109|mb\u007fPS5\u001dz+[\"#~8\"\u001b7";
        objectArray[291] = "6Sy\u0000+2kN?\u001a*J\u03a0/9\u0006&1iFl\u001b|s|";
        objectArray[292] = "z\\\u001b[/K~\u0000\u000e_\u0013\u0019$Q\u0010KDNz\u0006H'~\u0010&M\bNi\u00185\u0007";
        objectArray[293] = "zie=z>'5u#&A%gs\"\u007f-\u001732y(}@vt+u'$3i/vA%en:c%8{6>\u0018";
        objectArray[294] = "\u007fR\u001exOF{\t\u0007b4\u0014\u001cR\u0017 O@w\u0007\u0001bX8x\\EcLS-J\u0007t4";
        objectArray[295] = "@uf\u0013\\s\u0015c$\u0004$u]b7\f_YKy9\u0012ISMd3h@r\u001cd&\u0003\u0015d^s^R^)Jec\u0018ZhE\u001f";
        objectArray[296] = "\u0012a8\u000fb\u0010Hhj\u0002rsNcfS\u0003\u0017B2xFhBTpo>";
        objectArray[297] = "\u0006\u00132p,E\u0004[/}o'\u01c0jwe.\\X\u0003\"xt\u001eM";
        objectArray[298] = ".JQV//f\\TV+\u0015yWU\u000e<B&\f\u0001[P,k_\u0004\u0015jd}Z\u0004\u0011";
        objectArray[299] = "pL.})x+Z()Dg!B$#(Uv\u0003\u007fuu\u0002qD%>.z/G<+D";
        objectArray[300] = "\u0018\u001aL;a)\u001bI\u0011i:QNOTF?=LiOd<<J^OzXk@BBf48XDP{X";
        objectArray[301] = "\u0006@[\u0000cwZL]V=\u0019ZHCQ<uh\u001a\u0005\u0001d\u0019QXS^<d\u000fU\u000f\u000e[ CZ\u0001Z'\u007fNZ\u0004\f[\"QEY\n \u007fXEDK[";
        objectArray[302] = "Ds>@\u001bb\u0013rf@K\u0019\u0013y}BCc\u0011\u001e=G\u001bw\u0007#wCZx}'j\u0004W(\u0006pk\\Wx}";
        objectArray[303] = "~E{\u00106.l]xt\u0454B)I!\u0017,x}\u0018u\u0010?";
        objectArray[304] = "\u001cm:\b<\u001dIy7\u000bat\u0132\u0002oYmJ\u0018k:M`IE";
        objectArray[305] = "-\tLv+S-\u001c\u0019a8hz\u0006\u0018u9?-WD-UQz\u0007\u000f}%\n+\u0006\u0010~";
        objectArray[306] = "(.@UE\b(,\u000bS\\bkjK\fT\u0018q~[\u000f\u0015\u0019|k}\nE\u0003mfq\u00009\u0007~vH\u0017]\u001a`.Ll\t\u0013.s]\u0005]\u001ecm0";
        objectArray[307] = "\u000f\u0004BiD\u0014_\u0016Q6\u0006%s?q\u001cta5BW0\r\\\u0004\u0012E#R\u001e";
        objectArray[308] = "0$f\u0017\u0005Sr\u007ffWn\u0452\u000b),\u0014\n]b}!Y\u00140";
        objectArray[309] = "kS\u0011\\(\u0015;\rH\u001c\"h\r~/,\u0018hkS\u0011\\(\u0015;\rH\u001c\"";
        objectArray[310] = "2\tI\rlUk\u0002R\f`0\u056c2\u0017\u0007a^s\u000f]\u0003 Q\t";
        objectArray[311] = "QF\u001eY#\u001eQSKN0%\rE[^:I?\u0011\u0016\u0005a\u0019hMH_%^\fPV\u0007!%\rGFF&A\u0010Y\u001eB]";
        objectArray[312] = "jL\u000b\u0011\"H8O\nV /\u0412,A\t:L+]\u001aT6A<,";
        objectArray[313] = "9n{rHW~pj\"N5GO_\u0016n59n{rHW~pj\"N";
        objectArray[314] = "r1>fI\u0004o;a1%[m 11Ii=emj\u0015>rl)kLWm2 2%";
        objectArray[315] = "2~ ~C\u0012-)df<\u00140>?uF\u000e$.<4G\u00031\u000f;\u007fW\r\u0000##y@\u001f\u0015\"$\u0018\u0006P0,.!X\u00136+<\u0018\f\u001fr!2qX\u0012??_";
        objectArray[316] = "r\u001e\u0010fg>:]Vb2X.\bQy<4\u001c^\u0011#cfK\u000bPu4?6U])dXq\u001f\u001cw!e;\u001b]x[a0XR%=)s\u001eVp[";
        objectArray[317] = "UBd kO\u0014M.c\u0016\\GGcwQL._es{DJ\u001axwx\"UBd kO\u0014M.c\u0016";
        objectArray[318] = "\u0014\\[i6s\u0019HU9PE%t0;5vF_^6!x\u0016";
        objectArray[319] = "o\u0012XSk\u000bm\u001fC\u0012)f\u01eeu\u0004\u0005tW,\u0018\u0006\bo\u0016n";
        objectArray[320] = ";\u0016lo\u0010\"o\t{yOOo\tlLu3{\r}x\u0011vf\t~\u001e";
        objectArray[321] = "qp&-UE2r 2X $#d\rVD6#B\u001cu .!y+DD3?!/?";
        objectArray[322] = "d:6|\u0004\u001c3;n|Tg?*jy5]'fa{\b\u0017#'n\u0001\f\nd*>z[\u000b<*n\u0001";
        objectArray[323] = "I~LI~g[fO-\u0423\u000bBbDU&t\u001e)KG";
        objectArray[324] = "&,/~)U oq <4y=kx4XKj(&m\r\u001cjh\u007f>Wp4uh!F\u001c";
        objectArray[325] = "qN{|5\u001e-\rlurn(\u001au\u007fm\u0002\u001aI5#:QMMs.d\u0014p\u0007woknw\r8qpS=\ty~\nT7Fge7\u001e3\u0007h\u001f0\u0014|\u0019s\"z\u0010=\u0016\t/{Q)\u001a`{v\u001c7w";
        objectArray[326] = "d\u000f)\u0001wf5O7\u0007r\u0006\u00139\t+VW^E%\u0016a{>\u0014e\bg~";
        objectArray[327] = "$g\bASIt=^JU4\u01b5\r\n\tYU\"u\r^O^s";
        objectArray[328] = "_F\u0019N\u0000z[]_S\u000b\u0001\u04c4:\u001d_\u0000p\u0000Y_V@ed";
        objectArray[329] = "Q\n~M\u0004%\t\u001fsL\u007f,\u0005\u0018rZ\u0013\u001eR\\)\u0004BIR\u001e#S\u0005t\u0018\u001ab\\\u007f";
        objectArray[330] = "hBBi}\u00124\u0013Za\u001aLg\u0006_kv~:A\u00055\u001a\u00134\u0007V}#Mw\u0001Qo\u001a\u00135FNa'\u0012jJ\u0007c\u001a";
        objectArray[331] = "d\u0004\u0006@dD4LTXe/\u04c8|\u0000\u0001>Q7\u0019C\u00038N:";
        objectArray[332] = "r\b@\u0014(4,\u0018\u0012B%\u000e:d\u0007Do\u007f/\u0007EM/jK";
        objectArray[333] = "]K\u001f{6{V\u0002\nxOrUF\u000f\u007f#@\u0001\u0007S$v\u0017W\u0003\u0002`tfU\u0007\u0006dO";
        objectArray[334] = "_xh\t\u0004?\u000f\">\u0002\u0002B\u0447\u0012jA\u000e#Yjm\u0016\u0018(\b";
        objectArray[335] = "-\u00178%\u00161?\u000f;A\u03a8]z\u000bh/\b`0\u000f) ";
        objectArray[336] = "E\"2\u000f?<\u0015j`\u0017>W\u03a5Z7A+6C\"0\u0016==\u0012";
        objectArray[337] = "n\u0001pT\u0016 &B6PCF2\u00171KM*\u0000Aq\u0011\u0012yW\u00140GE!*J=\u001b\u0015Fm\u0000|EP{'\u0004=J*\u007f+\u0005s@V &\u0005v\u0016*\u007f,G2\u0017L7o\u00016B*";
        objectArray[338] = "zCk\u0005 \ryNk\u0005<t\"EW\u001b;\u0012,eg\u000b=\u0012/Wp\u0011\u0013\u001f?_m\u0006ZN9\u000fd\u001ag\u0004=Nk`";
        objectArray[339] = "'@\u00176B6e\u001b\u0017v)\u039d\u001cF\u00111\u0015>\u007f\u0004J1U";
        objectArray[340] = "RI\u001aEB]\\UQ_%I^J\u0005Xr\u001e\u0004\u001aZ4HIDV\u0006NFU\u000fL";
        objectArray[341] = "%*>\u001fm\t72={\u016der6n\u0015sX82/\u001a";
        objectArray[342] = "NC's^\bQ\u001d.*7\u0019[\u000b\u001a'K\u001b]\u0003_<\u0007\u0019\u0001\u001a6#Y\u0010Xs";
        objectArray[343] = "}}\nFI` `L\\H\u0018\u0118\u0001HE\u0000gvy\u0015XF}w";
        objectArray[344] = "8hq\u0006\u0011\u001dl9%\u0001\u0002'mo6?\u0002K\u0002g%\u0004\u0017\\fz;\\\u0013'";
        objectArray[345] = "\u0003W~vk S\u001f,njK\u044b/xdn0_I9{q(F/xvh&YC&k\u007f9H/xvh&YC&k\u007f9H/";
        objectArray[346] = "~i5.&_*v\"8y2$`\u000e9\fH\"f/3C\b?*'%~B;k(_";
        objectArray[347] = "H\u007fJL\u0011[Bp\t\\\u0006#\u0016p\rN\u000fO$$I\u0011W#H|\u0012M\u0012R\u0013!\u001e@\u0005#";
        objectArray[348] = "0\u0012\u0004Z\u0019\u0003'\u001a\u0017\u0010e\u000f0\t\u0007L\t=`JX\u0014eVlOV\u0017U\r<\u001f\u0019OeP'D\tQX\u001a#\u0005\u0006+";
        objectArray[349] = "yPx\u0012(x\u007f\u0014s\u001cl\u001d\u04f5o,@i`{\u0012i\u000b\"$'o,@(%<\u000bu\b;p!o,@(%<\u000bu\b;p!o,@(%<\u000bu\b;p!o,A0}3\u001djK?'0o'\u0001my/\u0006s\f gB";
        objectArray[350] = "NU\u0018\u0006&oJ\t\r\u0002\u001a=\u0010X\u0013\u0016MjN\nMz /\u0001J\u0014\u0006%#\u0015YK";
        objectArray[351] = "\u0013\u001dhU\"\u0005\u0001\u0005k1\u01b1iD\u00018_<T\u000e\u0005yP";
        objectArray[352] = "X>v'\fT\u0010}0#Y2\u0004(78W^6~wb\b\u0002a+64_U\u001cu;h\u000f2[?z6J\u000f\u0011;;90\u000b\u001d:u3LT\u0010:pe0_\u000f>:?JQ\u0013u X\tI\\:w>A\n\u001a>\"X";
        objectArray[353] = "/7l:r@{({,--{(l\u001a~R\u0014>y0fIw|pps-";
        objectArray[354] = "\u001f\u001fc7gJ\u0019[h9#/\u04fc 7jrM^E1.yC\u001a";
        objectArray[355] = "\u000f;m\u007fW{\bpay\u0017\u0011B\u0000y-\u001c`Wc;$\\u";
        objectArray[356] = "E`LODV\u000f`R\u0011Mf\u0182P\u0013\u0011L\u0014\u0006!N^\u001e\u001a\u000eP\u0013Z\u0012\b\u0005mY^S\u0007\u007f";
        objectArray[357] = "{\u00020\"sy|I<$3\u001379$p8b#Zfyxw";
        objectArray[358] = "_;}z4b\u0001`#:|\u0007\u041dX$:}{V1~y/\u007f\u0017";
        objectArray[359] = "$9\u0010[5Ia'\u0000H>,r6\u000et2Eq6\u001e0lN\u007f0\u0012U)Po#\u00190";
        objectArray[360] = "m\u001e\u0018M\u0014.2\u0013\u0018HBR*\u000b\u0003\u000e\u0012)TY\b\u0011G52\r\u000eH\u0002+T";
        objectArray[361] = "5fKt&2'~H\u0010%^bz\u001b~8c(~ZqB";
        objectArray[362] = "j\u0003\f,8)x\u001b\u000fH\u052eEi\u0018\u0001';87\u0015]w";
        objectArray[363] = "\rrRNay\t.GJ]+S\u007fY^\n|\r,\f2g*IjY\u000e/$\fsZ";
        objectArray[364] = "KS=\u007f\u00011@\\<zVH\u001f[\"N\b4\u0019J?s\t\u0016\u001d]\"s\u0015HIZ>u\u001d.\u001fF8(\u0015H";
        objectArray[365] = "y\u0017O\"G&*TU}\u000eE.\u0014WzS>C\u0002\u0013~O~2\u0000\u0017zKEy\u0017\u001b}Mx3\u0013Zr7";
        objectArray[366] = ";\u0014,\f8\thB8\f7ydI9]n\u0015V\u001bt\u00031y;^tSsDqZ5\\\t";
        objectArray[367] = "D?b^Z\\V'a:\u017b0W2aENBC!=J>\u0000XfgWWTU+y:";
        objectArray[368] = "W\u0015\u000fU\u001eJSP\u0016[O&\u041dlHBPH^\u0000L\u0007IF\u000f";
        objectArray[369] = "\fla\u001cST\th!\u000b\u00139\u0442\rbD\u0018X\tue\u0013\u000eSX";
        objectArray[370] = "\u0005l}B\r\b\u0005y(U\u001e3Yo8E\u0014_k>~\u0018H\u0002<8|X\u0017\tM3%\u001dN\u000e<";
        objectArray[371] = "\u0015\u000bP\u0019_[\u0002\u0003CS#W\u0015\u0010S\u000fOeA\\\fY\u00132\u0015\u0002H\u0019DH\u001b\u001e\u0003\u0003#";
        objectArray[372] = "\u0017@W\u0004l\u000e]ZR\u0016\u0000\u001cAZk\u0007m\u001dMV3\u0019jKW^XL|\t@&";
        objectArray[373] = "A\u0004\u0007|bVV\f\u00146\u001eZA\u001f\u0004jrh\u0011SY1\u001eQQ\u000f\u000bjc\u000f\\S[\r";
        objectArray[374] = "\u0005f_\b\u0012\u001ePp\u001d\u001fj\u000b\bh\u001a\u001e-\u001bai\b\u0012\u0012\u000e\u0005t\u0016J\u0016u\u0005f_\b\u0012\u001ePp\u001d\u001fj";
        objectArray[375] = "}FZx\u0011t$\u001d\u001b?N\u000b\u04c1x\u0019~\u000f3 \u0007@%Nt\u007f";
        objectArray[376] = "&zPe!bf.Mbb\fQ\u0017\u0004u3q`yD!.v#";
        objectArray[377] = "-z\n\nv1(v\u001e\u0019)Mrk\u0006\u0015r!@?EO*MslB\u000em&&z\u0000\u0019\u0015(xg\u0002\u000eq5f?\u0006u";
        objectArray[378] = "7`quRK2}\"j\u001c0i}3n\u0004\\[)p1S\f\f}!u\u0012Wvs=>\b0";
        objectArray[379] = "\u001d|\u0015S,F\u0010h\u001b\u0003JN\u001f|\u0013j.BNb\u0006\u0001{T\fu~";
        objectArray[380] = "\u0014N,\u0019K\u0003D\u0014z\u0012M~\u03eb$-^\u000f\u0000GAn\\\t\u001fJ";
        objectArray[381] = "G\u0010^\u0011/\u0018[\u0001\u0019RP\u0010Z\u0000\u0006\n<\"\bFWThuFB\u001fT6\u0004F\u001a\u0001\tP";
        objectArray[382] = ".\u001c[(\u000e\f<\u0004XL\u04db`?\u0001S!\f\u0004z\u001cW\"";
        objectArray[383] = "\u001f_mqgM\u001b\u0018<p\"'j*C\u0006\r~x\"ZK`\u001bNY;!d\\\u001fX~";
        objectArray[384] = "\u001f\rz]IpK\\.ZZJj=\fsqJ\u001f\rz]IpK\\.ZZ";
        objectArray[385] = "-*:3\u001b`)*vj\u0015\u000fq={l\u0017cCl:3K5\u0014k\u007flKml?wc\u00020\u0014";
        objectArray[386] = "|\u000b7F\"W\"\u0006k\u0016EO\u007f\n;N)}/Ha\u0019EO}\u0017#R!RcO')";
        objectArray[387] = "W\u0015ohU,\u000fE=d^\u0012\u0005D3}\\ER\u0018c \u000f\u0012W\u0014d(\f\"\fD4gT";
        objectArray[388] = "d*>(\u0007\u0018%5!0\u001e~;*#3\u0005\u0012\t}nnS~;(>+\u0019\u001a&6f/b";
        objectArray[389] = "]@c\u0002\u0016\u0004\u0001\u000bl\u0010*\u0014VF\n\u0015\u0013\u0016C\u0001{\u0017\u0017\u0012G:eCG\u0003\u0000KgGC\u0007;";
        objectArray[390] = "PP\u000e\u0001k\u0010\bKK\u0003fv\u0012\\J\"<\b\u0004o[\f'\u0011\u00131\u000f\u000b;\u0017\u001bWY\u0017=J\u00131\u0006\u0016d\u0012\u0004XR\u001b)\fi";
        objectArray[391] = "?\u0013\u0004#\tA?\u0011O%\u0010+|W\u000fz\u0018QfC\u001fyYDkV,s\u000fWgC\u0010F\u0014@e*\u000fs\u000eZbIMzNO\u0006";
        objectArray[392] = "G\u0004\u0010\u001c<]W\u0011E\u001a\u0001\u0391;\u0004\u0007L:\u0018C\u0014\u0012\u0019<";
        objectArray[393] = "]i(\u0007\u0016G\u0003yzQ\u001b}\t|iWN\u0006dj-SRF\u0015h)WV}^\u007f%PP@\u0014{d_*";
        objectArray[394] = "\"X(\u0007&+ S/Z\u001e\u02c6KDyTa>9Pj\bnN{K-Rs'/F`L\u001e";
        objectArray[395] = "):.o\\4}kzhO\u000e|=iCXc~6\u0015iMok+qtS7oP";
        objectArray[396] = "2lHg@r&\u007f\u0014h0{!{puL}6atqT}!\u0007E!]xwvG%Y|L7['Tm%cVjJ\u0000";
        objectArray[397] = "+\u0018M,;V&\fC|]U9\u0000Oq&8/DKmfI-@Oi]\u0002:LHo`H>\rG\u0015";
        objectArray[398] = "\u0018o\u0003Q\u001b9\u001dkCF[T\u0237\u000e\u0003Y\u001a=\u0019c\u0006]Z*Y";
        objectArray[399] = "+'/3r6/{:7Ndu*$#\u00193+x{O>f,;?\"\"wkx";
        objectArray[400] = "[P;^S\u0010\u000b\nmUUm\u0209::\u0019\u0017\u0013\b_y\u001b\u0011\f\u0005";
        objectArray[401] = "[j`\u001cUG^6j\u001dH!\u01c0\u000b<[\u0000H\u0003jmXJSZ";
        objectArray[402] = "\u001ev79;`@feo6ZW\u001api|+Cy2`<>'";
        objectArray[403] = "#\u0014\u0015Z\u0017\f}OK\u001a_iywL\u001a^\u0015*\u001e\u0016Y\f\u0011k";
        objectArray[404] = "V\u001d~AP!D\u0005}%\u0211M\u0001\u0001.KNpK\u0005oD";
        objectArray[405] = "_-)$+8\u000fw\u007f/-E\u02dfG+l!$Y?,;7/\b";
        objectArray[406] = "E$IUn\u001fR,Z\u001f\u0012\u0013E?JC~!\u0015s\u0013\u0018\u0012\nS*GBvON.D$n\rA.L@+\u0010E-*Xi\u001fE%N\u001dt\u001bFC\u001aU-\u0012E*NX`\f(";
        objectArray[407] = ".\u001dxuB^~U*mC5\u0266e~4\u0018K}\u0000=6\u001eTp";
        objectArray[408] = "\u0007\t\"W\u0018iC\by\u000e\u0000\n\u01ffm#UCl]\u000egT\u00185E";
        objectArray[409] = "-|D2\u001c1}4\u0016*\u001dZ\u0225\u0004C4@3ue\u00127\n(,\u0004C4@3ue\u00127\n(,\u0004";
        objectArray[410] = "aj\u0013r1\u007fa\u007fFe\"D6eGq#\u0013a4\u001a,O}6dPy?&geOz";
        objectArray[411] = "\u0012a^ejR\u0000y]\u0001\u0209>\u0004nDpj]Fg\u0004e";
        objectArray[412] = "8vG\n\r[kz\r\bNj\u01f7\u0014\r\u001d\u0005\u0015ah\b\u0011\u0011\u0006>\u0014\r\u001d\u0005\u0015ah\b\u0011\u0011\u0006>\u0014";
        objectArray[413] = "%&glE1m(\"uF\rz$`tFaHr&%\u001b\r/8#pLd{5nn!";
        objectArray[414] = "C(a9cl\u001cse.d\u0015\u0243N9&b|\u0000rb}z{\u001c";
        objectArray[415] = "EYI\u000er'GRNSJ\u0163,QH\u00033.HUO\u0006pB\u001cJL['+HG\u0001EJ";
        objectArray[416] = "\u0017WS;e\u0014N\f\u0012|:k\u011ai\u0013y0\u0005TTY}q\n.";
        objectArray[417] = "9Tb\u00149H9Dp\u001e\"\"\u0406+6Z3\u0013gA6J!\u0019|";
        objectArray[418] = "\\'yCxX\u0000+\u007f\u0015&6\u0000/a\u0012'Z2\u007f\"K}6_8,\u001c:\u000b\u0015<m\u0013@";
        objectArray[419] = "DA\u0003EpZ\u0006\u0018\u0004^rf\u001aIATw\n(\u0014\u0001\r!fE^\fZj[\u000fZMU\u0010";
        objectArray[420] = "7pb@\u0014\u0005 xq\nh\u0002;ze]?Wk+=1Q\u0016g(j^U\u0016+qd";
        objectArray[421] = "vj\":7\u0005ab1pK\tvq!,'; 3}vwl`d::/\u000f\"mz/K";
        objectArray[422] = "\u0016\\c\u001f2SCJ!\bJS\u0015P'\r+^\t6`\\7UK\f;Zu\u0004\u00146a\u001e{V\b\u000b+\u001a:Yr";
        objectArray[423] = "\u001f\u0013\u001fI\u0000nOIIB\u0006\u0013By\u001e\u000eDmL\u001c]\fBrA";
        objectArray[424] = "ix`uR\u00112y+h\f./s\u0000eJO5{[}Z\u0016(l0(LT?\u0014";
        objectArray[425] = "G#\u00053<~D\u007f\u001fn;O\u008d\u001cCgs.AdD0e%\u0010";
        objectArray[426] = "E~\u001f{\u001d`\u0015$Ip\u001b\u001d\u0459\u0014\u001d3\u0017|Cl\u001ad\u0001w\u0012";
        objectArray[427] = "\u0013\u0001BA\u000ehW\u0012G\u0001\u000bQ\u00fd~\u001b\u0002\fmHG_\u0011\t-M";
        objectArray[428] = "_\u0001%I];Y\u0005!\u0010\u0016I\u0478=%LY1\u0001\\x\u001a_;\u0001=";
        objectArray[429] = "VR>{U@P\u0011`%@!\tCz}HM;\u0012=!\u0010\u0018lJl%TY\u0007\u001fzgC!VQapLM\bLvo]!";
        objectArray[430] = "s}(3\u0002\u0003/q.e\\m/u0b]\u0001\u001d\"u2\u0000VJ\"63T\u0017wh2r[m";
        objectArray[431] = "\"#x!a\u000b 4e-8s\u04feQf$i\bc:32+\u001f\u001b5hv*\u000bp`~4=s";
        objectArray[432] = "l)e\\5Gvv$[L\u039f\f(}O&Bp2\"\u000e!";
        objectArray[433] = "a\u0002e8\u001f*5\u0001#jU\u0016=P%;\u0002z\u000f\u0007ha^\u0016bGh5\u001f+(C):e";
        objectArray[434] = "V\u0013\f\u0011\f\u007f\r]S\u0012U\u001d\u0002Z\u0016\u0004TfoLR\u0000H&\u001eNV\u0004L\u001dUYZ\u0003J \u001f]\u001b\f0";
        objectArray[435] = "L\u0019&=\u000e\u0010E\u001alk\u001d*9,KJ)guRfl\u0011J\u000f\u0019{n\u000fV";
        objectArray[436] = ")lp\u0015?\u0013;tsq\u0517\u007f~p \u001f!B4ta\u0010";
        objectArray[437] = "\u000b3\tQ&<Y~GS/\u0007\u0251\u000fAP67Pk\u0011VzmY\u000fH\u001ctc_f\u001c\u00119}2";
        objectArray[438] = "'\u00016\u0015Sc0Pf\f/x7\u001cV\n@b\"\u001b2\u0017^:&`9VB{a\u0011;RF\u007fZP'PKn3\u0004*\u001dU\u0003";
        objectArray[439] = "WLc0\r\u0001\u0012\fs<K\u007f\u0004\u001ae5\u001f\u0016\b#k5\u000f\u0012nGx`\u001c\u0005S\r|!\u0013\u007f";
        objectArray[440] = "!hS3\bw%o]bY\u0007\u03deR\b<Q\u007f`6\u0015\"\t{\u001bhWmP?klPc\u0001n\u001b";
        objectArray[441] = "S\u0002 5@QV\u0006`\"\u0000<\u03c7c $\t\u0006\u0013\u0005s9FV\u0013c*-DX\u0004\n~ \tFi";
        objectArray[442] = "O2K|eF\u001a$\tk\u001dVV2\b{gLM7sbrLS#\u0017\u007fl\u0014WX\u0017m%VS3B{gA+";
        objectArray[443] = "M\u0016\u0006y\u0013\u001b\u001c\u0012Y*\u0013i\u0511+^.\u0019\u0003\u001fY\u000f*FP\u001f";
        objectArray[444] = "@X~\u0015%2\u001eU\"EB*CYr\u001d.\u0018\u0014\u001e)C}OR^{\u0017$+\u0017C\u007f\u0014B";
        objectArray[445] = "5mFK\u0019\u0017s)[J\u001eeEJ}}>&\f/ZS\n\t~i\u001eN\u000b\u000e";
        objectArray[446] = "_w9\u0004XD_bl\u0013K\u007f\bxm\u0007J(_(8X&F\byz\u000fV\u001dYxe\f";
        objectArray[447] = "\\\u0005R\u000e\r\u0005K\rADq\t\\\u001eQ\u0018\u001d;\u000bY\nEHlM\u0019X\u0012\u0017\b\b\u0004\\\u0011q";
        objectArray[448] = "-Xn\u0002\u0010[q\u001by\u000bW+|\u0018a\bKP\u0011\u000e%\fW\u0010`\f!\bS++\u001b-\u000fU\u0016a\u001fl\u0000/";
        objectArray[449] = "T\\#`\u0013YP\u0019:nB5\u0519%d?STR]chE_\u0003";
        objectArray[450] = "\u00174\u001dI\u0016<C+\n_IQC+\u001d`\u0012-G&aC\u001a*]\"\u0002\u0001\u0013jHF";
        objectArray[451] = "t\u0007U*}],FV $!\u0535w\u0005`u\u001b,\u000b]!v\u0011u";
        objectArray[452] = "*hp5\b\u0010z$p(\u000ea~;l\u000f\u000e\bm\u001dw!\u0016\u0006w;v8n[mnv>\u000f].0(+n";
        objectArray[453] = ">\"N\u000f`g{b^\u0003&\u0019yzK\u0013r^i\u0013\u0015\u0014.w}._\u0010ox\u0007*\u001e\u000f~fyo^\u001fr \u0007";
        objectArray[454] = "\u0004'u1\u001dc\u0000p\"l\u0011\u0011[qc<J}i #m\u0015\u0011\u0004 \"$OpYv$.O\u0011";
        objectArray[455] = "cl*cQmtd9)-jof-~z??2r\u0012\u0014kcq1nN4ko8";
        objectArray[456] = "\u0011;C[X4G9J\u0007\u0017\tOR\t\u001f\u0016gPoC\u001bWh*";
        objectArray[457] = "y;/b~#::*?4\u001b\u04aa\u0005$6ec>a9(=gE";
        objectArray[458] = "\tF+noS]Y<x0>]Y+O\nBI]:yn\u0007TY9\u001f";
        objectArray[459] = "Z>8\u0001D-R:4X}xS&>^\u0011J\u0000fg\u0005C\u001d\\5e]\u0007\"_k.]}";
        objectArray[460] = "\u000bv%v\u0015\u0007\u000b+g,\u0013k\u01d9\u0013%jX\u0005K.on\u0019\n";
        objectArray[461] = ")\rx+ \u000bwSqx!h~Pq%&?)\b-}sh)\rx+ \u000bwSqx!";
        objectArray[462] = "4\u0014m\u000fvB?]x\f\u000fK<\u0019}\u000bcyhX!P5.>\\p\u00144_<Xt\u0010\u000f";
        objectArray[463] = "CB\u0001S\fX\u0017\u0011\u0012O\u0017f\u02f4z\u0004N\u0012\t\u001f\u0007ZCNYx";
        objectArray[464] = "<&\u000f.YEo&W$R+}sN\u0018DU\u0006$\n+G\u0011w/Sn\u001e\u0016\u0006.CiGFozN$Y+";
        objectArray[465] = "\u0001v\u00132;d_{Ob\\t\u0016v\u00169'\u0019\u00002\u0012%gh\u00026\u0016!\\#\u0015:\u0011'ai\u0011{\u001e]";
        objectArray[466] = "4ETJ-l5^MGb\u0006e_CFj\u0006kTK[ibvJ\u0013_\u0012caZRXv~\u007f\u0002V#wioCQGjw7G*F}gv@N[c?r;";
        objectArray[467] = "B\u001c1D\\\u001fU\u0014\"\u000e \u0013B\u00072RL!\u0016Km\u0004\u0011vB\u0015)DG\fL\tb^ F^D6XI\u0012S\t(5";
        objectArray[468] = "s\u001da)ldwAt-P=!\u0001n2<\u000fu@3lPg,\u0012rilcp\u0007vU";
        objectArray[469] = "BnZ74*V}\u00068D7Qyb%8%Fcf! %QW8r>iR\u007f\u00058:(]\u0005";
        objectArray[470] = ",PJgl\u000byDGd1b\u0239?\u001ch\"\u0003)G\u001b?4\bx";
        objectArray[471] = "\u0012JdT]dBXw\u000b\u001fUEOp\r@.(Y4\t\\nY[0\rXU\u0012L<\n^hXH}\u0005$";
        objectArray[472] = "$(R[\u0003\"%#\u000fZUO\u01e3AU\u001cY!e|\u001f\u0018\u0018.";
        objectArray[473] = "rdm!1\u001e&59&\"$'c*\b+Y%\u000e3-.\\3j.3vXH";
        objectArray[474] = "\u0005\u0003\b9\u001ckGM\u001bf\u001b\u0011\u0537}]$\brD\u0007\u001fj\u001b-C";
        objectArray[475] = "\u007fy. J\u001e<m'2Ic8n1,\u0019$(\u0007.8\u000f\u0012\"dl1O\u0007F>+*\u0005];}?#\u0017^F";
        objectArray[476] = "z.32\u0006Hz;f%\u0015s-!g1\u0014$zq3nxJ- p9\b\u0011|!o:";
        objectArray[477] = "`\u00104:DBk\u001cw<^>!\u0006w8TD;\u0012g;\u0015Q6\u0007C\"PF;\u001ag#9L6\u0014<4\u0003Q<KkX";
        objectArray[478] = "#{\u0002]h+`z\u0007\u0000\"\u0013\u041cE\t\tskd!\u0014\u0017+o\u001f";
        objectArray[479] = "wsu ;?c`)/K\"ddM270s~I6/0dY\u0017:$,qcs':tu\u0018";
        objectArray[480] = "[\u0000\n&0v_\u0000F\u007f>\u0019\u0007\u0017Ky<u5F\n&a(b\u001e]! a\tKKc7\u0019R\u000b\b}6p\u0006\u0006Ec[";
        objectArray[481] = "S\u0007L\u0016^SX^\tOY\"\fRM\u0012\u0003N>\u0003\bMY\u0019iP\b\u001f\u001c\u0019\u0018R\f\u001b\u0018\"";
        objectArray[482] = "O0$E(/Kl1A\u0014}\u0011=/UC*Nas9-}I75\u0002-h\u001c &";
        objectArray[483] = "\u0001k;\u0010\u00021T}y\u0007z7\u001c|j\u000f\u0001Z\n8n\u0013A+\b<j\u0017z`\u001f0m\u0011G*\u001bqbk";
        objectArray[484] = "`}fp\u000ej`\u007f-v\u0017\u0000#9m)\u001fz9-}*^{48N \b|8-r\u0015\u0013k:Dm \tq='/)IdYtgv\u0016m0 j;\b\u0000";
        objectArray[485] = "L:\u00058AyTxS:*e]\u0019[+E`K)<~P5H?\u00014TtGE";
        objectArray[486] = "y\rU,W\fi\u0018\u0000*j\u04eb\u0005H\u000fg\u000bK}OXq\u0000\u001a";
        objectArray[487] = "I\u00104d0A\b\u000f+|)'\u0016\u0010)\u007f2K$Gd!k'I\u0016n.4D\u0013\u001f<#$'";
        objectArray[488] = "^\"\u001eo*\u0014\u0007)\u0005n&q\u0415\u0019A#y\u0013\t&\u0019qjK^\u0019";
        objectArray[489] = "\b-Wb@\u001f_,\u000fb\u0010dK!\u0001\u007f\rd\u000b:_q\u000bYA>\u001e~q]\\y\u0013.\n\n]!\u0013~q";
        objectArray[490] = "W\u00175_\"=\u000b\u0007tR8Z\u0000\u001chD.\rPA>\u001bsZW\u0016jR$?U\r<Z$";
        objectArray[491] = "\u001eF]r% \u0018@Cy']H\u0013S\u001c*9Z\u0013/-z0_E^/~4[~";
        objectArray[492] = "\u0018\u007f\u000fX\u001b\u0017\flSWk\u000e\u000fr\u0006J\u000feVeRC\u0006\f\u0002h\u001f]k";
        objectArray[493] = "S\u0005_#\u0019\u000eG\u0016\u0003,i\u0013@\u0012g1\u0015\u0001W\bc5\r\u0001@ ='\u0000\u0007\\\n^e\tGIn";
        objectArray[494] = "p\rR\u0000CnoZ\u0016\u0018<hrMM\u000bFrf]NJG\u007fsnD\u001c@sfRq\u0007Wq\u000fMD\u001dMvl\u000fM]X\u0012?G\u0012\u0002Q{kJ_\u001c<";
        objectArray[495] = "0nT;;''fGqG+0uW-+\u0019f7\u000bwxN&`L;#-di\f.G~,6S'.*!{MJ";
        objectArray[496] = "\u0015$$hZu\u0011x1lf'K)/x1p\u0015zr\u0014_v\u0016'1(\u000buPu{";
        objectArray[497] = "Zy<S*\u000eHa?7\u0414bIt?H>\u0010]gcGNRF 9Z'\u0006Km'7";
        objectArray[498] = "\u0003U\u007f\u0014]\u000f\u0011M|pPcP\u0002.M\u0007\u001aWB.\f9]_\u0003#N@Z\u001f\u0003bp";
        objectArray[499] = "K~tpB\u0015\nq>3?\u0014Wbd.R&Y{s'?\u0004Kvc,[AVr`J";
        objectArray[500] = "  \u001dYJ\fc!\u0018\u0004\u00004\u0402\u001e\u0016\rQLgz\u000b\u0013\tH\u001c";
        objectArray[501] = "<V1,M\u007f<Wv:V\u001aiF5\u001fyPO+,*Wb}O14\u000ff\u0006\u0010p<[kzVt'\u000e'\u0006";
        objectArray[502] = "f\u0002]\u0005?Cf\u0017\b\u0012,x:\u0001\u0018\u0002&\u0014\bP]]qB_V\u0018Z'\u0002>P[\u0004y\u0017_\t\u000b\u00039\u0003;\u0014\u0015[=xe\u0010\\\u0004;\u0019cS\u0002Z.x";
        objectArray[503] = ",(@Mp\"((\f\u0014~Mp?\u0001\u0012|!BoGM+r\u00153\u0014\u000e*1|(CLrM%#B\u0016v$q.\u000f\b\u001b";
        objectArray[504] = "dnX1L\u001b8?@9+Ek*E3Gw6j\u001be+Ei7]/OXwoYTE]j9B)\u001bP6i%";
        objectArray[505] = "C-E+ODT%Va3HC6F=_z\u0012{\u0018k\u000f-@7J5TP\u001e:\u0016e3";
        objectArray[506] = "\u001d\u0018gga\u0011\u001b\u001eylcl\u03ff /-6\u0002^\u001de)w\r$";
        objectArray[507] = "h.!O[.e:/\u001f=\u0007EK!\u0013Vye%,\u0007X)";
        objectArray[508] = "\u001f\u0013+A|0\u001bF,\u0019*Z\u04e6yl\u001aokK\u0013hOh3\u001d";
        objectArray[509] = "\u001a\u0003nBAL\u0013\tr\u0004StMXg^P#\u001e\u00026\u0006\u0003tXPqKX\u0017\u001aY1^";
        objectArray[510] = "k\u001a%\u001f?j?\u00052\t`\u0007?\u0005%?Z{+\u00014\b>>6\u00057n";
        objectArray[511] = "{&b\u0005Q\u000el.qO-\tw,e\u0018zY.x;tH\bw9z\u0010U\u0016/=";
        objectArray[512] = "wbv\u000f}\u007fh<\u007fV\u0014nx)nw}j\u007f3~2f&}og[yxt6\u000e";
        objectArray[513] = "w\u00070S*\"mXqTS\u0153\u0017\u0007 Eb\"~\u001cw\u0007:^-\u001cxW)cg\u00189XS";
        objectArray[514] = "t&\nW\u007fA*6X\u0001r{6,[\u0007 \u001a+%6T9J#0\u000b\u001e=\u000b,J";
        objectArray[515] = "i\u00158\byYl\u000b:N`<1\u00128i`X-\u0019DRf](\u000f Ox\u0005,t";
        objectArray[516] = "`\u0015Hg0\u0004r\rK\u0003\u03c9hc\u000eEl3\u0015=\u0003\u0019<";
        objectArray[517] = " \u0004bDC\u0010\"\ty\u0005\u0001}\u01f0c>\u0012\b\u0000}\u001d?\rA\u001b{c=\u000f\b\u0013c^w\u000bI\u001c\u0019";
        objectArray[518] = "IQMKhrM\rXOT+\u001bMBP8\u0019O\f\u001c\u000fT \u000b]MP)~\u0006\u0001\u001d7";
        objectArray[519] = "#!BxT+zm\u00028\u0003\u0016pq\u0007G_kdq*\u0002]y~d\u0000f@g&`{";
        objectArray[520] = "\b,\u000ekZe\u0003(\u0004i\u0015\u0018n\u0006=L+UhFZ`\ty\u000f;Qd\u0003{@";
        objectArray[521] = "{1NWMH+k\u0018\\K5\u0496[LD\fL8&\u001c\u001eZG>";
        objectArray[522] = "\u0006\u001cBXpuXBK\u000bq\u0016QAKVvA\u0006\u0019\u0017\u000e \u0016\u0006\u001cBXpuXBK\u000bq";
        objectArray[523] = "G\u001dicZk\u0000\bu8D\u000f\u0013\u000bo\u0006Oh\u0004\u000bi\"D\u000f\u0018\f+%MdM\u001ai25k\u0016^h&^>\u0000\u001c\u007f^QeD\u001dk5\u0004s\u0006\n\u0013";
        objectArray[524] = "UK>\u001c\u0001W\u0002Jf\u001cQ,\bKi\u001d0\u0016\u0016\u0017i\u001b\r\\\u0012Vfa\tAU[6\u001a^@\r[fa";
        objectArray[525] = "Roo\u0012S\u0010\u0001c%\u0010\u0010!\u0161\r%\u001b[J\u0010<v\u0017\u0011HS";
        objectArray[526] = "\u001c\u00119n`*\u000b\u0019*$\u001c&\u001c\n:xp\u0014KMa&,C\r\r3rz'H\u00107q\u001c";
        objectArray[527] = "&\u0005ec`wv_3hf\n\u0432og+jk \u0017`||`q";
        objectArray[528] = "1<\u0001yxA#$\u0002\u001d\u051b-'3\u001blxNe:[y";
        objectArray[529] = ",:F\b\u0012z|d\u001fH\u0018\u0007_\u001ac~;\u0007,:F\b\u0012z|d\u001fH\u0018";
        objectArray[530] = "\u000b]Due\u000e\u000fZA6\t\u0001\b\u0000\u0013amjQ\u0017Ghd\u0003\u0005\u001a\nv\t";
        objectArray[531] = "~n\u0014U>3if\u0007\u001fB?~u\u0017C.\r)5G\u001erZ)sFJ8gcw\u0007EB";
        objectArray[532] = ">^7'a\u0015x\u00031o\u001f\u001c.\u0002?\u0016f\f\"\u001f2tu\u0018!\u0016[y&\u001a?]*{\"\u001e;f";
        objectArray[533] = "+t\u0001x\u0011Si/\u00018zY\u0010yK{\u001e]y-F6\u00000";
        objectArray[534] = "Rhgn\r\t\u0018hy0\u00049\u0383X80\u0005K\u0011)e\u007fWE\u0019";
        objectArray[535] = "\u0014\u001f\u0003\u000f\u000f\u0007\u0014\u001dX\u000f\u000bwHr_\u001bT\u000e\u0013\u0002_\u0019\u000f\u000e\u0017";
        objectArray[536] = "1e\u0015%:x:<P|=\tn0\u0014!ge\\aRz18\u000bgQ#c7`-\u0018}0d\u000b";
        objectArray[537] = "\tTb .y\u001bLaD\u0116\u0015^H2*0(\u0014Ls%";
        objectArray[538] = "_\u0001#dwtM\u0019 \u0000\u00d7\u0018\u000b\\\"ong\u000e\u0002(yv\u0018";
        objectArray[539] = "U4\u001bjD9\rdIfO\u0007\u0007eG\u007fMPP9\u0017\"\u0011\u0007U5\u0010*\u001d7\u000ee@eE";
        objectArray[540] = "s7\u0002D%i ;HFfX\u0241UK\u001e-9v-LI;2'";
        objectArray[541] = "\u0011#JV;-R\"O\u000bq\u0015\u03fd\u001dA\u0002 mVy\\\u001cxi-";
        objectArray[542] = "\u0010'|N3N\u0000uf\u001dSO\u00075b\u0018?}Qr;DSQ\u00032s\u001b0\u0013\nrf\u007fc[U-o\u00167V\u00183\u0002";
        objectArray[543] = "J:/\u0016*p\u001b)oA=\u0010\u001f>j%+\u0010L!|@!j\u00177z\u0014L";
        objectArray[544] = "\r\u0004jXkp\u001a\fy\u0012\u0017|\r\u001fiN{N[]5\u0014)\u0019\u001b\nrXszY\u00032M\u0017)\u0011\\mD~}\u001c\u0011s)";
        objectArray[545] = "\u000f~<-SU\u001df?I\u04209\u001ec4$Q][~0'";
        objectArray[546] = "bK\u0001Ll[<F]\u001c\u000bCaJ\rDgq6\rV\u00192&pM\u0004NmB5P\u0000M\u000b";
        objectArray[547] = "/FE\u001f\u000e^\"RKOhh\u0003xr&\u0003U/\u001aHH\u000eA!J";
        objectArray[548] = "]+u<[uJ#fv'y]0v*KK\nw-t\u0018\u001cL7\u007f Ax\t*{#'";
        objectArray[549] = "Pbav,1P`*p5[\u0013&j/=!\t2z,| \u0004'J/7&\r7K\"67\u0004!T(<6\r[+5a5\u0013fa1 :ik`p46\u0000?m=*[";
        objectArray[550] = "Ii\u001f3sJ\u0003s\u001a!\u001f\u018brk\u0011rdO\u0019>\u00070s7HuJ$e\n\u0002q\u000b+\u001f\r\u0003i\u0004u.N\u0003s\u0012:\u001f";
        objectArray[551] = "H=\u0010\u001aj\u0012H?[\u001csx\u000by\u001bC{\u0002\u0011m\u000b@:\u0017\u001cx-Ej\u0019\ru!O\u0016\u001d\u001ee\u0018Xr\u0000\u0000=\u001c#";
        objectArray[552] = "\u0007zq&'\u007f\u0002&{':\u0019\u0268\u001bhs(fNi|`ti>+g'.tW\u007fjj0\u0019";
        objectArray[553] = "\u001bE\u007f}mQ\fMl7\u0011U\u000f_uhj8\u0019\u001bqt*I\u001b\u001fup\u0011\u0002\f\u0013rv,H\bR}\f";
        objectArray[554] = "\u0003k\u0016:^MGjMcF.\u00e1\u000f\u0014%\u0003U]fA8Y\u0017H";
        objectArray[555] = "WHHR\u0014*Q\u000b\u0016\f\u0001K\bY\fT\t':\bK\bQsmP\u001a\f\u00153\u0006\u0005\fN\u0002KWK\u0017Y\r'\tV\u0000F\u001cK";
        objectArray[556] = "A%R `B\u0010eL&e\":\tc\u000e\u001d\u0018\u000b)E6}IK7C3";
        objectArray[557] = "^2Ys{Y\rdMst)\u0001oL\"-E3?\u000fyw\u0012d9K{.E\u00073U=0Kd";
        objectArray[558] = "2d):n8om)'/Cgk$89\u00144:p`Uxyxs;1{h0\"m";
        objectArray[559] = "\u00143h[\bv\u00170y\u000b@\u0019A/h.\\bU+{\u00061}Dzo\u0013Z(R8xk";
        objectArray[560] = "#}\u007f{\u0006\u007f&!uz\u001b\u0019\u03ff\u001c!$\f'wz$x\u0006&j";
        objectArray[561] = "?n_CCRk?\u000bDPh_I( \u0007\u0002>g\u001a\u001aSSj`\t";
        objectArray[562] = "D\u001fpl\u0010\f\u0018\u0013v:Nb\u0018\u0017h=O\u000e*G%l\u0018bD\u0006kcC\u001e\u001b\u000bkf\u0015bGJ}l\u0019\u0012\u0014\u001cil\u0016b";
        objectArray[563] = "\bf^\u000e}c\f:K\nA:ZzQ\u0015-\b\u000e;\tNA1Jj^\u0015<oG6\u000erq.\bb\\\u001b%#E|1";
        objectArray[564] = "\u0019n\u001f2/h\u00193]h)\u0004\u057d\u000b\u001f1ib_g\u001fl+8Y";
        objectArray[565] = "\bb>\b`x[\u007fqX`\u001eWw0R}re v\u0003\"%2*=\r~s[~0@`\u001e";
        objectArray[566] = "(2\n\u0001\u0004\u0010r;X\f\u0014ss51\n\tH~;\u000eQ\b\u0003ce1";
        objectArray[567] = "W7%\u0003/M\u0007ms\b)0\u04a2]'K%QQ% \u001c3Z\u0000";
        objectArray[568] = "d\n\u0012K\u0000E5\u000eM\u0018\u00007\u04517H\u0010\u0019V`OOG\u000f]1";
        objectArray[569] = "1m@ZD\u0004t8\u001a\u0002\\oed^aT\u000elMOEP\u000b\nrK@L\u000bi0B\u0000Yo";
        objectArray[570] = "ZQsX?>\rP+XoE\tA+AbEZPv\u001c2\u007f\u0004@$J?E";
        objectArray[571] = "H\u0015,,Dp\u0002\u000f)>(\u04cbsO*o\u0012n\u0015\u001c.(H\r";
        objectArray[572] = "cH+\u0016BLb\u0017'_@q<\u001ak\u0007H\u001d\u000eN._\u0016OYM)\u001aF\u0000`\u0013j\u001cA\u0012Y";
        objectArray[573] = "aeWq\"m?h\u000b!Eubd[y)G2&\u0005\"E)j|\n&+ufz\\xE}acJy?s}(P\u001e|lp&Pb#ap#\u0006\u001e~~o~\u0000e#wocA\u001e";
        objectArray[574] = "u\u0019\u0005cc;u\u0018Bux^.\u0002\u0001gb&(\u0000\u0014vu\u0015(\u0000\u001ap\u0018; \u0005\u0005q|&>]\u0001\n}1.\u001c\u0006n`/v\u0018}vc7\"\u0002\u00193~3!d\u0018ey&4\u0000\u0005{!\"O";
        objectArray[575] = "\u000b\u0006|',\u0007X\u001b3w,aT\u0013r}1\rfD4,nP1N\u007f\"2\fX\u001aro,a";
        objectArray[576] = ")x\u0018\u0010u4+s\u001fMM\u01fd@s@\u001b|i%qK\u001c!";
        objectArray[577] = ";Lgj#8b\u0000'*t\u0005h\u001c\"U(x|\u001c\u000e\u0010*jf\t%t7t>\r^";
        objectArray[578] = "9R\u0017kBF<\u000e\u001dj_ \u03eb3J/\u001eNz\u000e\u0000+_A\u0000\t\ndAZ=C\u000e%N ";
        objectArray[579] = "p'Q\u0001>T+vP\u001e=$,$M\u001b5H\u001es\nGb\u001dIsKJ<^t9O\u000b3$y8\u000e\u001f?M-5C\u0001R";
        objectArray[580] = "e~\u001d&eL(!Qvb\"'+\u000520e7B[s`Z;#\u0006%fP;B]s!Ka,\u0010,m\u001bfB";
        objectArray[581] = "X\u0000\u0002.\u007fm\bHP6~\u0006\u001fx\u0007)'y\u0005\u0013Waua\u0004";
        objectArray[582] = "\u000eYB\tu\u0012\u001aJ\u001e\u0006\u0005\u0001\u000byI\u0010n\r\u0014VI\u001ca\rp\bZGk\u001aMB^\u0006d`";
        objectArray[583] = "u\u0003\u0019\fP\b5\u000eLV\u000ek\u0093q\u001c\\V\u0001(\u001dODP\u00135q";
        objectArray[584] = "/a\t~nXi%\u0014\u007fi*W\\2LXc]F9H^*/a\t~nXi%\u0014\u007fi";
        objectArray[585] = "1\u000bI\u001b{\u0019r\tO\u0004v|dX\u000b;x\u0018vXw_{GhKM\u000b*\u0013oXw";
        objectArray[586] = "K%_GD'HyE\u001aC\u0016\u03ef\u001a\u0019\u001d\u0004sM+\u001aA\u001e.J";
        objectArray[587] = "(\u001a@Zr\u001cv\n\u0012\f\u007f&u\u001b\u0012\u001fN\u001ckG\u0012\u0019sVo\u0006\u001dc";
        objectArray[588] = "A\u001d:\u001a\u00135A\bo\r\u0000\u000e\u001d\u001e\u007f\u001d\nb/O:B]5xI\u007fE\u000bt\u0019O<\u001bUaxI\u007fE\u000bt\u0019O<\u001bUaxI\u007fE\u000bt\u0019O<\u001bUax";
        objectArray[589] = "K\u0015\u0005\tj6\u000bA\u0018\u000e)X\u022cxS\bhf\u001b\u0004\f\u0005hcMxQ\u0019gd\u000f\b\tH(#\rxQ\u001aw>K\u0003\f\u0013w#\nxZ\u0005(<\u001d\u0011\u000e\be\"p";
        objectArray[590] = "j&^\u0016cF7c^A\u0000\u0002<`K*1\n6fFM<\u0003%{7\u001aqE?v^N|\b!\u001b";
        objectArray[591] = "E\u0005\"Kc\u000bAY7O_R\u0017\u0019-P3`CXs\u0006_\r\u0000T#MbG\u0004\u0015,7";
        objectArray[592] = "Y\u0018iime\u001bCi)\u0006\u00f2b\u001e41\u007fj\u001fT.4m\u0006";
        objectArray[593] = "Y>I<2!]%\u000f!9Z\u028bB\r86\"\u00199\t#p?\u0012";
        objectArray[594] = "u\u001d4j\u0006L!\u0015;#[45\u0019.<\rQN^2,\u0000^<\u0004ki\u0004[N";
        objectArray[595] = "\u0000\u0002\u00063s\u0013^YXs;v\u05b7a_s:\n\t\b\u00050h\u000eH";
        objectArray[596] = "I\u00039T\u0017w\u001bNwV\u001eL\u0577?qU\u0007|\u0012[!SK&\u001b?x\u0019E(\u001dV,\u0014\b6p";
        objectArray[597] = ";Lh\u0005[Bk\u00121EQ?OnVymn\u0002\u0011nZ\fU\u007fA0\u0003L_";
        objectArray[598] = "U\u0006T\u001a,\u0000\u0017]TZG\u0525n\nRO{\u0000RW\u0017O,";
        objectArray[599] = "\r\u0016E1\b~IQAu[\u0011JCW\bS^KIV)Y\u0011\u000bT\u001a!O,AP[.5!@\u0011O\"\\uM\\QO";
        objectArray[600] = "\u001eye\u0013\r;\u001a%p\u00171i@tn\u0003f>\u001e'7o\ng\u001d\"6\u000fShD`2";
        objectArray[601] = "\b\u001aIMWXXR\u001bUV3\u00d8bLK\u000eHU\u000b\u0019VT\n@";
        objectArray[602] = "m2yol\u001a5sze5f\u00a6B*/<\b.\u007f`+}\u0007T";
        objectArray[603] = "\u0002oB\u001f\u0018{EqSO\u001e\u0019zDncs#Tn\u0015N\u0011dJ\u007fEH";
        objectArray[604] = "Hl\u001em\u0000,\u00186Hf\u0006Q\u02d8\u0006\u001f*D/\u001bc\\(B0\u0016";
        objectArray[605] = "\u0002II||-BT^zwM\u01de4\fb*$XU]a`?\u00014";
        objectArray[606] = "_]t>\u0014/\u0004\fu!\u0017_\u0003^h$\u001f31\n(\u007fD_\\I%*\u0002b\u0016Md%x";
        objectArray[607] = "N\t12'\u001e\\\u00112V\u043br\u0019\u0015a89OS\u0011 7";
        objectArray[608] = "US:\\4*\n\b>K3S\u027c5a\\u(\u000b\\4A/j\u001e";
        objectArray[609] = "x\u000f\u0016A[[{\r\u001dOU'\u01a30\u0004D\\V SFM\u001cCD";
        objectArray[610] = "3\b{z\\?m\u0018),Q\u0005p\u0005(#\u001c\u00050\u001ev-\u001a8z\u001a7\"`";
        objectArray[611] = "\rv\u001f\u0015]}\u000f>\u0002\u0018\u001e\u001f\u03e5\u000fY\u0000\u001es\bm[H\u0003~K";
        objectArray[612] = "#M(-\u000ba'\u0011=)78qQ'6[\n&\u0017ya\f]&\u0016-<\u0007/\"Aza\u000b]";
        objectArray[613] = ":6#P[@4*hJ<_:$8FPmn`b\u001a<F,15GX\u0003156!@A>5>E\u0005\\:6X]GS:><\u0018ZW9X5OGK0\";S\fQW";
        objectArray[614] = "9ft+1ylp6<Ii!e6,2M<p,P-xew4;xn'`Lj3#3vq 7b<\f";
        objectArray[615] = "U(\u007f\u001778E=*\u0011\n\u0153)m%\\k\u007fQjrJ`.";
        objectArray[616] = "|&gf\u0007_?'b;Mg\u01ed\u0018l2\u001c\u001f;|q,D\u001b@";
        objectArray[617] = "\u000fH0\u001dU\u0006\u0018@#W)\n\u000fS3\u000bE8_\u001eb\\)V\u001ePm\u0007U\t\u0013PhQ)URFb]Y\u0006\u0004RbR)";
        objectArray[618] = "-\u0012t\u0012g\u0019+\u000bw\\x\u007fx\u0005z!{\u0004o\fo\u001c\\\u0016r\u0005\u0006WfGq\u0012gQ%\u0019/\u0007\u0006";
        objectArray[619] = "P\"Jrq~\bf\u0000i,\u0003\u041b\u0018Kxhr\u000f{\tq(g";
        objectArray[620] = "P$a#ZJ\f(gu\u0004$\u00048x{\u0006_i.<\u007f\u001a\u001f\u0018,8{\u001e$S;4|\u0018\u0019\u0019?usb";
        objectArray[621] = "tA*<q-2B*.\u0000#jT?!Ws1\u0007ds\u0000(dX#6d5z\u0000'";
        objectArray[622] = "Q\u0007NAT\u000e\u000f\u0017\u001c\u0017Y4\u0002\u0002\u0019\u001b\u0017]\u0012\u0007\txRNY\u0005\bE\u0018J\u0018\nr";
        objectArray[623] = "y6&tyW&rwvx-9nym-A\u0019nyo\u000fD'c\u001e*3\u001c,t#`7]#\u000e";
        objectArray[624] = "\u0006*\u001bU\u0006\u001f\u00142\u00181\u0191sQ6K_\u0018N\u001b2\nP";
        objectArray[625] = "#b5NTt1z6*`\u0018w?4EMgra>SU\u0018~ukN]q*x&P0";
        objectArray[626] = "A$\u0011 b\u0018A1D7q#\u0016+E#ptAz\u0014v\u001c\u001a\u0016*R+lAG+M(";
        objectArray[627] = "\u0004Vq\b\u0001B\u0016Nrl\u01bb.SJ!\u0002\u001f\u0013\u0019N`\r";
        objectArray[628] = "\u000e+F\u00059\u001dR;\u0007\b#zY \u001b\u001e5-\tzIFgz\u000e*\u0019\b?\u001f\f1O\u0000?";
        objectArray[629] = "JZ\u0002bg\u000eN\u0006\u0017f[\\\u0014W\tr\f\u000bJ\u0007P\u001eg@\u001f\u0003\u0000d<V\u0019W";
        objectArray[630] = "==Qn%\u000bnkEn*{b`D?s\u0017P2\tg%{=<W-m\n`s\u0005#e{";
        objectArray[631] = "C[$S|zE\u0000m\u0002m\u0016\u0017_9\u0007nAF\u0003o]\u0002,\u001cNd\u001dn*G\u00075\f";
        objectArray[632] = "t(%b\u0015Ap\u007f4f\u0015>)58a\tW*O1o\u000eF5+,qVBN";
        objectArray[633] = "\u000fuH\u0011\u0010/W<@\u0006F\u001e\u034fNX\u001e[oP-\u001a\u0017\u001bz4";
        objectArray[634] = "h\u0014]I\u00060;\u0018\u0017KE\u0001\u01b0v\u0014[Cz6\u001fAF\u00198#";
        objectArray[635] = "_N\\L1\u0010\u000b\u001f\bK\"*\nI\u001bu\u0000`eA\bN7Q\u0001\\\u0016\u00163*";
        objectArray[636] = "\u001d\u000eKvO\u0015\n\u0006X<3\u0019\u001d\u0015H`_+KW\u0014:\u000e|\u000b\u0000SvW\u001fI\t\u0013c3";
        objectArray[637] = "n`,\u0000:\u0000n=nZ<l\u01ee\u0005,\u001cw\u0002.8f\u00186\rT";
        objectArray[638] = "\u000e\u000eY*ll^T\u000f!j\u0011\u018adXm(o]\u0001\u001bo.pP";
        objectArray[639] = "\u0001%1tz;\u0007!5-1I\u0226\u00197qyp\u0004k1u})O";
        objectArray[640] = "\u0019;G\u0016\u001boG6\u001bF|w\u001a:K\u001e\u0010EM}\u0010@L\u0012\u000b=B\u0014\u001avN F\u0017|";
        objectArray[641] = "f{irX%1z1r\b^5\u007f;l\u00167%z+\u000fS$nx*2\u0019 /wP6\u0004g\"'+a\u0005?\"wP";
        objectArray[642] = "GZnO\u0011RB^gKW>48$E\u0013O\u0019[fLSZ}";
        objectArray[643] = "g6k!\"1g#>61\n09?\"0]ghi|\\308(*,ha97)";
        objectArray[644] = "9cL;/|iq_dmMEB`A\u001b\u0017\u0003%Ybf42uKq9v";
        objectArray[645] = ";y\u0014jLln(FfF\u0013x=\u001co\u000b\u0013d-Er\u000fx1;\u0007ew#qx\u0019d\u001ew|5\u0007\t";
        objectArray[646] = "kg,W?^4uz\u0000_I?\u0019}X0Ph%y\u0004%T";
        objectArray[647] = "`qN\u0004iXd6\u001f\u0005,2\u0016\f~u\u0013t\u001c\u0000nbT\bf&\u001f\u0003>\f!w\u001eF";
        objectArray[648] = ":)BXILm(\u001aX\u00197x\"\u0016L\u001b79>JK\u0002\ns:\u000bDx\u000en}\u0006\u0014\u0003Yo%\u0006Dx";
        Object[] objectArray2 = objectArray;
        objectArray[649] = "\u0013as\u001a\u0004\fRn{\r\u0010rAf&\u001e)I\u0013?~fD\b\u001bo9[\u000e\fZ`C";
    }

    private static Class resolveClassBySeed(long l, long l2) {
        Class<?> clazz = null;
        int n = MixinHelper.cacheIndex(l, l2);
        Object object = cacheEntries[n];
        if (object instanceof String) {
            MixinHelper.cacheEntries[n] = clazz = RenameBridge.forName(cacheNames[n]);
        } else {
            clazz = (Class<?>)object;
        }
        return clazz;
    }

    private static Field findDeclaredField(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field findDeclaredFieldOrThrow(Class clazz, String string, Class clazz2) {
        return MemFix.findField(clazz, string, clazz2);
    }

    private static Field resolveFieldBySeed(long l, long l2) {
        int n = MixinHelper.cacheIndex(l, l2);
        Object object = cacheEntries[n];
        if (object instanceof String) {
            String string = cacheNames[n];
            int n2 = string.indexOf(8);
            Class clazz = MixinHelper.resolveClassBySeed(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = MixinHelper.resolveClassBySeed(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = MixinHelper.findDeclaredField(clazz3, string2, clazz2)) != null) {
                    MixinHelper.cacheEntries[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = MixinHelper.findDeclaredFieldOrThrow(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        MixinHelper.cacheEntries[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = MixinHelper.resolveClassBySeed(1628932173623381L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method findDeclaredMethod(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method findDeclaredMethodOrThrow(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        return MemFix.findMethod(clazz, string, clazz2, n, classArray);
    }

    private static Method resolveMethodBySeed(long l, long l2) {
        int n = MixinHelper.cacheIndex(l, l2);
        Object object = cacheEntries[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = cacheNames[n];
                int n3 = string2.indexOf(8);
                clazz3 = MixinHelper.resolveClassBySeed(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = MixinHelper.resolveClassBySeed(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = MixinHelper.findDeclaredMethod(clazz, string, clazz2, n2, classArray2)) != null) {
                        MixinHelper.cacheEntries[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = MixinHelper.resolveClassBySeed(1628932173623381L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = MixinHelper.findDeclaredMethodOrThrow(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        MixinHelper.cacheEntries[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = MixinHelper.resolveClassBySeed(1628932173623381L, 0L);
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

    private static MethodHandle bootstrapMethodHandle(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'O' || c == '\u00c7' || c == 'Y' || c == '\u00a2') {
                field = MixinHelper.resolveFieldBySeed(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = MemFix.fieldName(field);
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'O' ? MemFix.findGetter(lookup, clazz, string2, clazz2) : (c == '\u00c7' ? MemFix.findSetter(lookup, clazz, string2, clazz2) : (c == 'Y' ? MemFix.findStaticGetter(lookup, clazz, string2, clazz2) : MemFix.findStaticSetter(lookup, clazz, string2, clazz2)));
            } else {
                method = MixinHelper.resolveMethodBySeed(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = MemFix.methodName(method);
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 's' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object bootstrapInvokeObject(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = MixinHelper.bootstrapMethodHandle(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite bootstrapLambda(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(cfr_ldc_2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle cfr_ldc_0() {
        try {
            return MethodHandles.lookup().findStatic(MixinHelper.class, "bootstrapCacheObject", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(MixinHelper.class, "bootstrapCacheInt", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(MixinHelper.class, "bootstrapInvokeObject", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

