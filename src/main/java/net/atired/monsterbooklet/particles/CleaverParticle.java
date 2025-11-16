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

public class CleaverParticle extends SpriteBillboardParticle {
    private SpriteProvider sprites;
    private int AMOUNT = 16;
    protected CleaverParticle(ClientWorld clientWorld, double d, double e, double f, SpriteProvider spriteProvider, double xd, double yd, double zd) {
        super(clientWorld, d, e, f,xd,yd,zd);
        this.x = d-0.5;
        this.y = e;
        this.z = f-0.5;
        this.velocityX = xd;
        this.velocityY = yd;
        this.velocityZ = zd;
        this.scale = 0.3f;
        this.maxAge = 10+(int)(Math.random()*5);
        this.sprites = spriteProvider;
        this.setSpriteForAge(spriteProvider);
        this.red = 1f;
        this.green = 0.9f;
        this.blue = 0.7f;
        this.angle = (float) (Math.random()*Math.PI*2f);
        this.lastAngle = this.angle;
    }

    @Override
    public void tick() {
        super.tick();
        this.lastAngle = this.angle;
        this.angle += (1-((float) age /maxAge))/1.8f;
        this.scale += (0.8f-((float) (age+2)/(maxAge+2)))/2f;

        this.setSpriteForAge(this.sprites);
    }

    @Override
    public void render(VertexConsumer vertexConsumer, Camera camera, float tickDelta) {
        this.setSpriteForAge(this.sprites);
        Quaternionf quaternionf = new Quaternionf();
        Vec3d firstDir = new Vec3d(1,0,0).multiply(0.25f,0,0).multiply(scale);
        Vec3d dir = new Vec3d(-0.25,0,0.5).rotateY(angle);
        float angles = ((AMOUNT-2.0f)*3.14f)/(float)AMOUNT;
        for (int i = 0; i < AMOUNT/2; i++) {

            float angled = ((float) i*2.0f/(AMOUNT));

            dir = dir.add(firstDir.rotateY((float)(Math.PI)*angled+angle));
            float x1 = MathHelper.lerp((float) i /(AMOUNT/2.0f),getMinU(),getMaxU());
            float x2 = MathHelper.lerp((float) (i+1) /(AMOUNT/2.0f),getMinU(),getMaxU());
            float sinusd = (float) Math.pow(Math.sin(angles),8/AMOUNT);
            quaternionf.rotationYXZ((float)(Math.PI)*(angled+2.0f/AMOUNT)+angle,0,0);
            this.thing(vertexConsumer, camera, quaternionf, tickDelta,(dir),x1,x2);
            quaternionf.rotationYXZ((float)(Math.PI)*(angled+1)+angle,0,0);
            this.thing(vertexConsumer, camera, quaternionf, tickDelta,(dir),x2,x1);

        }

    }
    protected void thing(VertexConsumer vertexConsumer, Camera camera, Quaternionf quaternionf, float f,Vec3d vec3d2,float x1,float x2) {
        Vec3d vec3d = camera.getPos();
        float g = (float)(MathHelper.lerp((double)f, this.lastX, this.x) - vec3d.getX()+vec3d2.getX());
        float h = (float)(MathHelper.lerp((double)f, this.lastY, this.y) - vec3d.getY());
        float i = (float)(MathHelper.lerp((double)f, this.lastZ, this.z) - vec3d.getZ()+vec3d2.getZ());
        this.method_60374(vertexConsumer, quaternionf, g, h, i, f,x1,x2);
    }
    protected void method_60374(VertexConsumer vertexConsumer, Quaternionf quaternionf, float f, float g, float h, float i,float x1,float x2) {
        float j = this.getSize(i);
        float k = x1;
        float l = x2;
        float m = this.getMinV();
        float n = this.getMaxV();
        int o = this.getBrightness(i);
        float angles = ((AMOUNT-2.0f)*3.14f)/(float)AMOUNT;
        float sinusd = 0.25f;
        this.method_60375(vertexConsumer, quaternionf, f, g, h, sinusd, -1f, j, l, n, o);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, sinusd, 1F, j, l, m, o);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, 0, 1F, j, k, m, o);
        this.method_60375(vertexConsumer, quaternionf, f, g, h, 0, -1f, j, k, n, o);
    }

    private void method_60375(VertexConsumer vertexConsumer, Quaternionf quaternionf, float f, float g, float h, float i, float j, float k, float l, float m, int n) {
        Vector3f vector3f = (new Vector3f(i, j, 0.0F).mul(k,0.1f,k).rotate(quaternionf).add(f, g, h));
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
            return new CleaverParticle(level, x, y, z, this.sprites, dx, dy, dz);
        }
    }
}
