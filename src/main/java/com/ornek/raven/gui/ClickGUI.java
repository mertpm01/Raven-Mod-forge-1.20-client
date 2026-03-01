package com.ornek.raven.gui;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import com.ornek.raven.module.ModuleManager;
import com.ornek.raven.module.modules.MobESP;
import com.ornek.raven.module.modules.SuperKillAura;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ClickGUI extends Screen {
    private static final int PANEL_WIDTH = 95;
    private static final int MODULE_HEIGHT = 16;
    private static final int HEADER_HEIGHT = 20;
    private static final int CATEGORY_HEADER_HEIGHT = 18;
    private static final int PANEL_SPACING = 6;
    private static final int PADDING = 3;

    private static final int NEON_CYAN = 0xFF00FFFF;
    private static final int NEON_PURPLE = 0xFFBF00FF;
    private static final int NEON_GREEN = 0xFF39FF14;
    private static final int PANEL_BG = 0xEE0a0a14;
    private static final int HOVER_BG = 0xFF1a1a2e;

    private MobESP mobESPModule = null;
    private boolean showESPSettings = false;

    private SuperKillAura superKillAuraModule = null;
    private boolean showSuperKillAuraSettings = false;

    public ClickGUI() {
        super(Component.literal("Raven Client"));
    }

    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        // HATA ÇÖZÜMÜ: 1.20.1'de renderBackground sadece guiGraphics alır.
        this.renderBackground(guiGraphics);
        guiGraphics.fillGradient(0, 0, this.width, this.height, 0xDD000000, 0xDD0a0a0a);

        int currentX = 10;
        int startY = 10;

        for (Category category : Category.values()) {
            List<Module> categoryModules = getModulesByCategory(category);
            if (!categoryModules.isEmpty()) {
                drawCategoryPanel(guiGraphics, mouseX, mouseY, category, categoryModules, currentX, startY);
                currentX += PANEL_WIDTH + PANEL_SPACING;
            }
        }

        if (showESPSettings && mobESPModule != null) {
            drawESPSettingsPanel(guiGraphics, mouseX, mouseY);
        }

        if (showSuperKillAuraSettings && superKillAuraModule != null) {
            drawSuperKillAuraSettingsPanel(guiGraphics, mouseX, mouseY);
        }

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    private void drawCategoryPanel(GuiGraphics guiGraphics, int mouseX, int mouseY,
                                   Category category, List<Module> modules, int x, int y) {
        int panelHeight = HEADER_HEIGHT + CATEGORY_HEADER_HEIGHT + (modules.size() * MODULE_HEIGHT) + (PADDING * 2);

        guiGraphics.fill(x + 1, y + 1, x + PANEL_WIDTH + 1, y + panelHeight + 1, 0x60000000);
        guiGraphics.fill(x, y, x + PANEL_WIDTH, y + panelHeight, PANEL_BG);

        int catColor = getCategoryColor(category);
        drawBorder(guiGraphics, x, y, PANEL_WIDTH, panelHeight, catColor);

        guiGraphics.fillGradient(x + 1, y + 1, x + PANEL_WIDTH - 1, y + HEADER_HEIGHT,
                0xFF0f1419, 0xFF050608);
        guiGraphics.drawCenteredString(this.font, "RAVEN", x + PANEL_WIDTH / 2, y + 6, NEON_CYAN);

        int categoryY = y + HEADER_HEIGHT;
        guiGraphics.fill(x + PADDING, categoryY, x + PANEL_WIDTH - PADDING, categoryY + CATEGORY_HEADER_HEIGHT, 0xFF1a1a1a);
        guiGraphics.drawCenteredString(this.font, category.getName(), x + PANEL_WIDTH / 2,
                categoryY + 5, catColor);

        int yOffset = categoryY + CATEGORY_HEADER_HEIGHT + PADDING;
        for (Module module : modules) {
            drawModule(guiGraphics, mouseX, mouseY, module, x, yOffset);
            yOffset += MODULE_HEIGHT;
        }
    }

    private void drawModule(GuiGraphics guiGraphics, int mouseX, int mouseY, Module module, int x, int yOffset) {
        boolean hover = isMouseOver(mouseX, mouseY, x + PADDING, yOffset, PANEL_WIDTH - (PADDING * 2), MODULE_HEIGHT);

        guiGraphics.fill(x + PADDING, yOffset, x + PANEL_WIDTH - PADDING, yOffset + MODULE_HEIGHT,
                hover ? HOVER_BG : 0xFF0f0f0f);

        if (module.isEnabled()) {
            guiGraphics.fill(x + PADDING, yOffset, x + PADDING + 2, yOffset + MODULE_HEIGHT, NEON_GREEN);
        }

        int textColor = module.isEnabled() ? NEON_GREEN : 0xFFAAAAAA;
        guiGraphics.drawString(this.font, module.getName(), x + PADDING + 4, yOffset + 4, textColor);

        int dotX = x + PANEL_WIDTH - PADDING - 6;
        int dotY = yOffset + MODULE_HEIGHT / 2;
        int dotColor = module.isEnabled() ? NEON_GREEN : 0xFF444444;
        guiGraphics.fill(dotX - 1, dotY - 1, dotX + 1, dotY + 1, dotColor);

        if (module instanceof MobESP || module instanceof SuperKillAura) {
            guiGraphics.drawString(this.font, ">", x + PANEL_WIDTH - PADDING - 12, yOffset + 4, 0xFF888888);
        }
    }

    private void drawESPSettingsPanel(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int x = this.width / 2 - 70;
        int y = this.height / 2 - 55;
        int width = 140;
        int height = 115;

        drawSettingsPanel(guiGraphics, x, y, width, height, "ESP Settings");

        int settingY = y + 20;
        drawToggle(guiGraphics, mouseX, mouseY, x + 8, settingY, width - 16, "Players", mobESPModule.showPlayers);
        settingY += 18;
        drawToggle(guiGraphics, mouseX, mouseY, x + 8, settingY, width - 16, "Mobs", mobESPModule.showMobs);
        settingY += 18;
        drawSlider(guiGraphics, x + 8, settingY, width - 16, "Range", mobESPModule.renderDistance, 32, 256);

        drawCloseButton(guiGraphics, mouseX, mouseY, x + width / 2 - 20, y + height - 18);
    }

    private void drawSuperKillAuraSettingsPanel(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        int x = this.width / 2 - 75;
        int y = this.height / 2 - 60;
        int width = 150;
        int height = 130;

        drawSettingsPanel(guiGraphics, x, y, width, height, "SuperKillAura");

        int settingY = y + 25;
        drawSlider(guiGraphics, x + 10, settingY, width - 20, "Speed", superKillAuraModule.attackSpeed, 1, 20);
        settingY += 35;
        drawSlider(guiGraphics, x + 10, settingY, width - 20, "Targets", superKillAuraModule.maxTargets, 1, 10);

        drawCloseButton(guiGraphics, mouseX, mouseY, x + width / 2 - 20, y + height - 18);
    }

    private void drawSettingsPanel(GuiGraphics g, int x, int y, int w, int h, String title) {
        g.fill(x + 1, y + 1, x + w + 1, y + h + 1, 0x80000000);
        g.fill(x, y, x + w, y + h, PANEL_BG);
        g.fill(x, y, x + w, y + 1, NEON_CYAN);
        g.fill(x, y + h - 1, x + w, y + h, NEON_PURPLE);
        g.drawCenteredString(this.font, title, x + w / 2, y + 6, NEON_CYAN);
    }

    private void drawToggle(GuiGraphics g, int mx, int my, int x, int y, int w, String label, boolean val) {
        boolean hover = isMouseOver(mx, my, x, y, w, 14);
        g.fill(x, y, x + w, y + 14, hover ? 0xFF1a1a2e : 0xFF0f0f0f);
        g.drawString(this.font, label, x + 4, y + 3, 0xFFCCCCCC);

        int tX = x + w - 28;
        int tY = y + 2;
        g.fill(tX, tY, tX + 24, tY + 10, val ? NEON_GREEN : 0xFF333333);
        g.drawString(this.font, val ? "ON" : "OFF", tX + 2, tY + 1, 0xFF000000);
    }

    private void drawSlider(GuiGraphics g, int x, int y, int w, String label, int val, int min, int max) {
        g.drawString(this.font, label + ": " + val, x, y, 0xFFFFFFFF);

        int barY = y + 10;
        g.fill(x, barY, x + w, barY + 3, 0xFF333333);

        float progress = (val - min) / (float)(max - min);
        int pos = (int)(progress * w);

        g.fill(x, barY, x + pos, barY + 3, NEON_GREEN);
        g.fill(x + pos - 1, barY - 1, x + pos + 1, barY + 4, 0xFFFFFFFF);
    }

    private void drawCloseButton(GuiGraphics g, int mx, int my, int x, int y) {
        boolean hover = isMouseOver(mx, my, x, y, 40, 12);
        g.fill(x, y, x + 40, y + 12, hover ? 0xFFCC0000 : 0xFF880000);
        g.drawCenteredString(this.font, "Close", x + 20, y + 2, 0xFFFFFFFF);
    }

    private void drawBorder(GuiGraphics g, int x, int y, int w, int h, int color) {
        g.fill(x, y, x + w, y + 1, color);
        g.fill(x, y, x + 1, y + h, color);
        g.fill(x + w - 1, y, x + w, y + h, color);
        g.fill(x, y + h - 1, x + w, y + h, color);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        if (showESPSettings && mobESPModule != null) {
            return handleESPClick((int)mouseX, (int)mouseY);
        }

        if (showSuperKillAuraSettings && superKillAuraModule != null) {
            return handleSuperKillAuraClick((int)mouseX, (int)mouseY);
        }

        return handleModuleClick((int)mouseX, (int)mouseY) || super.mouseClicked(mouseX, mouseY, button);
    }

    private boolean handleESPClick(int mx, int my) {
        int x = this.width / 2 - 70;
        int y = this.height / 2 - 55;
        int width = 140;
        int height = 115;

        if (isMouseOver(mx, my, x + width / 2 - 20, y + height - 18, 40, 12)) {
            showESPSettings = false;
            return true;
        }

        int settingY = y + 20;
        if (clickToggle(mx, my, x + 8, settingY, width - 16)) {
            mobESPModule.showPlayers = !mobESPModule.showPlayers;
            return true;
        }
        settingY += 18;
        if (clickToggle(mx, my, x + 8, settingY, width - 16)) {
            mobESPModule.showMobs = !mobESPModule.showMobs;
            return true;
        }

        settingY += 18;
        if (clickSlider(mx, my, x + 8, settingY + 10, width - 16)) {
            mobESPModule.renderDistance = calculateSliderValue(mx, x + 8, width - 16, 32, 256);
            return true;
        }

        return true;
    }

    private boolean handleSuperKillAuraClick(int mx, int my) {
        int x = this.width / 2 - 75;
        int y = this.height / 2 - 60;
        int width = 150;
        int height = 130;

        if (isMouseOver(mx, my, x + width / 2 - 20, y + height - 18, 40, 12)) {
            showSuperKillAuraSettings = false;
            return true;
        }

        int settingY = y + 25;
        if (clickSlider(mx, my, x + 10, settingY + 10, width - 20)) {
            superKillAuraModule.attackSpeed = calculateSliderValue(mx, x + 10, width - 20, 1, 20);
            return true;
        }

        settingY += 35;
        if (clickSlider(mx, my, x + 10, settingY + 10, width - 20)) {
            superKillAuraModule.maxTargets = calculateSliderValue(mx, x + 10, width - 20, 1, 10);
            return true;
        }

        return true;
    }

    private boolean handleModuleClick(int mouseX, int mouseY) {
        int currentX = 10;
        int startY = 10;

        for (Category category : Category.values()) {
            List<Module> categoryModules = getModulesByCategory(category);
            if (!categoryModules.isEmpty()) {
                int yOffset = startY + HEADER_HEIGHT + CATEGORY_HEADER_HEIGHT + PADDING;

                for (Module module : categoryModules) {
                    if (isMouseOver(mouseX, mouseY, currentX + PADDING, yOffset, PANEL_WIDTH - (PADDING * 2), MODULE_HEIGHT)) {
                        if (module instanceof MobESP && isMouseOver(mouseX, mouseY,
                                currentX + PANEL_WIDTH - PADDING - 16, yOffset, 12, MODULE_HEIGHT)) {
                            mobESPModule = (MobESP) module;
                            showESPSettings = true;
                            return true;
                        }

                        if (module instanceof SuperKillAura && isMouseOver(mouseX, mouseY,
                                currentX + PANEL_WIDTH - PADDING - 16, yOffset, 12, MODULE_HEIGHT)) {
                            superKillAuraModule = (SuperKillAura) module;
                            showSuperKillAuraSettings = true;
                            return true;
                        }

                        module.toggle();
                        return true;
                    }
                    yOffset += MODULE_HEIGHT;
                }

                currentX += PANEL_WIDTH + PANEL_SPACING;
            }
        }
        return false;
    }

    private boolean clickToggle(int mx, int my, int x, int y, int w) {
        return isMouseOver(mx, my, x, y, w, 14);
    }

    private boolean clickSlider(int mx, int my, int x, int y, int w) {
        return isMouseOver(mx, my, x, y, w, 3);
    }

    private int calculateSliderValue(int mx, int x, int w, int min, int max) {
        float percent = ((float)mx - x) / w;
        int value = (int)(min + (percent * (max - min)));
        return Math.max(min, Math.min(max, value));
    }

    private List<Module> getModulesByCategory(Category category) {
        List<Module> result = new ArrayList<>();
        for (Module module : ModuleManager.getModules()) {
            if (module.getCategory() == category) {
                result.add(module);
            }
        }
        return result;
    }

    private int getCategoryColor(Category category) {
        return switch (category) {
            case COMBAT -> 0xFFFF4444;
            case VISUAL -> 0xFF44FF44;
            case MOVEMENT -> 0xFF4444FF;
            case PLAYER -> 0xFFFFFF44;
            case BYPASS -> 0xFFFF00FF;
            default -> 0xFFFFFFFF;
        };
    }

    private boolean isMouseOver(int mouseX, int mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}