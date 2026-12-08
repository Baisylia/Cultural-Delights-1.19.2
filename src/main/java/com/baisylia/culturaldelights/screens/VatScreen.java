package com.baisylia.culturaldelights.screens;

import com.baisylia.culturaldelights.CulturalDelights;
import com.baisylia.culturaldelights.util.VatTemperature;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

import java.util.ArrayList;
import java.util.List;

public class VatScreen extends AbstractContainerScreen<VatMenu> {

    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(CulturalDelights.MOD_ID, "textures/gui/vat_gui.png");

    public VatScreen(VatMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
        super(pMenu, pPlayerInventory, pTitle);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor guiGraphics) {
        super.extractBackground(guiGraphics);
        int x = (width - imageWidth) / 2;
        int y = (height - imageHeight) / 2;

        guiGraphics.blit(GuiPipeline.TEXTURED, TEXTURE, x, y, 0, 0, imageWidth, imageHeight, 256, 256);

        if (menu.isCrafting()) {
            guiGraphics.blit(GuiPipeline.TEXTURED, TEXTURE, x + 88, y + 24, 176, 14, menu.getScaledProgress(), 17, 256, 256);
        }
        if (menu.getTemperature() == VatTemperature.COLD) {
            guiGraphics.blit(GuiPipeline.TEXTURED, TEXTURE, x + 31, y + 20, 176, 32, 12, 46, 256, 256);
        } else if (menu.getTemperature() == VatTemperature.NORMAL) {
            guiGraphics.blit(GuiPipeline.TEXTURED, TEXTURE, x + 31, y + 20, 189, 32, 12, 46, 256, 256);
        } else if (menu.getTemperature() == VatTemperature.HOT) {
            guiGraphics.blit(GuiPipeline.TEXTURED, TEXTURE, x + 31, y + 20, 202, 32, 12, 46, 256, 256);
        }
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics) {
        super.extractRenderState(guiGraphics);
//        extractTooltip(guiGraphics, mouseX, mouseY);
        if (this.isHovering(31, 20, 12, 46, guiGraphics.mouseX(), guiGraphics.mouseY())) {
            List<Component> tooltip = new ArrayList<>();

            VatTemperature temp = this.menu.getTemperature();
            String key = "container.culturaldelights.vat." + temp.getSerializedName();

            tooltip.add(Component.translatable(key));
            guiGraphics.setComponentTooltipForNextFrame(font, tooltip, guiGraphics.mouseX(), guiGraphics.mouseY());
        }
    }
}