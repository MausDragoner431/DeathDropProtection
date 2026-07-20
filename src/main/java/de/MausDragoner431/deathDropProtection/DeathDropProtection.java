package de.MausDragoner431.deathDropProtection;

import org.bukkit.plugin.java.JavaPlugin;

public final class DeathDropProtection extends JavaPlugin {

    public static DeathDropProtection instance;

    @Override
    public void onEnable() {
        instance = this;

        saveDefaultConfig();

        Keys.init(this);
        this.getServer().getPluginManager().registerEvents(new DeathItemProtection(), this);
    }

    @Override
    public void onDisable() {
        instance = null;
    }
}
