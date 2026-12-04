package Facade;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.IOException;

public class ApiFacade {
    private final HttpClient httpClient;
    private final JSONParser parser;

    public ApiFacade() {
        this.httpClient = new HttpClient();
        this.parser = new JSONParser();
    }

    public String getAttributeValueFromJson(String urlString, String attributeName)
            throws IllegalArgumentException, IOException {
        if (attributeName == null || attributeName.isBlank()) {
            throw new IllegalArgumentException("Attribute name cannot be null or empty");
        }

        String jsonResponse = httpClient.sendGetRequest(urlString);

        try {
            Object parsedJson = parser.parse(jsonResponse);
            Object value = findAttribute(parsedJson, attributeName);

            if (value == null) {
                throw new IllegalArgumentException("Attribute not found in JSON: " + attributeName);
            }
            return String.valueOf(value);
        } catch (ParseException e) {
            throw new IOException("Failed to parse JSON response", e);
        }
    }

    private Object findAttribute(Object node, String attributeName) {
        if (node instanceof JSONObject jsonObject) {
            if (jsonObject.containsKey(attributeName) && jsonObject.get(attributeName) != null) {
                return jsonObject.get(attributeName);
            }
            for (Object key : jsonObject.keySet()) {
                Object result = findAttribute(jsonObject.get(key), attributeName);
                if (result != null) {
                    return result;
                }
            }
        } else if (node instanceof JSONArray jsonArray) {
            for (Object item : jsonArray) {
                Object result = findAttribute(item, attributeName);
                if (result != null) {
                    return result;
                }
            }
        }
        return null;
    }
}