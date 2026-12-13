package io.sniperjohnny.github.phonePlugin.phoneSoftware;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public class YamlFileSaverPlayer {
    private JavaPlugin plugin;
    private File playerMessageFolder;
    private File playerFolder;
    private File playerMessagingBlockFolder;
    public YamlFileSaverPlayer(JavaPlugin plugin){
        this.plugin = plugin;
    }
}
