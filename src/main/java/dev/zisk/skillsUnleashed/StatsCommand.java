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
        var profiles = plugin.getPlayerProfiles();

        if(!profiles.containsKey(uuid)){
            player.sendMessage("You havent gained any levels yet... Go mine some blocks");
            return true;
        }

        PlayerProfile profile = profiles.get(uuid);
        player.sendMessage("-----STATS-----");
        player.sendMessage("MINING LEVEL: " + profile.miningLevel);
        player.sendMessage("MINING XP: " + profile.miningXP);

        return true;
    }
}
