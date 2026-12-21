package agjencia.api;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class AgjenciaApiServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/udhetimet", exchange -> {
            String json = """
                [
                  {"id":1,"destinacioni":"Prishtine - Vjene","cmimi":149.99,"transporti":"Aeroplan"},
                  {"id":2,"destinacioni":"Prishtine - Stamboll","cmimi":119.99,"transporti":"Aeroplan"},
                  {"id":3,"destinacioni":"Gjilan - Tirane","cmimi":25.00,"transporti":"Autobus"}
                ]
                """;
            dergo(exchange, json);
        });

        server.createContext("/api/health", exchange ->
                dergo(exchange, "{\"status\":\"OK\"}")
        );

        server.start();
        System.out.println("Serveri u ndez: http://localhost:8080/api/udhetimet");
    }

    private static void dergo(HttpExchange exchange, String json) throws IOException {
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(200, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}