package net.hazen.elemental_synergies.Mixins.ScrollModel;

import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.hazen.elemental_synergies.ElementalSynergies;
import net.hazen.elemental_synergies.Spells.ESSpellRegistries;
import net.hazen.hazennstuff.HazenNStuff;
import net.minecraft.resources.ResourceLocation;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ScrollTextureRegistry {

    private static final Map<ResourceLocation, ResourceLocation> SPELL_MODELS =
            new LinkedHashMap<>();

    private ScrollTextureRegistry() {
    }

    public static void register() {
        SPELL_MODELS.clear();


        /*
        *** Brimstone
         */
        registerSpell(ESSpellRegistries.BRIMSTONE_HELLBLAST.get(), "item/scroll_brimstone");
        registerSpell(ESSpellRegistries.BRIMFLAME_BOLT.get(), "item/scroll_brimstone");

        /*
        *** Profane
         */

        registerSpell(ESSpellRegistries.HOLY_BLAST.get(), "item/scroll_profane");
        //registerSpell(ESSpellRegistries.BRIMFLAME_BOLT.get(), "item/scroll_brimstone");

        /*
        *** Plasma
         */


    }

    private static void registerSpell(
            AbstractSpell spell,
            String modelPath
    ) {
        ResourceLocation spellId = spell.getSpellResource();

        ResourceLocation modelLocation =
                ResourceLocation.fromNamespaceAndPath(
                        ElementalSynergies.MOD_ID,
                        modelPath
                );

        SPELL_MODELS.put(spellId, modelLocation);
    }

    public static ResourceLocation getModel(ResourceLocation spellId) {
        return SPELL_MODELS.get(spellId);
    }

    public static Map<ResourceLocation, ResourceLocation> getRegisteredModels() {
        return Collections.unmodifiableMap(SPELL_MODELS);
    }
}