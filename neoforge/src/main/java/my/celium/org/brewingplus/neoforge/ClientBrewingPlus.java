package my.celium.org.brewingplus.neoforge;

import my.celium.org.brewingplus.client.StandCard;
import my.celium.org.brewingplus.client.StandClient;
import net.minecraft.client.Minecraft;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.RenderGuiEvent;
import my.celium.org.brewingplus.client.GuideButton;
import my.celium.org.brewingplus.client.StandHint;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.NeoForge;

public final class ClientBrewingPlus {
    private ClientBrewingPlus() {
    }

    public static void register() {
        NeoForge.EVENT_BUS.addListener(ClientBrewingPlus::onScreenInit);
        NeoForge.EVENT_BUS.addListener(ClientBrewingPlus::onScreenForeground);
        NeoForge.EVENT_BUS.addListener((RenderGuiEvent.Post event) -> StandCard.render(event.getGuiGraphics()));
        NeoForge.EVENT_BUS.addListener((ClientPlayerNetworkEvent.LoggingOut event) -> StandClient.clear());
    }

    private static void onScreenInit(ScreenEvent.Init.Post event) {
        GuideButton button = GuideButton.create(event.getScreen());
        if (button != null) {
            event.addListener(button);
        }
    }

    private static void onScreenForeground(ScreenEvent.Render.Foreground event) {
        // The mouse from Minecraft itself: NeoForge 26.4 dropped the event's own mouse position.
        Minecraft minecraft = Minecraft.getInstance();
        int mouseX = (int) minecraft.mouseHandler.getScaledXPos(minecraft.getWindow());
        int mouseY = (int) minecraft.mouseHandler.getScaledYPos(minecraft.getWindow());
        StandHint.render(event.getGuiGraphics(), event.getScreen(), mouseX, mouseY);
    }
}
