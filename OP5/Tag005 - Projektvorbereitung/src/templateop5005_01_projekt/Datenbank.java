package templateop5005_01_projekt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Datenbank
{
    //Ändern - funktioniert bei euch vermutlich sonst nicht. ;-)

    private static final String URL =
            "jdbc:mysql://localhost:3306/";

    private static final String DATENBANK = "weihnachtsbaeckerei";

    private static final String USER = "root";

    private static final String PASSWORT = "";

    public static List<OfenWeihnachtsBaeckerei> ladeOefen() throws SQLException {
        List<OfenWeihnachtsBaeckerei> oefen = new ArrayList<>();

        String sql = "SELECT * FROM ofen";

        try (Connection con = DriverManager.getConnection(
                URL, USER, PASSWORT
        )) {
            con.setCatalog(DATENBANK);

            try (PreparedStatement stmt = con.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int nummer = rs.getInt("Ofennummer");
                    String name = rs.getString("Ofenname");
                    String zustand = rs.getString("Zustand");

                    OfenWeihnachtsBaeckerei ofen = new OfenWeihnachtsBaeckerei(nummer);

                    ofen.setStatus(ermittleStatus(zustand));

                    oefen.add(ofen);
                }
            }
        }
        return oefen;
    }

    //Wandelt einen String in einen Zustand vom enum "Status" um:
    private static Status ermittleStatus(String zustand) {
        switch (zustand) {
            case "VERFÜGBAR":
                return Status.VERFUEGBAR;
            case "BELEGT":
                return Status.BELEGT;
            case "FEHLGESCHLAGEN":
                return Status.FEHLGESCHLAGEN;
            default:
                return Status.FEHLGESCHLAGEN;
        }
    }

    public static List<RezeptWeihnachtsBaeckerei> ladeRezepte() throws SQLException {
        List<RezeptWeihnachtsBaeckerei> rezepte = new ArrayList<>();

        String sql = "SELECT * FROM rezept";

        try (Connection con = DriverManager.getConnection(
                URL, USER, PASSWORT
        )) {
            con.setCatalog(DATENBANK);

            try (PreparedStatement stmt = con.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int nummer = rs.getInt("Rezeptnummer");
                    String zutatenString = rs.getString("Zutaten");

                    List<String> zutaten = new ArrayList<>();

                    String[] zutatenArray = zutatenString.split(",");

                    for (String zutat : zutatenArray)
                        zutaten.add(zutat.trim());

                    RezeptWeihnachtsBaeckerei rezept = new RezeptWeihnachtsBaeckerei (nummer, zutaten);

                    rezepte.add(rezept);
                }
            }
        }
        return rezepte;
    }
}
