package aufgabenop5001_01;

public class Zaubertrank
{
    static void main()
    {
        Thread geheimeFormel = new Thread(() ->
        {
            System.out.println("""
        1. Drachenzahn in den Kessel werfen
        2. Dreimal gegen den Uhrzeigersinn rühren
        3. Eine Prise Glitzer hinzufügen""");
        } );

        geheimeFormel.start();

        try
        {
            geheimeFormel.join();
        } catch (InterruptedException e)
        {
            System.out.println("Du hast den Trank probiert, bevor er fertig war. Du verwandelst dich in einen Frosch.");
        }

        System.out.println("Der Zaubertrank ist fertig - bitte nicht probieren");
    }
}
