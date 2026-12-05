package my.celium.org.brewingplus.compat;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;

/** Client calls that differ between Minecraft lines (this copy: 26.4). */
public final class ClientCompat {
    private ClientCompat() {
    }

    /** A UI sound at the given pitch (26.4 takes the volume too; 0.25 is the old default). */
    public static SimpleSoundInstance uiSound(Holder<SoundEvent> sound, float pitch) {
        return SimpleSoundInstance.forUI(sound, pitch, 0.25f);
    }

    /** A UI sound at the given pitch. */
    public static SimpleSoundInstance uiSound(SoundEvent sound, float pitch) {
        return SimpleSoundInstance.forUI(Holder.direct(sound), pitch, 0.25f);
    }

    /** A UI sound at the given pitch and volume. */
    public static SimpleSoundInstance uiSound(Holder<SoundEvent> sound, float pitch, float volume) {
        return SimpleSoundInstance.forUI(sound, pitch, volume);
    }

    /** A UI sound at the given pitch and volume. */
    public static SimpleSoundInstance uiSound(SoundEvent sound, float pitch, float volume) {
        return SimpleSoundInstance.forUI(Holder.direct(sound), pitch, volume);
    }

    public static void setVisible(AbstractWidget widget, boolean visible) {
        widget.setVisible(visible);
    }

    public static boolean isVisible(AbstractWidget widget) {
        return widget.isVisible();
    }
}
