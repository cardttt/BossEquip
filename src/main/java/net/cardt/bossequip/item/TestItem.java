package net.cardt.bossequip.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TestItem extends Item {
    public TestItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        BlockPos pos = BlockPos.containing(player.getEyePosition().add(player.getLookAngle().scale(16)));
        level.explode(null, null, null, pos.getX(), pos.getY(), pos.getZ(), 20, false, Level.ExplosionInteraction.BLOCK);
        return InteractionResultHolder.pass(player.getItemInHand(usedHand));
    }
}
