import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaAPi {
public static final String apikey="1cffcc874ef421e89b9cd358";
    public static double consultaCambio(String monedaBase,String monedaNueva){
        HttpClient cliente=HttpClient.newHttpClient();
        ResultRate record;
        try {
            HttpRequest solicitud = HttpRequest.newBuilder()
                    .uri(URI.create("https://v6.exchangerate-api.com/v6/" + apikey + "/pair/" + monedaBase +"/"+ monedaNueva))
                    .GET()
                    .build();
            HttpResponse<String> response = cliente.send(
                    solicitud, HttpResponse.BodyHandlers.ofString()
            );

            String json= response.body();
            Gson formato=new GsonBuilder()
                    .create();
            record=formato.fromJson(json,ResultRate.class);
            System.out.println("Valor tasa:"+record.conversion_rate());
            return (double)record.conversion_rate() ;
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
        return 0.0;
    }
}
