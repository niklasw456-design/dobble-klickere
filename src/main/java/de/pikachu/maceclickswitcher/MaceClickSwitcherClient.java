package de.pikachu.maceclickswitcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.client.player.ClientPreAttackCallback;

/**
 * Click sequence:
 * 1st left click: normal vanilla attack.
 * 2nd left click within the sequence window: cancel the attack and select hotbar slot 3.
 * 3rd left click: normal vanilla attack (now with the item in slot 3, e.g. the mace).
 * The sequence then starts over.
 */
public final class MaceClickSwitcherClient implements ClientModInitializer {
    private static final long SEQUENCE_WINDOW_NANOS = 350_000_000L;

    private static boolean waitingForSecondClick = false;
    private static long firstClickAtNanos = 0L;

    @Override
    public void onInitializeClient() {
        ClientPreAttackCallback.EVENT.register((client, player, clickCount) -> {
            // This callback also runs while the attack key is held. Only count fresh clicks.
            if (clickCount == 0 || player == null || client.screen != null) {
                return false;
            }

            long now = System.nanoTime();

            if (waitingForSecondClick && now - firstClickAtNanos <= SEQUENCE_WINDOW_NANOS) {
                // Second quick click: switch to hotbar slot 3 and suppress this attack.
                waitingForSecondClick = false;
                player.getInventory().setSelectedSlot(2); // Slots are zero-based.
                return true;
            }

            // First click (or a click after the sequence timed out): let Minecraft attack.
            waitingForSecondClick = true;
            firstClickAtNanos = now;
            return false;
        });
    }
}
