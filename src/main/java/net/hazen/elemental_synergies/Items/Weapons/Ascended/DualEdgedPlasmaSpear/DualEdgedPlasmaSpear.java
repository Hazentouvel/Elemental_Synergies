package net.hazen.elemental_synergies.Items.Weapons.Ascended.DualEdgedPlasmaSpear;

import io.redspace.ironsspellbooks.api.item.weapons.ExtendedSwordItem;

import io.redspace.ironsspellbooks.api.util.AnimationHolder;
import io.redspace.ironsspellbooks.render.animation.AnimationHelper;
import net.hazen.elemental_synergies.ESUtilities.ESSpellAnimations;
import net.hazen.elemental_synergies.ESUtilities.Items.ESExtendedWeaponsTiers;
import net.hazen.hazentouvelib.Rarities.HLRarities;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.client.GeoRenderProvider;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.function.Consumer;

public class DualEdgedPlasmaSpear extends ExtendedSwordItem implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);



    public DualEdgedPlasmaSpear() {
        super(
                ESExtendedWeaponsTiers.EXCELSIOR,
                new Properties()
                        .stacksTo(1)
                        .fireResistant()
                        .rarity((Rarity) HLRarities.ENDER_RARITY.getValue())
                        .attributes(ExtendedSwordItem
                        .createAttributes(ESExtendedWeaponsTiers.EXCELSIOR))
        );
    }

    private void playPlayerAnimation(Player player, AnimationHolder animation) {
        animation.getForPlayer().ifPresent(playerAnimation ->
                AnimationHelper.animatePlayerStart(player, playerAnimation)
        );
    }


    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllerRegistrar) {
        //controllerRegistrar.add(animationController);
    }

    // Animations and stuff
    private static final RawAnimation IDLE_ANIMATION = RawAnimation.begin().thenLoop("idle");

    private final AnimationController<DualEdgedPlasmaSpear> animationController = new AnimationController<>(this, "controller", 0, this::predicate);

    // Make your animations in this predicate
    private PlayState predicate(AnimationState<DualEdgedPlasmaSpear> event)
    {
        event.getController().setAnimation(IDLE_ANIMATION);

        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    // Your renderer for items
    @Override
    public void createGeoRenderer(Consumer<GeoRenderProvider> consumer) {
        consumer.accept(new GeoRenderProvider() {
            private DualEdgedPlasmaSpearRenderer renderer;

            @Override
            public BlockEntityWithoutLevelRenderer getGeoItemRenderer() {
                if (this.renderer == null)
                    this.renderer = new DualEdgedPlasmaSpearRenderer();

                return this.renderer;
            }
        });
    }


}
