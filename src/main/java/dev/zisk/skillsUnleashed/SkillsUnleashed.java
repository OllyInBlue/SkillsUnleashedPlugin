package dev.zisk.skillsUnleashed;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.UUID;

public final class SkillsUnleashed extends JavaPlugin {

    private final HashMap<UUID, PlayerProfile> playerProfiles = new HashMap<>();

    @Override
    public void onEnable() {
        getLogger().info("SkillsUnleashed has been Enabled!");
        getServer().getPluginManager().registerEvents(new BlockBreakListener(this), this);
        getCommand("stats").setExecutor(new StatsCommand(this));
    }

    @Override
    public void onDisable() {

    }

        public HashMap<UUID, PlayerProfile> getPlayerProfiles(){
        return playerProfiles;
        }
}
