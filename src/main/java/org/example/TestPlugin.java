package org.example;

import dev.faststats.bukkit.BukkitMetrics;
import dev.faststats.core.ErrorTracker;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class TestPlugin extends JavaPlugin implements Listener {
    private static final ErrorTracker ERROR_TRACKER = ErrorTracker.contextAware();
    private BukkitMetrics metrics;

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        this.metrics = BukkitMetrics.factory()
                .token("2ee682246967303e517be0d593fe7a01")
                .errorTracker(ERROR_TRACKER)
                .create(this);
    }

    @Override
    public void onDisable() {
        this.metrics.shutdown();
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void failurePoint(PlayerInteractEvent playerInteractEvent) {
        Bukkit.getGlobalRegionScheduler().run(this, ignored -> {
                    throw new IllegalArgumentException("Scheduled task.");
                }
        );
        throw new IllegalArgumentException("Player interact");
    }
}
