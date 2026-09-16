package net.hazen.elemental_synergies.Items.Weapons.Special.Violence;

import software.bernie.geckolib.renderer.GeoItemRenderer;

public class ViolenceRenderer extends GeoItemRenderer<ViolenceItem> {
    public ViolenceRenderer() {
        super(new ViolenceModel());
        this.addRenderLayer(new ViolenceLayer(this));
    }
}
