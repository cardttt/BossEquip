package net.cardt.bossequip.world.damagesource;

import net.cardt.bossequip.BossEquip;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public class EqDamageTypes {
    public static final ResourceKey<DamageType> EATEN = ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(BossEquip.MODID, "eaten"));
}
