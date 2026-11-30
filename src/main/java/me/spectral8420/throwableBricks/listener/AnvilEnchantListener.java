package me.spectral8420.throwableBricks.listener;

import me.spectral8420.throwableBricks.GlobalState;
import me.spectral8420.throwableBricks.ThrowableBricks;
import me.spectral8420.throwableBricks.config.ConfigManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.view.AnvilView;

public class AnvilEnchantListener implements Listener {
    private final ThrowableBricks plugin;

    public AnvilEnchantListener(ThrowableBricks plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onAnvilPrepare(PrepareAnvilEvent event) {
        if(!GlobalState.isEnabled()) {
            return;
        }

        if(!ConfigManager.allowEnchantmentsOnThrowableItem()) {
            return;
        }

        ItemStack target = event.getInventory().getFirstItem();
        ItemStack sacrifice = event.getInventory().getSecondItem();

        if(target == null || !ConfigManager.isThrowMaterial(target.getType())) {
            return;
        }

        AnvilView anvilView = event.getView();

        String renameText = anvilView.getRenameText();
        boolean hasRename = renameText != null && !renameText.isEmpty();

        //if just looking to rename

        if(sacrifice == null) {
            if(hasRename) {
                ItemStack result = target.clone();
                ItemMeta resultMeta = result.getItemMeta();

                if(resultMeta != null) {
                    resultMeta.setDisplayName(renameText);
                    result.setItemMeta(resultMeta);

                    event.setResult(result);
                    anvilView.setRepairCost(1); //add exp cost if wanted
                }
            }

            return;
        }

        if(sacrifice.getType() == Material.ENCHANTED_BOOK) {
            EnchantmentStorageMeta bookMeta = (EnchantmentStorageMeta) sacrifice.getItemMeta();

            int powerLevel = 0;
            int punchLevel = 0;
            int flameLevel = 0;

            if(bookMeta.hasStoredEnchant(Enchantment.POWER)) {
                powerLevel = bookMeta.getStoredEnchantLevel(Enchantment.POWER);
            }

            if(bookMeta.hasStoredEnchant(Enchantment.PUNCH)) {
                punchLevel = bookMeta.getStoredEnchantLevel(Enchantment.PUNCH);
            }

            if(bookMeta.hasStoredEnchant(Enchantment.FLAME)) {
                flameLevel = bookMeta.getStoredEnchantLevel(Enchantment.FLAME);
            }

            if(powerLevel > 0 || punchLevel > 0 || flameLevel > 0 || hasRename) {
                ItemStack result = target.clone();
                ItemMeta resultMeta = result.getItemMeta();

                if(hasRename) {
                    resultMeta.setDisplayName(renameText);
                }

                if(powerLevel > 0) {
                    resultMeta.addEnchant(Enchantment.POWER, powerLevel, false);
                }

                if(punchLevel > 0) {
                    resultMeta.addEnchant(Enchantment.PUNCH, punchLevel, false);
                }

                if(flameLevel > 0) {
                    resultMeta.addEnchant(Enchantment.FLAME, flameLevel, false);
                }

                result.setItemMeta(resultMeta);
                event.setResult(result);
                anvilView.setRepairCost(powerLevel > 0 || punchLevel > 0 || flameLevel > 0 ? 2 : 1); //add exp cost if wanted
            }
        }

        //helps to keep exp cost visible
        org.bukkit.Bukkit.getScheduler().runTask(this.plugin, () -> {
            if(event.getView().getPlayer() instanceof Player player) {
                player.updateInventory();
            }
        });
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if(!ConfigManager.allowEnchantmentsOnThrowableItem()) {
            return;
        }

        if(!(event.getInventory() instanceof AnvilInventory anvil)) {
            return;
        }

        if(event.getRawSlot() != 2) {
            return;
        }

        ItemStack resultItem = anvil.getItem(2);

        if(resultItem == null || resultItem.getType() == Material.AIR) {
            return;
        }

        Player player = Bukkit.getPlayer(event.getWhoClicked().getName());

        if(player == null) {
            return;
        }

        int previousXP = player.getTotalExperience();

        if(ConfigManager.isThrowMaterial(resultItem.getType())) {
            event.setCancelled(false);

            Bukkit.getScheduler().runTask(plugin, () -> {
                ItemStack result = anvil.getItem(2);

                if(result != null) {
                    event.setCursor(result.clone());

                    anvil.setItem(0, new ItemStack(Material.AIR));
                    anvil.setItem(1, new ItemStack(Material.AIR));

                    player.getWorld().playSound(
                            player.getLocation(),
                            Sound.BLOCK_ANVIL_USE,
                            1.0f,
                            1.0f
                    );

                    player.setTotalExperience(previousXP);
                }
            });
        }
    }
}