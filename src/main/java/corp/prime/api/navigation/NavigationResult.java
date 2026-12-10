package corp.prime.api.navigation;

import java.util.Map;
import java.util.Objects;

/**
 * Immutable result of a navigation operation.
 *
 * <p>messageKey is a provider-neutral localization key. Consumers choose
 * their own presentation and may use parameters to fill placeholders.</p>
 */
public record NavigationResult(
        NavigationStatus status,
        String messageKey,
        Map<String, String> parameters
) {
    public NavigationResult {
        Objects.requireNonNull(status, "status");
        messageKey = messageKey == null ? "" : messageKey;
        parameters = parameters == null ? Map.of() : Map.copyOf(parameters);
    }

    public boolean isSuccess() {
        return status == NavigationStatus.SUCCESS;
    }

    public static NavigationResult success(String messageKey) {
        return new NavigationResult(NavigationStatus.SUCCESS, messageKey, Map.of());
    }

    public static NavigationResult failure(NavigationStatus status, String messageKey) {
        if (status == NavigationStatus.SUCCESS) {
            throw new IllegalArgumentException("Failure status cannot be SUCCESS");
        }
        return new NavigationResult(status, messageKey, Map.of());
    }
}
