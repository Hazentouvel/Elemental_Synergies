package net.hazen.elemental_synergies.Data;

import net.hazen.elemental_synergies.Blocks.Fire.Brimstone.BrimstoneFireData;
import net.hazen.elemental_synergies.Blocks.Fire.Holy.HolyFireData;
import net.hazen.elemental_synergies.ElementalSynergies;
import net.hazen.hazentouvelib.HazentouveLib;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ESDataAttachments {

    private static final DeferredRegister<AttachmentType<?>> REGISTER = DeferredRegister.create(
        NeoForgeRegistries.Keys.ATTACHMENT_TYPES, ElementalSynergies.MOD_ID);

    public static void register(IEventBus bus) {
        REGISTER.register("holy_fire", () -> HolyFireData.ATTACHMENT);
        REGISTER.register("brimstone_fire", () -> BrimstoneFireData.ATTACHMENT);
        REGISTER.register(bus);
    }

}