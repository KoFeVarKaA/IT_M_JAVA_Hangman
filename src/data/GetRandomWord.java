package data;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public class GetRandomWord {
    public static String getWord() throws IOException {
        Path path = Path.of("src/data/russian-nouns.txt");
        List<String> lines = Files.readAllLines(path.toAbsolutePath());
        Random rand = new Random();
        return lines.get(rand.nextInt(lines.size()));
    }
}
