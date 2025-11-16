package net.atired.monsterbooklet.particles;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class SnipperParticle extends SpriteBillboardParticle {
    private SpriteProvider sprites;
    protected SnipperParticle(ClientWorld clientWorld, double d, double e, double f, SpriteProvider spriteProvider, double xd, double yd, double zd) {
        super(clientWorld, d, e, f,xd,yd,zd);
        this.x = d;
        this.y = e;
        this.z = f;
        this.velocityX = xd;
        this.velocityY = yd;
        this.velocityZ = zd;
        this.scale = 0.3f;
        this.maxAge = 15;
        this.sprites = spriteProvider;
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
        this.scale += (0.6f-((float) (age+2)/(maxAge+2)))/4f;
        this.alpha = Math.min(1.8f-((float) age /maxAge)*1.8f,1.0f);
        this.setSpriteForAge(this.sprites);
    }

    @Override
    public void render(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        Quaternionf quaternionf = new Quaternionf();
        for (int i = 0; i < 4; i++) {
            float angled = (i/2.0f);
            quaternionf.rotationYXZ((float)(Math.PI)*angled+angle,0,0);
            this.thing(vertexConsumer, camera, quaternionf, tickDelta,new Vec3d(0,0,0.5f).rotateY((float)(Math.PI)*angled+angle));
            quaternionf.rotationYXZ((float)(-Math.PI)*angled+angle,0,0);
            this.thing(vertexConsumer, camera, quaternionf, tickDelta,new Vec3d(0,0,0.5f).rotateY((float)(Math.PI)*angled+angle));
        }

    }
    protected void thing(VertexConsumer vertexConsumer, Camera camera, Quaternionf quaternionf, float f,Vec3d vec3d2) {
        Vec3d vec3d = camera.getPos();
        float g = (float)(MathHelper.lerp((double)f, this.lastX, this.x) - vec3d.getX()+vec3d2.getX());
        float h = (float)(MathHelper.lerp((double)f, this.lastY, this.y) - vec3d.getY());
        float i = (float)(MathHelper.lerp((double)f, this.lastZ, this.z) - vec3d.getZ()+vec3d2.getZ());
        this.method_60374(vertexConsumer, quaternionf, g, h, i, f);
    }
    protected void method_60374(VertexConsumer vertexConsumer, Quaternionf quaternionf, float f, float g, float h, float i) {
        float j = this.getSize(i);
        float k = this.getMinU();
        float l = this.getMaxU();
        float m = this.getMinV();
        float n = this.getMaxV();
        int o = this.getBrightness(i);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, 1.0F, -0.2f, j, l, n, o);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, 1.0F, 2.8F, j, l, m, o);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, -1.0F, 2.8F, j, k, m, o);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, -1.0F, -0.2f, j, k, n, o);
    }

    private void method_60375(VertexConsumer vertexConsumer, Quaternionf quaternionf, float f, float g, float h, float i, float j, float k, float l, float m, int n) {
        Vector3f vector3f = (new Vector3f(i, j, 0.0F)).mul(0.5f,k,0.5f).rotate(quaternionf).add(f, g, h);
        vertexConsumer.vertex(vector3f.x(), vector3f.y(), vector3f.z()).texture(l, m).color(this.red, this.green, this.blue, this.alpha).light(n);
    }
    @Override
    protected int getBrightness(float tint) {
        return super.getBrightness(tint);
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
            return new SnipperParticle(level, x, y, z, this.sprites, dx, dy, dz);
        }
    }
}
