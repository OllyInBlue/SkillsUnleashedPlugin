package dev.zisk.skillsUnleashed;

import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDeathEvent;

import java.util.UUID;

public class CombatListener implements Listener {

    private final SkillsUnleashed plugin;

    public CombatListener(SkillsUnleashed plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        Player killer = event.getEntity().getKiller();
        if (killer != null) {
            String mobName = event.getEntityType().name();

            double xpAmount = plugin.getXPConfig().getDouble("Combat." + mobName, 0.0);

            if(xpAmount > 0) {
                UUID uuid = killer.getUniqueId();
                PlayerProfile profile = plugin.getPlayerProfiles().computeIfAbsent(uuid, k -> new PlayerProfile());
                handleXPGain(killer, profile, xpAmount, "Combat");
            }

        }
    }


    private void handleXPGain(Player player, PlayerProfile profile, double amount, String skill) {
        if (skill.equals("Combat")) {
            profile.combatXP += amount;
            double combatXpNeeded = profile.combatLevel * 100;

            player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                    new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Combat XP §7(" + profile.combatXP + "/" + (profile.combatLevel * 100) + ")"));

            if (profile.combatXP >= combatXpNeeded) {
                profile.combatXP -= combatXpNeeded;
                profile.combatLevel++;

                player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
                player.sendMessage("§6§lLEVEL UP! §4You are now Combat Level §f" + profile.combatLevel);
            }
        }
    }
}
