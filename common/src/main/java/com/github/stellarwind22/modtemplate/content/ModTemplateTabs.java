package com.github.stellarwind22.modtemplate.content;

import com.github.stellarwind22.modtemplate.init.ModTemplate;
import dev.architectury.registry.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;

public class ModTemplateTabs {

    private static DeferredRegister<CreativeModeTab> TABS;

    public static void initTabs() {
        TABS = DeferredRegister.create(ModTemplate.MOD_ID, Registries.CREATIVE_MODE_TAB);
        //BEGIN REGISTRATION


        //END REGISTRATION
        TABS.register();
    }
}
