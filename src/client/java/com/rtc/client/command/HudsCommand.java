package com.rtc.client.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.rtc.client.RTHudsClient;
import net.minecraft.client.Minecraft;

public final class HudsCommand {

    private HudsCommand() {
    }

    public static <S> LiteralArgumentBuilder<S> create() {
        return LiteralArgumentBuilder.<S>literal("rthuds")
                .executes(context -> {
                    RTHudsClient.openEditor(Minecraft.getInstance());
                    return 1;
                });
    }
}
