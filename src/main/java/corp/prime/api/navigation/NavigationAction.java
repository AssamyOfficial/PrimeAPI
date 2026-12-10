package corp.prime.api.navigation;

/**
 * Operations supported by a PRIME navigation provider.
 *
 * <p>The provider must validate permissions, limits, cooldowns, warmups,
 * player state and destination safety for every operation.</p>
 */
public enum NavigationAction {
    SET_HOME,
    TELEPORT_HOME,
    DELETE_HOME,
    SET_WARP,
    TELEPORT_WARP,
    DELETE_WARP,
    SET_SPAWN,
    TELEPORT_SPAWN,
    TELEPORT_BACK,
    RANDOM_TELEPORT,
    REQUEST_TELEPORT,
    REQUEST_TELEPORT_HERE,
    ACCEPT_TELEPORT,
    DENY_TELEPORT
}
