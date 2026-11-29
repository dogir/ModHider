package ru.modhider.mixin;

import com.terraformersmc.modmenu.gui.ModsScreen;
import com.terraformersmc.modmenu.util.mod.Mod;
import com.terraformersmc.modmenu.util.mod.ModSearch;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.modhider.config.ModHiderConfig;

import java.util.List;

@Mixin(targets = "com.terraformersmc.modmenu.gui.widget.ModListWidget")
public abstract class ModListWidgetMixin {
    @Redirect(
            method = "filter(Ljava/lang/String;ZZ)V",
            at = @At(value = "INVOKE", target = "Lcom/terraformersmc/modmenu/util/mod/ModSearch;search(Lcom/terraformersmc/modmenu/gui/ModsScreen;Ljava/lang/String;Ljava/util/List;)Ljava/util/List;")
    private List<Mod> modhider$removeHiddenMods(ModsScreen screen, String query, List<Mod> candidates) {
        return ModSearch.search(screen, query, candidates).stream()
                .filter(mod -> !ModHiderConfig.isHidden(mod.getId()))
                .toList();
    }
}
