import com.google.gson.Gson;
import io.github.devgabrieldias.scoutscore.client.FootballApiClient;
import io.github.devgabrieldias.scoutscore.client.dto.TeamItem;
import io.github.devgabrieldias.scoutscore.client.dto.TeamSearchResponse;

import java.io.IOException;

public class main {
    public static void main (String[] args) throws IOException, InterruptedException {
        FootballApiClient team = new FootballApiClient();
        String json = team.searchTeams("Flamengo");
        Gson gson = new Gson();
        TeamSearchResponse resposta = gson.fromJson(json, TeamSearchResponse.class);
        for (TeamItem item : resposta.response()) {
            System.out.println(item.team().name()+ " - " + item.venue().city()+ " - " + item.venue().name());
        }














    }
}
