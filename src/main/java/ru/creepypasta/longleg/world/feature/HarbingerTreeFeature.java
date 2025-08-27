package ru.creepypasta.longleg.world.feature;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.List;

public class HarbingerTreeFeature extends Feature<NoneFeatureConfiguration> {

    public HarbingerTreeFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos().set(origin);
        while (mutablePos.getY() > level.getMinBuildHeight() && level.isEmptyBlock(mutablePos.below())) {
            mutablePos.move(0, -1, 0);
        }
        mutablePos.move(0, 1, 0);

        if (!level.getBlockState(mutablePos.below()).isSolidRender(level, mutablePos.below())) {
            return false;
        }

        int height = 10 + random.nextInt(5); // 10-14 blocks tall
        BlockState logState = Blocks.SPRUCE_LOG.defaultBlockState();
        BlockState leafState = Blocks.SPRUCE_LEAVES.defaultBlockState();

        // Generate trunk
        for (int i = 0; i < height; i++) {
            setBlock(level, mutablePos.offset(0, i, 0), logState);
        }

        List<BlockPos> leafPositions = Lists.newArrayList();

        // Generate canopy
        int radius = 4;
        for (int y = height - radius; y <= height + 1; y++) {
            for (int x = -radius; x <= radius; x++) {
                for (int z = -radius; z <= radius; z++) {
                    if (Math.sqrt(x*x + (y-height)*(y-height) + z*z) <= radius) {
                        leafPositions.add(mutablePos.offset(x, y, z));
                    }
                }
            }
        }

        // "Chop" leaves on the positive X side
        int chopX = mutablePos.getX();
        leafPositions.stream()
                .filter(pos -> pos.getX() > chopX)
                .forEach(pos -> setBlock(level, pos, Blocks.AIR.defaultBlockState()));

        // Place remaining leaves
        leafPositions.stream()
                .filter(pos -> pos.getX() <= chopX)
                .forEach(pos -> {
                    if(level.isEmptyBlock(pos)) {
                        setBlock(level, pos, leafState);
                    }
                });

        return true;
    }
}
