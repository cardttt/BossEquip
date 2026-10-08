package net.cardt.bossequip.block;

import net.cardt.bossequip.BossEquip;
import net.cardt.bossequip.item.EqItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class EqBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(BossEquip.MODID);

    public static final DeferredBlock<Block> HAUNTED_GEM_ORE = registerBlock("haunted_gem_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(4)));

    public static final DeferredBlock<Block> DEEPSLATE_HAUNTED_GEM_ORE = registerBlock("deepslate_haunted_gem_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(5)));

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
    public static <T extends Block> DeferredBlock<T> registerBlock(String id, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(id, block);
        registerItem(id, toReturn);
        return toReturn;
    }
    public static <T extends Block> void registerItem(String id, DeferredBlock<T> block) {
        EqItems.ITEMS.register(id,
                () -> new BlockItem(block.get(), new Item.Properties()));
    }
}
