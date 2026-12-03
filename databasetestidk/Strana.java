package org.example.databasetestidk;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Strana {

    private List<Game> games = new ArrayList<>();
    private int perPage;
    private int page;

    public Strana(List<Game> games, int perPage, int page) {
        this.games = games;
        this.perPage = perPage;
        this.page = page;
    }


    public void setPage(int page) {
        this.page = page;
    }

    public void setPerPage(int perPage) {
        this.perPage = perPage;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }

    public int getPerPage() {
        return perPage;
    }

    public int getPage() {
        return page;
    }

    public void addGame(List<Game> games) {
        games.addAll(games);
    }

    public List<Game> getGames() {
        return games;
    }
}
