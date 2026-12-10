package corp.prime.api.navigation;

import org.bukkit.entity.Player;

import java.util.List;

/**
 * Public service contract implemented by the active PRIME navigation provider.
 *
 * <p>Implementations must perform all authorization and safety validation.
 * Consumers must call this service in the correct Bukkit/Paper or Folia
 * scheduler context. A consumer must not implement teleportation itself.</p>
 */
public interface NavigationService {

    /** Stable provider identifier, for example "P-NAVIGATION" or "PrimeX". */
    String getProviderId();

    /**
     * Executes a navigation operation.
     *
     * @param actor player initiating the operation; never null
     * @param action requested operation; never null
     * @param argument optional destination name or request argument
     * @param target optional target player for player-to-player requests
     * @return structured result; implementations must not return null
     */
    NavigationResult execute(Player actor, NavigationAction action, String argument, Player target);

    /**
     * Returns destinations visible and usable by the viewer.
     *
     * <p>The returned list must be immutable or a defensive copy. Entries are
     * descriptive only; teleportation must still go through execute().</p>
     */
    List<NavigationEntry> getEntries(Player viewer, NavigationEntryType type);
}
