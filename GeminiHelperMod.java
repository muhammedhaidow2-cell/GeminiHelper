package com.geminihelper;

import com.geminihelper.entity.GeminiAssistantEntity;
import com.geminihelper.registry.ModEntities;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(GeminiHelperMod.MOD_ID)
public class GeminiHelperMod {
    public static final String MOD_ID = "geminihelper";

    public GeminiHelperMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModEntities.ENTITY_TYPES.register(modBus);
        modBus.addListener(this::registerAttributes);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.GEMINI_ASSISTANT.get(), GeminiAssistantEntity.createAttributes().build());
    }
}
