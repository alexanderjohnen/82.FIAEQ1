package aufgabenop4001c;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Streams2
{
    static void main()
    {
        Path pfad = Path.of("OP4\\Tag001 - IO Streams\\src\\aufgabenop4001c\\resources\\meine_geschichte.txt");

        try (BufferedReader br = Files.newBufferedReader(pfad); BufferedWriter bw = Files.newBufferedWriter(pfad.resolveSibling("kopie.txt")))
        {
            String zeile;
            int zaehler = 0;

            while ((zeile = br.readLine()) != null)
            {
                zaehler++;
                bw.write(zeile.toUpperCase());
                bw.newLine();
            }

            System.out.println(zaehler + " Zeilen kopiert");
        } catch (IOException e)
        {
            System.out.println("Beim Kopieren ist ein Fehler aufgetreten: " + e.getMessage());
        }
    }
}
