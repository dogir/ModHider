package ru.modhider.client;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import ru.modhider.config.ModHiderConfig;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ModHiderConfigScreen extends Screen {
    private final Screen parent;
    private final List<ModContainer> mods = FabricLoader.getInstance().getAllMods().stream()
            .sorted(Comparator.comparing(m -> m.getMetadata().getName(), String.CASE_INSENSITIVE_ORDER))
            .toList();
    private int page = 0;
    private static final int PAGE_SIZE = 12;

    public ModHiderConfigScreen(Screen parent) {
        super(Text.translatable("screen.modhider.title"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        clearChildren();
        int pages = Math.max(1, (mods.size() + PAGE_SIZE - 1) / PAGE_SIZE);
        int start = page * PAGE_SIZE;
        int end = Math.min(start + PAGE_SIZE, mods.size());
        int y = 42;
        for (int i = start; i < end; i++) {
            ModContainer mod = mods.get(i);
            String id = mod.getMetadata().getId();
            if (id.equals("minecraft") || id.equals("fabricloader") || id.equals("java") || id.equals("modhider")) continue;
            boolean checked = ModHiderConfig.getHiddenModIds().contains(id);
            String name = mod.getMetadata().getName();
            addDrawableChild(ButtonWidget.builder(Text.literal((checked ? "[✓] " : "[ ] ") + name + "  (" + id + ")"), button -> {
                ModHiderConfig.toggleMod(id);
                boolean nowChecked = ModHiderConfig.getHiddenModIds().contains(id);
                button.setMessage(Text.literal((nowChecked ? "[✓] " : "[ ] ") + name + "  (" + id + ")"));
                ModHiderConfig.save();
            }).dimensions(width / 2 - 150, y, 300, 20).build());
            y += 22;
        }
        addDrawableChild(ButtonWidget.builder(Text.literal("<"), b -> { page = Math.max(0, page - 1); init(); })
                .dimensions(width / 2 - 100, height - 52, 40, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal((page + 1) + " / " + pages), b -> {})
                .dimensions(width / 2 - 55, height - 52, 110, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal(">"), b -> { page = Math.min(pages - 1, page + 1); init(); })
                .dimensions(width / 2 + 60, height - 52, 40, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.done"), b -> close())
                .dimensions(width / 2 - 100, height - 26, 200, 20).build());
    }

    @Override
    public void render(net.minecraft.client.gui.DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 15, 0xFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer,
                Text.translatable("screen.modhider.hint"), width / 2, 28, 0xAAAAAA);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        if (client != null) client.setScreen(parent);
    }
}
