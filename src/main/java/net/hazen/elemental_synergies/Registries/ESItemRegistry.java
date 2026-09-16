package net.hazen.elemental_synergies.Registries;


import net.hazen.elemental_synergies.ElementalSynergies;
import net.hazen.elemental_synergies.ESUtilities.ESRarities;
import net.hazen.elemental_synergies.Items.Armor.AscensionTier.Providence.ProvidenceArmorItem;
import net.hazen.elemental_synergies.Items.Armor.AscensionTier.SupremeCalamitas.SupremeCalamitasArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.Boss.Ignis.IgnisArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.Boss.Maledictus.MaledictusArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.Boss.Onyx.OnyxArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.Boss.Scylla.ScyllaArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.UniSchool.Cloudmaster.CloudmasterArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.UniSchool.Cloudmaster.Crown.CloudmasterCrownArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.UniSchool.Cloudmaster.Hat.CloudmasterHatArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.MultiSchool.Cataclysm.CataclysmArmorItem;
import net.hazen.elemental_synergies.Items.Armor.ParagonTier.MultiSchool.SoulFlame.SoulFlameArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.MultiSchool.Titan.TitanArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.UniSchool.Aerospec.AerospecArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.UniSchool.Aerospec.Crown.AerospecCrownArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.UniSchool.Aerospec.Helm.AerospecHelmArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.UniSchool.Aerospec.Mage.AerospecMageArmorItem;
import net.hazen.elemental_synergies.Items.Armor.PureTier.UniSchool.ExoMech.ExoMechArmorItem;
import net.hazen.elemental_synergies.Items.Armor.SchoolTier.Neru.AkitaNeruArmorItem;
import net.hazen.elemental_synergies.Items.Armor.SchoolTier.ProjectSekai.ProjectSekaiArmorItem;
import net.hazen.elemental_synergies.Items.Armor.SchoolTier.RottenGirl.RottenGirlArmorItem;
import net.hazen.elemental_synergies.Items.Armor.SchoolTier.SynthesizerV.SynthV2ArmorItem;
import net.hazen.elemental_synergies.Items.Armor.SchoolTier.Utau.UtauArmorItem;
import net.hazen.elemental_synergies.Items.Curios.Charms.LunarShardCurio;
import net.hazen.elemental_synergies.Items.Curios.Charms.RingOfAcropolisCurio;
import net.hazen.elemental_synergies.Items.Curios.Charms.TheSkywardEmblemCurio;
import net.hazen.elemental_synergies.Items.Curios.GauntletsOfIgnis.GauntletsOfIgnis;
import net.hazen.elemental_synergies.Items.Curios.Spellbooks.GrimoireOfCorruption.GrimoireOfCorruptionSpellbook;
import net.hazen.elemental_synergies.Items.Misc.Fire.BrimstoneIgniterItem;
import net.hazen.elemental_synergies.Items.Misc.Fire.HolyLighterItem;
import net.hazen.elemental_synergies.Items.Shields.SupremeShield.SupremeShield;
import net.hazen.elemental_synergies.Items.Staves.ArcaneMace.ArcaneMaceItem;
import net.hazen.elemental_synergies.Items.Weapons.Ascended.Catastrophe.Catastrophe;
import net.hazen.elemental_synergies.Items.Weapons.Ascended.DualEdgedPlasmaSpear.DualEdgedPlasmaSpear;
import net.hazen.elemental_synergies.Items.Weapons.Ascended.Murasama.Murasama;
import net.hazen.elemental_synergies.Items.Weapons.Fusions.Carnage.Carnage;
import net.hazen.elemental_synergies.Items.Weapons.Fusions.Consecrator.Consecrator;
import net.hazen.elemental_synergies.Items.Weapons.Special.Executioner.Executioner;
import net.hazen.elemental_synergies.Items.Weapons.Special.Violence.ViolenceItem;
import net.hazen.elemental_synergies.Items.Weapons.Ascended.Excelsior.Excelsior;
import net.hazen.elemental_synergies.Items.Weapons.Fusions.Stormseeker.StormseekerItem;
import net.hazen.hazentouvelib.Rarities.HLRarities;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Collection;

