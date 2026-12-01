//? if neoforge {
/*package com.rtc.client.platform;

import com.rtc.client.RTHudsClient;
import com.rtc.client.command.HudsCommand;
import com.rtc.client.huds.HudCanvas;
import com.rtc.client.huds.HudEditorScreen;
import com.rtc.client.huds.HudOverlay;
import com.rtc.client.keys.KeyBindings;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = RTHudsClient.MOD_ID, dist = Dist.CLIENT)
public final class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(IEventBus modBus, ModContainer container) {
        modBus.addListener(FMLClientSetupEvent.class, event -> event.enqueueWork(RTHudsClient::init));
        modBus.addListener(RegisterKeyMappingsEvent.class, event -> {
            for (KeyMapping key : KeyBindings.all()) event.register(key);
        });
        modBus.addListener(RegisterGuiLayersEvent.class, event ->
                event.registerAboveAll(HudOverlay.id("hud"), (graphics, deltaTracker) -> HudOverlay.render(new HudCanvas(graphics))));
        NeoForge.EVENT_BUS.addListener(ClientTickEvent.Post.class, event -> RTHudsClient.onClientTick(Minecraft.getInstance()));
        NeoForge.EVENT_BUS.addListener(RegisterClientCommandsEvent.class, event ->
                event.getDispatcher().register(HudsCommand.<CommandSourceStack>create()));
        container.registerExtensionPoint(IConfigScreenFactory.class, (modContainer, parent) -> new HudEditorScreen());
    }
}
 *///?}
