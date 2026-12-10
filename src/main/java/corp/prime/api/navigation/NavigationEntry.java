package corp.prime.api.navigation;

import java.util.Objects;

/**
 * Immutable destination summary for lists and GUI presentation.
 *
 * <p>Coordinates are informational. Consumers must never teleport directly
 * from this object; navigation must be executed through NavigationService.</p>
 */
public record NavigationEntry(
        NavigationEntryType type,
        String name,
        String worldName,
        double x,
        double y,
        double z
) {
    public NavigationEntry {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(worldName, "worldName");
        if (name.isBlank()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        if (worldName.isBlank()) {
            throw new IllegalArgumentException("worldName must not be blank");
        }
    }
}
