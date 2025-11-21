package com.github.stellarwind22.modtemplate.fabric;

import com.github.stellarwind22.modtemplate.init.ModTemplate;
import net.fabricmc.api.ModInitializer;

public final class ModTemplateFabric implements ModInitializer {
    @Override
    public void onInitialize() {

        // Run our common setup.
        ModTemplate.init();
    }
}
