package io.github.lucaargolo.extragenerators.fix;

import io.github.lucaargolo.extragenerators.compat.JeiInput;
import io.github.lucaargolo.extragenerators.compat.JeiRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.class_1799;
import net.minecraft.class_332;

public final class ThermoJei {
    private ThermoJei() {}

    public static void slots(IRecipeLayoutBuilder builder, JeiRecipe recipe) {
        for (JeiInput input : recipe.getInputs()) {
            IRecipeSlotBuilder slot = builder.addSlot(RecipeIngredientRole.INPUT, 4, 13).setStandardSlotBackground();
            if (input instanceof JeiInput.Items items) slot.addItemStacks(items.getStacks());
            else if (input instanceof JeiInput.Liquid liquid) slot.addFluidStack(liquid.getFluid(), liquid.getAmount());
        }
    }

    public static void draw(class_332 context, JeiRecipe recipe) {
        class_1799 shown = null;
        for (JeiInput input : recipe.getInputs()) {
            if (input instanceof JeiInput.Items items && !items.getStacks().isEmpty()) shown = items.getStacks().get(0);
            else if (input instanceof JeiInput.Liquid liquid) shown = ThermoScene.bucket(liquid.getFluid());
        }
        Integer temperature = recipe.getTemperature();
        if (temperature != null) ThermoScene.draw(context, shown, temperature);
    }
}
