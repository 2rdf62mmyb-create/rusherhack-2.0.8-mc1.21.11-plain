/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.accessors.gui;

import java.util.List;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={ChatComponent.class})
public interface IMixinChatComponent {
    @Accessor(value="trimmedMessages")
    public List<GuiMessage.class_7590> getTrimmedMessages();

    @Accessor(value="allMessages")
    public List<GuiMessage> getAllMessages();

    @Accessor(value="chatScrollbarPos")
    public int getChatScrollbarPos();

    @Invoker(value="refreshTrimmedMessages")
    public void invokeRefreshTrimmedMessage();
}

