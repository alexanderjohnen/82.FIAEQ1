package templateop4001;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.regex.Pattern;

public class MyInputStream
{
    static void main()
    {
        try
        {
            Path p = Paths.get("resources/Text.txt");

            String text = inputStreamToString(p);

            System.out.println(text);

            text = bufferedReaderToString(p);

            System.out.println(text);
        } catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    private static String inputStreamToString(Path file) throws IOException
    {
        if (Files.exists(file))
        {
            try (InputStream in = Files.newInputStream(file))
            {
                System.out.println("Verfügbar: " + in.available());

                byte[] daten = new byte[(int) Files.size(file)];

                System.out.println("Anzahl der Daten: " + daten.length);
                daten = in.readAllBytes();

                return new String(daten, StandardCharsets.UTF_8);
            }
        }
        else
            return null;
    }

    private static String bufferedReaderToString(Path file) throws IOException
    {
        StringBuilder sb = new StringBuilder();

        try (InputStream in = Files.newInputStream(file))
        {
            BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));

            String line = null;

            while ((line = reader.readLine()) != null)
                sb.append(line).append("\n");

            return sb.toString();
        }
    }
}
