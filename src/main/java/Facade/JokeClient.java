package Facade;

import java.io.IOException;

public class JokeClient {
    private final ApiFacade apiFacade = new ApiFacade();

    public String getRandomJoke() throws IOException {
        return apiFacade.getAttributeValueFromJson("https://api.chucknorris.io/jokes/random", "value");
    }

    public static void main(String[] args) {
        JokeClient client = new JokeClient();
        ApiFacade facade = new ApiFacade();

        // 1. Chuck Norris -vitsi Facaden kautta
        try {
            String jokeText = client.getRandomJoke();
            System.out.println("Chuck Norris joke: " + jokeText);
        } catch (Exception e) {
            System.err.println("Error fetching joke: " + e.getMessage());
        }

        // 2. Toinen API (valuuttakurssit -> haetaan esim. "base" tai "EUR")
        try {
            String baseCurrency = facade.getAttributeValueFromJson("https://api.fxratesapi.com/latest", "base");
            String eurRate = facade.getAttributeValueFromJson("https://api.fxratesapi.com/latest", "EUR");
            System.out.println("FX Rates base: " + baseCurrency + ", EUR rate: " + eurRate);
        } catch (Exception e) {
            System.err.println("Error fetching FX rates: " + e.getMessage());
        }

        // 3. Virheenkäsittely: virheellinen URL -> IOException
        try {
            facade.getAttributeValueFromJson("invalid-url", "value");
        } catch (IOException e) {
            System.out.println("Caught expected IOException: " + e.getMessage());
        }

        // 4. Virheenkäsittely: olematon attribuutti -> IllegalArgumentException
        try {
            facade.getAttributeValueFromJson("https://api.chucknorris.io/jokes/random", "nonexistent");
        } catch (IllegalArgumentException | IOException e) {
            System.out.println("Caught expected IllegalArgumentException: " + e.getMessage());
        }
    }
}