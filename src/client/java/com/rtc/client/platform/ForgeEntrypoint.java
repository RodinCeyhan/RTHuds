//? if forge {
/*package com.rtc.client.platform;

import com.rtc.client.RTHudsClient;
import com.rtc.client.command.HudsCommand;
import com.rtc.client.huds.HudEditorScreen;
import com.rtc.client.keys.KeyBindings;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
//? if (>=1.21.1 && <1.21.6) || >=1.21.8 {
import com.rtc.client.huds.HudCanvas;
import com.rtc.client.huds.HudOverlay;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
//?}
//? if <1.21.6 {
/^import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
^///?}
//? if <1.21.1 {
/^import net.minecraftforge.fml.ModLoadingContext;
^///?}

@Mod(RTHudsClient.MOD_ID)
public final class ForgeEntrypoint {
    //? if >=1.21.1 {
    public ForgeEntrypoint(FMLJavaModLoadingContext context) {
        registerEvents(context);
        context.registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory(parent -> new HudEditorScreen()));
    }
    //?} else {
    /^public ForgeEntrypoint() {
        registerEvents(FMLJavaModLoadingContext.get());
        ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new HudEditorScreen()));
    }
    ^///?}

    private static void registerEvents(FMLJavaModLoadingContext context) {
        //? if >=1.21.6 {
        FMLClientSetupEvent.getBus(context.getModBusGroup()).addListener(ForgeEntrypoint::setup);
        TickEvent.ClientTickEvent.Post.BUS.addListener(ForgeEntrypoint::tick);
        RegisterClientCommandsEvent.BUS.addListener(ForgeEntrypoint::registerCommands);
        //?} else {
        /^IEventBus modBus = context.getModEventBus();
        modBus.addListener(ForgeEntrypoint::setup);
        modBus.addListener(ForgeEntrypoint::registerKeys);
        MinecraftForge.EVENT_BUS.addListener(ForgeEntrypoint::tick);
        MinecraftForge.EVENT_BUS.addListener(ForgeEntrypoint::registerCommands);
        ^///?}
        //? if >=1.21.9 {
        RegisterKeyMappingsEvent.BUS.addListener(ForgeEntrypoint::registerKeys);
        AddGuiOverlayLayersEvent.BUS.addListener(ForgeEntrypoint::addHudLayer);
        //?} else if >=1.21.6 {
        /^RegisterKeyMappingsEvent.getBus(context.getModBusGroup()).addListener(ForgeEntrypoint::registerKeys);
        ^///?}
        //? if >=1.21.8 && <1.21.9 {
        /^AddGuiOverlayLayersEvent.getBus(context.getModBusGroup()).addListener(ForgeEntrypoint::addHudLayer);
        ^///?}
        //? if >=1.21.1 && <1.21.6 {
        /^context.getModEventBus().addListener(ForgeEntrypoint::addHudLayer);
        ^///?}
    }

    private static void setup(FMLClientSetupEvent event) {
        event.enqueueWork(RTHudsClient::init);
    }

    private static void registerKeys(RegisterKeyMappingsEvent event) {
        for (KeyMapping key : KeyBindings.all()) event.register(key);
    }

    //? if (>=1.21.1 && <1.21.6) || >=1.21.8 {
    private static void addHudLayer(AddGuiOverlayLayersEvent event) {
        event.getLayeredDraw().add(HudOverlay.id("hud"), (graphics, deltaTracker) -> HudOverlay.render(new HudCanvas(graphics)));
    }
    //?}

    private static void tick(TickEvent.ClientTickEvent.Post event) {
        RTHudsClient.onClientTick(Minecraft.getInstance());
    }

    private static void registerCommands(RegisterClientCommandsEvent event) {
        event.getDispatcher().register(HudsCommand.<CommandSourceStack>create());
    }
}
 *///?}
