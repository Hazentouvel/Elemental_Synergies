package net.hazen.elemental_synergies.Items.Weapons.Ascended.DualEdgedPlasmaSpear;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.hazen.elemental_synergies.ElementalSynergies;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedItemGeoModel;

public class DualEdgedPlasmaSpearModel extends DefaultedItemGeoModel<DualEdgedPlasmaSpear> {
    public DualEdgedPlasmaSpearModel() {
        super(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, ""));
    }

    @Override
    public ResourceLocation getModelResource(DualEdgedPlasmaSpear animatable) {
        return ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "geo/items/weapons/dual_edged_plasma_spear.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(DualEdgedPlasmaSpear animatable) {
        return ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "textures/items/weapons/dual_edged_plasma_spear.png");
    }

    @Override
    public ResourceLocation getAnimationResource(DualEdgedPlasmaSpear animatable) {
        return ResourceLocation.fromNamespaceAndPath(IronsSpellbooks.MODID, "animations/wizard_armor_animation.json");
    }
}
