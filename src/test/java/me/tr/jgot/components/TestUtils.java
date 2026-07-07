package me.tr.jgot.components;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class TestUtils {

    private TestUtils() {
    }

    static void main(String[] args) throws IOException {
        Path HANDLERS_PATH = Paths.get("/mnt/windows/Programming/Java/Libraries/JGOT/src/main/java/me/tr/jgot/serializer/handlers/impls");
        Stream<Path> stream = Files.walk(HANDLERS_PATH);
        stream.forEach(
                (path) -> {
                    if (Files.isRegularFile(path)) {
                        String fileName = path.getFileName().toString().replace(".java", "");
                        System.out.println(fileName + "." + fileName + "Facade.getInstance()");
                    }
                }
        );
        stream.close();
    }

    public static void sendHeader(String name) {
        // Separate this test from the previous.
        System.out.println();
        System.out.println();
        System.out.println();

        // Calculate the line length to center the name
        int nameLen = name.length();
        String line = "***" + "-".repeat(nameLen - 2) + "***";
        String middle = "| " + name + " |";

        // Send lines and test name.
        System.out.println(line);
        System.out.println(middle);
        System.out.println(line);
    }
}
