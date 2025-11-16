package net.atired.monsterbooklet.client.renderstates;

import net.atired.monsterbooklet.entities.FiendThrownBlockEntity;
import net.atired.monsterbooklet.entities.GiantFlameBallProjectile;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.projectile.thrown.ThrownEntity;

public class FiendThrownEntityRenderState extends EntityRenderState {
    public FiendThrownBlockEntity projectile;
    public float tickDelta;
}
