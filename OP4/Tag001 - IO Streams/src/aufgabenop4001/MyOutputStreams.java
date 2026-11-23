package aufgabenop4001;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class MyOutputStreams
{

//    Aufgaben:
//
//    Schreiben Sie folgenden Text mittels Stream in eine Textdatei.
//    Schreiben Sie jeden 2. Buchstaben dieses Texts mittels Stream in eine Textdatei.
//
//    Text =>
//    Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt
//    ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco
//    laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in
//    voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat
//    non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.

    static void main()
    {
        String lorem = """
                Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt
                ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco
                laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in
                voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat
                non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.""";

        try
        {
            writeStringAsBytes("resources/Text3.txt", lorem);
        } catch (IOException e)
        {
            e.printStackTrace();
        }

    }

    private static void writeStringAsBytes(String file, String data) throws IOException
    {
        Path path = Paths.get(file);

        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);

        try (OutputStream out = Files.newOutputStream(path))
        {
            for (int i = 1; i < bytes.length; i+=2)
            {
                out.write(bytes[i]);
            }

        }
    }
}
