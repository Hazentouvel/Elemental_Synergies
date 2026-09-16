package net.hazen.elemental_synergies.Items.Weapons.Fusions.Consecrator;

import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class ConsecratorRenderer extends GeoItemRenderer<Consecrator> {
    public ConsecratorRenderer() {
        super(new ConsecratorModel());
        addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }

}
