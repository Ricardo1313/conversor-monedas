package service;

import com.google.gson.Gson;
import model.Moneda;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaTasaCambio {
    private static final String API_KEY = "1f6f6d002f9819b4d2a596a6"; 

    public Moneda buscaTasaCambio(String monedaBase, String monedaObjetivo) {
        String direccion = "https://v6.exchangerate-api.com/v6/" + API_KEY +
                "/pair/" + monedaBase + "/" + monedaObjetivo;

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(direccion))
                    .build();

            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                throw new RuntimeException("Error en la consulta: " + response.body());
            }

            return new Gson().fromJson(response.body(), Moneda.class);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo realizar la conversión: " + e.getMessage());
        }
    }
}