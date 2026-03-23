package com.abduljabar.addon_0032;

import com.abduljabar.addon_0032.registry.ModSpellRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Addon0032Main.MODID)
public class Addon0032Main {

    public static final String MODID = "addon_0032_iss";

    public Addon0032Main() {
        ModSpellRegistry.SPELLS.register(
            FMLJavaModLoadingContext.get().getModEventBus()
        );
    }
}