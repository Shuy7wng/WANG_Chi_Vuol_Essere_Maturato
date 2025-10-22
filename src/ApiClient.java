import com.google.gson.Gson;

import javax.swing.plaf.basic.BasicSliderUI;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ApiClient {
    private final HttpClient client = HttpClient.newHttpClient();

    public List<APIQuestion> fetchQuestion(int amount, String difficulty, String type){

        String url = "https://opentdb.com/api.php?amount=" + amount +
                        "&difficulty=" + difficulty + "&type=" + type;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Content-Type","application/json")
                .GET()
                .build();

        HttpResponse <String> resp = null;
        try{
            resp = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Failed to fetch question: " + e.getMessage(), e);
        }

        Gson gson = new Gson();
        APIRresponse apiRresponse = gson.fromJson(resp.body(),APIRresponse.class);

        if(apiRresponse.responde_code != 0){
            System.out.println("ERRORE:" + apiRresponse.responde_code);
        }

        for(APIQuestion question : apiRresponse.results){
            System.out.println(question.question);
            System.out.println(question.correct_Answer);
        }

        return apiRresponse.results;

    }
}
