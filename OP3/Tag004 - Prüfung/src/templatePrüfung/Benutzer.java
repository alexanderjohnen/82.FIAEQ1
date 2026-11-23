package templatePrüfung;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;

public class Benutzer
{
    private final String benutzername;
    private String vorname;
    private String nachname;

    public Benutzer(String benutzername, String vorname, String nachname)
    {
        this.benutzername = benutzername;
        this.vorname = vorname;
        this.nachname = nachname;
    }

    public String getBenutzername()
    {
        return benutzername;
    }

    public String getVorname()
    {
        return vorname;
    }

    public String getNachname()
    {
        return nachname;
    }

    private static byte[] encode(String passwort) throws Exception
    {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        return digest.digest(passwort.getBytes(StandardCharsets.UTF_8));
    }

    public static boolean register(String benutzername, String passwort, String vorname, String nachname)
    {
        String sql = "INSERT INTO benutzerverwaltung.benutzer (name, passwort, vorname, nachname) " + "VALUES (?, ?, ?, ?)";

        try (Connection connection = MySQL.getConnection(); PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, benutzername);
            statement.setBytes(2, encode(passwort));
            statement.setString(3, vorname);
            statement.setString(4, nachname);

            return statement.executeUpdate() == 1;
        } catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }
    }

    public static Benutzer login(String benutzername, String passwort)
    {
        String sql = "SELECT name, passwort, vorname, nachname " + "FROM benutzerverwaltung.benutzer WHERE name = ?";

        try (Connection connection = MySQL.getConnection(); PreparedStatement statement = connection.prepareStatement(sql))
        {
            statement.setString(1, benutzername);

            ResultSet rs = statement.executeQuery();

            if (rs.next())
            {
                byte[] gespeichert = rs.getBytes("passwort");

                byte[] eingegeben = encode(passwort);

                if (Arrays.equals(gespeichert, eingegeben))
                {
                    return new Benutzer(rs.getString("name"), rs.getString("vorname"), rs.getString("nachname"));
                }
            }
        } catch (Exception e)
        {
            e.printStackTrace();
        }

        return null;
    }
}
