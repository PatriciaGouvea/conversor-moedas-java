package br.com.conversor;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;


public class ConsultaExchangeRate {

    public String buscarConversao(String moedaOrigem, String moedaDestino) {

        String apiKey = "48d18af60c62fb0f0b2637a4";

        String endereco = "https://v6.exchangerate-api.com/v6/"
                + apiKey
                + "/pair/"
                + moedaOrigem
                + "/"
                + moedaDestino;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(endereco))
                .GET()
                .build();

        try {
            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            // 🔹 Aqui começa o uso do Gson (FASE 7)
            JsonElement elemento = JsonParser.parseString(response.body());
            JsonObject objetoJson = elemento.getAsJsonObject();

            double taxa = objetoJson.get("conversion_rate").getAsDouble();

            return taxa + "";

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Erro ao consultar a API", e);
        }
    }
}
