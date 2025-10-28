package dogapi;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * BreedFetcher implementation that relies on the dog.ceo API.
 * Note that all failures get reported as BreedNotFoundException
 * exceptions to align with the requirements of the BreedFetcher interface.
 */
public class DogApiBreedFetcher implements BreedFetcher {
    private final OkHttpClient client = new OkHttpClient();

    /**
     * Fetch the list of sub breeds for the given breed from the dog.ceo API.
     * @param breed the breed to fetch sub breeds for
     * @return list of sub breeds for the given breed
     * @throws BreedNotFoundException if the breed does not exist (or if the API call fails for any reason)
     */
    @Override
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        // Construct the URL for the API endpoint, e.g., "https://dog.ceo/api/breed/hound/list"
        String url = "https://dog.ceo/api/breed/" + breed + "/list";

        // Build the request object.
        Request request = new Request.Builder().url(url).build();

        // Use a try-with-resources block to ensure the Response is closed automatically.
        // A second try-catch block handles any exceptions during the process.
        try (Response response = client.newCall(request).execute()) {
            // Get the response body.
            ResponseBody body = response.body();

            // If the response was not successful (e.g., 404 Not Found) or the body is empty,
            // we cannot proceed.
            if (!response.isSuccessful() || body == null) {
                throw new BreedNotFoundException(breed);
            }

            // Parse the response body string into a JSON object.
            JSONObject jsonResponse = new JSONObject(body.string());

            // According to the API docs, a "status" of "success" indicates a valid response.
            // If the status is anything else (e.g., "error"), the breed was not found.
            if (!"success".equals(jsonResponse.optString("status"))) {
                throw new BreedNotFoundException(breed);
            }

            // The list of sub-breeds is in a JSON array under the "message" key.
            JSONArray messageArray = jsonResponse.getJSONArray("message");
            List<String> subBreeds = new ArrayList<>();

            // Iterate over the JSON array and add each string element to our list.
            for (int i = 0; i < messageArray.length(); i++) {
                subBreeds.add(messageArray.getString(i));
            }

            return subBreeds;

        } catch (Exception e) {
            // As per the documentation, any exception (IOException from execute(),
            // JSONException from parsing, etc.) should be reported as a BreedNotFoundException.
            throw new BreedNotFoundException(breed);
        }
    }
}