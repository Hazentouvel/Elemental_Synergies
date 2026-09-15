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

    private static final Map<AbstractSpell, ResourceLocation> SPELL_MODELS =
            new LinkedHashMap<>();

    private ScrollTextureRegistry() {
    }

    public static void register() {
        SPELL_MODELS.clear();


        /*
        *** Brimstone
         */
        registerSpell(ESSpellRegistries.BRIMSTONE_HELLBLAST.get(), "item/brimstone_");
        registerSpell(ESSpellRegistries.BRIMFLAME_BOLT.get(), "item/scroll_plague");

        /*
        *** Profane
         */

        registerSpell(ESSpellRegistries.HOLY_BLAST.get(), "item/brimstone_");
        registerSpell(ESSpellRegistries.BRIMFLAME_BOLT.get(), "item/scroll_plague");

        /*
        *** Plasma
         */


    }

    private static void registerSpell(AbstractSpell spellId, String modelPath) {
        ResourceLocation modelLocation = ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, modelPath);

        SPELL_MODELS.put(spellId, modelLocation);
    }

    private static void registerSoulSpell(AbstractSpell spellId, String modelPath) {
        ResourceLocation modelLocation = ResourceLocation.fromNamespaceAndPath(HazenNStuff.MOD_ID, modelPath);

        SPELL_MODELS.put(spellId, modelLocation);
    }

    public static ResourceLocation getModel(ResourceLocation spellId) {
        return SPELL_MODELS.get(spellId);
    }

    public static Map<AbstractSpell, ResourceLocation> getRegisteredModels() {
        return Collections.unmodifiableMap(SPELL_MODELS);
    }
}