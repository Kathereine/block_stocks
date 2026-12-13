package kath.blocks.stockedBlocks;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class CryingWall extends WallBlock {
    public CryingWall(BlockBehaviour.Properties properties) {
        super(properties);
    }

    public void animateTick(final BlockState state, final Level level, final BlockPos pos, final RandomSource random) {
        if (random.nextInt(5) == 0) {
            Direction dir = Direction.getRandom(random);
            if (dir != Direction.UP) {
                BlockPos relativePos = pos.relative(dir);
                BlockState blockState = level.getBlockState(relativePos);
                if (!state.canOcclude() || !blockState.isFaceSturdy(level, relativePos, dir.getOpposite())) {
                    double xOffset = dir.getStepX() == 0 ? random.nextDouble()/2 : (double)0.5F + (double)dir.getStepX() * 0.35;
                    double yOffset = dir.getStepY() == 0 ? random.nextDouble() : (double)0.5F + (double)dir.getStepY() * 0.6;
                    double zOffset = dir.getStepZ() == 0 ? random.nextDouble()/2 : (double)0.5F + (double)dir.getStepZ() * 0.35;
                    level.addParticle(ParticleTypes.DRIPPING_OBSIDIAN_TEAR, (double)pos.getX() + xOffset, (double)pos.getY() + yOffset, (double)pos.getZ() + zOffset, 0.0F, 0.0F, 0.0F);
                }
            }
        }
    }
}
