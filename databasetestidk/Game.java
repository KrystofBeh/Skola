package org.example.databasetestidk;

public class Game {

    private int id;
    private String nazev;
    private String kategorie;
    private int delka_min;
    private int vek_od;
    private int cena;
    private String vydavatel;
    private int rok;


    public Game() {
    }

    public Game(int id, String nazev, String kategorie, int delka_min, int vek_od, int cena, String vydavatel, int rok) {
        this.id = id;
        this.nazev = nazev;
        this.kategorie = kategorie;
        this.delka_min = delka_min;
        this.vek_od = vek_od;
        this.cena = cena;
        this.vydavatel = vydavatel;
        this.rok = rok;
    }


    public void setId(int id) {
        this.id = id;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public void setKategorie(String kategorie) {
        this.kategorie = kategorie;
    }

    public void setDelka_min(int delka_min) {
        this.delka_min = delka_min;
    }

    public void setVek_od(int vek_od) {
        this.vek_od = vek_od;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }

    public void setVydavatel(String vydavatel) {
        this.vydavatel = vydavatel;
    }

    public void setRok(int rok) {
        this.rok = rok;
    }

    public int getId() {
        return id;
    }

    public String getNazev() {
        return nazev;
    }

    public String getKategorie() {
        return kategorie;
    }

    public int getDelka_min() {
        return delka_min;
    }

    public int getVek_od() {
        return vek_od;
    }

    public int getCena() {
        return cena;
    }

    public String getVydavatel() {
        return vydavatel;
    }

    public int getRok() {
        return rok;
    }
}
