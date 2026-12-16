package net.tigereye.hellishmaterials.registration;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;

public class HMBrewingRecipes {

    public static void register() {
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.AWKWARD, HMItems.BATET_GEM, HMItems.GUTS);
            builder.registerPotionRecipe(HMItems.GUTS, Items.REDSTONE, HMItems.LONG_GUTS);
            builder.registerPotionRecipe(HMItems.GUTS, Items.GLOWSTONE_DUST, HMItems.STRONG_GUTS);
            builder.registerPotionRecipe(HMItems.GUTS, Items.FERMENTED_SPIDER_EYE, HMItems.BLEEDING);
            builder.registerPotionRecipe(HMItems.LONG_GUTS, Items.FERMENTED_SPIDER_EYE, HMItems.LONG_BLEEDING);
            builder.registerPotionRecipe(HMItems.STRONG_GUTS, Items.FERMENTED_SPIDER_EYE, HMItems.STRONG_BLEEDING);
            builder.registerPotionRecipe(HMItems.BLEEDING, Items.REDSTONE, HMItems.LONG_BLEEDING);
            builder.registerPotionRecipe(HMItems.BLEEDING, Items.GLOWSTONE_DUST, HMItems.STRONG_BLEEDING);

            builder.registerPotionRecipe(Potions.AWKWARD, HMItems.LUSS_DUST, Potions.LUCK);
            builder.registerPotionRecipe(Potions.LUCK, Items.REDSTONE, HMItems.LONG_LUCK);
            builder.registerPotionRecipe(Potions.LUCK, Items.GLOWSTONE_DUST, HMItems.STRONG_LUCK);
            builder.registerPotionRecipe(Potions.LUCK, Items.FERMENTED_SPIDER_EYE, HMItems.UNLUCK);
            builder.registerPotionRecipe(HMItems.LONG_LUCK, Items.FERMENTED_SPIDER_EYE, HMItems.LONG_UNLUCK);
            builder.registerPotionRecipe(HMItems.STRONG_LUCK, Items.FERMENTED_SPIDER_EYE, HMItems.STRONG_UNLUCK);
            builder.registerPotionRecipe(HMItems.UNLUCK, Items.REDSTONE, HMItems.LONG_UNLUCK);
            builder.registerPotionRecipe(HMItems.UNLUCK, Items.GLOWSTONE_DUST, HMItems.STRONG_UNLUCK);
        });
    }
}
