package io.github.devgabrieldias.scoutscore.client;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class FootballApiClient {

    public String searchTeams(String name) throws IOException, InterruptedException {

        String busca = URLEncoder.encode(name, StandardCharsets.UTF_8);

        String url = "https://v3.football.api-sports.io/teams?search=" + busca;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("x-apisports-key", System.getenv("API_FOOTBALL_KEY"))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}
