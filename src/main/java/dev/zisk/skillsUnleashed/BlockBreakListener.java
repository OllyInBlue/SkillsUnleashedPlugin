package dev.zisk.skillsUnleashed;

import org.bukkit.block.Block;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.UUID;

public class BlockBreakListener implements Listener {

    private final SkillsUnleashed plugin;

    public BlockBreakListener(SkillsUnleashed plugin){
        this.plugin = plugin;
    }

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event){
        UUID uuid = event.getPlayer().getUniqueId();

        var profiles = plugin.getPlayerProfiles();

        if(!profiles.containsKey(uuid)){
            profiles.put(uuid, new PlayerProfile());
        }

        PlayerProfile profile = profiles.get(uuid);
        profile.miningXP += 1.0;

        event.getPlayer().sendMessage("You gained 1 Mining XP! Total: " + profile.miningXP);
    }
}
