package corp.prime.api;

/**
 * Public metadata for the PRIME integration API.
 *
 * <p>PrimeAPI is a library of shared contracts, not a Bukkit plugin.
 * It does not register services or start server tasks by itself.</p>
 */
public final class PrimeAPI {

    public static final String VERSION = "1.0.0";
    public static final int MAJOR_VERSION = 1;
    public static final int MINOR_VERSION = 0;
    public static final int PATCH_VERSION = 0;

    private PrimeAPI() {
        throw new UnsupportedOperationException("Utility class");
    }
}
