package com.example.autokey;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = AutoKeyMod.MODID, value = Dist.CLIENT)
public class AutoKeyCommand {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("autokey")
                .then(Commands.literal("interval")
                        .then(Commands.argument("seconds", DoubleArgumentType.doubleArg(0.1, 3600))
                                .executes(ctx -> {
                                    double sec = DoubleArgumentType.getDouble(ctx, "seconds");
                                    AutoKeyHandler.intervalSeconds = sec;
                                    ctx.getSource().sendSuccess(
                                            () -> Component.literal("间隔已设为 " + sec + " 秒。"),
                                            false);
                                    return 1;
                                })
                        )
                )
        );
    }
}