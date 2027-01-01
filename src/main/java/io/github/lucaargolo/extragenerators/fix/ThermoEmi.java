package io.github.lucaargolo.extragenerators.fix;

import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1935;
import net.minecraft.class_3611;

public final class ThermoEmi {
    private ThermoEmi() {}

    public static void widgets(WidgetHolder widgets, java.util.List<EmiIngredient> inputs, Integer temperature) {
        class_1799 shown = null;
        for (EmiIngredient ingredient : inputs) {
            for (EmiStack stack : ingredient.getEmiStacks()) {
                Object key = stack.getKey();
                if (shown == null && key instanceof class_1792) shown = new class_1799((class_1935) key);
                if (shown == null && key instanceof class_3611 fluid) shown = ThermoScene.bucket(fluid);
            }
        }
        final class_1799 picture = shown;
        if (temperature != null) {
            final int degrees = temperature;
            widgets.addDrawable(0, 0, ThermoScene.WIDTH, ThermoScene.HEIGHT,
                    (context, mouseX, mouseY, delta) -> ThermoScene.draw(context, picture, degrees));
        }
        for (EmiIngredient ingredient : inputs) widgets.addSlot(ingredient, 3, 12);
    }
}
