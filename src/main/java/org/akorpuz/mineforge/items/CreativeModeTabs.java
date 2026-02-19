package org.akorpuz.mineforge.items;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.akorpuz.mineforge.Mineforge;
import org.akorpuz.mineforge.blocks.ModBlocks;

import java.util.function.Supplier;

public class CreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Mineforge.MODID);

    public static final Supplier<CreativeModeTab> MINEFORGE_ITEMS_TAB = CREATIVE_MOD_TAB.register("mineforge_items_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(ModItems.GRAPHITE.get()))
                    .title(Component.translatable("creativetab.mineforge.graphite.items"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModItems.GRAPHITE);
                        output.accept(ModItems.ESTEATITE_FRAGMENT);
                        output.accept(ModItems.COPPER_DUST);
                        output.accept(ModItems.IRON_DUST);
                        output.accept(ModItems.GOLD_DUST);
                        output.accept(ModItems.CRUCIBLE);
                        output.accept(ModItems.CRUCIBLE_COPPER);
                        output.accept(ModItems.CRUCIBLE_IRON);
                        output.accept(ModItems.CRUCIBLE_GOLD);
                    })).build());

    public static final Supplier<CreativeModeTab> MINEFORGE_BLOCKS_TAB = CREATIVE_MOD_TAB.register("mineforge_blocks_tab",
            ()-> CreativeModeTab.builder().icon(()-> new ItemStack(ModBlocks.ESTEATITE_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(Mineforge.MODID,"mineforge_items_tab"))
                    .title(Component.translatable("creativetab.mineforge.graphite.blocks"))
                    .displayItems(((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.ESTEATITE_BLOCK);
                    })).build());


    public static void register(IEventBus bus){
        CREATIVE_MOD_TAB.register(bus);
    }
}