public class ESItemRegistry {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElementalSynergies.MOD_ID);

    /*
    *** Materials
     */


    // Zephyr Essence
    public static final DeferredItem<Item> ZEPHYR_ESSENCE = ITEMS.register("zephyr_essence",
            () -> new Item(new Item
                    .Properties()
                    .rarity(Rarity.EPIC)
                    .fireResistant())

    );

    // Cluster
    public static final DeferredItem<Item> CLUSTER = ITEMS.register("cluster",
            () -> new Item(new Item
                    .Properties()
                    .rarity(Rarity.EPIC)
                    .fireResistant())

    );

    // Aerialite Fragment
    public static final DeferredItem<Item> AERIALITE_FRAGMENT = ITEMS.register("aerialite_fragment",
            () -> new Item(new Item
                    .Properties()
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)
                    .rarity(Rarity.EPIC)
                    .fireResistant())
    );

    // Aerialite Ingot
    public static final DeferredItem<Item> AERIALITE_INGOT = ITEMS.register("aerialite_ingot",
            () -> new Item(new Item
                    .Properties()
                    .rarity(Rarity.EPIC)
                    .fireResistant())

    );

    // Brimstone Debris
    public static final DeferredItem<Item> BRIMSTONE_DEBRIS = ITEMS.register("brimstone_debris",
            () -> new Item(new Item
                    .Properties()
                    .rarity(Rarity.EPIC)
                    .fireResistant())

    );

    // Divine Geode
    public static final DeferredItem<Item> DIVINE_GEODE = ITEMS.register("divine_geode",
            () -> new Item(new Item
                    .Properties()
                    .rarity(Rarity.EPIC)
                    .fireResistant())

    );

    // Ectoplasm
    public static final DeferredItem<Item> ECTOPLASM = ITEMS.register("ectoplasm",
            () -> new Item(new Item
                    .Properties()
                    .rarity(Rarity.EPIC)
                    .fireResistant())

    );

    /*
    *** Misc`
     */

    // Brimstone Igniter
    public static final DeferredHolder<Item, Item> BRIMSTONE_IGNITER = ITEMS.register("brimstone_igniter",
            () -> new BrimstoneIgniterItem(new Item.Properties()
                    .stacksTo(1)
                    .fireResistant()
                    .rarity(HLRarities.FIRE_RARITY.getValue())
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
            )
    );

    // Holy Lighter
    public static final DeferredHolder<Item, Item> HOLY_LIGHTER = ITEMS.register("holy_lighter",
            () -> new HolyLighterItem(new Item.Properties()
                    .stacksTo(1)
                    .fireResistant()
                    .rarity(HLRarities.HOLY_RARITY.getValue())
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
            )
    );



    /*
    *** Weapons
     */

    /*
    *** Ascended
     */

    // Excelsior
    public static final DeferredHolder<Item, Item> EXCELSIOR = ITEMS.register("excelsior", Excelsior::new);

    // Catastrophe
    public static final DeferredHolder<Item, Item> CATASTROPHE = ITEMS.register("catastrophe", Catastrophe::new);

    // Dual Edged Plasma Spear
    public static final DeferredHolder<Item, Item> DUAL_EDGED_PLASMA_SPEAR = ITEMS.register("dual_edged_plasma_spear", DualEdgedPlasmaSpear::new);

    // Murasama
    public static final DeferredHolder<Item, Item> MURASAMA = ITEMS.register("murasama", Murasama::new);

    /*
    *** Fusions
     */

    // Carnage
    public static final DeferredHolder<Item, Item> CARNAGE = ITEMS.register("carnage", Carnage::new);

    // Consecrator
    public static final DeferredHolder<Item, Item> CONSECRATOR = ITEMS.register("consecrator", Consecrator::new);

    // Stormseeker
    public static final DeferredHolder<Item, Item> STORMSEEKER = ITEMS.register("stormseeker", StormseekerItem::new);

    /*
    *** Special
     */

    // Violence
    public static final DeferredHolder<Item, Item> VIOLENCE = ITEMS.register("violence", ViolenceItem::new);

    // Executioner
    public static final DeferredHolder<Item, Item> EXECUTIONER = ITEMS.register("the_executioner", Executioner::new);





    /*
    *** Shields
     */

    public static final DeferredItem<Item> SUPREME_SHIELD = ITEMS.register("supreme_shield",
            () -> new SupremeShield((new Item.Properties())
                    .stacksTo(1)
                    .rarity(Rarity.EPIC)
                    .fireResistant()
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
            )
    );


    /*
    *** Tools
     */

    /*
    *** Staves
     */

    // Arcane Mace
    public static final DeferredHolder<Item, Item> ARCANE_MACE = ITEMS.register("arcane_mace", ArcaneMaceItem::new);




    /*
    *** Curios
     */

    // Charms
    public static final DeferredItem <RingOfAcropolisCurio> RING_OF_ACROPOLIS = ITEMS.register("ring_of_acropolis", RingOfAcropolisCurio::new);
    public static final DeferredItem <LunarShardCurio> LUNAR_SHARD = ITEMS.register("lunar_shard", LunarShardCurio::new);
    public static final DeferredItem <TheSkywardEmblemCurio> THE_SKYWARD_EMBLEM = ITEMS.register("the_skyward_emblem", TheSkywardEmblemCurio::new);


    // Gauntlets of Ignis
    public static final DeferredItem <GauntletsOfIgnis> GAUNTLETS_OF_IGNIS = ITEMS.register("gauntlets_of_ignis", GauntletsOfIgnis::new);


    //Grimoire of Corruption
    public static final DeferredItem <GrimoireOfCorruptionSpellbook> GRIMOIRE_OF_CORRUPTION = ITEMS.register("grimoire_of_corruption", GrimoireOfCorruptionSpellbook::new);





    /*
     * Geckolib
     */

    //Cloudmaster Armor Set
    public static final DeferredHolder<Item, Item> CLOUDMASTER_CROWN = ITEMS.register("cloudmaster_crown", () -> new CloudmasterCrownArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .rarity(ESRarities.AEROMANCY_RARITY.getValue())
            .fireResistant()
            .durability(ArmorItem.Type.BOOTS.getDurability(86))
    ));

    public static final DeferredHolder<Item, Item> CLOUDMASTER_HAT = ITEMS.register("cloudmaster_hat", () -> new CloudmasterHatArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .rarity(ESRarities.AEROMANCY_RARITY.getValue())
            .fireResistant()
            .durability(ArmorItem.Type.BOOTS.getDurability(86))
    ));

    public static final DeferredHolder<Item, Item> CLOUDMASTER_CHESTPLATE = ITEMS.register("cloudmaster_chestplate", () -> new CloudmasterArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .stacksTo(1)
            .rarity(ESRarities.AEROMANCY_RARITY.getValue())
            .fireResistant()
            .durability(ArmorItem.Type.BOOTS.getDurability(86))
    ));

    public static final DeferredHolder<Item, Item> CLOUDMASTER_LEGGINGS = ITEMS.register("cloudmaster_leggings", () -> new CloudmasterArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .stacksTo(1)
            .rarity(ESRarities.AEROMANCY_RARITY.getValue())
            .fireResistant()
            .durability(ArmorItem.Type.BOOTS.getDurability(86))
    ));


    public static final DeferredHolder<Item, Item> CLOUDMASTER_BOOTS = ITEMS.register("cloudmaster_boots", () -> new CloudmasterArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .fireResistant()
            .durability(ArmorItem.Type.BOOTS.getDurability(86))
    ));


    //Aerospec Armor

    public static final DeferredHolder<Item, Item> AEROSPEC_CROWN = ITEMS.register("aerospec_crown", () -> new AerospecCrownArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> AEROSPEC_HELM = ITEMS.register("aerospec_helm", () -> new AerospecHelmArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> AEROSPEC_HAT = ITEMS.register("aerospec_hat", () -> new AerospecMageArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> AEROSPEC_CHESTPLATE = ITEMS.register("aerospec_chestplate", () -> new AerospecArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> AEROSPEC_ROBES = ITEMS.register("aerospec_robes", () -> new AerospecMageArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> AEROSPEC_LEGGINGS = ITEMS.register("aerospec_leggings", () -> new AerospecArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    public static final DeferredHolder<Item, Item> AEROSPEC_BOOTS = ITEMS.register("aerospec_boots", () -> new AerospecArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    // Maledictus Armor Set
    public static final DeferredHolder<Item, Item> MALEDICTUS_HELMET = ITEMS.register("maledictus_helmet", () -> new MaledictusArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> MALEDICTUS_CHESTPLATE = ITEMS.register("maledictus_chestplate", () -> new MaledictusArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> MALEDICTUS_LEGGINGS = ITEMS.register("maledictus_leggings", () -> new MaledictusArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));


    public static final DeferredHolder<Item, Item> MALEDICTUS_BOOTS = ITEMS.register("maledictus_boots", () -> new MaledictusArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));


    // Scylla Armor Set
    public static final DeferredHolder<Item, Item> SCYLLA_HELMET = ITEMS.register("scylla_helmet", () -> new ScyllaArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> SCYLLA_CHESTPLATE = ITEMS.register("scylla_chestplate", () -> new ScyllaArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> SCYLLA_LEGGINGS = ITEMS.register("scylla_leggings", () -> new ScyllaArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));


    public static final DeferredHolder<Item, Item> SCYLLA_BOOTS = ITEMS.register("scylla_boots", () -> new ScyllaArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    // Ignis Armor Set
    public static final DeferredHolder<Item, Item> IGNIS_HELMET = ITEMS.register("ignis_helmet", () -> new IgnisArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> IGNIS_CHESTPLATE = ITEMS.register("ignis_chestplate", () -> new IgnisArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> IGNIS_LEGGINGS = ITEMS.register("ignis_leggings", () -> new IgnisArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));


    public static final DeferredHolder<Item, Item> IGNIS_BOOTS = ITEMS.register("ignis_boots", () -> new IgnisArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    // Onyx Armor Set
    public static final DeferredHolder<Item, Item> ONYX_HELMET = ITEMS.register("onyx_helmet", () -> new OnyxArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> ONYX_CHESTPLATE = ITEMS.register("onyx_chestplate", () -> new OnyxArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));

    public static final DeferredHolder<Item, Item> ONYX_LEGGINGS = ITEMS.register("onyx_leggings", () -> new OnyxArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));


    public static final DeferredHolder<Item, Item> ONYX_BOOTS = ITEMS.register("onyx_boots", () -> new OnyxArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(96))
    ));



    //Titan Armor Set
    public static final DeferredHolder<Item, Item> TITAN_HELMET = ITEMS.register("titan_helmet", () -> new TitanArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> TITAN_CHESTPLATE = ITEMS.register("titan_chestplate", () -> new TitanArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> TITAN_LEGGINGS = ITEMS.register("titan_leggings", () -> new TitanArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    public static final DeferredHolder<Item, Item> TITAN_BOOTS = ITEMS.register("titan_boots", () -> new TitanArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));



    // Cataclysm Armor Set
    public static final DeferredHolder<Item, Item> CATACLYSM_HELMET = ITEMS.register("cataclysm_helmet", () -> new CataclysmArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> CATACLYSM_CHESTPLATE = ITEMS.register("cataclysm_chestplate", () -> new CataclysmArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> CATACLYSM_LEGGINGS = ITEMS.register("cataclysm_leggings", () -> new CataclysmArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    public static final DeferredHolder<Item, Item> CATACLYSM_BOOTS = ITEMS.register("cataclysm_boots", () -> new CataclysmArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));



    // Cataclysm Armor Set
    public static final DeferredHolder<Item, Item> EXO_MECH_HELMET = ITEMS.register("exo_mech_helmet", () -> new ExoMechArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> EXO_MECH_CHESTPLATE = ITEMS.register("exo_mech_chestplate", () -> new ExoMechArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> EXO_MECH_LEGGINGS = ITEMS.register("exo_mech_leggings", () -> new ExoMechArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    public static final DeferredHolder<Item, Item> EXO_MECH_BOOTS = ITEMS.register("exo_mech_boots", () -> new ExoMechArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    //Soul Flame

    public static final DeferredHolder<Item, Item> SOUL_FLAME_HELMET = ITEMS.register("soul_flame_helmet", () -> new SoulFlameArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.HELMET.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> SOUL_FLAME_CHESTPLATE = ITEMS.register("soul_flame_chestplate", () -> new SoulFlameArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> SOUL_FLAME_LEGGINGS = ITEMS.register("soul_flame_leggings", () -> new SoulFlameArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(64))
    ));

    public static final DeferredHolder<Item, Item> SOUL_FLAME_BOOTS = ITEMS.register("soul_flame_boots", () -> new SoulFlameArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
    ));


    /*
    *** Ascended
     */

    // Providence Armor Set
    public static final DeferredHolder<Item, Item> PROVIDENCE_HELMET = ITEMS.register("providence_helmet", () -> new ProvidenceArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));

    public static final DeferredHolder<Item, Item> PROVIDENCE_CHESTPLATE = ITEMS.register("providence_chestplate", () -> new ProvidenceArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));

    public static final DeferredHolder<Item, Item> PROVIDENCE_LEGGINGS = ITEMS.register("providence_leggings", () -> new ProvidenceArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));


    public static final DeferredHolder<Item, Item> PROVIDENCE_BOOTS = ITEMS.register("providence_boots", () -> new ProvidenceArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));

    // Calamitas Armor Set
    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_HELMET = ITEMS.register("supreme_calamitas_helmet", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))
    ));

    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_CHESTPLATE = ITEMS.register("supreme_calamitas_chestplate", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));

    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_LEGGINGS = ITEMS.register("supreme_calamitas_leggings", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));


    public static final DeferredHolder<Item, Item> SUPREME_CALAMITAS_BOOTS = ITEMS.register("supreme_calamitas_boots", () -> new SupremeCalamitasArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .durability(ArmorItem.Type.BOOTS.getDurability(128))

    ));



    /*
    *** Cosmetics
     */

    //Project Sekai [Marked for Deletion]

    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_HELMET = ITEMS.register("project_sekai_helmet", () -> new ProjectSekaiArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_CHESTPLATE = ITEMS.register("project_sekai_chestplate", () -> new ProjectSekaiArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_LEGGINGS = ITEMS.register("project_sekai_leggings", () -> new ProjectSekaiArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.LEGGINGS.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> PROJECT_SEKAI_BOOTS = ITEMS.register("project_sekai_boots", () -> new ProjectSekaiArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));

    //Rotten Girl [Marked for Deletion]

    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_HELMET = ITEMS.register("rotten_girl_helmet", () -> new RottenGirlArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_CHESTPLATE = ITEMS.register("rotten_girl_chestplate", () -> new RottenGirlArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_LEGGINGS = ITEMS.register("rotten_girl_leggings", () -> new RottenGirlArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> ROTTEN_GIRL_BOOTS = ITEMS.register("rotten_girl_boots", () -> new RottenGirlArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));

    //Synthesizer V [Marked for Deletion]

    public static final DeferredHolder<Item, Item> SYNTHESIZER_V_HELMET = ITEMS.register("synthv2_helmet", () -> new SynthV2ArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> SYNTHESIZER_V_CHESTPLATE = ITEMS.register("synthv2_chestplate", () -> new SynthV2ArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> SYNTHESIZER_V_LEGGINGS = ITEMS.register("synthv2_leggings", () -> new SynthV2ArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.LEGGINGS.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> SYNTHESIZER_V_BOOTS = ITEMS.register("synthv2_boots", () -> new SynthV2ArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));

    //Utau [Marked for Deletion]

    public static final DeferredHolder<Item, Item> UTAU_HELMET = ITEMS.register("utau_helmet", () -> new UtauArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.HELMET.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> UTAU_CHESTPLATE = ITEMS.register("utau_chestplate", () -> new UtauArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> UTAU_LEGGINGS = ITEMS.register("utau_leggings", () -> new UtauArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.LEGGINGS.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));
    public static final DeferredHolder<Item, Item> UTAU_BOOTS = ITEMS.register("utau_boots", () -> new UtauArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .stacksTo(1)
            .durability(ArmorItem.Type.BOOTS.getDurability(64))
            .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    ));

    //Neru [Marked for Deletion]

    public static final DeferredHolder<Item, Item> NERU_HELMET = ITEMS.register("neru_helmet", () -> new AkitaNeruArmorItem(ArmorItem.Type.HELMET, new Item.Properties()
            .stacksTo(1)
            .fireResistant()
            .durability(ArmorItem.Type.HELMET.getDurability(32))
    ));
    public static final DeferredHolder<Item, Item> NERU_CHESTPLATE = ITEMS.register("neru_chestplate", () -> new AkitaNeruArmorItem(ArmorItem.Type.CHESTPLATE, new Item.Properties()
            .stacksTo(1)
            .fireResistant()
            .durability(ArmorItem.Type.CHESTPLATE.getDurability(32))
    ));
    public static final DeferredHolder<Item, Item> NERU_LEGGINGS = ITEMS.register("neru_leggings", () -> new AkitaNeruArmorItem(ArmorItem.Type.LEGGINGS, new Item.Properties()
            .stacksTo(1)
            .fireResistant()
            .durability(ArmorItem.Type.LEGGINGS.getDurability(32))
    ));
    public static final DeferredHolder<Item, Item> NERU_BOOTS = ITEMS.register("neru_boots", () -> new AkitaNeruArmorItem(ArmorItem.Type.BOOTS, new Item.Properties()
            .stacksTo(1)
            .fireResistant()
            .durability(ArmorItem.Type.BOOTS.getDurability(32))
    ));



    public static Collection<DeferredHolder<Item, ? extends Item>> getESItems()
    {
        return ITEMS.getEntries();
    }

    public static void register(IEventBus eventBus)
    {
        ITEMS.register(eventBus);
    }
}
