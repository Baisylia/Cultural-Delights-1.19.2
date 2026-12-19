package com.baisylia.culturaldelights;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Configuration {
    public static final ModConfigSpec COMMON;
    public static final ModConfigSpec.BooleanValue OVEN_WORKS_WITHOUT_HEAT_SOURCE;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("oven");
        OVEN_WORKS_WITHOUT_HEAT_SOURCE = builder
                .comment("If true, the Oven works on its own like the Farmer's Delight Stove: it is placed lit, can be lit with",
                        "Flint and Steel or a Fire Charge, and put out with a Shovel or Water Bucket.",
                        "If false, the Oven only works with a heat source below it.")
                .define("ovenWorksWithoutHeatSource", true);
        builder.pop();
        COMMON = builder.build();
    }
}
