package io.sniperjohnny.github.phonePlugin.listeners;

import io.sniperjohnny.github.phonePlugin.PhonePlugin;
import io.sniperjohnny.github.phonePlugin.gui.ExampleGUI;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public class PhoneOpenGuiListener implements Listener {
    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        System.out.println("Player Interacted with smth");
        if (event.getHand() != EquipmentSlot.HAND) return;          // main hand only
        ItemStack item = event.getItem();                            // may be null
        if (item == null || item.getType() == Material.AIR) return;  // empty hand
        if (item.getItemMeta().getPersistentDataContainer().has(PhonePlugin.getPhoneItemKey())) {
            event.getPlayer().sendMessage("You clicked with a Phone!");
            new ExampleGUI().open(event.getPlayer());
        }
    }
}
