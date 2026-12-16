package net.tigereye.hellishmaterials.registration;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tigereye.hellishmaterials.HellishMaterials;
import net.tigereye.hellishmaterials.entity.FlaskOfVaporousVuldEntity;

public class HMEntities {

    public static final EntityType<FlaskOfVaporousVuldEntity> FLASK_OF_VAPOROUS_VULD_ENTITY = Registry.register(
            Registries.ENTITY_TYPE,
            Identifier.of(HellishMaterials.MODID, "flask_of_vaporous_vuld"),
            EntityType.Builder.<FlaskOfVaporousVuldEntity>create(FlaskOfVaporousVuldEntity::new, SpawnGroup.MISC)
                    .dimensions(0.25F, 0.25F) // dimensions in Minecraft units of the projectile
                    .maxTrackingRange(4).trackingTickInterval(10) // necessary for all thrown projectiles (as it prevents it from breaking, lol)
                    .build(HellishMaterials.MODID + ":flask_of_vaporous_vuld")
    );

    public static void register(){

    }
}
