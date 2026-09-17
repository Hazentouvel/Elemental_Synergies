package net.hazen.elemental_synergies.Events;

import net.hazen.elemental_synergies.ESUtilities.ScrollTextureRegistry;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ModelEvent;

public final class ESScrollModelEvents {

    private ESScrollModelEvents() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(
                ESScrollModelEvents::registerAdditionalModels
        );
    }

    private static void registerAdditionalModels(
            ModelEvent.RegisterAdditional event
    ) {
        ScrollTextureRegistry.register();

        for (ResourceLocation modelLocation :
                ScrollTextureRegistry.getRegisteredModels().values()) {

            event.register(ModelResourceLocation.standalone(modelLocation));
        }
    }

}