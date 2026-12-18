import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class HackerRankClient {

    private static final String BASE_URL = "https://jsonmock.hackerrank.com/api";
    private final HttpClient httpClient = HttpClient.newHttpClient();

    public String fetchAuthorProfiles(String author)
            throws IOException, InterruptedException {
        String username = URLEncoder.encode(author, StandardCharsets.UTF_8);
        return get("/article_users?username=" + username);
    }

    public String fetchArticles(String author, int page)
            throws IOException, InterruptedException {
        String authorParam = URLEncoder.encode(author, StandardCharsets.UTF_8);
        return get("/articles?author=" + authorParam + "&page=" + page);
    }

    private String get(String path) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(BASE_URL + path))
                .GET()
                .build();

        HttpResponse<String> response =
                httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("HackerRank returned HTTP " + response.statusCode());
        }

        return response.body();
    }

}
