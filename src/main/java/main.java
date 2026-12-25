import io.github.devgabrieldias.scoutscore.client.FootballApiClient;

import java.io.IOException;

public class main {
    public static void main (String[] args) throws IOException, InterruptedException {
        FootballApiClient team = new FootballApiClient();
        String json = team.searchTeams("Barcelona");
        System.out.println(json);














    }
}
