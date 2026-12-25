package io.github.devgabrieldias.scoutscore.model;

import java.util.Objects;

public class Team {
    private final int id;
    private final String name;
    private final String code;
    private final String country;
    private final Integer founded;
    private final String city;
    private final String stadium;

    public Team(int id, String name, String code, String country, Integer founded, String city, String stadium) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.country = country;
        this.founded = founded;
        this.city = city;
        this.stadium = stadium;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return id == team.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Team{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", country='" + country + '\'' +
                ", founded=" + founded +
                ", city='" + city + '\'' +
                ", stadium='" + stadium + '\'' +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getCountry() {
        return country;
    }

    public Integer getFounded() {
        return founded;
    }

    public String getCity() {
        return city;
    }

    public String getStadium() {
        return stadium;
    }


}

