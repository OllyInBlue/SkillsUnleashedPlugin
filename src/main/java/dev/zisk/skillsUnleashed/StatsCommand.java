package dev.zisk.skillsUnleashed;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.UUID;

public class StatsCommand implements CommandExecutor {

    private final SkillsUnleashed plugin;

    public StatsCommand(SkillsUnleashed plugin){
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args){
        if (!(sender instanceof Player player)){
            sender.sendMessage("Only players can use this command");
            return true;
        }

        UUID uuid = player.getUniqueId();

        PlayerProfile profile = plugin.getPlayerProfiles().computeIfAbsent(uuid, k -> new PlayerProfile());

        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("reload")) {
                if (!player.hasPermission("skills.admin")) {
                    player.sendMessage("§cYou don't have permission to reload configs!");
                    return true;
                }

                plugin.reloadCustomConfigs();
                player.sendMessage("§a[Skills] Configuration reloaded!");
                return true;
            }
        }
        SkillsMenu.open(player, profile);
        return true;
        }
    }


