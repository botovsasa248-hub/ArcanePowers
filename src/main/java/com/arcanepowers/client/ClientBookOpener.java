package com.arcanepowers.client;

import net.minecraft.client.Minecraft;

public class ClientBookOpener {

    public static void open() {
        Minecraft.getInstance().displayGuiScreen(
            new AwakeningBookScreen()
        );
    }
}
