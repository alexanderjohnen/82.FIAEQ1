package aufgabenop4001b;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Streams
{
    static void main()
    {
        Path pfad = Path.of("OP4\\Tag001 - IO Streams\\src\\aufgabenop4001b\\resources\\geschichte.txt");

        System.out.println(Path.of("").toAbsolutePath());

        try (BufferedReader br = Files.newBufferedReader(pfad))
        {
            String zeile;
            int zeilennummer = 0;

            while ((zeile = br.readLine()) != null)
            {
                zeilennummer++;
                System.out.println(zeilennummer + ": " + zeile);
            }

        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
