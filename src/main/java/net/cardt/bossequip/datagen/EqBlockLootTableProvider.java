package net.cardt.bossequip.datagen;

import net.cardt.bossequip.block.EqBlocks;
import net.cardt.bossequip.item.EqItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.Set;

public class EqBlockLootTableProvider extends BlockLootSubProvider {
    protected EqBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        add(EqBlocks.HAUNTED_GEM_ORE.get(),
                block -> createSimpleOreDrops(EqBlocks.HAUNTED_GEM_ORE.get(), EqItems.HAUNTED_GEM.get(), 1.0f, 1.0f));
        add(EqBlocks.DEEPSLATE_HAUNTED_GEM_ORE.get(),
                block -> createSimpleOreDrops(EqBlocks.DEEPSLATE_HAUNTED_GEM_ORE.get(), EqItems.HAUNTED_GEM.get(), 1.0f, 1.0f));
    }

    protected LootTable.Builder createSimpleOreDrops(Block block, Item item, float min, float max) {
        HolderLookup.RegistryLookup<Enchantment> registrylookup = this.registries.lookupOrThrow(Registries.ENCHANTMENT);
        return this.createSilkTouchDispatchTable(
                block,
                this.applyExplosionDecay(
                        block,
                        LootItem.lootTableItem(item)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                                .apply(ApplyBonusCount.addOreBonusCount(registrylookup.getOrThrow(Enchantments.FORTUNE)))
                )
        );

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return EqBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
