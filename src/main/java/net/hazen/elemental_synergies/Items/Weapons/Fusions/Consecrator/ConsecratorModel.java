package net.hazen.elemental_synergies.Items.Weapons.Fusions.Consecrator;

import io.redspace.ironsspellbooks.IronsSpellbooks;
import net.hazen.elemental_synergies.ElementalSynergies;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedItemGeoModel;

public class ConsecratorModel extends DefaultedItemGeoModel<Consecrator> {
    public ConsecratorModel() {
        super(ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, ""));
    }

    @Override
    public ResourceLocation getModelResource(Consecrator animatable) {
        return ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "geo/items/weapons/consecrator.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(Consecrator animatable) {
        return ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "textures/items/weapons/consecrator.png");
    }

    @Override
    public ResourceLocation getAnimationResource(Consecrator animatable) {
        return ResourceLocation.fromNamespaceAndPath(IronsSpellbooks.MODID, "animations/wizard_armor_animation.json");
    }
}
