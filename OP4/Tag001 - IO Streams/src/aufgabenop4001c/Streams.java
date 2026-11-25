package aufgabenop4001c;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.Files.createDirectories;

public class Streams
{
    static void main()
    {
        Path pfad = Path.of("OP4\\Tag001 - IO Streams\\src\\aufgabenop4001c\\resources\\meine_geschichte.txt");
        String[] meineTexte = new String[]{
                "es war einmal",
                "vor langer, langer Zeit",
                "in einer weit entfernten Galaxie"};

        try
        {
            createDirectories(pfad.getParent());

            try (BufferedWriter bw = Files.newBufferedWriter(pfad))
            {

                for (String s : meineTexte)
                {
                    bw.write(s);
                    bw.newLine();
                }
            }

        } catch (IOException e)
        {
            System.out.println("Die Datei konnte nicht geschrieben werden: " + e.getMessage());
        }
    }
}
