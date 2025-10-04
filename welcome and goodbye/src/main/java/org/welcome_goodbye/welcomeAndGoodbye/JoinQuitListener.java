package com.example.welcome;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class JoinQuitListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        // Send a private welcome message to the joining player
        player.sendMessage("Welcome, " + player.getName() + "!");
        // Leave the default join message alone (server will show its normal join message)
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent event) {
        String name = event.getPlayer().getName();
        // Suppress the default quit message to avoid duplicate messages
        event.setQuitMessage(null);
        // Announce to everyone
        Bukkit.getServer().broadcastMessage(name + " has left the server.");
    }
}