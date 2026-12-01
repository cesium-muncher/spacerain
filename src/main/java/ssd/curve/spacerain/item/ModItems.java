package ssd.curve.spacerain.item;

import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ssd.curve.spacerain.Spacerain;
import ssd.curve.spacerain.item.custom.*;
import ssd.curve.spacerain.item.scrolls.*;
import ssd.curve.spacerain.util.ModRarities;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Spacerain.MODID);

    public static final RegistryObject<Item> COBALT_INGOT = ITEMS.register("cobalt_ingot",
            () -> new Item(new Item.Properties()));



    public static final RegistryObject<Item> COBALT_SWORD = ITEMS.register("cobalt_sword",
            () -> new SwordItem(ModToolTiers.COBALT, 3, -2.4f, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_PICKAXE = ITEMS.register("cobalt_pickaxe",
            () -> new PickaxeItem(ModToolTiers.COBALT, 1, -2.8f, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_AXE = ITEMS.register("cobalt_axe",
            () -> new AxeItem(ModToolTiers.COBALT, 6, -3.1f, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_SHOVEL = ITEMS.register("cobalt_shovel",
            () -> new ShovelItem(ModToolTiers.COBALT, 1.5f, -3, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_HOE = ITEMS.register("cobalt_hoe",
            () -> new HoeItem(ModToolTiers.COBALT, -2, -1, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_OMICRON = ITEMS.register("cobalt_omicron",
            () -> new OmicronItem(ModToolTiers.COBALT, 5, -2f, new Item.Properties()));
    public static final RegistryObject<Item> AWAKENED_COBALT_OMICRON = ITEMS.register("awakened_cobalt_omicron",
            () -> new OmicronItem(ModToolTiers.OMICRON, 7, -1.8f, new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));
    public static final RegistryObject<Item> STELLAR_COBALT_OMICRON = ITEMS.register("stellar_cobalt_omicron",
            () -> new StellarOmicronItem(ModToolTiers.OMICRON, 9, -1.6f, new Item.Properties().rarity(ModRarities.RARITY_STELLAR)));
    public static final RegistryObject<Item> RITUAL_STAFF = ITEMS.register("ritual_staff",
            () -> new StaffItem(new Item.Properties().stacksTo(1)));

    public static final RegistryObject<Item> COBALT_HELMET = ITEMS.register("cobalt_helmet",
            () -> new ArmorItem(ModArmorMaterials.COBALT, ArmorItem.Type.HELMET, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_CHESTPLATE = ITEMS.register("cobalt_chestplate",
            () -> new ArmorItem(ModArmorMaterials.COBALT, ArmorItem.Type.CHESTPLATE, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_LEGGINGS = ITEMS.register("cobalt_leggings",
            () -> new ArmorItem(ModArmorMaterials.COBALT, ArmorItem.Type.LEGGINGS, new Item.Properties()));
    public static final RegistryObject<Item> COBALT_BOOTS = ITEMS.register("cobalt_boots",
            () -> new ArmorItem(ModArmorMaterials.COBALT, ArmorItem.Type.BOOTS, new Item.Properties()));


    public static final RegistryObject<Item> COBALT_CATALYST = ITEMS.register("cobalt_catalyst",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> FALLEN_SIGIL = ITEMS.register("fallen_sigil",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> AWAKENED_SIGIL = ITEMS.register("awakened_sigil",
            () -> new Item(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));
    public static final RegistryObject<Item> ASTRAL_JEWEL = ITEMS.register("astral_jewel",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STELLAR_JEWEL = ITEMS.register("stellar_jewel",
            () -> new Item(new Item.Properties().rarity(ModRarities.RARITY_STELLAR)));
    public static final RegistryObject<Item> STELLAR_SIGIL = ITEMS.register("stellar_sigil",
            () -> new Item(new Item.Properties().rarity(ModRarities.RARITY_STELLAR)));


    public static final RegistryObject<Item> SPECTROGRAPH = ITEMS.register("spectrograph",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> COBALT_BOTTLE = ITEMS.register("cobalt_bottle",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> LIGHT_ELEMENTS = ITEMS.register("light_elements",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MEDIUM_ELEMENTS = ITEMS.register("medium_elements",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HEAVY_ELEMENTS = ITEMS.register("heavy_elements",
            () -> new Item(new Item.Properties().craftRemainder(COBALT_BOTTLE.get())));
    public static final RegistryObject<Item> EXOTIC_ELEMENTS = ITEMS.register("exotic_elements",
            () -> new Item(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));

    public static final RegistryObject<Item> INKWELL = ITEMS.register("inkwell",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ASTRAL_INK = ITEMS.register("astral_ink",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> REFINED_INK = ITEMS.register("refined_ink",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HATEFUL_INK = ITEMS.register("hateful_ink",
            () -> new Item(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));
    public static final RegistryObject<Item> STELLAR_INK = ITEMS.register("stellar_ink",
            () -> new Item(new Item.Properties().rarity(ModRarities.RARITY_STELLAR)));
    public static final RegistryObject<Item> PARCHMENT = ITEMS.register("parchment",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BERYLLIUM = ITEMS.register("beryllium_powder",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SILICON = ITEMS.register("silicon_powder",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CARBON = ITEMS.register("carbon_powder",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NETH1 = ITEMS.register("raw_zoltan",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> NETH2 = ITEMS.register("tantalum_hafnium_carbide_powder",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MORTAR = ITEMS.register("cobalt_mortar",
            () -> new MortarItem(new Item.Properties()));


    public static final RegistryObject<Item> DEBUG_SCROLL = ITEMS.register("debug_scroll",
            () -> new RitualScrollItem(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_TRANS_IRON = ITEMS.register("scroll_transmutate_iron",
            () -> new ScrollTransmutateIron(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_TRANS_OBSIDIAN = ITEMS.register("scroll_transmutate_obsidian",
            () -> new ScrollTransmutateObsidian(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_OMICRON = ITEMS.register("scroll_omicron",
            () -> new ScrollOmicronCreation(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_TRUE_LIGHT = ITEMS.register("scroll_true_light",
            () -> new ScrollGoodEffects(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_RESIST = ITEMS.register("scroll_extended_endurance",
            () -> new ScrollLongResist(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_REGEN = ITEMS.register("scroll_extended_healing",
            () -> new ScrollLongRegen(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_FOOD = ITEMS.register("scroll_saturate",
            () -> new ScrollFood(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_BOVINOMANCY = ITEMS.register("scroll_bovinomancy",
            () -> new ScrollBovinomancy(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_FAMINE = ITEMS.register("scroll_famine",
            () -> new ScrollFamine(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_GLOBAL_WARMING = ITEMS.register("scroll_global_warming",
            () -> new ScrollGlobalWarming(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_RAIN = ITEMS.register("scroll_rain",
            () -> new ScrollRain(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_STELLARIS = ITEMS.register("scroll_stellaris",
            () -> new ScrollBlight(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));
    public static final RegistryObject<Item> SCROLL_AWAKEN = ITEMS.register("scroll_awaken",
            () -> new ScrollAwaken(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));
    public static final RegistryObject<Item> SCROLL_TOTEMIZATION = ITEMS.register("scroll_totemization",
            () -> new ScrollTotemization(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_APPLECHANTMENT = ITEMS.register("scroll_applechantment",
            () -> new ScrollApplechantment(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_LIGHTNING = ITEMS.register("scroll_lightning",
            () -> new ScrollLightningStrike(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_FIREBALL = ITEMS.register("scroll_fireball",
            () -> new ScrollFireBall(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_ATOMIC = ITEMS.register("scroll_atomic",
            () -> new ScrollAtomic(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_WARP = ITEMS.register("scroll_warp",
            () -> new ScrollWarp(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_METEOR = ITEMS.register("scroll_meteor",
            () -> new ScrollMeteor(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_STAFF = ITEMS.register("scroll_ritual_staff",
            () -> new ScrollRitualStaff(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_OMISTELL = ITEMS.register("scroll_omicron_stellar",
            () -> new ScrollOmicronStellarization(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));
    public static final RegistryObject<Item> SCROLL_OMIAWAK = ITEMS.register("scroll_omicron_awaken",
            () -> new ScrollOmicronAwakening(new Item.Properties()));
    public static final RegistryObject<Item> SCROLL_STELLINK = ITEMS.register("scroll_stellar_ink",
            () -> new ScrollStellarInk(new Item.Properties().rarity(ModRarities.RARITY_AWAKENED)));




    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
