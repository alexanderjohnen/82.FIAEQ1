package templateop4001;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MyOutputStreams
{
    static void main(String[] args)
    {
        String lorem = "Lorem ipsum dolor sit amet";

        try
        {
            writeStringAsBytes("resources/Text.txt", lorem);
            writeString("resources/Text2.txt", "lorem ipsum");
        } catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    private static void writeStringAsBytes(String file, String data) throws IOException
    {
        // Erzeugen eines Objektes, welches das Path-Interface implementiert
        // um damit Dateien zu bearbeiten

        Path path = Paths.get(file);

        // String in ein Byte-Array umwandeln:

        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);

        // Erzeugen eines OutputStreams

        try (OutputStream out = Files.newOutputStream(path))

        {
            for (byte elem : bytes)
                out.write(elem);  // Stück für Strück reinschreiben

            // out.write(bytes); // Alles in einem Rutsch reinschreiben

            // out.write(bytes, 10, 4); // Nur einen Teil reinschreiben
        }
    }

    private static void writeString(String file, String data) throws IOException
    {
        Path path = Paths.get(file);

        // Ab Java 11 ginge auch Path path = Path.of(file);

        try (OutputStream out = Files.newOutputStream(path);
             Writer writer = new OutputStreamWriter(out, StandardCharsets.UTF_8))
        {
            writer.write(data);
            writer.flush();
        }

        // Viel angenehmer ab Java 11:
        // Files.writeString(path, data, StandardCharsets.UTF_8, StandardOpenOption.APPEND);
    }
}
