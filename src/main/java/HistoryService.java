import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HistoryService {

    HackerRankClient client;
    private final ObjectMapper mapper = new ObjectMapper();


    public HistoryService (HackerRankClient hackerRankClient) {
        this.client = hackerRankClient;
    }

    public List<String> getAuthorHistory(String author)
            throws IOException, InterruptedException {

        List<String> history = new ArrayList<>();

        JsonNode profiles = mapper.readTree(client.fetchAuthorProfiles(author));
        addAbout(profiles.path("data"), history);

        JsonNode firstPage = mapper.readTree(client.fetchArticles(author, 1));
        addArticleTitles(firstPage.path("data"), history);

        int totalPages = firstPage.path("total_pages").asInt();
        for (int page = 2; page <= totalPages; page++) {
            JsonNode articlePage = mapper.readTree(client.fetchArticles(author, page));
            addArticleTitles(articlePage.path("data"), history);
        }

        return history;
    }

    private void addAbout(JsonNode profiles, List<String> history) {
        for (JsonNode profile : profiles) {
            String about = profile.path("about").asText("");
            if (!about.isEmpty()) {
                history.add(about);
                return;
            }
        }
    }

    private void addArticleTitles(JsonNode articles, List<String> history) {
        for (JsonNode article : articles) {
            String title = article.path("title").asText("");

            if (title.isEmpty()) {
                title = article.path("story_title").asText("");
            }

            if (!title.isEmpty()) {
                history.add(title);
            }
        }
    }


}