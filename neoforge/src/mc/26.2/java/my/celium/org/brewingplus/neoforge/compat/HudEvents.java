package my.celium.org.brewingplus.neoforge.compat;

import java.util.function.Consumer;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.neoforge.common.NeoForge;

/**
 * The event after the HUD is drawn: RenderGuiEvent.Post up to Minecraft 26.3, RenderHudEvent.Post on
 * 26.4 (NeoForge 26.4.0.6-beta renamed it). Client only.
 */
public final class HudEvents {
    private HudEvents() {
    }

    public static void afterHud(Consumer<RenderGuiEvent.Post> listener) {
        NeoForge.EVENT_BUS.addListener(RenderGuiEvent.Post.class, listener);
    }
}
