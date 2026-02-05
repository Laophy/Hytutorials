package com.LakeCountryGames.plugin;

import com.LakeCountryGames.plugin.events.CustomBlockBreak;
import com.LakeCountryGames.plugin.interactions.SomeInteraction;
import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.modules.interaction.interaction.config.Interaction;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;

public class Plugin extends JavaPlugin {
    private static Plugin instance;
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public Plugin(JavaPluginInit init) {
        super(init);
        instance = this;
        LOGGER.atInfo().log("Hello from %s version %s", this.getName(), this.getManifest().getVersion().toString());
    }

    @Override
    protected void setup() {
        this.getCommandRegistry().registerCommand(new ExampleCommand(this.getName(), this.getManifest().getVersion().toString()));

        this.getEntityStoreRegistry().registerSystem(new CustomBlockBreak());

        this.getCodecRegistry(Interaction.CODEC)
                .register("SomeInteraction", SomeInteraction.class, SomeInteraction.CODEC);
    }


    public static Plugin get() {
        return instance;
    }
}
