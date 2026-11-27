package br.edu.poo.m0030.api;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ViaCepService {

    public static String consultarEndereco(String cep)
            throws IOException, InterruptedException {

        cep = cep.replaceAll("[^0-9]", "");

        if (!cep.matches("[0-9]{8}")) {
            return null;
        }

        String url = "https://viacep.com.br/ws/" + cep + "/json/";

        HttpClient cliente = HttpClient.newHttpClient();

        HttpRequest requisicao = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> resposta = cliente.send(
                requisicao,
                HttpResponse.BodyHandlers.ofString()
        );

        JsonObject dados = JsonParser.parseString(
                resposta.body()
        ).getAsJsonObject();

        if (dados.has("erro")) {
            return null;
        }

        String logradouro = dados.get("logradouro").getAsString();
        String bairro = dados.get("bairro").getAsString();
        String cidade = dados.get("localidade").getAsString();
        String estado = dados.get("uf").getAsString();

        return logradouro + ", " + bairro + ", "
                + cidade + " - " + estado;
    }
}