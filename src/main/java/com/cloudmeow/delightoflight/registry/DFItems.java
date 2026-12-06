package com.cloudmeow.delightoflight.registry;

import com.cloudmeow.delightoflight.DelightoFlight;
import com.cloudmeow.delightoflight.item.*;
import com.cloudmeow.delightoflight.utility.DFFoodValue;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;

import java.util.function.Supplier;

public class DFItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DelightoFlight.MOD_ID);

    public static Item.Properties bowlFoodItem(FoodProperties food) {
        return new Item.Properties().food(food).craftRemainder(Items.BOWL).stacksTo(16);
    }

    public static Item.Properties drinkItem() {
        return new Item.Properties().craftRemainder(Items.GLASS_BOTTLE).stacksTo(16);
    }

    public static Item.Properties cottonCandyItem(FoodProperties food) {
        return new Item.Properties().food(food).craftRemainder(Items.STICK).stacksTo(64);
    }

    public static final RegistryObject<Item> CLOUD_SILK = ITEMS.register("cloud_silk",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PHANTOM_WING = ITEMS.register("phantom_wing",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THUNDER_FRUIT = ITEMS.register("thunder_fruit",
            ()-> new Item(new Item.Properties().food(DFFoodValue.THUNDER_FRUIT)));
    public static final RegistryObject<Item> CLOUD_BERRY_STEAMED_BUN = ITEMS.register("cloud_berry_steamed_bun",
            ()-> new Item(new Item.Properties().food(DFFoodValue.CLOUD_BERRY_STEAMED_BUN)));
    public static final RegistryObject<Item> LOTUS_SEED_CAKE = ITEMS.register("lotus_seed_cake",
            ()-> new Item(new Item.Properties().food(DFFoodValue.LOTUS_SEED_CAKE)));
    public static final RegistryObject<Item> STUFFED_LOTUS_ROOT = ITEMS.register("stuffed_lotus_root",
            ()-> new Item(new Item.Properties().food(DFFoodValue.STUFFED_LOTUS_ROOT)));
    public static final RegistryObject<Item> CLOUD_BERRY_PANCAKE = ITEMS.register("cloud_berry_pancake",
            ()-> new Item(new Item.Properties().food(DFFoodValue.CLOUD_BERRY_PANCAKE)));
    public static final RegistryObject<Item> MAGIC_CHEF_HAT = ITEMS.register("magic_chef_hat",
            ()-> new Item(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> COPPER_THUNDER_FRUIT = ITEMS.register("copper_thunder_fruit",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LOTUS_ROOT = ITEMS.register("lotus_root",
            ()-> new Item(new Item.Properties().food(DFFoodValue.LOTUS_ROOT)));
    public static final RegistryObject<Item> LOTUS_ROOT_SLICE = ITEMS.register("lotus_root_slice",
            ()-> new Item(new Item.Properties().food(DFFoodValue.LOTUS_ROOT_SLICE)));
    public static final RegistryObject<Item> LOTUS_LEAF = ITEMS.register("lotus_leaf",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RABBISH_MOONCAKE_FILLING = ITEMS.register("rabbish_mooncake_filling",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> WAXING_CRESCENT_SILVERMELON_SLICE = ITEMS.register("waxing_crescent_silvermelon_slice",
            ()-> new Item(new Item.Properties().food(DFFoodValue.WAXING_CRESCENT_SILVERMELON_SLICE)));
    public static final RegistryObject<Item> WANING_CRESCENT_SILVERMELON_SLICE = ITEMS.register("waning_crescent_silvermelon_slice",
            ()-> new Item(new Item.Properties().food(DFFoodValue.WANING_CRESCENT_SILVERMELON_SLICE)));
    public static final RegistryObject<Item> STARDROP = ITEMS.register("stardrop",
            ()-> new Stardrop(new Item.Properties().food(DFFoodValue.STARDROP).rarity(Rarity.UNCOMMON)));
    public static final RegistryObject<Item> GAINT_RABBISH_MOON_CAKE_SLICE = ITEMS.register("gaint_rabbish_moon_cake_slice",
            ()-> new ConsumableItem(new Item.Properties().food(DFFoodValue.GAINT_RABBISH_MOON_CAKE_SLICE)));
    public static final RegistryObject<Item> MOONSHADE_NECTAR_BREAD = ITEMS.register("moonshade_nectar_bread",
            ()-> new ConsumableItem(new Item.Properties().food(DFFoodValue.MOONSHADE_NECTAR_BREAD)));
    public static final RegistryObject<Item> MOON_PALACE_PLATTER = ITEMS.register("moon_palace_platter",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.MOON_PALACE_PLATTER), true));
    public static final RegistryObject<Item> CELESTIAL_PUDDING_SLICE = ITEMS.register("celestial_pudding_slice",
            ()-> new ConsumableItem(new Item.Properties().food(DFFoodValue.CELESTIAL_PUDDING_SLICE), true));
    public static final RegistryObject<Item> ASTRAL_BERRY_SMOOTHIE = ITEMS.register("astral_berry_smoothie",
            ()-> new ConsumableItem(drinkItem().food(DFFoodValue.ASTRAL_BERRY_SMOOTHIE), true));
    public static final RegistryObject<Item> APPLE_COTTON_CANDY = ITEMS.register("apple_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.APPLE_COTTON_CANDY), true));
    public static final RegistryObject<Item> WANING_CRESCENT_JELLY_SLICE = ITEMS.register("waning_crescent_jelly_slice",
            ()-> new ConsumableItem(new Item.Properties().food(DFFoodValue.WANING_CRESCENT_JELLY_SLICE), true));
    public static final RegistryObject<Item> CHORUS_FRUIT_COTTON_CANDY = ITEMS.register("chorus_fruit_cotton_candy",
            ()-> new ConsumableChorusFruit(cottonCandyItem(DFFoodValue.CHORUS_FRUIT_COTTON_CANDY)));
    public static final RegistryObject<Item> CLOUD_BERRY_COTTON_CANDY = ITEMS.register("cloud_berry_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.CLOUD_BERRY_COTTON_CANDY), true));
    public static final RegistryObject<Item> ENCHANTED_GOLDEN_APPLE_COTTON_CANDY = ITEMS.register("enchanted_golden_apple_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.ENCHANTED_GOLDEN_APPLE_COTTON_CANDY).rarity(Rarity.EPIC), true){
                @Override
                public boolean isFoil(ItemStack stack) {
                    return true;
                }
            }
    );
    public static final RegistryObject<Item> GLOW_BERRY_COTTON_CANDY = ITEMS.register("glow_berry_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.GLOW_BERRY_COTTON_CANDY), true));
    public static final RegistryObject<Item> GOLDEN_APPLE_COTTON_CANDY = ITEMS.register("golden_apple_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.GOLDEN_APPLE_COTTON_CANDY), true));
    public static final RegistryObject<Item> MELON_COTTON_CANDY = ITEMS.register("melon_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.MELON_COTTON_CANDY), true));
    public static final RegistryObject<Item> SWEET_BERRY_COTTON_CANDY = ITEMS.register("sweet_berry_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.SWEET_BERRY_COTTON_CANDY), true));
    public static final RegistryObject<Item> THUNDER_FRUIT_COTTON_CANDY = ITEMS.register("thunder_fruit_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.THUNDER_FRUIT_COTTON_CANDY), true));
    public static final RegistryObject<Item> ASTRAL_BERRY_COTTON_CANDY = ITEMS.register("astral_berry_cotton_candy",
            ()-> new ConsumableItem(cottonCandyItem(DFFoodValue.ASTRAL_BERRY_COTTON_CANDY), true));
    public static final RegistryObject<Item> LOTUS_SEEDS = ITEMS.register("lotus_seeds",
            ()-> new LotusSeed(new Item.Properties()));
    public static final RegistryObject<Item> LOTUS_FLOWER = ITEMS.register("lotus_flower",
            ()-> new PlaceOnWaterBlockItem(DFBlocks.DECORATIVE_LOTUS_FLOWER.get(), new Item.Properties()));
    public static final RegistryObject<Item> BIRD_FEED = ITEMS.register("bird_feed",
            ()-> new BirdFeed(new Item.Properties().stacksTo(16)));
    public static final RegistryObject<Item> CLOUD_BERRY = ITEMS.register("cloud_berries",
            ()-> new ItemNameBlockItem(DFBlocks.CLOUD_BERRY_BUSH.get(), new Item.Properties().food(DFFoodValue.CLOUD_BERRY)));
    public static final RegistryObject<Item> THUNDER_FRUIT_SEED = ITEMS.register("thunder_fruit_seeds",
            ()-> new ItemNameBlockItem(DFBlocks.THUNDER_VINE.get(), new Item.Properties()));
    public static final RegistryObject<Item> ASTRAL_BERRIES = ITEMS.register("astral_berries",
            ()-> new ItemNameBlockItem(DFBlocks.ASTRAL_BERRY_VINES.get(), new Item.Properties().food(DFFoodValue.ASTRAL_BERRY)));
    public static final RegistryObject<Item> CRESCENT_SEEDS = ITEMS.register("crescent_seeds",
            ()-> new ItemNameBlockItem(DFBlocks.CRESCENT_STEM.get(), new Item.Properties()));
    public static final RegistryObject<Item> ORLEANS_PHANTOM_WING = ITEMS.register("new_orleans_phantom_wing",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.ORLEANS_PHANTOM_WING), true));
    public static final RegistryObject<Item> CLOUD_BERRY_CHEESE = ITEMS.register("cheese_cloud_berry_jam",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.CLOUD_BERRY_CHEESE), true));
    public static final RegistryObject<Item> HAM_SALAD = ITEMS.register("ham_salad",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.HAM_SALAD), true));
    public static final RegistryObject<Item> THUNDER_FRUIT_STEW = ITEMS.register("thunder_fruit_stew",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.THUNDER_FRUIT_STEW), true));
    public static final RegistryObject<Item> RAIN_STEW = ITEMS.register("rain_stew",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.RAIN_STEW), true));
    public static final RegistryObject<Item> MUSHROOM_HOTPOT = ITEMS.register("mushroom_hotpot",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.MUSHROOM_HOTPOT), true));
    public static final RegistryObject<Item> LOTUS_LEAF_RICE = ITEMS.register("lotus_leaf_rice",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.LOTUS_LEAF_RICE), true));
    public static final RegistryObject<Item> CHICKEN_SOUP_WITH_LOTUS_SEEDS = ITEMS.register("chicken_soup_with_lotus_seeds",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.CHICKEN_SOUP_WITH_LOTUS_SEEDS), true));
    public static final RegistryObject<Item> LOTUS_ROOT_SALAD = ITEMS.register("lotus_root_salad",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.LOTUS_ROOT_SALAD), false));
    public static final RegistryObject<Item> LOTUS_ROOT_SOUP_WITH_PORK_RIBS = ITEMS.register("lotus_root_soup_with_pork_ribs",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.LOTUS_ROOT_SOUP_WITH_PORK_RIBS), true));
    public static final RegistryObject<Item> LOTUS_SEED_SWEET_PORRIDGE = ITEMS.register("lotus_seed_sweet_porridge",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.LOTUS_SEED_SWEET_PORRIDGE), true));
    public static final RegistryObject<Item> WANING_CRESCENT_PASTA = ITEMS.register("waning_crescent_pasta",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.WANING_CRESCENT_PASTA), true));
    public static final RegistryObject<Item> WAXING_CRESCENT_CAKE = ITEMS.register("waxing_crescent_cake",
            ()-> new ConsumableItem(new Item.Properties().food(DFFoodValue.WAXING_CRESCENT_CAKE), true));
    public static final RegistryObject<Item> WAXING_CRESCENT_EGG_SOUP = ITEMS.register("waxing_crescent_egg_soup",
            ()-> new ConsumableItem(bowlFoodItem(DFFoodValue.WAXING_CRESCENT_EGG_SOUP), true));
    public static final RegistryObject<Item> CLOUD_BREAD = ITEMS.register("cloud_bread",
            ()-> new CloudBread(new Item.Properties().food(DFFoodValue.CLOUD_BREAD), true));
    public static final RegistryObject<Item> CLOUD = ITEMS.register("cloud",
            ()-> new BlockItem(DFBlocks.CLOUD.get(), new Item.Properties()));
    public static final RegistryObject<Item> CLOUD_SILK_BLOCK = ITEMS.register("cloud_silk_block",
            ()-> new BlockItem(DFBlocks.CLOUD_SILK_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> CLOUD_SILK_BED = ITEMS.register("cloud_silk_bed",
            ()-> new BlockItem(DFBlocks.CLOUD_SILK_BED.get(), new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CLOUD_BERRY_PANCAKE_TOWER = ITEMS.register("cloud_berry_pancake_tower",
            ()-> new BlockItem(DFBlocks.CLOUD_BERRY_PANCAKE_TOWER.get(), new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> THUNDER_FRUIT_STEW_BLOCK = ITEMS.register("thunder_fruit_stew_block",
            ()-> new BlockItem(DFBlocks.THUNDER_FRUIT_STEW_BLOCK.get(), new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MUSHROOM_HOTPOT_BLOCK = ITEMS.register("mushroom_hotpot_block",
            ()-> new BlockItem(DFBlocks.MUSHROOM_HOTPOT_BLOCK.get(), new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> LOTUS_LEAF_RICE_BLOCK = ITEMS.register("lotus_leaf_rice_block",
            ()-> new BlockItem(DFBlocks.LOTUS_LEAF_RICE_BLOCK.get(), new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> WEATHER_SOIL_FARMLAND = ITEMS.register("weather_soil_farmland",
            ()-> new BlockItem(DFBlocks.WEATHER_SOIL_FARMLAND.get(), new Item.Properties()));
    public static final RegistryObject<Item> WEATHER_SOIL = ITEMS.register("weather_soil",
            ()-> new BlockItem(DFBlocks.WEATHER_SOIL.get(), new Item.Properties()));
    public static final RegistryObject<Item> CLEAR_CLOUDSHROOM = ITEMS.register("clear_cloudshroom",
            ()-> new BlockItem(DFBlocks.CLEAR_CLOUDSHROOM.get(), new Item.Properties()));
    public static final RegistryObject<Item> RAINY_CLOUDSHROOM = ITEMS.register("rainy_cloudshroom",
            ()-> new BlockItem(DFBlocks.RAINY_CLOUDSHROOM.get(), new Item.Properties()));
    public static final RegistryObject<Item> THUNDER_CLOUDSHROOM = ITEMS.register("thunder_cloudshroom",
            ()-> new BlockItem(DFBlocks.THUNDER_CLOUDSHROOM.get(), new Item.Properties()));
    public static final RegistryObject<Item> CLOUDSHROOM_COLONY = ITEMS.register("cloudshroom_colony",
            ()-> new BlockItem(DFBlocks.CLOUDSHROOM_COLONY.get(), new Item.Properties()));
    public static final RegistryObject<Item> ROOTED_MUD = ITEMS.register("rooted_mud",
            ()-> new BlockItem(DFBlocks.ROOTED_MUD.get(), new Item.Properties()));
    public static final RegistryObject<Item> COTTON_CANDY_MACHINE = ITEMS.register("cotton_candy_machine",
            ()-> new BlockItem(DFBlocks.COTTON_CANDY_MACHINE.get(), new Item.Properties()));
    public static final RegistryObject<Item> CLOUD_BERRY_BAG = ITEMS.register("cloud_berry_bag",
            ()-> new BlockItem(DFBlocks.CLOUD_BERRY_BAG.get(), new Item.Properties()));
    public static final RegistryObject<Item> ASTRAL_BERRY_BAG = ITEMS.register("astral_berry_bag",
            ()-> new BlockItem(DFBlocks.ASTRAL_BERRY_BAG.get(), new Item.Properties()));
    public static final RegistryObject<Item> THUNDER_FRUIT_CRATE = ITEMS.register("thunder_fruit_crate",
            ()-> new BlockItem(DFBlocks.THUNDER_FRUIT_CRATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MOON_RABBISH_CRATE = ITEMS.register("moon_rabbish_crate",
            ()-> new BlockItem(DFBlocks.MOON_RABBISH_CRATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MOON_RABBISH = ITEMS.register("moon_rabbish",
            ()-> new BlockItem(DFBlocks.MOON_RABBISH.get(), new Item.Properties().food(DFFoodValue.MOON_RABBISH)));
    public static final RegistryObject<Item> RAW_MOON_CAKE_SKIN = ITEMS.register("raw_moon_cake_skin",
            ()-> new BlockItem(DFBlocks.RAW_MOON_CAKE_SKIN.get(), new Item.Properties()));
    public static final RegistryObject<Item> GAINT_RABBISH_MOON_CAKE = ITEMS.register("gaint_rabbish_moon_cake",
            ()-> new BlockItem(DFBlocks.GAINT_RABBISH_MOON_CAKE.get(), new Item.Properties()));
    public static final RegistryObject<Item> LOTUS_ROOT_CRATE = ITEMS.register("lotus_root_crate",
            ()-> new BlockItem(DFBlocks.LOTUS_ROOT_CRATE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MOONSHADE = ITEMS.register("moonshade",
            ()-> new BlockItem(DFBlocks.MOONSHADE.get(), new Item.Properties()));
    public static final RegistryObject<Item> MOONSHADE_PETALS = ITEMS.register("moonshade_petals",
            ()-> new BlockItem(DFBlocks.MOONSHADE_PETALS.get(), new Item.Properties()));
    public static final RegistryObject<Item> CELESTIAL_PUDDING = ITEMS.register("celestial_pudding",
            ()-> new BlockItem(DFBlocks.CELESTIAL_PUDDING_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> WAXING_CRESCENT_SILVERMELON = ITEMS.register("waxing_crescent_silvermelon",
            ()-> new BlockItem(DFBlocks.WAXING_CRESCENT_SILVERMELON.get(), new Item.Properties()));
    public static final RegistryObject<Item> WANING_CRESCENT_SILVERMELON = ITEMS.register("waning_crescent_silvermelon",
            ()-> new BlockItem(DFBlocks.WANING_CRESCENT_SILVERMELON.get(), new Item.Properties()));
    public static final RegistryObject<Item> MIXING_CRESCENT_SILVERMELON = ITEMS.register("mixing_crescent_silvermelon",
            ()-> new BlockItem(DFBlocks.MIXING_CRESCENT_SILVERMELON.get(), new Item.Properties()));
    public static final RegistryObject<Item> WANING_CRESCENT_JELLY_BLOCK = ITEMS.register("waning_crescent_jelly_block",
            ()-> new BlockItem(DFBlocks.WANING_CRESCENT_JELLY_BLOCK.get(), new Item.Properties().stacksTo(1)));
    public static final Supplier<Item> WAXING_CRESCENT_EGG_SOUP_BLOCK = ITEMS.register("waxing_crescent_egg_soup_block",
            ()-> new BlockItem(DFBlocks.WAXING_CRESCENT_EGG_SOUP_BLOCK.get(), new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> MOONSHADE_NECTAR = ITEMS.register("moonshade_nectar",
            ()-> new HoneyBottleItem(new Item.Properties().food(DFFoodValue.MOONSHADE_NECTAR).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16)));
    public static final RegistryObject<Item> CHARGED_ROSE_TEA = ITEMS.register("charged_rose_tea",
            ()-> new DrinkableItem(drinkItem().food(DFFoodValue.CHARGED_ROSE_TEA), true, false));
    public static final RegistryObject<Item> SPARKTRICITY_SODA = ITEMS.register("sparktricity_soda",
            ()-> new DrinkableItem(drinkItem().food(DFFoodValue.SPARKTRICITY_SODA), true, false));
    public static final RegistryObject<Item> RABBISH_JUICE = ITEMS.register("rabbish_juice",
            ()-> new DrinkableItem(new Item.Properties().food(DFFoodValue.RABBISH_JUICE), true, false));
    public static final RegistryObject<Item> COOK_BOOK = ITEMS.register("cook_book",
            ()-> new CookBook(new Item.Properties().stacksTo(1)));
    public static final RegistryObject<Item> CLEAR_HORN = ITEMS.register("clear_horn",
            ()-> new AerolopeHorn(new Item.Properties().stacksTo(1), 0));
    public static final RegistryObject<Item> RAINY_HORN = ITEMS.register("rainy_horn",
            ()-> new AerolopeHorn(new Item.Properties().stacksTo(1), 1));
    public static final RegistryObject<Item> THUNDER_HORN = ITEMS.register("thunder_horn",
            ()-> new AerolopeHorn(new Item.Properties().stacksTo(1), 2));
    public static final RegistryObject<Item> WILD_LOTUS = ITEMS.register("wild_lotus",
            ()-> new DoubleHighBlockItem(DFBlocks.WILD_LOTUS.get(), new Item.Properties()));
    public static final RegistryObject<Item> PHANTOM_MEMBRANE_BALLOON = ITEMS.register("phantom_membrane_balloon",
            ()-> new PhantomMembraneBalloon(new Item.Properties()));

    public static final RegistryObject<Item> AEROLOPE_SPAWN_EGG = ITEMS.register("aerolope_spawn_egg",
            ()-> new ForgeSpawnEggItem(DFEntityTypes.AEROLOPE, 0xb7a6ba, 0x4a486f, new Item.Properties()));

    public static final RegistryObject<Item> STARDROP_HEART = ITEMS.register("stardrop_heart",
            ()-> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HARDCORE_STARDROP_HEART = ITEMS.register("hardcore_stardrop_heart",
            ()-> new Item(new Item.Properties()));
}
