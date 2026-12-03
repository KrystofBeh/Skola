package org.example.databasetestidk;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@RestController
public class TestController {


    @GetMapping("/getHryFilter")
    public List<Game>  filter(@RequestParam(required = false) String nazevF,
                              @RequestParam(required = false) String kategorieF,
                              @RequestParam(required = false) Integer delka_odF,
                              @RequestParam(required = false) Integer delka_doF,
                              @RequestParam(required = false) Integer vek_odF,
                              @RequestParam(required = false) Integer vek_doF,
                              @RequestParam(required = false) Integer cena_odF,
                              @RequestParam(required = false) Integer cena_doF) throws SQLException {

        List<Game> games = new ArrayList<>();
        Connection connection = DriverManager.getConnection(
                "jdbc:mariadb://localhost:3306/deskovky?sslMode=DISABLED&allowPublicKeyRetrieval=true",
                "root", ""
        );

        String sqlInp = "SELECT * FROM hry WHERE 1 = 1 ";

        if (nazevF != null) {
            sqlInp += "AND nazev LIKE '" + nazevF + "'";
        }
        if (kategorieF != null) {
            sqlInp += "AND kategorie LIKE '" + kategorieF + "'";
        }
        if (delka_odF != null & delka_doF != null) {
            sqlInp += "AND delka_min >= '" + delka_odF + "'";
            sqlInp += "AND delka_min <= '" + delka_doF + "'";
        }
        if (vek_odF != null & vek_doF != null) {
            sqlInp += "AND vek_od >= '" + vek_odF + "'";
            sqlInp += "AND vek_od <= '" + vek_doF + "'";
        }
        if (cena_odF != null & cena_doF != null) {
            sqlInp += "AND cena_min >= '" + cena_odF + "'";
            sqlInp += "AND cena_min <= '" + cena_doF + "'";
        }

        PreparedStatement statement = connection.prepareStatement(sqlInp);
        ResultSet result = statement.executeQuery();
        while (result.next()) {
            int id = result.getInt("id");
            String nazev = result.getString("nazev");
            String kategorie = result.getString("kategorie");
            int delka_min = result.getInt("delka_min");
            int vek_od = result.getInt("vek_od");
            int cena_kc = result.getInt("cena_kc");
            String vydavatel = result.getString("vydavatel");
            int rok_vydani = result.getInt("rok_vydani");

            games.add(new Game(id, nazev, kategorie, delka_min, vek_od, cena_kc, vydavatel, rok_vydani));

        }

        return games;

    }


    @GetMapping("/getHry")
    public Strana pageing(@RequestParam(required = false) String nazevF,
                              @RequestParam(required = false) String kategorieF,
                              @RequestParam(required = false) Integer delka_odF,
                              @RequestParam(required = false) Integer delka_doF,
                              @RequestParam(required = false) Integer vek_odF,
                              @RequestParam(required = false) Integer vek_doF,
                              @RequestParam(required = false) Integer cena_odF,
                              @RequestParam(required = false) Integer cena_doF,
                              @RequestParam(required = false) Integer strana,
                              @RequestParam(required = false) Integer pageSize) throws SQLException {

        List<Game> games = new ArrayList<>();
        Connection connection = DriverManager.getConnection(
                "jdbc:mariadb://localhost:3306/deskovky?sslMode=DISABLED&allowPublicKeyRetrieval=true",
                "root", ""
        );


        String sqlInp = "SELECT * FROM hry WHERE 1 = 1 ";

        if (nazevF != null) {
            sqlInp += "AND nazev LIKE '" + nazevF + "'";
        }
        if (kategorieF != null) {
            sqlInp += "AND kategorie LIKE '" + kategorieF + "'";
        }
        if (delka_odF != null & delka_doF != null) {
            sqlInp += "AND delka_min >= '" + delka_odF + "'";
            sqlInp += "AND delka_min <= '" + delka_doF + "'";
        }
        if (vek_odF != null & vek_doF != null) {
            sqlInp += "AND vek_od >= '" + vek_odF + "'";
            sqlInp += "AND vek_od <= '" + vek_doF + "'";
        }
        if (cena_odF != null & cena_doF != null) {
            sqlInp += "AND cena_min >= '" + cena_odF + "'";
            sqlInp += "AND cena_min <= '" + cena_doF + "'";
        }

        if (strana == null) {
            strana = 1;
        }
        if (pageSize == null) {
            pageSize = 1;
        }

        int startIndex = pageSize * (strana - 1);
        sqlInp += " LIMIT ? OFFSET ?";
        PreparedStatement statement = connection.prepareStatement(sqlInp);
        statement.setInt(1, pageSize);
        statement.setInt(2, startIndex);

        ResultSet result = statement.executeQuery();
        while (result.next()) {
            int id = result.getInt("id");
            String nazev = result.getString("nazev");
            String kategorie = result.getString("kategorie");
            int delka_min = result.getInt("delka_min");
            int vek_od = result.getInt("vek_od");
            int cena_kc = result.getInt("cena_kc");
            String vydavatel = result.getString("vydavatel");
            int rok_vydani = result.getInt("rok_vydani");

            games.add(new Game(id, nazev, kategorie, delka_min, vek_od, cena_kc, vydavatel, rok_vydani));

        }

        Strana str = new Strana(games, pageSize, strana);

        return str;

    }



}
