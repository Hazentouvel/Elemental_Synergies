package net.hazen.elemental_synergies.Datagen;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import net.hazen.elemental_synergies.ElementalSynergies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ESTags {

    //Profane Sub-School Focus
    public static final TagKey<Item> PROFANE_FOCUS = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "focus/profane_focus").toString()));

    //Soul Flame Sub-School Focus
    public static final TagKey<Item> SOUL_FLAME_FOCUS = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "focus/soul_flame_focus").toString()));

    //Brimstone Sub-School Focus
    public static final TagKey<Item> BRIMSTONE_FOCUS = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "focus/brimstone_focus").toString()));


    public static final TagKey<Item> ASCENSION_HELMET = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "armors/ascension_helmet").toString()));
    public static final TagKey<Item> ASCENSION_CHESTPLATE = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "armors/ascension_chestplate").toString()));
    public static final TagKey<Item> ASCENSION_LEGGINGS = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "armors/ascension_leggings").toString()));
    public static final TagKey<Item> ASCENSION_BOOTS = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "armors/ascension_boots").toString()));


    public static final TagKey<Item> HYDRO_NORMALIZING_CURIO = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "curios/hydro_normalizing_curio").toString()));

    public static final TagKey<Item> HYDRO_ENHANCING_CURIO = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "curios/hydro_enhancing_curio").toString()));

    public static final TagKey<Item> LIGHTNING_ENHANCING_CURIO = ItemTags
            .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "curios/lightning_enhancing_curio").toString()));


    public static class Blocks {

        public static final TagKey<Block> HOLY_FIRE_BASE_BLOCK = BlockTags
                .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "holy_fire_base_block").toString()));

        public static final TagKey<Block> BRIMSTONE_FIRE_BASE_BLOCK = BlockTags
                .create(ResourceLocation.parse(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "brimstone_fire_base_block").toString()));

    }

    public static class EntityTypes {

        public static final TagKey<EntityType<?>> HOLY_FIRE_IMMUNE =
                TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "holy_fire_immune"));
        public static final TagKey<EntityType<?>> BRIMSTONE_FIRE_IMMUNE =
                TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "holy_fire_immune"));


        public static final TagKey<EntityType<?>> MIDAS_TOUCHED_IMMUNE =
                TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "mob_effects/midas_touched_immune"));



    }

    public static class Spells {

        public static final TagKey<AbstractSpell> IGNIS_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "ignis_spells"));
        public static final TagKey<AbstractSpell> MALEDICTUS_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "maledictus_spells"));
        public static final TagKey<AbstractSpell> SCYLLA_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "scylla_spells"));


        public static final TagKey<AbstractSpell> BRIMSTONE_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "brimstone_spells"));
        public static final TagKey<AbstractSpell> PROFANE_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "profane_spells"));
        public static final TagKey<AbstractSpell> PLASMA_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "plasma_spells"));
        public static final TagKey<AbstractSpell> HYDRO_SPELLS = TagKey.create(SpellRegistry.SPELL_REGISTRY_KEY, ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "hydro_spells"));

        public static boolean isSpellInTag(AbstractSpell spell, TagKey<AbstractSpell> tag) {
            return SpellRegistry.REGISTRY.getTag(tag)
                    .map(holderSet -> holderSet.contains(SpellRegistry.REGISTRY.wrapAsHolder(spell)))
                    .orElse(false);
        }
    }

    private static TagKey<Block> createTag (String name) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, name));

    }
}