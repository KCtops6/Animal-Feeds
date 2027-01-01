package me.kctops.animalfeeds.item;

import me.kctops.animalfeeds.AnimalFeeds;
import me.kctops.animalfeeds.item.custom.AnimalFeedItem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AnimalFeeds.MODID);

    public static final DeferredItem<Item> CHICKEN_FEED = ITEMS.register("chicken_feed",
            () -> new AnimalFeedItem(new Item.Properties().rarity(Rarity.UNCOMMON),
                    () -> EntityType.CHICKEN));

    public static final DeferredItem<Item> COW_FEED = ITEMS.register("cow_feed",
            () -> new AnimalFeedItem(new Item.Properties().rarity(Rarity.UNCOMMON),
                    () -> EntityType.COW));

    public static final DeferredItem<Item> PIG_FEED = ITEMS.register("pig_feed",
            () -> new AnimalFeedItem(new Item.Properties().rarity(Rarity.UNCOMMON),
                    () -> EntityType.PIG));

    public static final DeferredItem<Item> SHEEP_FEED = ITEMS.register("sheep_feed",
            () -> new AnimalFeedItem(new Item.Properties().rarity(Rarity.UNCOMMON),
                    () -> EntityType.SHEEP));

    public static final DeferredItem<Item> RABBIT_FEED = ITEMS.register("rabbit_feed",
            () -> new AnimalFeedItem(new Item.Properties().rarity(Rarity.UNCOMMON),
                    () -> EntityType.RABBIT));

    public static final DeferredItem<Item> HORSE_FEED = ITEMS.register("horse_feed",
            () -> new AnimalFeedItem(new Item.Properties().rarity(Rarity.UNCOMMON),
                    () -> EntityType.HORSE));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}