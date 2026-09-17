package net.hazen.elemental_synergies.ESUtilities;

import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import net.hazen.elemental_synergies.ElementalSynergies;
import net.hazen.hazennstuff.HazenNStuff;
import net.minecraft.resources.ResourceLocation;

public class ESSpellAnimations {
    public static ResourceLocation ANIMATION_RESOURCE = ResourceLocation.fromNamespaceAndPath(ElementalSynergies.MOD_ID, "animation");

    public static final AnimationHolder IDLE = new AnimationHolder(HazenNStuff.id("idle"), true);
    public static final AnimationHolder WALKING = new AnimationHolder(HazenNStuff.id("walking"), true);


}