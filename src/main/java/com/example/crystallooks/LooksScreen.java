package com.example.crystallooks;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class LooksScreen extends Screen {
    private final String[] picked = new String[CrystalLooks.PARTS.length];

    public LooksScreen() {
        super(Component.literal("Crystal Looks"));
    }

    private static String packId(int part, String style) {
        return CrystalLooks.ID + ":" + CrystalLooks.PARTS[part][0] + "_" + style;
    }

    @Override
    protected void init() {
        var selected = minecraft.getResourcePackRepository().getSelectedIds();
        for (int i = 0; i < picked.length; i++) {
            if (picked[i] == null) {
                picked[i] = "default";
                for (String s : CrystalLooks.STYLES)
                    if (selected.contains(packId(i, s))) picked[i] = s;
            }
            final int part = i;
            addRenderableWidget(Button.builder(label(part), b -> {
                picked[part] = next(picked[part]);
                b.setMessage(label(part));
            }).bounds(width / 2 - 100, 30 + i * 24, 200, 20).build());
        }
        addRenderableWidget(Button.builder(Component.literal("Apply"), b -> apply())
            .bounds(width / 2 - 100, 40 + picked.length * 24, 200, 20).build());
    }

    private Component label(int part) {
        return Component.literal(CrystalLooks.PARTS[part][1] + ": " + picked[part]);
    }

    private static String next(String current) {
        var s = CrystalLooks.STYLES;
        if (current.equals("default")) return s[0];
        for (int i = 0; i < s.length - 1; i++)
            if (s[i].equals(current)) return s[i + 1];
        return "default";
    }

    private void apply() {
        var repo = minecraft.getResourcePackRepository();
        for (int i = 0; i < picked.length; i++) {
            for (String s : CrystalLooks.STYLES) repo.removePack(packId(i, s));
            if (!picked[i].equals("default")) repo.addPack(packId(i, picked[i]));
        }
        minecraft.setScreen(null);
        minecraft.options.updateResourcePacks(repo);
    }
}
