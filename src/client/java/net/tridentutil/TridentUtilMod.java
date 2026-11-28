package net.tridentutil;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class TridentUtilMod implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY =
        KeyMapping.Category.register(Identifier.fromNamespaceAndPath("tridentutil", "controls"));

    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        TridentUtil.load();

        // Phím bật/tắt: mặc định là R (đổi trong Options > Controls)
        toggleKey = KeyBindingHelper.registerKeyBinding(
            new KeyMapping("key.tridentutil.toggle", InputConstants.Type.KEYSYM, 82, CATEGORY));

        ClientTickEvents.END_CLIENT_TICK.register(mc -> {
            while (toggleKey.consumeClick()) {
                TridentUtil.setEnabled(!TridentUtil.enabled());
                overlay(mc, "Trident Util: " + (TridentUtil.enabled() ? "BẬT" : "TẮT"));
            }
        });

        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
            dispatcher.register(ClientCommandManager.literal("tridentutil")
                .executes(ctx -> {
                    ctx.getSource().sendFeedback(Component.literal(
                        "Trident Util | " + (TridentUtil.enabled() ? "BẬT" : "TẮT")
                            + " | NoWater=" + TridentUtil.noWater()
                            + " | Scale=" + TridentUtil.chargeScale()));
                    return 1;
                })
                .then(ClientCommandManager.literal("toggle").executes(ctx -> {
                    TridentUtil.setEnabled(!TridentUtil.enabled());
                    ctx.getSource().sendFeedback(Component.literal(
                        "Trident Util: " + (TridentUtil.enabled() ? "BẬT" : "TẮT")));
                    return 1;
                }))
                .then(ClientCommandManager.literal("nowater")
                    .then(ClientCommandManager.argument("value", BoolArgumentType.bool()).executes(ctx -> {
                        boolean v = BoolArgumentType.getBool(ctx, "value");
                        TridentUtil.setNoWater(v);
                        ctx.getSource().sendFeedback(Component.literal("No Water = " + v));
                        return 1;
                    })))
                .then(ClientCommandManager.literal("scale")
                    .then(ClientCommandManager.argument("value", FloatArgumentType.floatArg(0.0F, 1.0F)).executes(ctx -> {
                        float v = FloatArgumentType.getFloat(ctx, "value");
                        TridentUtil.setChargeScale(v);
                        ctx.getSource().sendFeedback(Component.literal("Charge Scale = " + v));
                        return 1;
                    })))
            ));
    }

    private static void overlay(Minecraft mc, String text) {
        if (mc.gui != null) {
            mc.gui.setOverlayMessage(Component.literal(text), false);
        }
    }
}
