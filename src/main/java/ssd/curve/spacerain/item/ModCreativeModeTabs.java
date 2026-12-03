package ssd.curve.spacerain.item;


import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ssd.curve.spacerain.Spacerain;
import ssd.curve.spacerain.block.ModBlocks;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Spacerain.MODID);

    public static final RegistryObject<CreativeModeTab> SPACERAIN_TAB = CREATIVE_MODE_TABS.register("spacerain_tab",
    () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(ModBlocks.METEORITE_COBBLE.get()))
            .title(Component.translatable("creativetab.spacerain_tab"))
            .displayItems((ItemDisplayParameters, output) -> {

                output.accept(ModItems.COBALT_INGOT.get());
                output.accept(ModItems.COBALT_SWORD.get());
                output.accept(ModItems.COBALT_PICKAXE.get());
                output.accept(ModItems.COBALT_AXE.get());
                output.accept(ModItems.COBALT_SHOVEL.get());
                output.accept(ModItems.COBALT_HOE.get());
                output.accept(ModItems.COBALT_HELMET.get());
                output.accept(ModItems.COBALT_CHESTPLATE.get());
                output.accept(ModItems.COBALT_LEGGINGS.get());
                output.accept(ModItems.COBALT_BOOTS.get());

                output.accept(ModBlocks.METEORIC_COBALTITE_ORE.get());
                output.accept(ModBlocks.ASTRAL_JEWEL_ORE.get());
                output.accept(ModBlocks.METEORITE_COBBLE.get());
                output.accept(ModBlocks.METEORITE_BLOCK.get());
                output.accept(ModBlocks.METEORITE_BRICKS.get());
                output.accept(ModBlocks.SMOOTH_METEORITE.get());
                output.accept(ModBlocks.CHISELED_METEORITE.get());
                output.accept(ModBlocks.METEORITE_PILLAR.get());
                output.accept(ModBlocks.MOLTEN_METEORITE_BLOCK.get());
                output.accept(ModBlocks.FRIGID_METEORITE_BLOCK.get());
                output.accept(ModBlocks.METEORIC_COPPER_ORE.get());
                output.accept(ModBlocks.METEORIC_IRON_ORE.get());
                output.accept(ModBlocks.METEORIC_GOLD_ORE.get());
                output.accept(ModBlocks.METEORIC_DIAMOND_ORE.get());
                output.accept(ModBlocks.METEORIC_EMERALD_ORE.get());
                output.accept(ModBlocks.METEORIC_REDSTONE_ORE.get());
                output.accept(ModBlocks.METEORIC_LAPIS_ORE.get());
                output.accept(ModBlocks.ASTRAL_ALTAR.get());
                output.accept(ModItems.COBALT_CATALYST.get());
                output.accept(ModItems.FALLEN_SIGIL.get());
                output.accept(ModItems.AWAKENED_SIGIL.get());
                output.accept(ModItems.ASTRAL_JEWEL.get());
                output.accept(ModItems.COBALT_OMICRON.get());
                output.accept(ModItems.AWAKENED_COBALT_OMICRON.get());
                output.accept(ModItems.RITUAL_STAFF.get());

                output.accept(ModBlocks.SCRIBING_TABLE.get());
                output.accept(ModItems.INKWELL.get());
                output.accept(ModItems.PARCHMENT.get());
                output.accept(ModItems.ASTRAL_INK.get());
                output.accept(ModItems.REFINED_INK.get());
                output.accept(ModItems.HATEFUL_INK.get());

                output.accept(ModBlocks.STAR.get());
                output.accept(ModItems.SPECTROGRAPH.get());
                output.accept(ModItems.COBALT_BOTTLE.get());
                output.accept(ModItems.LIGHT_ELEMENTS.get());
                output.accept(ModItems.MEDIUM_ELEMENTS.get());
                output.accept(ModItems.HEAVY_ELEMENTS.get());
                output.accept(ModItems.EXOTIC_ELEMENTS.get());
                output.accept(ModItems.MORTAR.get());
                output.accept(ModItems.BERYLLIUM.get());
                output.accept(ModItems.CARBON.get());
                output.accept(ModItems.SILICON.get());

                output.accept(ModBlocks.SOLARFIELD_1.get());
                output.accept(ModBlocks.SOLARFIELD_2.get());
                output.accept(ModBlocks.SOLARFIELD_3.get());
                output.accept(ModBlocks.SOLARFIELD_4.get());
                output.accept(ModBlocks.SOLARFIELD_5.get());
                output.accept(ModBlocks.SOLARBED.get());
                output.accept(ModItems.NETH1.get());
                output.accept(ModItems.NETH2.get());


                output.accept(ModBlocks.STELLAR_BLIGHT.get());
                output.accept(ModBlocks.STELLAR_JEWEL_ORE.get());
                output.accept(ModItems.STELLAR_JEWEL.get());
                output.accept(ModItems.STELLAR_SIGIL.get());
                output.accept(ModItems.STELLAR_INK.get());
                output.accept(ModItems.STELLAR_COBALT_OMICRON.get());


                output.accept(ModBlocks.NETH_MDB.get());
                output.accept(ModBlocks.END_MDB.get());
                output.accept(ModBlocks.MGEBLOCK.get());
            })
            .build());
    public static final RegistryObject<CreativeModeTab> SPACERAIN_SCROLLS_TAB = CREATIVE_MODE_TABS.register("spacerain_scrolls_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DEBUG_SCROLL.get()))
                    .title(Component.translatable("creativetab.spacerain_scrolls_tab"))
                    .displayItems((ItemDisplayParameters, output) -> {
                        output.accept(ModItems.DEBUG_SCROLL.get());
                        output.accept(ModItems.SCROLL_TRANS_IRON.get());
                        output.accept(ModItems.SCROLL_APPLECHANTMENT.get());
                        output.accept(ModItems.SCROLL_LIGHTNING.get());
                        output.accept(ModItems.SCROLL_FIREBALL.get());
                        output.accept(ModItems.SCROLL_ATOMIC.get());
                        output.accept(ModItems.SCROLL_BOVINOMANCY.get());
                        output.accept(ModItems.SCROLL_WARP.get());
                        output.accept(ModItems.SCROLL_RESIST.get());
                        output.accept(ModItems.SCROLL_REGEN.get());
                        output.accept(ModItems.SCROLL_FOOD.get());
                        // grand
                        output.accept(ModItems.SCROLL_RAIN.get());
                        output.accept(ModItems.SCROLL_METEOR.get());
                        output.accept(ModItems.SCROLL_STAFF.get());
                        output.accept(ModItems.SCROLL_TRUE_LIGHT.get());
                        output.accept(ModItems.SCROLL_TRANS_OBSIDIAN.get());
                        output.accept(ModItems.SCROLL_TOTEMIZATION.get());
                        // evil
                        output.accept(ModItems.SCROLL_FAMINE.get());
                        output.accept(ModItems.SCROLL_GLOBAL_WARMING.get());
                        output.accept(ModItems.SCROLL_OMICRON.get());
                        output.accept(ModItems.SCROLL_OMIAWAK.get());
                        // ancient
                        output.accept(ModItems.SCROLL_AWAKEN.get());
                        output.accept(ModItems.SCROLL_STELLARIS.get());
                        output.accept(ModItems.SCROLL_OMISTELL.get());
                        output.accept(ModItems.SCROLL_STELLINK.get());
                    })
                    .build());



    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
