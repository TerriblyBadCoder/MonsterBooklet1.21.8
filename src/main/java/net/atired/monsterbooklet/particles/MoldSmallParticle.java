package net.atired.monsterbooklet.particles;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;

public class MoldSmallParticle extends SpriteBillboardParticle {
    protected MoldSmallParticle(ClientWorld clientWorld, double d, double e, double f, SpriteProvider spriteProvider, double xd, double yd, double zd) {
        super(clientWorld, d, e, f,xd,yd,zd);
        this.x = d;
        this.y = e;
        this.z = f;
        this.velocityX = xd;
        this.velocityY = -0.05;
        this.velocityZ = zd;
        this.gravityStrength = -1.7f;
        this.velocityMultiplier = 0.6f;
        this.scale = 0.1f+(float)Math.random()*0.1f;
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
        this.angle += (1-((float) age /maxAge))/32f;
        this.scale += (1-((float) (age+4)/(maxAge+4)))/12;
        this.alpha = 1-((float) age /maxAge);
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
            return new MoldSmallParticle(level, x, y, z, this.sprites, dx, dy, dz);
        }
    }
}
