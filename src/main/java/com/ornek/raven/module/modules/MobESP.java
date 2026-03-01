package com.ornek.raven.module.modules;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.event.RenderLevelStageEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import org.joml.Matrix4f;

public class MobESP extends Module {

    public boolean showPlayers = true;
    public boolean showMobs = true;
    public int renderDistance = 128;

    public MobESP() {
        super("MobESP", 0, Category.VISUAL);
    }

    @Override
    public void onEnable() {
        System.out.println("[MobESP] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[MobESP] Disabled");
    }

    @Override
    public void onUpdate() {
    }

    @SubscribeEvent
    public void onRenderWorld(RenderLevelStageEvent event) {
        if (!isEnabled()) return;
        if (event.getStage() != RenderLevelStageEvent.Stage.AFTER_ENTITIES) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.level == null || mc.player == null) return;

        PoseStack poseStack = event.getPoseStack();
        Vec3 cameraPos = mc.gameRenderer.getMainCamera().getPosition();

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);

        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.getBuilder();

        for (Entity entity : mc.level.entitiesForRendering()) {
            if (entity == mc.player) continue;

            double distance = mc.player.distanceTo(entity);
            if (distance > renderDistance) continue;

            if (entity instanceof Player && showPlayers) {
                drawEntityBox(poseStack, buffer, entity, cameraPos, 1.0f, 0.0f, 1.0f);
            } else if (entity instanceof Mob) {
                if (!showMobs) continue;
                Mob mob = (Mob) entity;
                if (mob.getTarget() != null || isHostileMob(mob)) {
                    drawEntityBox(poseStack, buffer, entity, cameraPos, 1.0f, 0.0f, 0.0f);
                } else {
                    drawEntityBox(poseStack, buffer, entity, cameraPos, 0.0f, 1.0f, 0.0f);
                }
            }
        }

        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
    }

    private void drawEntityBox(PoseStack poseStack, BufferBuilder buffer, Entity entity, Vec3 cameraPos,
                               float r, float g, float b) {

        AABB box = entity.getBoundingBox();

        poseStack.pushPose();
        poseStack.translate(-cameraPos.x, -cameraPos.y, -cameraPos.z);

        Matrix4f matrix = poseStack.last().pose();

        float minX = (float) box.minX;
        float minY = (float) box.minY;
        float minZ = (float) box.minZ;
        float maxX = (float) box.maxX;
        float maxY = (float) box.maxY;
        float maxZ = (float) box.maxZ;

        // Filled box
        buffer.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_COLOR);
        drawFilledBox(buffer, matrix, minX, minY, minZ, maxX, maxY, maxZ, r, g, b, 0.3f);
        BufferUploader.drawWithShader(buffer.end());

        // Outline
        buffer.begin(VertexFormat.Mode.DEBUG_LINES, DefaultVertexFormat.POSITION_COLOR);
        drawBoxOutline(buffer, matrix, minX, minY, minZ, maxX, maxY, maxZ, r, g, b);
        BufferUploader.drawWithShader(buffer.end());

        poseStack.popPose();
    }

    private void drawFilledBox(BufferBuilder buffer, Matrix4f matrix,
                               float minX, float minY, float minZ,
                               float maxX, float maxY, float maxZ,
                               float r, float g, float b, float alpha) {
        // Bottom
        buffer.vertex(matrix, minX, minY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, minY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, minY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, minY, maxZ).color(r, g, b, alpha).endVertex();

        // Top
        buffer.vertex(matrix, minX, maxY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, maxY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, maxY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, maxY, minZ).color(r, g, b, alpha).endVertex();

        // Front
        buffer.vertex(matrix, minX, minY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, maxY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, maxY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, minY, minZ).color(r, g, b, alpha).endVertex();

        // Back
        buffer.vertex(matrix, maxX, minY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, maxY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, maxY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, minY, maxZ).color(r, g, b, alpha).endVertex();

        // Left
        buffer.vertex(matrix, minX, minY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, maxY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, maxY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, minX, minY, minZ).color(r, g, b, alpha).endVertex();

        // Right
        buffer.vertex(matrix, maxX, minY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, maxY, minZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, maxY, maxZ).color(r, g, b, alpha).endVertex();
        buffer.vertex(matrix, maxX, minY, maxZ).color(r, g, b, alpha).endVertex();
    }

    private void drawBoxOutline(BufferBuilder buffer, Matrix4f matrix,
                                float minX, float minY, float minZ,
                                float maxX, float maxY, float maxZ,
                                float r, float g, float b) {
        // Bottom edges
        addLine(buffer, matrix, minX, minY, minZ, maxX, minY, minZ, r, g, b);
        addLine(buffer, matrix, maxX, minY, minZ, maxX, minY, maxZ, r, g, b);
        addLine(buffer, matrix, maxX, minY, maxZ, minX, minY, maxZ, r, g, b);
        addLine(buffer, matrix, minX, minY, maxZ, minX, minY, minZ, r, g, b);

        // Top edges
        addLine(buffer, matrix, minX, maxY, minZ, maxX, maxY, minZ, r, g, b);
        addLine(buffer, matrix, maxX, maxY, minZ, maxX, maxY, maxZ, r, g, b);
        addLine(buffer, matrix, maxX, maxY, maxZ, minX, maxY, maxZ, r, g, b);
        addLine(buffer, matrix, minX, maxY, maxZ, minX, maxY, minZ, r, g, b);

        // Vertical edges
        addLine(buffer, matrix, minX, minY, minZ, minX, maxY, minZ, r, g, b);
        addLine(buffer, matrix, maxX, minY, minZ, maxX, maxY, minZ, r, g, b);
        addLine(buffer, matrix, maxX, minY, maxZ, maxX, maxY, maxZ, r, g, b);
        addLine(buffer, matrix, minX, minY, maxZ, minX, maxY, maxZ, r, g, b);
    }

    private void addLine(BufferBuilder buffer, Matrix4f matrix,
                         float x1, float y1, float z1,
                         float x2, float y2, float z2,
                         float r, float g, float b) {
        buffer.vertex(matrix, x1, y1, z1).color(r, g, b, 1.0f).endVertex();
        buffer.vertex(matrix, x2, y2, z2).color(r, g, b, 1.0f).endVertex();
    }

    private boolean isHostileMob(Mob mob) {
        String name = mob.getType().toString().toLowerCase();
        return name.contains("zombie") || name.contains("skeleton") ||
                name.contains("creeper") || name.contains("spider") ||
                name.contains("enderman") || name.contains("witch") ||
                name.contains("blaze") || name.contains("ghast") ||
                name.contains("slime") || name.contains("phantom");
    }
}