package net.hazen.elemental_synergies.Mixins.Blocks;

import net.hazen.elemental_synergies.Blocks.Fire.Brimstone.BrimstoneFireBlock;
import net.hazen.elemental_synergies.Blocks.Fire.Holy.HolyFireBlock;
import net.hazen.elemental_synergies.Datagen.ESTags;
import net.hazen.elemental_synergies.Registries.ESBlockRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
    BaseFireBlock.class
)
public abstract class AbstractFireMixin {

    @Inject(
        at = @At(
            "HEAD"
        ), method = "getState", cancellable = true
    )
    private static void getFireState(BlockGetter world, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        BlockPos blockpos = pos.below();
        BlockState blockstate = world.getBlockState(blockpos);
        if (blockstate
            .is(
                ESTags.Blocks.HOLY_FIRE_BASE_BLOCK
            ) || HolyFireBlock.EXPLOSION_CAUSES_HOLY_FIRE_FLAG) {
            HolyFireBlock.EXPLOSION_CAUSES_HOLY_FIRE_FLAG = false;
            cir
                .setReturnValue(((HolyFireBlock) ESBlockRegistry.HOLY_FIRE.get()).getStateForPosition(world, pos));
        }

        if (blockstate
            .is(
                ESTags.Blocks.BRIMSTONE_FIRE_BASE_BLOCK
            ) || BrimstoneFireBlock.EXPLOSION_CAUSES_BRIMSTONE_FIRE_FLAG) {
            BrimstoneFireBlock.EXPLOSION_CAUSES_BRIMSTONE_FIRE_FLAG = false;
            cir
                .setReturnValue(((BrimstoneFireBlock) ESBlockRegistry.BRIMSTONE_FIRE.get()).getStateForPosition(world, pos));
        }
    }

}