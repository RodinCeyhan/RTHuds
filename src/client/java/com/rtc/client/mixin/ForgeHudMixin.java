//? if forge && (<1.21.1 || (>=1.21.6 && <1.21.8)) {
/*package com.rtc.client.mixin;

import com.rtc.client.huds.HudCanvas;
import com.rtc.client.huds.HudOverlay;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if <1.21.1 {
/^import net.minecraft.client.gui.LayeredDraw;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
^///?} else {
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphics;
//?}

@Mixin(Gui.class)
public abstract class ForgeHudMixin {
    //? if <1.21.1 {
    /^@Shadow
    @Final
    private LayeredDraw layers;

    @Inject(method = "<init>", at = @At("TAIL"))
    private void rthuds$addHudLayer(CallbackInfo ci) {
        layers.add((graphics, deltaTracker) -> HudOverlay.render(new HudCanvas(graphics)));
    }
    ^///?} else {
    @Inject(method = "render", at = @At("TAIL"))
    private void rthuds$renderHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        graphics.nextStratum();
        HudOverlay.render(new HudCanvas(graphics));
    }
    //?}
}
 *///?}
