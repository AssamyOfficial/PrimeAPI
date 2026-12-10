package corp.prime.api.navigation;

/** Stable machine-readable outcome codes returned by navigation providers. */
public enum NavigationStatus {
    SUCCESS,
    INVALID_ARGUMENT,
    NOT_FOUND,
    LIMIT_REACHED,
    NO_PERMISSION,
    COOLDOWN,
    WARMUP,
    UNSAFE_DESTINATION,
    WORLD_UNAVAILABLE,
    PLAYER_OFFLINE,
    REQUEST_NOT_FOUND,
    PROVIDER_UNAVAILABLE,
    INTERNAL_ERROR
}
