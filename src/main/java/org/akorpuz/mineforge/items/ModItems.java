package org.akorpuz.mineforge.items;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.akorpuz.mineforge.Mineforge;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Mineforge.MODID);

    public static final DeferredItem<Item> GRAPHITE =ITEMS.register("graphite",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ESTEATITE_FRAGMENT = ITEMS.register("esteatite_fragment",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> IRON_DUST = ITEMS.register("iron_powder",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> COPPER_DUST = ITEMS.register("copper_powder",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GOLD_DUST = ITEMS.register("gold_powder",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUCIBLE = ITEMS.register("crucible",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUCIBLE_IRON = ITEMS.register("crucible_iron",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUCIBLE_COPPER = ITEMS.register("crucible_copper",
            ()-> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUCIBLE_GOLD = ITEMS.register("crucible_gold",
            ()-> new Item(new Item.Properties()));
    public static void register(IEventBus bus){
        ITEMS.register(bus);
    }
}
