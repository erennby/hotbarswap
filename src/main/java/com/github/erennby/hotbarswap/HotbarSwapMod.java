package com.github.erennby.hotbarswap;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = "hotbarswapkey", name = "Hotbar Swap", version = "1.0", acceptedMinecraftVersions = "[1.8.9]")
public class HotbarSwapMod {

    // 1 = en ust satir, 2 = orta satir, 3 = hotbar'in hemen ustundeki satir
    private static final int ROW = 3;

    private static KeyBinding swapKey;

    @EventHandler
    public void init(FMLInitializationEvent event) {
        swapKey = new KeyBinding("Swap hotbar with inventory row", Keyboard.KEY_R, "Hotbar Swap");
        ClientRegistry.registerKeyBinding(swapKey);
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.currentScreen != null) return;

        boolean pressed = false;
        while (swapKey.isPressed()) {
            pressed = true;
        }
        if (pressed) {
            swapHotbarWithRow(mc);
        }
    }

    private void swapHotbarWithRow(Minecraft mc) {
        int firstSlotOfRow = 9 + (ROW - 1) * 9;
        int windowId = mc.thePlayer.inventoryContainer.windowId;

        for (int column = 0; column < 9; column++) {
            mc.playerController.windowClick(windowId, firstSlotOfRow + column, column, 2, mc.thePlayer);
        }
    }
}
