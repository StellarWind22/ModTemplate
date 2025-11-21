package com.github.stellarwind22.modtemplate.util;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Optional;
import java.util.function.Function;

public record MBlock<B extends Block>(Function<BlockBehaviour.Properties, B> blockFactory, Optional<BlockBehaviour.Properties> feedInProps) {
}
