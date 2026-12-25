package io.github.devgabrieldias.scoutscore.model;

import java.util.HashSet;
import java.util.Set;

public class main {
    static void main() {
        Team team1 = new Team(33,"Manchester United","MUN","England",1878,"Manchester","Old Trafford");
        Team team2 = new Team(33,"Man United","MUN","England",1878,"Manchester","Old Trafford");

        Set<Team> teams = new HashSet<>();
        teams.add(team1);
        teams.add(team2);
        System.out.println(teams.size());














    }
}
