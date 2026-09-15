package net.hazen.elemental_synergies.Mixins.ScrollModel;

import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ModelEvent;

public final class ROACWScrollModelEvents {

    private ROACWScrollModelEvents() {
    }

    public static void register(IEventBus modEventBus) {
        modEventBus.addListener(
                ROACWScrollModelEvents::registerAdditionalModels
        );
    }

    private static void registerAdditionalModels(
            ModelEvent.RegisterAdditional event
    ) {
        ScrollTextureRegistry.register();

        for (ResourceLocation modelLocation :
                ScrollTextureRegistry.getRegisteredModels().values()) {

            event.register(ModelResourceLocation.inventory(modelLocation));
        }
    }
}