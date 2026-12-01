package com.probot.mixin;

import com.probot.CombatMode;
import com.probot.TargetMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    private boolean crystalWasDown;
    private boolean swordWasDown;
    private boolean menuWasDown;

    @Inject(method = "tick", at = @At("TAIL"))
    private void probot$tick(CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();
        long window = GLFW.glfwGetCurrentContext();

        if (window == 0) return;

        boolean crystalDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_C)
                == GLFW.GLFW_PRESS;
        boolean swordDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_F12)
                == GLFW.GLFW_PRESS;
        boolean menuDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_V)
                == GLFW.GLFW_PRESS;

        if (client.player != null && client.screen == null) {
            if (crystalDown && !crystalWasDown) {
                CombatMode.toggleCrystal();
                showMode(client);
            }

            if (swordDown && !swordWasDown) {
                CombatMode.toggleSword();
                showMode(client);
            }

            if (menuDown && !menuWasDown) {
                client.setScreen(new TargetMenu());
            }
        }

        crystalWasDown = crystalDown;
        swordWasDown = swordDown;
        menuWasDown = menuDown;
    }

    private void showMode(Minecraft client) {
        client.player.displayClientMessage(
                Component.literal("ProBot: " + CombatMode.get()), true
        );
    }
}
