package com.github.stellarwind22.modtemplate.fabric.client;

import com.github.stellarwind22.modtemplate.client.init.ModTemplateClient;
import net.fabricmc.api.ClientModInitializer;

public final class ModTemplateFabricClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModTemplateClient.initClient();
    }
}
