package Facade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class HttpClient {
    public String sendGetRequest(String urlString) throws IOException {
        if (urlString == null || urlString.isBlank()) {
            throw new IOException("URL cannot be null or empty");
        }

        URL url;
        try {
            url = URI.create(urlString).toURL();
        } catch (IllegalArgumentException e) {
            throw new IOException("Invalid URL: " + urlString, e);
        }

        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        try {
            int status = con.getResponseCode();
            if (status < 200 || status >= 300) {
                throw new IOException("HTTP request failed with status code: " + status);
            }

            StringBuilder content = new StringBuilder();
            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8))) {
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }
            }
            return content.toString();
        } finally {
            con.disconnect();
        }
    }
}