package com.github.stellarwind22.modtemplate.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public record MBlockEntityType<E extends BlockEntity>(String name, BlockEntityType.BlockEntitySupplier<E> supplier, Block... blocks) {
}
