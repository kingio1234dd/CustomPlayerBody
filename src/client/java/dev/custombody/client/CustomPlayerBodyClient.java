package dev.custombody.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class CustomPlayerBodyClient implements ClientModInitializer {
    public static final String MOD_ID = "custom_player_body";

    @Override
    public void onInitializeClient() {
        BodyConfig.load();

        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MOD_ID, "controls")
        );
        KeyMapping openEditor = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.custom_player_body.open_editor",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_O,
                category
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openEditor.consumeClick()) {
                client.gui.setScreen(new BodyEditorScreen(client.gui.screen()));
            }
        });
    }
}
