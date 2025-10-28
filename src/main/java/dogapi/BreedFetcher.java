package dogapi;

import java.util.List;

/**
 * Interface for the service of getting sub breeds of a given dog breed.
 */
public interface BreedFetcher {

    /**
     * Fetch the list of sub breeds for the given breed.
     * @param breed the breed to fetch sub breeds for
     * @return list of sub breeds for the given breed
     * @throws BreedNotFoundException if the breed does not exist
     */
    // This 'throws' clause is now required because BreedNotFoundException is a checked exception.
    List<String> getSubBreeds(String breed) throws BreedNotFoundException;


    // Task 4: Changed from RuntimeException to Exception to make it a checked exception.
    // A class defined in an interface is public AND static.
    class BreedNotFoundException extends Exception {
        public BreedNotFoundException(String breed) {
            super("Breed not found: " + breed);
        }
    }
}