package net.cardt.bossequip.client;

import net.cardt.bossequip.BossEquip;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = BossEquip.MODID, value = Dist.CLIENT)
public class EqClientSetup {
    public static final KeyMapping TOGGLE_SHADER_KEY = new KeyMapping(
            "key.bossequip.toggle_shader",
            GLFW.GLFW_KEY_GRAVE_ACCENT,
            "key.categories.bossequip"
    );
    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_SHADER_KEY);
    }
}
