package com.github.stellarwind22.modtemplate.content;

import com.github.stellarwind22.modtemplate.init.ModTemplate;
import com.github.stellarwind22.modtemplate.util.MBlock;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModTemplateBlocks {

    private static DeferredRegister<Block> BLOCKS;

    public static void initBlocks() {
        BLOCKS = DeferredRegister.create(ModTemplate.MOD_ID, Registries.BLOCK);
        //BEGIN REGISTRATION



        //END REGISTRATION
        BLOCKS.register();;
    }

    public static <B extends Block> RegistrySupplier<B> registerBlock(String name, MBlock<B> mBlock) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ModTemplate.MOD_ID, name));
        if(mBlock.feedInProps().isPresent()) {
            return BLOCKS.register(name, () -> mBlock.blockFactory().apply(mBlock.feedInProps().orElseThrow().setId(key)));
        } else {
            return BLOCKS.register(name, () -> mBlock.blockFactory().apply(BlockBehaviour.Properties.of().setId(key)));
        }
    }
}
