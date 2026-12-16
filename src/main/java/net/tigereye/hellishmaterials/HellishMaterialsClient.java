package net.tigereye.hellishmaterials;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.tigereye.hellishmaterials.entity.FlaskOfVaporousVuldEntityRenderer;
import net.tigereye.hellishmaterials.items.luss.Luckstone;
import net.tigereye.hellishmaterials.registration.HMEntities;
import net.tigereye.hellishmaterials.registration.HMGUI;
import net.tigereye.hellishmaterials.registration.HMItems;

public class HellishMaterialsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        HMGUI.register();
        BlockRenderLayerMap.INSTANCE.putBlock(HMItems.VAPOROUS_VULD, RenderLayer.getCutout());

        ModelPredicateProviderRegistry.register(HMItems.LUCKSTONE, Identifier.ofVanilla("luck"), (itemStack, clientWorld, livingEntity, seed) -> {
            float luck = Luckstone.getDisplayTier(itemStack);
            if(HellishMaterials.DEBUG) {
                System.out.println("Luckstone Diplay: " + luck/5);
            }
            return luck/5;
        });

        // Spawning is handled by the vanilla entity spawn packet, since the entity type is registered.
        EntityRendererRegistry.register(HMEntities.FLASK_OF_VAPOROUS_VULD_ENTITY, FlaskOfVaporousVuldEntityRenderer::new);
    }
}
