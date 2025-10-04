package org.welcome_goodbye.welcomeAndGoodbye;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.StringUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class WelcomeAndGoodbye extends JavaPlugin implements Listener, TabExecutor {

    private final MiniMessage mm = MiniMessage.miniMessage();

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(this, this);

        if (getCommand("welcomeandgoodbye") != null) {
            getCommand("welcomeandgoodbye").setExecutor(this);
            getCommand("welcomeandgoodbye").setTabCompleter(this);
        } else {
            getLogger().severe("Command 'welcomeandgoodbye' missing from plugin.yml!");
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        String name = event.getPlayer().getName();
        String raw = getConfig().getString("join-message", "Welcome <player>.");
        event.joinMessage(mm.deserialize(raw, Placeholder.unparsed("player", name)));
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        String name = event.getPlayer().getName();
        String raw = getConfig().getString("quit-message", "See you next time <player>!");
        event.quitMessage(mm.deserialize(raw, Placeholder.unparsed("player", name)));
    }

    // /welcomeandgoodbye reload
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 1 && args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("welcomeandgoodbye.reload")) {
                sender.sendMessage("You do not have permission to do that.");
                return true;
            }
            reloadConfig();
            sender.sendMessage("WelcomeAndGoodbye config reloaded.");
            return true;
        }
        sender.sendMessage("Usage: /" + label + " reload");
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> completions = new ArrayList<>();
            StringUtil.copyPartialMatches(args[0], List.of("reload"), completions);
            return completions;
        }
        return Collections.emptyList();
    }
}