package net.atired.monsterbooklet.init;

import net.atired.monsterbooklet.MonsterBooklet;
import net.atired.monsterbooklet.effects.AccelerativeEffect;
import net.atired.monsterbooklet.effects.BroiledEffect;
import net.atired.monsterbooklet.effects.SustainingEffect;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public class MBstatusEffects {
    public static final RegistryEntry<StatusEffect> SUSTAINING_EFFECT;
    public static final RegistryEntry<StatusEffect> ACCELERANT_EFFECT;
    public static final RegistryEntry<StatusEffect> BRAZIER_EFFECT;
    public static void init(){

    }
    static {
        SUSTAINING_EFFECT = Registry.registerReference(Registries.STATUS_EFFECT, MonsterBooklet.id("sustaining"), new SustainingEffect());
        ACCELERANT_EFFECT = Registry.registerReference(Registries.STATUS_EFFECT, MonsterBooklet.id("accelerant"), new AccelerativeEffect());
        BRAZIER_EFFECT = Registry.registerReference(Registries.STATUS_EFFECT, MonsterBooklet.id("brazier"), new BroiledEffect());

    }
}
