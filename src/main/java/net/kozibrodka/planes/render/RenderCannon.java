package net.kozibrodka.planes.render;

import net.kozibrodka.planes.entity.EntityCannon;
import net.kozibrodka.planes.model.ModelCannon;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public class RenderCannon extends EntityRenderer {
    public RenderCannon() {
        this.shadowRadius = 0.5F;
    }

    public void renderAA(EntityCannon aa, double d, double d1, double d2, float f, float f1) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)d, (float)d1, (float)d2);
        bindTexture((new StringBuilder()).append("/assets/planes/stationapi/textures/mob/").append(aa.type.texture).append(".png").toString());
        GL11.glScalef(1.0F, 1.0F, 1.0F);
        ModelCannon modelCannon = aa.type.model;
        modelCannon.renderBase(0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F, aa);
        GL11.glRotatef(180.0F - aa.gunYaw, 0.0F, 1.0F, 0.0F);
        modelCannon.renderGun(0.0F, 0.0F, -0.1F, 0.0F, 0.0F, 0.0625F, aa);
        GL11.glPopMatrix();
    }

    public void render(Entity entity, double d, double d1, double d2, float f, float f1) {
        this.renderAA((EntityCannon)entity, d, d1, d2, f, f1);
    }
}
