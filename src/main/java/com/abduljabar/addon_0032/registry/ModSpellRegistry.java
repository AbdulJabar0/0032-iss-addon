package com.abduljabar.addon_0032.registry;

import com.abduljabar.addon_0032.Addon0032Main;
import com.abduljabar.addon_0032.spells.BloodStrikeSpell;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.minecraftforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModSpellRegistry {

    public static final DeferredRegister<AbstractSpell> SPELLS =
            DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, Addon0032Main.MODID);

    public static final Supplier<AbstractSpell> BLOOD_STRIKE_SPELL =
            SPELLS.register("blood_strike", BloodStrikeSpell::new);
}