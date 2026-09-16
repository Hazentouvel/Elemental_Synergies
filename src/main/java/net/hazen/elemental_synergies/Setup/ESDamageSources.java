package net.hazen.elemental_synergies.Setup;

import net.hazen.elemental_synergies.Blocks.Fire.Brimstone.BrimstoneFireData;
import net.hazen.elemental_synergies.Blocks.Fire.Holy.HolyFireData;
import net.hazen.elemental_synergies.ESUtilities.ESSpellDamageSource;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber
public class ESDamageSources {

    @SubscribeEvent
    public static void postHitEffects(LivingDamageEvent.Post event) {

        var damageSource = event.getSource();

        if (damageSource instanceof ESSpellDamageSource spellDamageSource
                && spellDamageSource.hasPostHitEffects()) {

            var target = event.getEntity();

            if (spellDamageSource.getHolyFireTime() > 0) {

                HolyFireData.addHolyFireTicks(target, spellDamageSource.getHolyFireTime());
            }
        }
        if (damageSource instanceof ESSpellDamageSource spellDamageSource
                && spellDamageSource.hasPostHitEffects()) {

            var target = event.getEntity();

            if (spellDamageSource.getBrimstoneFireTime() > 0) {

                BrimstoneFireData.addBrimstoneFireTicks(target, spellDamageSource.getBrimstoneFireTime());
            }
        }
    }
}