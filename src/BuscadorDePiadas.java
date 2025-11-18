import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class BuscadorDePiadas {
    private static final String URL_API = "https://api.chucknorris.io/jokes/random";


    public static void main(String[] args) throws IOException, InterruptedException {
        System.out.println("Buscando uma piada nova na internet...");
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(URL_API))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            System.out.println("--- PIADA ENCONTRADA! (Status 200 OK) ---");

            String jsonResponsta = response.body();
            System.out.println("JSON Completo: " + jsonResponsta);

            String piada = extrairValorDoJson(jsonResponsta, "value");

            System.out.println("\n--- A Piada ---");
            System.out.println(piada);
        }else {
            System.out.println("Falha ao buscar piada. Código: " + response.statusCode());
        }
    }
    /**
     * um parser de JSON super simples "na mão" para o exemplo
     * @param json P JSON completo
     * @param chave A chave que queremos (ex:value")
     * @return O valor encontrado
     **/

    private static String extrairValorDoJson(String json, String chave){
        try{
            return json.split("\"" + chave + "\"")[1]
                    .split(":")[1]
                    .split("\"")[1];
        }catch (Exception e){
            return "Erro ao parsear JSON";
        }
    }
}