//? if fabric {
package com.rtc.client.platform;

import com.rtc.client.RTHudsClient;
import com.rtc.client.command.HudsCommand;
import com.rtc.client.huds.HudCanvas;
import com.rtc.client.huds.HudOverlay;
import com.rtc.client.keys.KeyBindings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.KeyMapping;

//? if >=26.1 {
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
//?} else {
/*import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
 */
//?}

//? if >=1.21.6 {
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
 */
//?}

public final class FabricEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RTHudsClient.init();
        for (KeyMapping key : KeyBindings.all()) {
//? if >=26.1 {
            KeyMappingHelper.registerKeyMapping(key);
//?} else {
            /*            KeyBindingHelper.registerKeyBinding(key);
             */
//?}
        }
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, context) ->
                dispatcher.register(HudsCommand.<FabricClientCommandSource>create()));
//? if >=1.21.6 {
        HudElementRegistry.addLast(HudOverlay.id("hud"), (graphics, tickCounter) -> HudOverlay.render(new HudCanvas(graphics)));
//?} else {
        /*        HudRenderCallback.EVENT.register((graphics, tickCounter) -> HudOverlay.render(new HudCanvas(graphics)));
         */
//?}
        ClientTickEvents.END_CLIENT_TICK.register(RTHudsClient::onClientTick);
    }
}
//?}
