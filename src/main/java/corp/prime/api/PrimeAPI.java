package corp.prime.api;

/**
 * Public metadata for the PRIME integration API.
 *
 * <p>PrimeAPI is a library of shared contracts, not a game-logic plugin.</p>
 */
public final class PrimeAPI {

    public static final String VERSION = "1.1.0";
    public static final int MAJOR_VERSION = 1;
    public static final int MINOR_VERSION = 1;
    public static final int PATCH_VERSION = 0;

    private PrimeAPI() {
        throw new UnsupportedOperationException("Utility class");
    }
}
