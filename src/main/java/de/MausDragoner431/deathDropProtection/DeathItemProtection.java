package de.MausDragoner431.deathDropProtection;

import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public class DeathItemProtection implements Listener {

     public static final List<EntityDamageEvent.DamageCause> damageCauses =
             DeathDropProtection.instance.getConfig().getStringList("protect_against").stream()
                     .map(cause -> EntityDamageEvent.DamageCause.valueOf(cause.toLowerCase()))
                     .toList();

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        event.getDrops().forEach(item -> {
            if (item != null && !item.getType().isAir()) {
                ItemMeta meta = item.getItemMeta();

                if (meta != null) {
                    meta.getPersistentDataContainer().set(
                            Keys.DEATH_DROP,
                            PersistentDataType.BOOLEAN,
                            true
                    );
                    item.setItemMeta(meta);
                }
            }
        });
    }

    @EventHandler
    public void onItemDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Item itemEntity) {
            if (damageCauses.contains(event.getCause())) {
                ItemStack item = itemEntity.getItemStack();
                ItemMeta meta = item.getItemMeta();

                if (meta != null) {
                    event.setCancelled(Boolean.TRUE.equals(meta.getPersistentDataContainer()
                            .get(Keys.DEATH_DROP, PersistentDataType.BOOLEAN)));
                }
            }
        }
    }

    @EventHandler
    public void onItemPickUp(EntityPickupItemEvent event) {
        ItemStack item = event.getItem().getItemStack();
        ItemMeta meta = item.getItemMeta();
        PersistentDataContainer pdc = meta.getPersistentDataContainer();

        if (pdc.has(Keys.DEATH_DROP)) {
            pdc.remove(Keys.DEATH_DROP);
        }
        item.setItemMeta(meta);
    }
}
