package me.kctops.animalfeeds;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue LIMIT_FEED_TRADES = BUILDER.comment("If true, Level 1 Farmers will only offer a maximum of ONE type of animal feed.").define("limitLevelOneFeedTrades", true);

    public static final ModConfigSpec.IntValue CHICKEN_LEVEL = BUILDER.defineInRange("chicken_feed_level", 1, 1, 5);
    public static final ModConfigSpec.IntValue COW_LEVEL = BUILDER.defineInRange("cow_feed_level", 1, 1, 5);
    public static final ModConfigSpec.IntValue PIG_LEVEL = BUILDER.defineInRange("pig_feed_level", 1, 1, 5);
    public static final ModConfigSpec.IntValue SHEEP_LEVEL = BUILDER.defineInRange("sheep_feed_level", 1, 1, 5);
    public static final ModConfigSpec.IntValue RABBIT_LEVEL = BUILDER.defineInRange("rabbit_feed_level", 1, 1, 5);
    public static final ModConfigSpec.IntValue HORSE_LEVEL = BUILDER.defineInRange("horse_feed_level", 2, 1, 5);

    public static final ModConfigSpec.IntValue CHICKEN_COST = BUILDER.defineInRange("chicken_feed_cost", 2, 1, 64);
    public static final ModConfigSpec.IntValue COW_COST = BUILDER.defineInRange("cow_feed_cost", 4, 1, 64);
    public static final ModConfigSpec.IntValue PIG_COST = BUILDER.defineInRange("pig_feed_cost", 4, 1, 64);
    public static final ModConfigSpec.IntValue SHEEP_COST = BUILDER.defineInRange("sheep_feed_cost", 4, 1, 64);
    public static final ModConfigSpec.IntValue RABBIT_COST = BUILDER.defineInRange("rabbit_feed_cost", 5, 1, 64);
    public static final ModConfigSpec.IntValue HORSE_COST = BUILDER.defineInRange("horse_feed_cost", 8, 1, 64);

    static final ModConfigSpec SPEC = BUILDER.build();
}