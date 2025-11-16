package net.atired.monsterbooklet.init;

import net.atired.monsterbooklet.MonsterBooklet;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class MBpotionInit {
    public static final Potion STRONG_ACCELERANT_POTION =
            Registry.register(
                    Registries.POTION,
                    MonsterBooklet.id("strong_accelerant"),
                    new Potion("accelerant",
                            new StatusEffectInstance(
                                    MBstatusEffects.ACCELERANT_EFFECT,
                                    900,
                                    1)));
    public static final Potion LONG_ACCELERANT_POTION =
            Registry.register(
                    Registries.POTION,
                    MonsterBooklet.id("long_accelerant"),
                    new Potion("accelerant",
                            new StatusEffectInstance(
                                    MBstatusEffects.ACCELERANT_EFFECT,
                                    1200*8,
                                    0)));
    public static final Potion LONG_BRAZIER_POTION =
            Registry.register(
                    Registries.POTION,
                    MonsterBooklet.id("long_brazier"),
                    new Potion("brazier",
                            new StatusEffectInstance(
                                    MBstatusEffects.BRAZIER_EFFECT,
                                    4800,
                                    0)));
    public static final Potion ACCELERANT_POTION =
            Registry.register(
                    Registries.POTION,
                    MonsterBooklet.id("accelerant"),
                    new Potion("accelerant",
                            new StatusEffectInstance(
                                    MBstatusEffects.ACCELERANT_EFFECT,
                                    3600,
                                    0)));
    public static final Potion BRAZIER_POTION =
            Registry.register(
                    Registries.POTION,
                    MonsterBooklet.id("brazier"),
                    new Potion("brazier",
                            new StatusEffectInstance(
                                    MBstatusEffects.BRAZIER_EFFECT,
                                    1800,
                                    0)));
    public static void init(){

    }
}
