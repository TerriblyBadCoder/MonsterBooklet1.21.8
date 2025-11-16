package net.atired.monsterbooklet.effects;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;

import java.util.List;

public interface BurnOffEffect {
    List<RegistryEntry<StatusEffect>> getStatusBurnOff();
}
