package net.cardt.bossequip.datagen;

import net.cardt.bossequip.BossEquip;
import net.cardt.bossequip.item.EqItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class EqItemModelProvider extends ItemModelProvider {
    public EqItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, BossEquip.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(EqItems.BATTERY.get());
        basicItem(EqItems.HAUNTED_GEM.get());
        basicItem(EqItems.HAUNTED_COMPASS.get());
        basicItem(EqItems.TEST_ITEM.get());
    }
}
