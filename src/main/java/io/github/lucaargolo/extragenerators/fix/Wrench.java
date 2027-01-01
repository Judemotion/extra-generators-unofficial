package io.github.lucaargolo.extragenerators.fix;

import io.github.lucaargolo.extragenerators.common.block.AbstractGeneratorBlock;
import io.github.lucaargolo.extragenerators.common.blockentity.*;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.*;

/** Sneak + right click with a wrench: the machine is picked up at once and keeps its data. */
public final class Wrench {
    private Wrench() {}

    public static void register() {
        class_5321 items = class_5321.method_29180(new class_2960("minecraft:item"));
        class_6862 toolsWrench = class_6862.method_40092(items, new class_2960("c:tools/wrench"));
        class_6862 wrenches = class_6862.method_40092(items, new class_2960("c:wrenches"));
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            // only while sneaking; a standing click opens the machine as usual
            if (!player.method_5715()) return class_1269.field_5811;
            class_1799 tool = player.method_5998(hand);
            if (!tool.method_31573(toolsWrench) && !tool.method_31573(wrenches)) return class_1269.field_5811;
            class_2338 pos = hit.method_17777();
            class_2680 state = world.method_8320(pos);
            class_2248 block = state.method_26204();
            // spectators and adventure mode players keep the normal behaviour
            if (!(block instanceof AbstractGeneratorBlock) || !player.method_7294()) return class_1269.field_5811;
            if (world.field_9236) return class_1269.field_5812;
            return dismantle(player, world, pos, state, block);
        });
    }

    private static class_1269 dismantle(class_1657 player, class_1937 world, class_2338 pos, class_2680 state, class_2248 block) {
        class_2586 machine = world.method_8321(pos);
        // spawn protection and claim mods
        if (!world.method_8505(player, pos)
                || !PlayerBlockBreakEvents.BEFORE.invoker().beforeBlockBreak(world, player, pos, state, machine)) {
            return class_1269.field_5814;
        }
        class_1799 drop = new class_1799((class_1935) block);
        if (machine != null) {
            machine.method_38240(drop);   // whole block entity data -> BlockEntityTag
            empty(machine);               // the content is in the item now: nothing may spill out
            world.method_8544(pos);
        }
        world.method_8650(pos, false);
        class_1264.method_5449(world, pos.method_10263(), pos.method_10264(), pos.method_10260(), drop);
        return class_1269.field_5812;
    }

    private static void empty(class_2586 machine) {
        if (machine instanceof ItemGeneratorBlockEntity m) m.getItemInv().method_5448();
        else if (machine instanceof FluidGeneratorBlockEntity m) m.getItemInv().method_5448();
        else if (machine instanceof FluidItemGeneratorBlockEntity m) m.getItemInv().method_5448();
        else if (machine instanceof ColorfulGeneratorBlockEntity m) m.getItemInv().method_5448();
    }
}
