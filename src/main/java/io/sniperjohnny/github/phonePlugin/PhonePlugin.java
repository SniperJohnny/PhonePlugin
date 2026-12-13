package io.sniperjohnny.github.phonePlugin;

import io.sniperjohnny.github.phonePlugin.listeners.PhoneOpenGuiListener;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class PhonePlugin extends JavaPlugin {
    private static PhonePlugin instance;
    private static NamespacedKey key;
    @Override
    public void onEnable() {
        key = new NamespacedKey(this, "is_phone");

        instance = this;
        getCommand("phone").setExecutor(new PhoneCommand());
        getServer().getPluginManager().registerEvents(new PhoneOpenGuiListener(), this);
        // Plugin startup logic
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
    public static PhonePlugin getInstance(){
        return instance;
    }
    public static NamespacedKey getPhoneItemKey() {
        return key;
       }
}
