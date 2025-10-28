package dogapi;

import java.util.List;

/**
 * A minimal implementation of the BreedFetcher interface for testing purposes.
 * To avoid excessive calls to the real API, we can primarily test with a local
 * implementation that demonstrates the basic functionality of the interface.
 */
public class BreedFetcherForLocalTesting implements BreedFetcher {
    private int callCount = 0;

    @Override
    // Add "throws BreedNotFoundException" to match the interface contract.
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        callCount++;
        if ("hound".equalsIgnoreCase(breed)) {
            return List.of("afghan", "basset");
        }
        // This line throws a checked exception, so the method must declare it.
        throw new BreedNotFoundException(breed);
    }

    public int getCallCount() {
        return callCount;
    }
}