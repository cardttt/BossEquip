package net.cardt.bossequip.event;

import net.cardt.bossequip.BossEquip;
import net.cardt.bossequip.client.EqClientSetup;
import net.cardt.bossequip.util.EqShaderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.InputEvent;

@EventBusSubscriber(modid = BossEquip.MODID, value = Dist.CLIENT)
public class EqClientEvents {
    @SubscribeEvent
    public static void onKeyPress(InputEvent.Key event) {
        if (EqClientSetup.TOGGLE_SHADER_KEY.consumeClick()) {
            EqShaderHelper.toggleShader(Minecraft.getInstance(), ResourceLocation.fromNamespaceAndPath("bossequip", "shaders/post/shatterdefault.json"));
        }
    }
}
