package dogapi;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        String breed = "hound";
        BreedFetcher breedFetcher = new CachingBreedFetcher(new BreedFetcherForLocalTesting());
        int result = getNumberOfSubBreeds(breed, breedFetcher);
        System.out.println(breed + " has " + result + " sub breeds");

        breed = "cat";
        result = getNumberOfSubBreeds(breed, breedFetcher);
        System.out.println(breed + " has " + result + " sub breeds");
    }

    /**
     * Return the number of sub breeds that the given dog breed has according to the
     * provided fetcher.
     * @param breed the name of the dog breed
     * @param breedFetcher the breedFetcher to use
     * @return the number of sub breeds. Zero should be returned if there are no sub breeds
     * returned by the fetcher
     */
    public static int getNumberOfSubBreeds(String breed, BreedFetcher breedFetcher) {
        // The try-catch block is necessary to handle the case where the breed is not found.
        try {
            // Attempt to get the list of sub-breeds from the fetcher.
            List<String> subBreeds = breedFetcher.getSubBreeds(breed);
            // If the call succeeds, return the size of the list. This will be 0 if there are no sub-breeds.
            return subBreeds.size();
        } catch (Exception e) {
            // As required by the documentation, if a BreedNotFoundException is caught, return 0.
            return 0;
        }
    }
}