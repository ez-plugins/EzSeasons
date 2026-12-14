package com.skyblockexp.lifesteal.seasons.compatibility;

import java.util.concurrent.TimeUnit;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

/**
 * Scheduling helper that works on Bukkit/Paper and on Folia (where the legacy
 * {@code BukkitScheduler} is unsupported). Handles returned are cancel actions.
 */
public final class ReflectionScheduler {

    private ReflectionScheduler() { }

    // Main thread (Folia: global region) execution
    public static void runMain(Plugin plugin, Runnable r) {
        if (ServerEnvironment.isFolia()) {
            Bukkit.getGlobalRegionScheduler().run(plugin, t -> r.run());
            return;
        }
        Bukkit.getScheduler().runTask(plugin, r);
    }

    // Delayed execution; returns a cancel action
    public static Runnable runDelayed(Plugin plugin, Runnable r, long delayTicks) {
        if (ServerEnvironment.isFolia()) {
            final var task = Bukkit.getGlobalRegionScheduler()
                    .runDelayed(plugin, t -> r.run(), Math.max(1L, delayTicks));
            return task::cancel;
        }
        final BukkitTask task = Bukkit.getScheduler().runTaskLater(plugin, r, delayTicks);
        return task::cancel;
    }

    // Repeating task on the main thread (Folia: global region); returns a cancel action
    public static Runnable runRepeating(Plugin plugin, Runnable r, long periodTicks) {
        final long period = Math.max(1L, periodTicks);
        if (ServerEnvironment.isFolia()) {
            final var task = Bukkit.getGlobalRegionScheduler()
                    .runAtFixedRate(plugin, t -> r.run(), period, period);
            return task::cancel;
        }
        final BukkitTask task = Bukkit.getScheduler().runTaskTimer(plugin, r, period, period);
        return task::cancel;
    }

    // Repeating async execution; returns a cancel action
    public static Runnable runRepeatingAsync(Plugin plugin, Runnable r, long seconds) {
        final long ticks = Math.max(20L, seconds * 20L);
        if (ServerEnvironment.isFolia()) {
            final var task = Bukkit.getAsyncScheduler()
                    .runAtFixedRate(plugin, t -> r.run(), ticks * 50L, ticks * 50L, TimeUnit.MILLISECONDS);
            return task::cancel;
        }
        final BukkitTask task = Bukkit.getScheduler().runTaskTimerAsynchronously(plugin, r, ticks, ticks);
        return task::cancel;
    }

    // Cancels a handle returned by the methods above
    public static void cancelHandle(Object handle) {
        if (handle instanceof Runnable canceller) {
            canceller.run();
        }
    }
}
