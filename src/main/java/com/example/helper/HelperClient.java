package com.example.helper;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

/**
 * Combos: Right Alt + Left Shift + letter
 *   T - totem to offhand
 *   C - toggle crit hint
 *   M - elytra -> chestplate, mace hit on the player you look at, back to elytra
 */
public class HelperClient implements ClientModInitializer {
    private boolean wasT, wasC, wasM;
    private boolean critHint = false;
    private final ElytraMace elytraMace = new ElytraMace();

    private static boolean down(long w, int key) {
        return GLFW.glfwGetKey(w, key) == GLFW.GLFW_PRESS;
    }

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            if (mc.player == null || mc.gameMode == null) return;
            long w = mc.getWindow().handle();

            elytraMace.tick(mc);

            boolean combo = mc.screen == null
                    && down(w, GLFW.GLFW_KEY_RIGHT_ALT)
                    && down(w, GLFW.GLFW_KEY_LEFT_SHIFT);

            boolean t = combo && down(w, GLFW.GLFW_KEY_T);
            boolean c = combo && down(w, GLFW.GLFW_KEY_C);
            boolean m = combo && down(w, GLFW.GLFW_KEY_M);

            if (t && !wasT) Totem.toOffhand(mc);
            if (c && !wasC) {
                critHint = !critHint;
                mc.gui.setOverlayMessage(Component.literal("Crit hint: " + (critHint ? "ON" : "OFF")), false);
            }
            if (m && !wasM) elytraMace.start(mc);
            wasT = t; wasC = c; wasM = m;

            if (critHint) CritHint.tick(mc);
        });
    }
}
