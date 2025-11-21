package com.github.stellarwind22.modtemplate.content;

import com.github.stellarwind22.modtemplate.init.ModTemplate;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModTemplateItems {

    private static DeferredRegister<Item> ITEMS;

    public static void initItems() {
        ITEMS = DeferredRegister.create(ModTemplate.MOD_ID, Registries.ITEM);
        //BEGIN REGISTRATION



        //END REGISTRATION
        ITEMS.register();
    }

    public static <I extends Item>RegistrySupplier<I> registerItems(String name, Function<Item.Properties, I> itemFactory) {
        return ITEMS.register(name, () -> {
            ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ModTemplate.MOD_ID, name));
            return itemFactory.apply(new Item.Properties().setId(key));
        });
    }
}
