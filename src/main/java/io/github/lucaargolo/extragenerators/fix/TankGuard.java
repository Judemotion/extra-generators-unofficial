package io.github.lucaargolo.extragenerators.fix;

import io.github.lucaargolo.extragenerators.common.containers.AbstractGeneratorScreenHandler;
import net.minecraft.class_1657;
import net.minecraft.class_2338;

/** Server side check for the interact_cursor_with_tank packet. */
public final class TankGuard {
    private TankGuard() {}

    /** True only if the player has this generator's screen open and is still close enough. */
    public static boolean allowed(class_1657 player, class_2338 pos) {
        if (!(player.field_7512 instanceof AbstractGeneratorScreenHandler<?, ?> handler)) return false;
        return handler.getEntity().method_11016().equals(pos) && handler.method_7597(player);
    }
}
