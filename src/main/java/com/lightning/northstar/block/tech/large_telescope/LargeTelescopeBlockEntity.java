package com.lightning.northstar.block.tech.large_telescope;

import com.lightning.northstar.block.tech.large_fan.LargeFanBlockEntity;
import com.simibubi.create.api.connectivity.ConnectivityHandler;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.IMultiBlockEntityContainer;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class LargeTelescopeBlockEntity extends KineticBlockEntity implements IMultiBlockEntityContainer {

    /** Minimum amount of elements that must be installed before the large telescope can function */
    public static final int MINIMUM_ELEMENTS = 2;
    /** Maximum amount of elements that can be installed */
    public static final int MAXIMUM_ELEMENTS = 8;

    protected BlockPos controllerPos;
    protected BlockPos lastKnownPos;
    protected boolean updateConnectivity;
    protected int width;
    protected int height;

    protected boolean updateNeighbors;
    protected BlockPos chain;
    protected boolean flipChain;

    public LargeTelescopeBlockEntity(BlockEntityType<?> typeIn, BlockPos pos, BlockState state) {
        super(typeIn, pos, state);

        width = 1;
        height = 1;

        setLazyTickRate(20);
    }

    @Override
    public BlockPos getController() {
        return isController() ? worldPosition : controllerPos;
    }

    @SuppressWarnings("unchecked")
    @Override
    @Nullable
    public LargeTelescopeBlockEntity getControllerBE() {
        if (isController() || !hasLevel())
            return this;
        if (level.getBlockEntity(controllerPos) instanceof LargeTelescopeBlockEntity element)
            return element;
        return null;
    }

    @Override
    public boolean isController() {
        return controllerPos == null || controllerPos.equals(worldPosition);
    }

    @Override
    public void setController(BlockPos blockPos) {
        this.controllerPos = blockPos;
    }

    @Override
    public void removeController(boolean b) {

    }

    @Override
    public BlockPos getLastKnownPos() {
        return null;
    }

    @Override
    public void preventConnectivityUpdate() {

    }

    @Override
    public void notifyMultiUpdated() {

    }

    @Override
    public Direction.Axis getMainConnectionAxis() {
        return null;
    }

    @Override
    public int getMaxLength(Direction.Axis axis, int i) {
        return 0;
    }

    @Override
    public int getMaxWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
    }

    @Override
    public void setHeight(int i) {

    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public void setWidth(int i) {

    }

    public void updateConnectivity() {
        updateConnectivity = false;
        if (level.isClientSide)
            return;
        if (!isController())
            return;
        if (width > getMaxWidth())
            ConnectivityHandler.splitMulti(this);
        ConnectivityHandler.formMulti(this);
    }
}
