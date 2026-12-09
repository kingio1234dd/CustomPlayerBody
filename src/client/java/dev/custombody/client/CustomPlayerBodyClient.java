package dev.custombody.client;

import net.fabricmc.api.ClientModInitializer;

/**
 * Client entrypoint. Rendering hooks are kept isolated from configuration
 * until they have been verified against the exact 26.3 player-renderer API.
 */
public final class CustomPlayerBodyClient implements ClientModInitializer {
    public static final String MOD_ID = "custom_player_body";

    @Override
    public void onInitializeClient() {
        BodyConfig.load();
    }
}
