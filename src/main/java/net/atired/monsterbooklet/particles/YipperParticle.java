package net.atired.monsterbooklet.particles;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import org.joml.Quaternionf;

public class YipperParticle extends SpriteBillboardParticle {
    protected YipperParticle(ClientWorld clientWorld, double d, double e, double f, SpriteProvider spriteProvider, double xd, double yd, double zd) {
        super(clientWorld, d, e, f,xd,yd,zd);
        this.x = d;
        this.y = e;
        this.z = f;
        this.velocityX = xd;
        this.velocityY = yd;
        this.velocityZ = zd;
        this.scale = 0.8f;
        this.maxAge = 10;
        this.setSpriteForAge(spriteProvider);
        this.red = 1;
        this.green = 1f;
        this.blue = 1f;
        this.angle = (float) (Math.random()*Math.PI*2f);
        this.lastAngle = this.angle;

    }

    @Override
    public void tick() {
        super.tick();
        this.lastAngle = this.angle;
        this.angle += (1-((float) age /maxAge))/2f;
        this.scale += (1-((float) (age+4)/(maxAge+4)))/12;
        this.alpha = 1-((float) age /maxAge);
    }

    @Override
    public void render(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        Quaternionf quaternionf = new Quaternionf();
        quaternionf.rotationYXZ(0,-1.57f,angle);
        quaternionf.rotateX((age+tickDelta)/4f);
        this.render(vertexConsumer, camera, quaternionf, tickDelta);
        quaternionf.rotationYXZ((float)(-Math.PI), 1.57f, -angle);
        quaternionf.rotateX((-age-tickDelta)/4f);
        this.render(vertexConsumer, camera, quaternionf, tickDelta);
    }

    @Override
    protected int getBrightness(float tint) {
        return 254;
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }
    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleFactory<SimpleParticleType> {
        private final SpriteProvider sprites;

        public Factory(SpriteProvider spriteSet) {
            this.sprites = spriteSet;
        }

        public Particle createParticle(SimpleParticleType particleType, ClientWorld level, double x, double y, double z,
                                       double dx, double dy, double dz) {
            return new YipperParticle(level, x, y, z, this.sprites, dx, dy, dz);
        }
    }
}
