package com.arcanepowers.client;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.util.text.StringTextComponent;
import com.mojang.blaze3d.matrix.MatrixStack;

public class AwakeningBookScreen extends Screen {

    private String selectedSection = "Все заклинания";

    public AwakeningBookScreen() {
        super(new StringTextComponent("ArcanePowers"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 45;

        addButton(new Button(
            centerX - 100, startY,
            200, 20,
            new StringTextComponent("Все заклинания"),
            button -> selectedSection = "Все заклинания"
        ));

        addButton(new Button(
            centerX - 100, startY + 25,
            200, 20,
            new StringTextComponent("Изученные"),
            button -> selectedSection = "Изученные"
        ));

        addButton(new Button(
            centerX - 100, startY + 50,
            200, 20,
            new StringTextComponent("Как получить"),
            button -> selectedSection = "Как получить"
        ));

        addButton(new Button(
            centerX - 100, startY + 75,
            200, 20,
            new StringTextComponent("Использование"),
            button -> selectedSection = "Использование"
        ));

        addButton(new Button(
            centerX - 100, startY + 110,
            200, 20,
            new StringTextComponent("Закрыть"),
            button -> this.minecraft.displayGuiScreen(null)
        ));
    }

    @Override
    public void render(
        MatrixStack matrixStack,
        int mouseX,
        int mouseY,
        float partialTicks
    ) {
        this.renderBackground(matrixStack);

        fill(
            matrixStack,
            this.width / 2 - 125,
            this.height / 2 - 90,
            this.width / 2 + 125,
            this.height / 2 + 100,
            0xEE171326
        );

        drawCenteredString(
            matrixStack,
            this.font,
            "ARCANE POWERS",
            this.width / 2,
            this.height / 2 - 80,
            0xB78AFF
        );

        drawCenteredString(
            matrixStack,
            this.font,
            selectedSection,
            this.width / 2,
            this.height / 2 - 65,
            0xFFFFFF
        );

        super.render(matrixStack, mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
