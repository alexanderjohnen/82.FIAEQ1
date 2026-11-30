package aufgabenop4001d;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CSVAuslesen
{
    static void main()
    {
        Path pfad = Path.of("C:\\Users\\Alexander\\Dokumente\\82.FIAEQ1\\resources\\Streams\\personen.csv");

        try (BufferedReader br = Files.newBufferedReader(pfad, StandardCharsets.UTF_8))
        {
            String zeile;

            br.readLine();

            int zaehler = 0;
            int altersZaehler = 0;

            while ((zeile = br.readLine()) != null)
            {
                zaehler++;

                String[] splitted = zeile.split(";");

                String name = splitted[0];
                int alter = Integer.parseInt(splitted[1]);
                String wohnort = splitted[2];

                altersZaehler = altersZaehler + alter;

                System.out.println(name + " ist " + alter + " Jahre alt und wohnt in " + wohnort + ".");
            }

            System.out.println("Das Durchschnittsalter beträgt " + (float)altersZaehler / zaehler);

        } catch (IOException e)
        {
            System.out.println("Die Datei konnte nicht gelesen werden: " + e.getMessage());
        }

    }
}
