package de.MausDragoner431.deathDropProtection;

import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public class Keys {
    public static NamespacedKey DEATH_DROP;

    public static void init(JavaPlugin plugin) {
        DEATH_DROP = new NamespacedKey(plugin, "death_drop");
    }
}
