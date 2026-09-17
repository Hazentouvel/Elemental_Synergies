package net.hazen.elemental_synergies.Setup;

import net.hazen.elemental_synergies.Blocks.Fire.Brimstone.BrimstoneFireData;
import net.hazen.elemental_synergies.Blocks.Fire.Holy.HolyFireData;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;


@EventBusSubscriber
public class ESServerEvents {


    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (!(event.getEntity() instanceof LivingEntity living)) {
            return;
        }

        if (living.level().isClientSide()) {
            HolyFireData.clientTick(living);
            BrimstoneFireData.clientTick(living);
        } else {
            HolyFireData.serverTick(living);
            BrimstoneFireData.serverTick(living);
        }
    }
}