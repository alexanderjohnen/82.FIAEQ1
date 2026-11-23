package templatePrüfung;

public class Main
{
    public static void main(String[] args)
    {
        boolean ok = Benutzer.register("max", "geheim123", "Max", "Muster");
        System.out.println("Registriert: " + ok);

        Benutzer b = Benutzer.login("max", "geheim123");

        if (b != null)
        {
            System.out.println("Benutzername: " + b.getBenutzername());
            System.out.println("Vorname: " + b.getVorname());
            System.out.println("Nachname: " + b.getNachname());
        }
        else
        {
            System.out.println("Login fehlgeschlagen");
        }
    }
}
