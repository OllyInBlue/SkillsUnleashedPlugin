package dev.zisk.skillsUnleashed;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class MenuListener implements Listener {

    private final SkillsUnleashed plugin;

    public MenuListener(SkillsUnleashed plugin) {
        this.plugin = plugin;
    }
    @EventHandler
    public void onMenuClick(InventoryClickEvent event) {
        Player player = (Player) event.getWhoClicked();
        PlayerProfile profile = plugin.getPlayerProfiles().get(player.getUniqueId());
        if(event.getView().getTitle().equals("Skills Menu") ||
                (event.getView().getTitle().equals("Foraging Levels") ||
                        (event.getView().getTitle().equals("Mining Levels") ||
                                (event.getView().getTitle().equals("Combat Levels"))))){

            event.setCancelled(true);

            if(event.getCurrentItem() != null && event.getCurrentItem().getType().name().contains("PICKAXE")){
                SkillsMenu.miningLevelsMenu(player, profile, event);
            }
            if(event.getCurrentItem() != null && event.getCurrentItem().getType().name().contains("AXE")){
                SkillsMenu.foragingLevelsMenu(player, profile, event);
            }
            if(event.getCurrentItem() != null && event.getCurrentItem().getType().name().contains("SWORD")){
                SkillsMenu.combatLevels(player, profile, event);
            }

        }
    }
}
