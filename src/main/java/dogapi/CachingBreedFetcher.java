package dogapi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * This BreedFetcher caches fetch request results to improve performance and
 * lessen the load on the underlying data source. An implementation of BreedFetcher
 * must be provided. The number of calls to the underlying fetcher are recorded.
 *
 * If a call to getSubBreeds produces a BreedNotFoundException, then it is NOT cached
 * in this implementation. The provided tests check for this behaviour.
 *
 * The cache maps the name of a breed to its list of sub breed names.
 */
public class CachingBreedFetcher implements BreedFetcher {
    private final BreedFetcher underlyingFetcher;
    private final Map<String, List<String>> cache;
    private int callsMade = 0;

    /**
     * Constructs a CachingBreedFetcher that wraps another BreedFetcher.
     * @param fetcher The BreedFetcher to delegate to on a cache miss.
     */
    public CachingBreedFetcher(BreedFetcher fetcher) {
        this.underlyingFetcher = fetcher;
        this.cache = new HashMap<>();
    }

    /**
     * Gets the list of sub-breeds for a given breed, using a cache to avoid
     * redundant calls to the underlying fetcher.
     *
     * @param breed the breed to fetch sub-breeds for
     * @return a list of sub-breeds for the given breed
     * @throws BreedNotFoundException if the underlying fetcher fails to find the breed
     */
    @Override
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        // First, check if the result is already in our cache.
        if (cache.containsKey(breed)) {
            // Cache hit: return the cached value without calling the underlying fetcher.
            return cache.get(breed);
        }

        // Cache miss: we must call the underlying fetcher. We use a try-catch block
        // to handle the case where the breed is not found.
        try {
            // Increment the counter since we are making a call to the wrapped fetcher.
            callsMade++;
            // Delegate the call to the underlying fetcher.
            List<String> subBreeds = underlyingFetcher.getSubBreeds(breed);
            // If the call was successful, store the result in the cache for next time.
            cache.put(breed, subBreeds);
            // Return the newly fetched list.
            return subBreeds;
        } catch (BreedNotFoundException e) {
            // As required, if the breed is not found, we do NOT cache the result.
            // We re-throw the exception so the caller is aware of the failure.
            throw e;
        }
    }

    /**
     * Returns the number of calls made to the underlying fetcher.
     * This count is only incremented on a cache miss.
     *
     * @return the total number of calls made to the wrapped BreedFetcher
     */
    public int getCallsMade() {
        return callsMade;
    }
}