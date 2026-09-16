package net.hazen.elemental_synergies.Registries;

import net.hazen.elemental_synergies.ElementalSynergies;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ESCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElementalSynergies.MOD_ID);

    public static final Supplier<CreativeModeTab> SYNERGIZED_EQUIPMENT = CREATIVE_MODE_TAB.register("synergized_equipment",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ESItemRegistry.CLOUDMASTER_CROWN.get()))
                    .title(Component.translatable("creativetab.elemental_synergies.synergized_equipment"))
                    .displayItems((itemDisplayParameters, output) -> {


                        /*
                        *** Armor
                         */

                        //Cloudmaster Armor
                        output.accept(ESItemRegistry.CLOUDMASTER_CROWN.get());
                        output.accept(ESItemRegistry.CLOUDMASTER_HAT.get());
                        output.accept(ESItemRegistry.CLOUDMASTER_CHESTPLATE.get());
                        output.accept(ESItemRegistry.CLOUDMASTER_LEGGINGS.get());
                        output.accept(ESItemRegistry.CLOUDMASTER_BOOTS.get());

                        //Aerospec Armor
                        output.accept(ESItemRegistry.AEROSPEC_CROWN.get());
                        output.accept(ESItemRegistry.AEROSPEC_HELM.get());
                        output.accept(ESItemRegistry.AEROSPEC_HAT.get());
                        output.accept(ESItemRegistry.AEROSPEC_CHESTPLATE.get());
                        output.accept(ESItemRegistry.AEROSPEC_ROBES.get());
                        output.accept(ESItemRegistry.AEROSPEC_LEGGINGS.get());
                        output.accept(ESItemRegistry.AEROSPEC_BOOTS.get());

                        //Titan Armor
                        output.accept(ESItemRegistry.TITAN_HELMET.get());
                        output.accept(ESItemRegistry.TITAN_CHESTPLATE.get());
                        output.accept(ESItemRegistry.TITAN_LEGGINGS.get());
                        output.accept(ESItemRegistry.TITAN_BOOTS.get());

                        //Soul Flame Armor
                        output.accept(ESItemRegistry.SOUL_FLAME_HELMET.get());
                        output.accept(ESItemRegistry.SOUL_FLAME_CHESTPLATE.get());
                        output.accept(ESItemRegistry.SOUL_FLAME_LEGGINGS.get());
                        output.accept(ESItemRegistry.SOUL_FLAME_BOOTS.get());

                        //Soul Flame Armor
                        output.accept(ESItemRegistry.CATACLYSM_HELMET.get());
                        output.accept(ESItemRegistry.CATACLYSM_CHESTPLATE.get());
                        output.accept(ESItemRegistry.CATACLYSM_LEGGINGS.get());
                        output.accept(ESItemRegistry.CATACLYSM_BOOTS.get());

                        //Soul Flame Armor
                        output.accept(ESItemRegistry.EXO_MECH_HELMET.get());
                        output.accept(ESItemRegistry.EXO_MECH_CHESTPLATE.get());
                        output.accept(ESItemRegistry.EXO_MECH_LEGGINGS.get());
                        output.accept(ESItemRegistry.EXO_MECH_BOOTS.get());

                        //Maledictus Armor
                        output.accept(ESItemRegistry.MALEDICTUS_HELMET.get());
                        output.accept(ESItemRegistry.MALEDICTUS_CHESTPLATE.get());
                        output.accept(ESItemRegistry.MALEDICTUS_LEGGINGS.get());
                        output.accept(ESItemRegistry.MALEDICTUS_BOOTS.get());

                        //Scylla Armor
                        output.accept(ESItemRegistry.SCYLLA_HELMET.get());
                        output.accept(ESItemRegistry.SCYLLA_CHESTPLATE.get());
                        output.accept(ESItemRegistry.SCYLLA_LEGGINGS.get());
                        output.accept(ESItemRegistry.SCYLLA_BOOTS.get());

                        // Ignis Armor
                        output.accept(ESItemRegistry.IGNIS_HELMET.get());
                        output.accept(ESItemRegistry.IGNIS_CHESTPLATE.get());
                        output.accept(ESItemRegistry.IGNIS_LEGGINGS.get());
                        output.accept(ESItemRegistry.IGNIS_BOOTS.get());

                        // Onyx Armor
                        output.accept(ESItemRegistry.ONYX_HELMET.get());
                        output.accept(ESItemRegistry.ONYX_CHESTPLATE.get());
                        output.accept(ESItemRegistry.ONYX_LEGGINGS.get());
                        output.accept(ESItemRegistry.ONYX_BOOTS.get());

                        /*
                        *** Ascended Tier
                         */

                        // Providence Armor
                        output.accept(ESItemRegistry.PROVIDENCE_HELMET.get());
                        output.accept(ESItemRegistry.PROVIDENCE_CHESTPLATE.get());
                        output.accept(ESItemRegistry.PROVIDENCE_LEGGINGS.get());
                        output.accept(ESItemRegistry.PROVIDENCE_BOOTS.get());

                        // Providence Armor
                        output.accept(ESItemRegistry.SUPREME_CALAMITAS_HELMET.get());
                        output.accept(ESItemRegistry.SUPREME_CALAMITAS_CHESTPLATE.get());
                        output.accept(ESItemRegistry.SUPREME_CALAMITAS_LEGGINGS.get());
                        output.accept(ESItemRegistry.SUPREME_CALAMITAS_BOOTS.get());


                        /*
                        *** Cosmetics
                         */

                        // Synthesizer V
                        output.accept(ESItemRegistry.SYNTHESIZER_V_HELMET.get());
                        output.accept(ESItemRegistry.SYNTHESIZER_V_CHESTPLATE.get());
                        output.accept(ESItemRegistry.SYNTHESIZER_V_LEGGINGS.get());
                        output.accept(ESItemRegistry.SYNTHESIZER_V_BOOTS.get());

                        // Utau
                        output.accept(ESItemRegistry.UTAU_HELMET.get());
                        output.accept(ESItemRegistry.UTAU_CHESTPLATE.get());
                        output.accept(ESItemRegistry.UTAU_LEGGINGS.get());
                        output.accept(ESItemRegistry.UTAU_BOOTS.get());

                        // Project Sekai
                        output.accept(ESItemRegistry.PROJECT_SEKAI_HELMET.get());
                        output.accept(ESItemRegistry.PROJECT_SEKAI_CHESTPLATE.get());
                        output.accept(ESItemRegistry.PROJECT_SEKAI_LEGGINGS.get());
                        output.accept(ESItemRegistry.PROJECT_SEKAI_BOOTS.get());

                        // Rotten Girl
                        output.accept(ESItemRegistry.ROTTEN_GIRL_HELMET.get());
                        output.accept(ESItemRegistry.ROTTEN_GIRL_CHESTPLATE.get());
                        output.accept(ESItemRegistry.ROTTEN_GIRL_LEGGINGS.get());
                        output.accept(ESItemRegistry.ROTTEN_GIRL_BOOTS.get());

                        // Neru
                        output.accept(ESItemRegistry.NERU_HELMET.get());
                        output.accept(ESItemRegistry.NERU_CHESTPLATE.get());
                        output.accept(ESItemRegistry.NERU_LEGGINGS.get());
                        output.accept(ESItemRegistry.NERU_BOOTS.get());


                        /*
                        *** Weapons
                         */

                        /*
                        *** Ascended
                         */

                        // Excelsior
                        output.accept(ESItemRegistry.EXCELSIOR.get());

                        // Catastrophe
                        output.accept(ESItemRegistry.CATASTROPHE.get());

                        // Murasama
                        output.accept(ESItemRegistry.MURASAMA.get());

                        // Dual Edged Plasma Spear
                        output.accept(ESItemRegistry.DUAL_EDGED_PLASMA_SPEAR.get());

                        /*
                        *** Fusions
                         */

                        // Carnage
                        output.accept(ESItemRegistry.CARNAGE.get());

                        // Consecrator
                        output.accept(ESItemRegistry.CONSECRATOR.get());

                        // Storm Seeker
                        output.accept(ESItemRegistry.STORMSEEKER.get());

                        /*
                        *** Special
                         */

                        // Violence
                        output.accept(ESItemRegistry.VIOLENCE.get());

                        // Executioner
                        output.accept(ESItemRegistry.EXECUTIONER.get());

                        /*
                        *** Shields
                         */
                        // Supreme Shield
                        output.accept(ESItemRegistry.SUPREME_SHIELD.get());

                        /*
                        *** Tools
                         */

                        /*
                        *** Staves
                         */

                        //Arcane Mace
                        output.accept(ESItemRegistry.ARCANE_MACE.get());

                        /*
                         *** Curios
                         */

                        //Charms
                        output.accept(ESItemRegistry.RING_OF_ACROPOLIS.get());
                        output.accept(ESItemRegistry.LUNAR_SHARD.get());
                        output.accept(ESItemRegistry.THE_SKYWARD_EMBLEM.get());

                        //Spellbooks


                        //Grimoire of Corruption
                        output.accept(ESItemRegistry.GRIMOIRE_OF_CORRUPTION.get());

                        output.accept(ESItemRegistry.GAUNTLETS_OF_IGNIS.get());



                    })
                    .build());

    public static final Supplier<CreativeModeTab> SYNERGIZED_MATERIALS = CREATIVE_MODE_TAB.register("synergized_materials",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ESItemRegistry.ZEPHYR_ESSENCE.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "synergized_equipment"))
                    .title(Component.translatable("creativetab.hazennstuff.hazennstuff_equipment"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ESItemRegistry.ZEPHYR_ESSENCE.get());
                        output.accept(ESItemRegistry.AERIALITE_FRAGMENT.get());
                        output.accept(ESItemRegistry.AERIALITE_INGOT.get());
                        output.accept(ESItemRegistry.CLUSTER.get());
                        output.accept(ESItemRegistry.BRIMSTONE_DEBRIS.get());
                        output.accept(ESItemRegistry.ECTOPLASM.get());
                        output.accept(ESItemRegistry.DIVINE_GEODE.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
