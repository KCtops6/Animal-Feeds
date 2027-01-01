package me.kctops.animalfeeds;

import me.kctops.animalfeeds.item.ModItems;
import net.minecraft.world.entity.npc.VillagerProfession;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.BasicItemListing;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.village.VillagerTradesEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Mod(AnimalFeeds.MODID)
public class AnimalFeeds {

    public static final String MODID = "animalfeeds";

    public AnimalFeeds(IEventBus modEventBus, ModContainer modContainer) {
        ModItems.register(modEventBus);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modEventBus.addListener(this::addCreative);
        NeoForge.EVENT_BUS.register(this);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(ModItems.CHICKEN_FEED);
            event.accept(ModItems.COW_FEED);
            event.accept(ModItems.PIG_FEED);
            event.accept(ModItems.SHEEP_FEED);
            event.accept(ModItems.RABBIT_FEED);
            event.accept(ModItems.HORSE_FEED);
        }
    }

    @SubscribeEvent
    public void addCustomTrades(VillagerTradesEvent event) {
        if (event.getType() != VillagerProfession.FARMER) return;
        var tradesMap = event.getTrades();
        record FeedTrade(Item item, int level, int cost) {}
        List<FeedTrade> feedTrades = List.of(
                new FeedTrade(ModItems.CHICKEN_FEED.get(), Config.CHICKEN_LEVEL.get(), Config.CHICKEN_COST.get()),
                new FeedTrade(ModItems.COW_FEED.get(), Config.COW_LEVEL.get(), Config.COW_COST.get()),
                new FeedTrade(ModItems.PIG_FEED.get(), Config.PIG_LEVEL.get(), Config.PIG_COST.get()),
                new FeedTrade(ModItems.SHEEP_FEED.get(), Config.SHEEP_LEVEL.get(), Config.SHEEP_COST.get()),
                new FeedTrade(ModItems.RABBIT_FEED.get(), Config.RABBIT_LEVEL.get(), Config.RABBIT_COST.get()),
                new FeedTrade(ModItems.HORSE_FEED.get(), Config.HORSE_LEVEL.get(), Config.HORSE_COST.get())
        );
        List<BasicItemListing> levelOnePool = new ArrayList<>();
        for (FeedTrade trade : feedTrades) {
            BasicItemListing listing = createListing(trade.item(), trade.cost());
            if (trade.level() == 1 && Config.LIMIT_FEED_TRADES.get()) {
                levelOnePool.add(listing);
            } else {
                tradesMap.computeIfAbsent(trade.level(), level -> new ArrayList<>()).add(listing);
            }
        }
        if (!levelOnePool.isEmpty() && Config.LIMIT_FEED_TRADES.get()) {
            tradesMap.computeIfAbsent(1, level -> new ArrayList<>()).add((villager, random) -> {
                UUID villagerId = villager.getUUID();
                int selectedIndex = Math.floorMod(villagerId.hashCode(), levelOnePool.size());
                BasicItemListing selectedListing = levelOnePool.get(selectedIndex);
                return selectedListing.getOffer(villager, random);
            });
        }
    }

    private BasicItemListing createListing(Item item, int cost) {
        return new BasicItemListing(new ItemStack(Items.EMERALD, cost), new ItemStack(item), 12, 2, 0.05F);
    }
}