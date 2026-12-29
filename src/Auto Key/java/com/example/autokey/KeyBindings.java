package com.example.autokey;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.lwjgl.glfw.GLFW;

@OnlyIn(Dist.CLIENT)
public class KeyBindings {
    public static final KeyMapping autoKeyMapping = new KeyMapping(
            "key.autokey.auto",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_UNKNOWN,
            "key.categories.autokey"
    );

    // 新增：开关按键，默认用 F6（你可以进游戏改）
    public static final KeyMapping toggleKeyMapping = new KeyMapping(
            "key.autokey.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F6,
            "key.categories.autokey"
    );
}