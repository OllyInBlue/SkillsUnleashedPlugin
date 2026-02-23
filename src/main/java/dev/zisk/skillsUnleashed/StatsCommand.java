package dev.zisk.skillsUnleashed;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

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

        if (label.equalsIgnoreCase("skills")){
            SkillsMenu.open(player, profile);
        }
        else{
            return true;
        }
        return true;
    }
}
