package model;

import config.ApiConfig;
import org.json.JSONObject;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateAPI {
    private static final HttpClient client = HttpClient.newHttpClient();

    public static JSONObject getExchangeRates() throws Exception {
        String url = ApiConfig.BASE_URL + ApiConfig.API_KEY + "/latest/USD";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() != 200) {
            throw new RuntimeException("Erro na API: " + response.body());
        }

        return new JSONObject(response.body());
    }
}