package corp.prime.api;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * Lightweight bootstrap that makes the PrimeAPI contracts available
 * to plugins declaring PrimeAPI as a soft dependency.
 */
public final class PrimeAPIPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("PrimeAPI " + PrimeAPI.VERSION + " loaded.");
    }

    @Override
    public void onDisable() {
        getLogger().info("PrimeAPI disabled.");
    }
}
