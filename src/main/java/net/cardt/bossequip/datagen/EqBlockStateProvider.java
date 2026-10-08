package net.cardt.bossequip.datagen;

import net.cardt.bossequip.BossEquip;
import net.cardt.bossequip.block.EqBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class EqBlockStateProvider extends BlockStateProvider {
    public EqBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, BossEquip.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(EqBlocks.HAUNTED_GEM_ORE.get(), cubeAll(EqBlocks.HAUNTED_GEM_ORE.get()));
        simpleBlockWithItem(EqBlocks.DEEPSLATE_HAUNTED_GEM_ORE.get(), cubeAll(EqBlocks.DEEPSLATE_HAUNTED_GEM_ORE.get()));
    }
}
