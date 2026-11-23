package aufgabenop4003;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Quiz
{
    static void main() throws IOException
    {
        Path path = Path.of("Text.txt");
        Files.writeString(path, "Hallo", StandardCharsets.UTF_8, StandardOpenOption.APPEND);
    }
}
