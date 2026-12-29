package com.example.autokey;

import net.minecraft.client.Minecraft;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = AutoKeyMod.MODID, value = Dist.CLIENT)
public class AutoKeyHandler {
    private static long lastPressTime = 0;
    public static double intervalSeconds = 5.0;   // 改成秒，默认5秒
    private static boolean enabled = false;
    private static boolean wasToggleDown = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        // 处理开关按键
        KeyMapping toggleKey = KeyBindings.toggleKeyMapping;
        if (!toggleKey.isUnbound()) {
            boolean isDown = toggleKey.isDown();
            if (isDown && !wasToggleDown) {
                enabled = !enabled;
                mc.player.displayClientMessage(
                        Component.literal("自动按键已" + (enabled ? "§a启用" : "§c禁用")),
                        true
                );
            }
            wasToggleDown = isDown;
        }

        if (!enabled) return;

        KeyMapping key = KeyBindings.autoKeyMapping;
        if (key.isUnbound()) return;

        long now = System.currentTimeMillis();
        long intervalMillis = (long)(intervalSeconds * 1000);  // 转为毫秒
        if (now - lastPressTime >= intervalMillis) {
            try {
                long window = mc.getWindow().getWindow();
                int keyCode = key.getKey().getValue();
                int scanCode = GLFW.glfwGetKeyScancode(keyCode);

                if (mc.keyboardHandler != null) {
                    mc.keyboardHandler.keyPress(window, keyCode, scanCode, GLFW.GLFW_PRESS, 0);
                    mc.keyboardHandler.keyPress(window, keyCode, scanCode, GLFW.GLFW_RELEASE, 0);
                }
            } catch (Exception e) {
                int keyCode = key.getKey().getValue();
                int scanCode = GLFW.glfwGetKeyScancode(keyCode);
                net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(
                        new net.minecraftforge.client.event.InputEvent.Key(keyCode, scanCode, GLFW.GLFW_PRESS, 0));
                net.minecraftforge.common.MinecraftForge.EVENT_BUS.post(
                        new net.minecraftforge.client.event.InputEvent.Key(keyCode, scanCode, GLFW.GLFW_RELEASE, 0));
            }
            lastPressTime = now;
        }
    }
}