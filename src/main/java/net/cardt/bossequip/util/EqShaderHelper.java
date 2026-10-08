package net.cardt.bossequip.util;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

public class EqShaderHelper {
    public static boolean shaderActive = false;
    // public static boolean itemHoldingShaderActive = false;
    public static void applyShader(Minecraft minecraft, ResourceLocation shaderLocation) {
        if (minecraft.gameRenderer != null && minecraft.level != null) {
            minecraft.gameRenderer.loadEffect(shaderLocation);
            shaderActive = true;
        }
    }
    public static void removeShader(Minecraft minecraft) {
        if (minecraft.gameRenderer != null && minecraft.level != null) {
            minecraft.gameRenderer.shutdownEffect();
            shaderActive = false;
        }
    }
    public static void toggleShader(Minecraft minecraft, ResourceLocation shaderLocation) {
        if (minecraft.gameRenderer != null && minecraft.level != null) {
            if (shaderActive) {
                minecraft.gameRenderer.shutdownEffect();
            } else {
                minecraft.gameRenderer.loadEffect(shaderLocation);
            }
            shaderActive = !shaderActive;
        }
    }
}
