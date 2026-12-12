package io.sniperjohnny.github.phonePlugin;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class PhoneCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Diesen Befehl können nur Spieler benutzen.");
            return true;
        }
        player.getInventory().addItem(PhoneItems.createPhone());
        return true;
    }
}
