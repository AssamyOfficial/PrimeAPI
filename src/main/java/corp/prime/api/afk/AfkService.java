package corp.prime.api.afk;

import org.bukkit.entity.Player;

/**
 * Public contract for a plugin that owns and provides AFK functionality.
 *
 * <p>The provider is responsible for the implementation and lifecycle of
 * AFK state. Consumers must obtain this service through Bukkit's
 * ServicesManager and must not depend on provider implementation classes.</p>
 *
 * <p>Methods that inspect or modify a player must be called from the
 * appropriate server execution context. On Folia, consumers must use the
 * player's entity scheduler for player-bound operations.</p>
 */
public interface AfkService {

    /**
     * Checks whether the player is currently AFK.
     *
     * @param player target player
     * @return true when the player is AFK
     */
    boolean isAfk(Player player);

    /**
     * Requests a change to the player's AFK state.
     *
     * @param player target player
     * @param afk desired AFK state
     * @return true when the state was changed or already matched the request;
     *         false when the provider rejected the request
     */
    boolean setAfk(Player player, boolean afk);

    /**
     * Returns the number of seconds the player has been AFK.
     *
     * @param player target player
     * @return elapsed AFK seconds, or 0 when the player is not AFK
     */
    long getAfkSeconds(Player player);

    /**
     * Returns the remaining combat-lock time before the player may enter AFK.
     *
     * @param player target player
     * @return remaining seconds, or 0 when no combat lock is active
     */
    long getCombatSecondsLeft(Player player);
}
