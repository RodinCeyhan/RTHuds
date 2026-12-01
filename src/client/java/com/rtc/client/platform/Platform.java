package com.rtc.client.platform;

//? if fabric {
import net.fabricmc.loader.api.FabricLoader;
//?} else if neoforge {
/*import net.neoforged.fml.loading.FMLPaths;
 */
//?} else {
/*import net.minecraftforge.fml.loading.FMLPaths;
 */
//?}

import java.nio.file.Path;

public final class Platform {
    private Platform() {
    }

    public static Path configDir() {
//? if fabric {
        return FabricLoader.getInstance().getConfigDir();
//?} else {
        /*        return FMLPaths.CONFIGDIR.get();
         */
//?}
    }
}
