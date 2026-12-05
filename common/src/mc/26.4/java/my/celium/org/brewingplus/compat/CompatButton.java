package my.celium.org.brewingplus.compat;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.network.chat.Component;

/** A AbstractButton whose drawing hook has the same shape on every Minecraft line (this copy: 26.4). */
public abstract class CompatButton extends AbstractButton {
    protected CompatButton(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Override
    protected final void extractContents(GuiGraphicsExtractor gfx) {
        extractButton(gfx, gfx.mouseX(), gfx.mouseY(), gfx.partialTicks());
    }

    /** Draws the abstractbutton. */
    protected abstract void extractButton(GuiGraphicsExtractor gfx, int mouseX, int mouseY, float partialTick);

    /** Hovered or focused. */
    protected final boolean highlighted() {
        return isHighlighted();
    }
}
