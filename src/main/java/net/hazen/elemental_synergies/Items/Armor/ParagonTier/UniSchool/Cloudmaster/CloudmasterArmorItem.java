package net.hazen.elemental_synergies.Items.Armor.ParagonTier.UniSchool.Cloudmaster;

import com.snackpirate.aeromancy.spells.AASpells;
import io.redspace.ironsspellbooks.entity.armor.GenericCustomArmorRenderer;
import io.redspace.ironsspellbooks.item.armor.IDisableJacket;
import net.hazen.elemental_synergies.ESUtilities.Armor.ESArmorMaterials;
import net.hazen.elemental_synergies.ESUtilities.ESRarities;
import net.hazen.hazennstuff.HnSUtilities.Armor.ImbuableGeckolibHnSArmorItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import software.bernie.geckolib.renderer.GeoArmorRenderer;

public class CloudmasterArmorItem extends ImbuableGeckolibHnSArmorItem implements IDisableJacket {
    public CloudmasterArmorItem(ArmorItem.Type type, Item.Properties settings) {
        // Add in your armor tier + additional attributes for your item
        super(ESArmorMaterials.AEROMANCY_MATERIAL, type, settings
                        .stacksTo(1)
                        .rarity(ESRarities.AEROMANCY_RARITY.getValue())
                ,
                pureTier(
                AASpells.Attributes.WIND_SPELL_POWER)
        );
    }

    // Just supply the armor model here; you don't have to worry about making a new renderer
    // ISS already has a custom renderer used for armor models
    @Override
    @OnlyIn(Dist.CLIENT)
    public GeoArmorRenderer<?> supplyRenderer() {
        return new GenericCustomArmorRenderer<>(new CloudmasterArmorModel());
    }
}