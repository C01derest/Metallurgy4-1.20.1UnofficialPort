package net.mcreator.metallurgy.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

import net.mcreator.metallurgy.world.inventory.AlloyerGuiMenu;

public class AlloyerGuiScreen
        extends AbstractContainerScreen<AlloyerGuiMenu> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation("metallurgy", "textures/gui/alloyer_gui.png");

    public AlloyerGuiScreen(AlloyerGuiMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics gfx, float partialTicks, int mouseX, int mouseY) {
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);

        gfx.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);

        /* === SMELT PROGRESS ARROW === */
        int progress = menu.getProgressScaled(24);
        if (progress > 0) {
            gfx.blit(
                    TEXTURE,
                    leftPos + 79,
                    topPos + 34,
                    176,
                    14,
                    progress,
                    16
            );
        }

        /* === FLAME === */
        if (menu.isBurning()) {
            int flame = menu.getBurnScaled(14);
            gfx.blit(
                    TEXTURE,
                    leftPos + 56,
                    topPos + 50 - flame,
                    176,
                    30 - flame,
                    14,
                    flame
            );
        }
    }

    @Override
    public void render(GuiGraphics gfx, int mouseX, int mouseY, float partialTicks) {
        renderBackground(gfx);
        super.render(gfx, mouseX, mouseY, partialTicks);
        renderTooltip(gfx, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics gfx, int mouseX, int mouseY) {
        // intentionally empty
    }
}
