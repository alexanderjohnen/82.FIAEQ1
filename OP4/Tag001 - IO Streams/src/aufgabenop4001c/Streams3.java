package aufgabenop4001c;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Streams3
{
    static void main()
    {
        Path pfad = Path.of("OP4\\Tag001 - IO Streams\\src\\aufgabenop4001c\\resources\\meine_geschichte.txt");

        try (BufferedReader br = Files.newBufferedReader(pfad))
        {
            String zeile;
            int anzahlWoerter = 0;
            String laengstesWort = "";
            System.out.println(laengstesWort.length());

            while((zeile = br.readLine()) != null)
            {
                String[] splitted = zeile.split(" ");
                for (String wort : splitted)
                {
                    if (laengstesWort.length() < wort.length())
                        laengstesWort = wort;
                }

                anzahlWoerter = anzahlWoerter + splitted.length;
            }

            System.out.println("meine_geschichte.txt umfasst " + anzahlWoerter + " Wörter. Das längste Wort ist " + laengstesWort + " und hat " + laengstesWort.length() + " Buchstaben.");

        }catch (IOException e)
        {
            System.out.println("Die Datei konnte nicht gelesen werden: " + e.getMessage());
        }
    }
}
