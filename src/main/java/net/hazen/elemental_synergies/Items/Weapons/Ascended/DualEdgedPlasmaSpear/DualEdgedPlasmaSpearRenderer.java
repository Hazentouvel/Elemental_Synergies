package net.hazen.elemental_synergies.Items.Weapons.Ascended.DualEdgedPlasmaSpear;

import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class DualEdgedPlasmaSpearRenderer extends GeoItemRenderer<DualEdgedPlasmaSpear> {
    public DualEdgedPlasmaSpearRenderer() {
        super(new DualEdgedPlasmaSpearModel());
        addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }

}
