package net.hazen.elemental_synergies.Items.Weapons.Ascended.Murasama;

import software.bernie.geckolib.renderer.GeoItemRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

public class MurasamaRenderer extends GeoItemRenderer<Murasama> {
    public MurasamaRenderer() {
        super(new MurasamaModel());
        addRenderLayer(new AutoGlowingGeoLayer<>(this));
    }

}
