package com.rtc.client.keys;

import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
//? if <=26.2 {
/*import org.lwjgl.glfw.GLFW;*/
//?}
//? if >=1.21.11 {
import net.minecraft.resources.Identifier;
//?} else if >=1.21.9 {
/*import net.minecraft.resources.ResourceLocation;
 */
//?}

import java.util.List;

public final class KeyBindings {

    private KeyBindings() {
    }

    //? if >=1.21.11 {
    public static final KeyMapping.Category RTHUDS_CATEGORY = KeyMapping.Category.register(Identifier.parse("key.categories.rthuds"));
    //?} else if >=1.21.9 {
    /*public static final KeyMapping.Category RTHUDS_CATEGORY = KeyMapping.Category.register(ResourceLocation.parse("key.categories.rthuds"));
     */
    //?}

    public static final KeyMapping toggleHud = new KeyMapping(
            "key.rthuds.toggle",
            //? if >=26.3 {
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_K,
            //?} else {
            /*InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_K,*/
            //?}
            //? if >=1.21.9 {
            RTHUDS_CATEGORY
            //?} else {
            /*"key.categories.rthuds"*/
            //?}
    );

    public static final KeyMapping openConfig = new KeyMapping(
            "key.rthuds.settignsmenu",
            //? if >=26.3 {
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_N,
            //?} else {
            /*InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_N,*/
            //?}
            //? if >=1.21.9 {
            RTHUDS_CATEGORY
            //?} else {
            /*"key.categories.rthuds"*/
            //?}
    );

    public static final KeyMapping toggleArmorHud = new KeyMapping(
            "key.rthuds.togglearmor",
            //? if >=26.3 {
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_J,
            //?} else {
            /*InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_J,*/
            //?}
            //? if >=1.21.9 {
            RTHUDS_CATEGORY
            //?} else {
            /*"key.categories.rthuds"*/
            //?}
    );

    public static List<KeyMapping> all() {
        return List.of(toggleHud, openConfig, toggleArmorHud);
    }
}
