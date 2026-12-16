package net.tigereye.hellishmaterials.registration;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.NetherPlacedFeatures;
import net.minecraft.world.gen.feature.PlacedFeature;
import net.tigereye.hellishmaterials.HellishMaterials;
import net.tigereye.hellishmaterials.worldgen.BatetCrystalFeature;

public class HMFeatures {

    public static final Feature<DefaultFeatureConfig> BATET_CRYSTAL = new BatetCrystalFeature(DefaultFeatureConfig.CODEC);

    //placement is defined in data/hellish-materials/worldgen/placed_feature/batet_crystal.json.
    //its rarity is tuned so that successful crystals are about half as common as successful glowstone clusters
    public static final RegistryKey<PlacedFeature> BATET_CRYSTAL_PLACED =
            RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(HellishMaterials.MODID, "batet_crystal"));

    public static void register() {
        Registry.register(Registries.FEATURE, Identifier.of(HellishMaterials.MODID, "batet_crystal"), BATET_CRYSTAL);

        //generate in every biome that generates glowstone
        BiomeModifications.addFeature(context -> context.hasPlacedFeature(NetherPlacedFeatures.GLOWSTONE),
                GenerationStep.Feature.UNDERGROUND_DECORATION, BATET_CRYSTAL_PLACED);
    }
}
