package com.lightning.northstar.block.tech.large_telescope;

import com.lightning.northstar.block.tech.large_fan.LargeFanBlockEntity;
import com.lightning.northstar.content.NorthstarBlockEntityTypes;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.ParametersAreNonnullByDefault;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class LargeTelescopeBlock extends Block implements IBE<LargeTelescopeBlockEntity> {
    public LargeTelescopeBlock(Properties properties) {
        super(properties);
    }

    public void onPlace(BlockState state, Level world, BlockPos pos, BlockState oldState, boolean isMoving) {
        super.onPlace(state, world, pos, oldState, isMoving);

        if (oldState.getBlock() == state.getBlock())
            return;
        if (isMoving)
            return;
        withBlockEntityDo(world, pos, LargeTelescopeBlockEntity::updateConnectivity);
    }

    @Override
    public Class<LargeTelescopeBlockEntity> getBlockEntityClass() {
        return LargeTelescopeBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends LargeTelescopeBlockEntity> getBlockEntityType() {
        return NorthstarBlockEntityTypes.LARGE_TELESCOPE_ELEMENT.get();
    }
}
