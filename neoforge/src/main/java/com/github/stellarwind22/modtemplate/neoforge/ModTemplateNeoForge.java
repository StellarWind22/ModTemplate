package com.github.stellarwind22.modtemplate.neoforge;

import com.github.stellarwind22.modtemplate.init.ModTemplate;
import net.neoforged.fml.common.Mod;

@Mod(ModTemplate.MOD_ID)
public final class ModTemplateNeoForge {
    public ModTemplateNeoForge() {
        // Run our common setup.
        ModTemplate.init();
    }
}
