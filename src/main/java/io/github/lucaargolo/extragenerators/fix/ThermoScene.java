package io.github.lucaargolo.extragenerators.fix;

import io.github.lucaargolo.extragenerators.common.block.ThermoelectricGeneratorBlock;
import io.github.lucaargolo.extragenerators.common.resource.ResourceCompendium;
import net.minecraft.*;

/** "Cold block | generator | hot block" picture shared by the JEI and EMI pages. */
public final class ThermoScene {
    public static final int WIDTH = 150;
    public static final int HEIGHT = 92;
    private static final int COLD = 0x00AAAA;
    private static final int HOT = 0xAA4400;
    private static final int GREY = 0x404040;

    private ThermoScene() {}

    public static boolean is(class_2248 block) {
        return block instanceof ThermoelectricGeneratorBlock;
    }

    /** Item used to picture a fluid. */
    public static class_1799 bucket(class_3611 fluid) {
        if (fluid == class_3612.field_15908) return item("minecraft:lava_bucket");
        if (fluid == class_3612.field_15910) return item("minecraft:water_bucket");
        return null;
    }

    private static class_1799 item(String id) {
        return new class_1799((class_1935) class_7923.field_41178.method_10223(new class_2960(id)));
    }

    /**
     * @param shown       picture of the block listed by this page (may be null, e.g. fire)
     * @param temperature its temperature
     */
    public static void draw(class_332 context, class_1799 shown, int temperature) {
        boolean hot = temperature >= 0;
        String partnerId = hot ? "minecraft:blue_ice" : "minecraft:magma_block";
        class_2248 partner = (class_2248) class_7923.field_41175.method_10223(new class_2960(partnerId));
        Integer mapped = ResourceCompendium.INSTANCE.getBLOCK_TEMPERATURE().getClientTemperatureMap().get(partner);
        int partnerTemp = mapped != null ? mapped : (hot ? -50 : 600);
        class_1799 partnerStack = new class_1799((class_1935) partner);

        class_1799 cold = hot ? partnerStack : shown;
        class_1799 warm = hot ? shown : partnerStack;
        int coldTemp = hot ? partnerTemp : temperature;
        int warmTemp = hot ? temperature : partnerTemp;

        // same arithmetic as the block entity: sum of |difference| per axis, then / 100
        int difference = Math.abs(warmTemp - coldTemp);

        cube(context, cold, 28);
        cube(context, item("extragenerators:thermoelectric_generator"), 59);
        cube(context, warm, 90);

        centered(context, class_2561.method_43470(coldTemp + "\u00B0"), 43, 40, COLD);
        centered(context, class_2561.method_43470(warmTemp + "\u00B0"), 107, 40, HOT);
        centered(context, class_2561.method_43471("screen.extragenerators.thermo.hint"), 75, 54, GREY);
        centered(context, text("screen.extragenerators.thermo.one_axis", difference / 100), 75, 67, GREY);
        centered(context, text("screen.extragenerators.thermo.three_axes", difference * 3 / 100), 75, 79, GREY);
    }

    private static class_2561 text(String key, int value) {
        return class_2561.method_43469(key, new Object[]{Integer.valueOf(value)});
    }

    private static void cube(class_332 context, class_1799 stack, int x) {
        if (stack == null) return;
        class_4587 matrices = context.method_51448();
        matrices.method_22903();
        matrices.method_22904(x, 4.0, 0.0);
        matrices.method_22905(2.0F, 2.0F, 1.0F);
        context.method_51427(stack, 0, 0);
        matrices.method_22909();
    }

    private static void centered(class_332 context, class_2561 text, int x, int y, int color) {
        class_327 font = class_310.method_1551().field_1772;
        context.method_51439(font, text, x - font.method_27525(text) / 2, y, color, false);
    }
}
