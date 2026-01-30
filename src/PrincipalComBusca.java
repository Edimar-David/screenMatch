import Alura.ScreenMatch.Modelos.Titulo;
import Alura.ScreenMatch.Modelos.TituloOmdb;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalComBusca {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner scan = new Scanner(System.in);
        String name = "";
        List<Titulo> titulos = new ArrayList<>();

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        System.out.println("=====BUSCA DE FILME=========");
        while (!name.equals("sair")) {
            System.out.println("digite o nome do filme:");
            name = scan.nextLine();

            if (name.equals("sair")){
                break;
            }
            try {
                String busca = "https://www.omdbapi.com/?t=" + name + "&apikey=6ee82d71";
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(busca))
                        .build();

                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                String json = response.body();

                TituloOmdb meuTituloOmdb = gson.fromJson(json, TituloOmdb.class);

                Titulo meuTitulo = new Titulo(meuTituloOmdb);

                titulos.add(meuTitulo);
            } catch (NumberFormatException e) {
                System.out.println("ocorreu um erro:");
                System.out.println(e.getMessage());
            } catch (RuntimeException e) {
                System.out.println("ocorreu um erro na busca:");
                System.out.println(e.getMessage());
            }
        }

        FileWriter file = new FileWriter("titulos.json");
        file.write(gson.toJson(titulos));
        file.close();
        System.out.println(titulos);
        System.out.println("projeto finalizado");
    }
}
