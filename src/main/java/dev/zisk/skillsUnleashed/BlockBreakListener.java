package dev.zisk.skillsUnleashed;

import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BlockBreakListener implements Listener {

    private final SkillsUnleashed plugin;

    public BlockBreakListener(SkillsUnleashed plugin){
        this.plugin = plugin;
    }

    private static final Map<Material, Double> ORES = Map.ofEntries(
            Map.entry(Material.DIAMOND_ORE, 50.0),
            Map.entry(Material.DEEPSLATE_DIAMOND_ORE, 50.0),

            Map.entry(Material.EMERALD_ORE, 50.0),
            Map.entry(Material.DEEPSLATE_EMERALD_ORE, 50.0),

            Map.entry(Material.ANCIENT_DEBRIS, 50.0),
            Map.entry(Material.SPAWNER, 50.0),

            Map.entry(Material.GOLD_ORE, 20.0),
            Map.entry(Material.DEEPSLATE_GOLD_ORE, 20.0),
            Map.entry(Material.LAPIS_ORE, 20.0),
            Map.entry(Material.DEEPSLATE_LAPIS_ORE, 20.0),
            Map.entry(Material.REDSTONE_ORE, 20.0),
            Map.entry(Material.DEEPSLATE_REDSTONE_ORE, 20.0),

            Map.entry(Material.RAW_GOLD_BLOCK, 20.0),
            Map.entry(Material.RAW_IRON_BLOCK, 20.0),
            Map.entry(Material.RAW_COPPER_BLOCK, 20.0),

            Map.entry(Material.AMETHYST_CLUSTER, 20.0),
            Map.entry(Material.BUDDING_AMETHYST, 20.0),

            Map.entry(Material.IRON_ORE, 10.0),
            Map.entry(Material.DEEPSLATE_IRON_ORE, 10.0),
            Map.entry(Material.COPPER_ORE, 10.0),
            Map.entry(Material.DEEPSLATE_COPPER_ORE, 10.0),
            Map.entry(Material.LARGE_AMETHYST_BUD, 10.0),

            Map.entry(Material.NETHER_QUARTZ_ORE, 10.0),
            Map.entry(Material.NETHER_GOLD_ORE, 10.0),
            Map.entry(Material.OBSIDIAN, 10.0),
            Map.entry(Material.MAGMA_BLOCK, 10.0),

            Map.entry(Material.COAL_ORE, 5.0),
            Map.entry(Material.DEEPSLATE_COAL_ORE, 5.0),

            Map.entry(Material.SMALL_AMETHYST_BUD, 5.0),
            Map.entry(Material.MEDIUM_AMETHYST_BUD, 5.0),

            Map.entry(Material.POINTED_DRIPSTONE, 5.0),
            Map.entry(Material.DRIPSTONE_BLOCK, 5.0),
            Map.entry(Material.GLOW_LICHEN, 5.0),

            Map.entry(Material.DEEPSLATE, 5.0),
            Map.entry(Material.TUFF, 5.0),
            Map.entry(Material.CALCITE, 5.0)
    );

    private static final Map<Material, Double> LOGS = Map.ofEntries(
            Map.entry(Material.OAK_LOG, 5.0),
            Map.entry(Material.BIRCH_LOG, 5.0),
            Map.entry(Material.SPRUCE_LOG, 5.0),
            Map.entry(Material.JUNGLE_LOG, 5.0),
            Map.entry(Material.ACACIA_LOG, 5.0),
            Map.entry(Material.DARK_OAK_LOG, 5.0),
            Map.entry(Material.MANGROVE_LOG, 10.0),
            Map.entry(Material.CHERRY_LOG, 10.0),

            Map.entry(Material.OAK_WOOD, 5.0),
            Map.entry(Material.BIRCH_WOOD, 5.0),
            Map.entry(Material.SPRUCE_WOOD, 5.0),
            Map.entry(Material.JUNGLE_WOOD, 5.0),
            Map.entry(Material.ACACIA_WOOD, 5.0),
            Map.entry(Material.DARK_OAK_WOOD, 5.0),
            Map.entry(Material.MANGROVE_WOOD, 10.0),
            Map.entry(Material.CHERRY_WOOD, 10.0),

            Map.entry(Material.OAK_LEAVES, 5.0),
            Map.entry(Material.BIRCH_LEAVES, 5.0),
            Map.entry(Material.SPRUCE_LEAVES, 5.0),
            Map.entry(Material.JUNGLE_LEAVES, 5.0),
            Map.entry(Material.ACACIA_LEAVES, 5.0),
            Map.entry(Material.DARK_OAK_LEAVES, 5.0),
            Map.entry(Material.MANGROVE_LEAVES, 10.0),
            Map.entry(Material.CHERRY_LEAVES, 10.0),

            Map.entry(Material.AZALEA, 10.0),
            Map.entry(Material.FLOWERING_AZALEA, 10.0),

            Map.entry(Material.MUSHROOM_STEM, 10.0),
            Map.entry(Material.BROWN_MUSHROOM_BLOCK, 10.0),
            Map.entry(Material.RED_MUSHROOM_BLOCK, 10.0),

            Map.entry(Material.NETHER_WART_BLOCK, 10.0),
            Map.entry(Material.WARPED_WART_BLOCK, 10.0),

            Map.entry(Material.CRIMSON_STEM, 20.0),
            Map.entry(Material.WARPED_STEM, 20.0),
            Map.entry(Material.CRIMSON_HYPHAE, 20.0),
            Map.entry(Material.WARPED_HYPHAE, 20.0),

            Map.entry(Material.CHORUS_PLANT, 20.0),
            Map.entry(Material.CHORUS_FLOWER, 50.0),

            Map.entry(Material.BIG_DRIPLEAF, 10.0),
            Map.entry(Material.SMALL_DRIPLEAF, 5.0),

            Map.entry(Material.SWEET_BERRY_BUSH, 5.0),
            Map.entry(Material.GLOW_BERRIES, 10.0),

            Map.entry(Material.COCOA, 10.0),

            Map.entry(Material.CACTUS, 10.0),
            Map.entry(Material.SUGAR_CANE, 10.0),

            Map.entry(Material.MELON, 10.0),
            Map.entry(Material.PUMPKIN, 10.0),

            Map.entry(Material.BEE_NEST, 50.0)

    );

    @EventHandler
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        String blockName = event.getBlock().getType().name();
        UUID uuid = event.getPlayer().getUniqueId();

        PlayerProfile profile = plugin.getPlayerProfiles().computeIfAbsent(uuid, k -> new PlayerProfile());

        double miningXP = plugin.getXPConfig().getDouble("Mining." + blockName, 0.0);
        if (miningXP > 0) {
            handleXpGain(player, profile, miningXP, "Mining");
            return;
        }

        double foragingXP = plugin.getXPConfig().getDouble("Foraging." + blockName, 0.0);
        if (foragingXP > 0) {
            handleXpGain(player, profile, foragingXP, "Foraging");
        }

    }
       private void handleXpGain(Player player, PlayerProfile profile, double amount, String skill) {
    if (skill.equals("Mining")){
        profile.miningXP += amount;
        double miningXpNeeded = profile.miningLevel * 100;

        player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Mining XP §7(" + profile.miningXP + "/" + (profile.miningLevel * 100) + ")"));

        if(profile.miningXP >= miningXpNeeded){
            profile.miningXP -= miningXpNeeded;
            profile.miningLevel++;

            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            player.sendMessage("§b§lLEVEL UP! §7You are now Mining Level §f" + profile.miningLevel);
        }
    }

    else if  (skill.equals("Foraging")){
        profile.foragingXP += amount;
        double foragingXpNeeded = profile.foragingLevel * 100;

        player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Foraging XP §7(" + profile.foragingXP + "/" + (profile.foragingLevel * 100) + ")"));

        if(profile.foragingXP >= foragingXpNeeded) {
            profile.foragingXP -= foragingXpNeeded;
            profile.foragingLevel++;

            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            player.sendMessage("§6§lLEVEL UP! §7You are now Foraging Level §f" + profile.foragingLevel);
        }
    }
    else if  (skill.equals("Combat")){
        profile.combatXP += amount;
        double combatXpNeeded = profile.combatLevel * 100;

        player.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                new net.md_5.bungee.api.chat.TextComponent("§b+ " + amount + " Combat XP §7(" + profile.combatXP + "/" + (profile.combatLevel * 100) + ")"));

        if(profile.combatXP >= combatXpNeeded) {
            profile.combatXP -= combatXpNeeded;
            profile.combatLevel++;

            player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 1.0f);
            player.sendMessage("§6§lLEVEL UP! §7You are now Combat Level §f" + profile.combatLevel);
        }
    }
    }
}

