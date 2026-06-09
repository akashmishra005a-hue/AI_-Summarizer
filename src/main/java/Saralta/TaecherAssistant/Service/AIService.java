package Saralta.TaecherAssistant.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class AIService {

    @Autowired
    private RestTemplate restTemplate;

    private final String ACCESS_KEY =
            "jeCUHQjZJPUXGO3LePlgzXHm_jtnBcywdH_NjCml3hc";


    public List<String> generateImages(String text) {

        List<String> imageUrls = new ArrayList<>();

        try {

            String url =
                    "https://api.unsplash.com/search/photos?query="
                            + URLEncoder.encode(text, StandardCharsets.UTF_8)
                            + "&per_page=3&client_id="
                            + ACCESS_KEY;

            Map response =
                    restTemplate.getForObject(url, Map.class);

            if (response != null &&
                    response.get("results") != null) {

                List<Map<String, Object>> results =
                        (List<Map<String, Object>>) response.get("results");

                for (Map<String, Object> result : results) {

                    Map<String, String> urls =
                            (Map<String, String>) result.get("urls");

                    imageUrls.add(urls.get("regular"));
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Unsplash Error : " + e.getMessage()
            );
        }


        if (imageUrls.isEmpty()) {

            String query = text.replace(" ", "+");

            imageUrls.add(
                    "https://source.unsplash.com/400x300/?"
                            + query
            );

            imageUrls.add(
                    "https://source.unsplash.com/400x300/?"
                            + query + "&sig=1"
            );

            imageUrls.add(
                    "https://source.unsplash.com/400x300/?"
                            + query + "&sig=2"
            );
        }

        return imageUrls;
    }



    public String generateFlow(String text) {

        text = text.toLowerCase();

        Map<String, String> flows =
                new HashMap<>();

        // Biology

        flows.put(
                "photosynthesis",
                "Sunlight -> Chlorophyll -> CO2 -> Glucose -> Oxygen"
        );

        flows.put(
                "respiration",
                "Oxygen -> Lungs -> Energy -> Carbon Dioxide"
        );

        flows.put(
                "water",
                "Evaporation -> Condensation -> Rain -> Collection"
        );

        // Java

        flows.put(
                "java",
                "Java -> JVM -> Spring Boot -> Database"
        );

        flows.put(
                "spring",
                "Controller -> Service -> Repository -> Database"
        );

        flows.put(
                "springboot",
                "Client -> Controller -> Service -> Database"
        );



        flows.put(
                "html",
                "HTML -> CSS -> JavaScript -> Browser"
        );

        flows.put(
                "api",
                "Client -> Request -> Server -> Response"
        );

        flows.put(
                "database",
                "Table -> Rows -> Query -> Result"
        );



        flows.put(
                "machinelearning",
                "Data -> Training -> Model -> Prediction"
        );

        flows.put(
                "network",
                "Sender -> Router -> Internet -> Receiver"
        );


        for (String key : flows.keySet()) {

            if (text.contains(key)) {

                return flows.get(key);
            }
        }

        return "Start -> " + text + " -> End";
    }



    public String generateNotes(String lecture) {

        if (lecture == null || lecture.isBlank()) {

            return "No lecture available.";
        }

        StringBuilder notes =
                new StringBuilder();

        notes.append("Lecture Summary\n\n");

        String[] lines =
                lecture.split("\\.");

        int count = 1;

        for (String line : lines) {

            if (!line.trim().isEmpty()) {

                notes.append(count++)
                        .append(". ")
                        .append(line.trim())
                        .append("\n\n");
            }
        }

        return notes.toString();
    }
}