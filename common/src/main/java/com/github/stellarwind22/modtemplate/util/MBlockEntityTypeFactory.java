package com.github.stellarwind22.modtemplate.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Arrays;
import java.util.HashSet;

public class MBlockEntityTypeFactory {

    public static <E extends BlockEntity> BlockEntityType<E> create(BlockEntityType.BlockEntitySupplier<E> blockEntityFactory, Block... blocks) {
        HashSet<Block> blocksIn = new HashSet<>(Arrays.asList(blocks));
        return new BlockEntityType<>(blockEntityFactory, blocksIn);
    }
}
