package com.example.crystallooks;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class CrystalLooks implements ClientModInitializer {
    static final String ID = "crystallooks";
    static final String[][] PARTS = {{"crystal","End Crystal"},{"anchor","Respawn Anchor"},{"glowstone","Glowstone"},{"pearl","Ender Pearl"},{"totem","Totem"}};
    static final String[] STYLES = {"ruby","ocean","toxic","amethyst","gold"};

    @Override
    public void onInitializeClient() {
        var mod = FabricLoader.getInstance().getModContainer(ID).orElseThrow();
        for (String[] part : PARTS)
            for (String style : STYLES)
                ResourceManagerHelper.registerBuiltinResourcePack(
                    Identifier.fromNamespaceAndPath(ID, part[0] + "_" + style), mod,
                    Component.literal(part[1] + ": " + style), ResourcePackActivationType.NORMAL);

        var category = KeyMapping.Category.register(Identifier.fromNamespaceAndPath(ID, "main"));
        var key = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.crystallooks.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.consumeClick()) client.setScreen(new LooksScreen());
        });
    }
}
