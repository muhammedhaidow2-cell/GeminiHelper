package com.geminihelper.registry;

import com.geminihelper.GeminiHelperMod;
import com.geminihelper.entity.GeminiAssistantEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, GeminiHelperMod.MOD_ID);

    public static final RegistryObject<EntityType<GeminiAssistantEntity>> GEMINI_ASSISTANT =
            ENTITY_TYPES.register("gemini_assistant", () -> EntityType.Builder
                    .of(GeminiAssistantEntity::new, MobCategory.CREATURE)
                    .sized(0.6F, 1.8F)
                    .build(new ResourceLocation(GeminiHelperMod.MOD_ID, "gemini_assistant").toString()));
}
